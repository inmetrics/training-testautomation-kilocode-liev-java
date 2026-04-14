package br.com.tim.api.azure.adapter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.client.AzureTestPlanClient;
import br.com.tim.api.azure.client.AzureTestPlanClientImpl;
import br.com.tim.api.azure.config.AzureConfig;
import br.com.tim.api.azure.dto.TestCaseMappingDto;
import br.com.tim.api.azure.dto.TestResultDto;
import br.com.tim.api.azure.dto.TestRunDto;
import br.com.tim.api.azure.reporter.TestResultReporter;
import br.com.tim.api.azure.util.AzureTestResultMapper;
import net.thucydides.core.model.TestOutcome;

/**
 * Adapter para converter resultados de testes do Serenity para o formato do Azure Test Plans
 * Implementação do padrão Adapter (GoF)
 */
public class AzureTestResultAdapter implements TestResultReporter {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestResultAdapter.class);
    
    private final AzureTestPlanClient azureClient;
    private final Map<String, TestCaseMappingDto> testCaseMappings;
    
    /**
     * Construtor do adapter
     */
    public AzureTestResultAdapter() {
        this.azureClient = new AzureTestPlanClientImpl();
        this.testCaseMappings = new HashMap<>();
    }
    
    /**
     * Construtor do adapter com cliente personalizado (útil para testes)
     * @param azureClient Cliente Azure personalizado
     */
    public AzureTestResultAdapter(AzureTestPlanClient azureClient) {
        this.azureClient = azureClient;
        this.testCaseMappings = new HashMap<>();
    }
    
    @Override
    public String initializeTestRun(String testRunName) {
        try {
            TestRunDto testRun = new TestRunDto();
            testRun.setName(testRunName);
            testRun.setTestPlanId(AzureConfig.getTestPlanId());
            testRun.setStartedDateTime(LocalDateTime.now());
            testRun.setState("InProgress");
            
            String testRunId = azureClient.createTestRun(testRun);
            
            if (testRunId != null) {
                LOGGER.info("Execução de testes iniciada no Azure Test Plans. ID: {}", testRunId);
                return testRunId;
            } else {
                LOGGER.error("Falha ao iniciar execução de testes no Azure Test Plans");
                return null;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao inicializar execução de testes no Azure Test Plans", e);
            return null;
        }
    }
    
    @Override
    public boolean reportTestResult(String testRunId, TestOutcome testOutcome) {
        if (testRunId == null) {
            LOGGER.error("ID da execução de testes não fornecido");
            return false;
        }
        
        try {
            // Obtém ou cria o mapeamento do caso de teste
            String testId = testOutcome.getId();
            TestCaseMappingDto testCaseMapping = testCaseMappings.computeIfAbsent(
                    testId, k -> AzureTestResultMapper.createTestCaseMapping(testOutcome));
            
            // Mapeia o resultado do teste para o formato do Azure
            TestResultDto testResult = AzureTestResultMapper.mapTestOutcomeToAzureResult(testOutcome, testCaseMapping);
            
            // Envia o resultado para o Azure
            boolean success = azureClient.updateTestResults(testRunId, testResult);
            
            if (success) {
                LOGGER.info("Resultado do teste enviado para o Azure Test Plans: {}", testOutcome.getTitle());
                return true;
            } else {
                LOGGER.error("Falha ao enviar resultado do teste para o Azure Test Plans: {}", testOutcome.getTitle());
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao enviar resultado do teste para o Azure Test Plans", e);
            return false;
        }
    }
    
    @Override
    public boolean finalizeTestRun(String testRunId) {
        if (testRunId == null) {
            LOGGER.error("ID da execução de testes não fornecido");
            return false;
        }
        
        try {
            boolean success = azureClient.completeTestRun(testRunId);
            
            if (success) {
                LOGGER.info("Execução de testes finalizada no Azure Test Plans. ID: {}", testRunId);
                return true;
            } else {
                LOGGER.error("Falha ao finalizar execução de testes no Azure Test Plans");
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao finalizar execução de testes no Azure Test Plans", e);
            return false;
        }
    }
    
    @Override
    public boolean isEnabled() {
        return AzureConfig.isAzureIntegrationEnabled();
    }
}