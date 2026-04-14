package br.com.tim.api.azure.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.config.AzureConfig;
import br.com.tim.api.azure.dto.TestAttachmentDto;
import br.com.tim.api.azure.dto.TestAttachmentDto.AttachmentType;
import br.com.tim.api.azure.dto.TestCaseMappingDto;
import br.com.tim.api.azure.dto.TestResultDto;
import net.thucydides.core.model.TestOutcome;
import net.thucydides.core.model.TestResult;
import net.thucydides.core.model.TestStep;
import net.thucydides.core.model.screenshots.Screenshot;
import net.thucydides.core.util.NameConverter;

/**
 * Utilitário para mapear resultados do Serenity para o formato do Azure Test Plans
 */
public class AzureTestResultMapper {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestResultMapper.class);
    private static final Map<TestResult, String> RESULT_MAPPING = new HashMap<>();
    
    static {
        RESULT_MAPPING.put(TestResult.SUCCESS, "Passed");
        RESULT_MAPPING.put(TestResult.FAILURE, "Failed");
        RESULT_MAPPING.put(TestResult.ERROR, "Failed");
        RESULT_MAPPING.put(TestResult.COMPROMISED, "Failed");
        RESULT_MAPPING.put(TestResult.PENDING, "Paused");
        RESULT_MAPPING.put(TestResult.SKIPPED, "Not Applicable");
        RESULT_MAPPING.put(TestResult.IGNORED, "Not Applicable");
    }
    
    /**
     * Mapeia um resultado de teste do Serenity para o formato do Azure Test Plans
     * @param testOutcome Resultado do teste no Serenity
     * @param testCaseMapping Mapeamento do caso de teste
     * @return Resultado do teste no formato do Azure
     */
    public static TestResultDto mapTestOutcomeToAzureResult(TestOutcome testOutcome, TestCaseMappingDto testCaseMapping) {
        TestResultDto result = new TestResultDto();
        
        result.setTestCaseId(testCaseMapping.getAzureTestCaseId());
        result.setTestPointId(testCaseMapping.getAzureTestPointId());
        result.setTestName(testOutcome.getTitle());
        result.setOutcome(mapTestResult(testOutcome.getResult()));
        
        // Datas e duração
        Date startTime = testOutcome.getStartTime();
        Date endTime = testOutcome.getEndTime();
        
        if (startTime != null) {
            LocalDateTime startDateTime = startTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
            result.setStartedDateTime(startDateTime);
        } else {
            result.setStartedDateTime(LocalDateTime.now());
        }
        
        if (endTime != null) {
            LocalDateTime endDateTime = endTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
            result.setCompletedDateTime(endDateTime);
        } else {
            result.setCompletedDateTime(LocalDateTime.now());
        }
        
        result.setDurationInMs(testOutcome.getDuration());
        
        // Informações de erro
        if (testOutcome.getResult() == TestResult.FAILURE || testOutcome.getResult() == TestResult.ERROR) {
            Optional<TestStep> failedStep = testOutcome.getTestSteps().stream()
                    .filter(step -> step.getResult() == TestResult.FAILURE || step.getResult() == TestResult.ERROR)
                    .findFirst();
            
            if (failedStep.isPresent() && failedStep.get().getException() != null) {
                result.setErrorMessage(failedStep.get().getException().getMessage());
                result.setStackTrace(getStackTrace(failedStep.get().getException()));
            } else if (testOutcome.getTestFailureCause() != null) {
                result.setErrorMessage(testOutcome.getTestFailureCause().getMessage());
                result.setStackTrace(getStackTrace(testOutcome.getTestFailureCause()));
            }
        }
        
        // Comentário
        StringBuilder comment = new StringBuilder();
        comment.append("Teste executado via automação Serenity\n");
        comment.append("Feature: ").append(testOutcome.getUserStory().getName()).append("\n");
        comment.append("Cenário: ").append(testOutcome.getTitle()).append("\n");
        
        if (!testOutcome.getTags().isEmpty()) {
            comment.append("Tags: ").append(String.join(", ", testOutcome.getTags())).append("\n");
        }
        
        result.setComment(comment.toString());
        
        // Anexos (screenshots)
        addScreenshots(testOutcome, result);
        
        return result;
    }
    
    /**
     * Mapeia um resultado de teste do Serenity para o formato do Azure Test Plans
     * @param testResult Resultado do teste no Serenity
     * @return Resultado do teste no formato do Azure
     */
    private static String mapTestResult(TestResult testResult) {
        return RESULT_MAPPING.getOrDefault(testResult, "Inconclusive");
    }
    
    /**
     * Obtém o stack trace de uma exceção como string
     * @param throwable Exceção
     * @return Stack trace como string
     */
    private static String getStackTrace(Throwable throwable) {
        if (throwable == null) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(throwable.toString()).append("\n");
        
        for (StackTraceElement element : throwable.getStackTrace()) {
            sb.append("\tat ").append(element.toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * Adiciona screenshots ao resultado do teste
     * @param testOutcome Resultado do teste no Serenity
     * @param result Resultado do teste no formato do Azure
     */
    private static void addScreenshots(TestOutcome testOutcome, TestResultDto result) {
        if (testOutcome.getScreenshots().isEmpty()) {
            return;
        }
        
        for (Screenshot screenshot : testOutcome.getScreenshots()) {
            try {
                File screenshotFile = new File(screenshot.getScreenshotFile().getPath());
                if (screenshotFile.exists()) {
                    byte[] fileContent = Files.readAllBytes(screenshotFile.toPath());
                    String base64Content = Base64.getEncoder().encodeToString(fileContent);
                    
                    TestAttachmentDto attachment = new TestAttachmentDto();
                    attachment.setFileName(screenshotFile.getName());
                    attachment.setContentType("image/png");
                    attachment.setDescription("Screenshot capturado durante o teste");
                    attachment.setBase64Content(base64Content);
                    attachment.setFilePath(screenshotFile.getPath());
                    attachment.setAttachmentType(AttachmentType.SCREENSHOT);
                    
                    result.addAttachment(attachment);
                }
            } catch (IOException e) {
                LOGGER.error("Erro ao processar screenshot: {}", e.getMessage());
            }
        }
    }
    
    /**
     * Extrai o ID do caso de teste do Azure a partir das tags do Serenity
     * @param testOutcome Resultado do teste no Serenity
     * @return ID do caso de teste do Azure, ou null se não encontrado
     */
    public static String extractAzureTestCaseId(TestOutcome testOutcome) {
        Pattern pattern = Pattern.compile("TC(\\d+)");
        
        for (String tag : testOutcome.getTags()) {
            Matcher matcher = pattern.matcher(tag);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        
        return null;
    }
    
    /**
     * Cria um mapeamento de caso de teste a partir do resultado do teste do Serenity
     * @param testOutcome Resultado do teste no Serenity
     * @return Mapeamento do caso de teste
     */
    public static TestCaseMappingDto createTestCaseMapping(TestOutcome testOutcome) {
        String azureTestCaseId = extractAzureTestCaseId(testOutcome);
        
        if (azureTestCaseId == null) {
            // Se não encontrar o ID nas tags, usa o nome do teste para gerar um ID
            azureTestCaseId = generateTestCaseId(testOutcome.getTitle());
        }
        
        TestCaseMappingDto mapping = new TestCaseMappingDto();
        mapping.setAzureTestCaseId(azureTestCaseId);
        mapping.setAzureTestPointId(azureTestCaseId); // Simplificação, na prática seria necessário obter o ID do ponto de teste
        mapping.setSerenityTestName(testOutcome.getTitle());
        mapping.setSerenityScenarioId(testOutcome.getId());
        mapping.setSerenityFeatureName(testOutcome.getUserStory().getName());
        mapping.setSerenityTags(testOutcome.getTags().toArray(new String[0]));
        
        return mapping;
    }
    
    /**
     * Gera um ID de caso de teste a partir do nome do teste
     * @param testName Nome do teste
     * @return ID gerado
     */
    private static String generateTestCaseId(String testName) {
        // Simplificação, na prática seria necessário consultar o Azure para obter o ID correto
        return "999" + Math.abs(testName.hashCode() % 1000);
    }
}