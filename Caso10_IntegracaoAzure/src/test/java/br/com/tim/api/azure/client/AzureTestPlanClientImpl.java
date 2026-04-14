package br.com.tim.api.azure.client;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.config.AzureConfig;
import br.com.tim.api.azure.dto.TestAttachmentDto;
import br.com.tim.api.azure.dto.TestResultDto;
import br.com.tim.api.azure.dto.TestRunDto;

/**
 * Implementação concreta do cliente para comunicação com o Azure Test Plans
 * Parte do padrão Adapter (GoF)
 */
public class AzureTestPlanClientImpl implements AzureTestPlanClient {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestPlanClientImpl.class);
    private static final String API_VERSION = "api-version=7.0";
    
    private final String organizationUrl;
    private final String projectName;
    private final String personalAccessToken;
    private final HttpClient httpClient;
    
    /**
     * Construtor do cliente
     */
    public AzureTestPlanClientImpl() {
        this.organizationUrl = AzureConfig.getOrganizationUrl();
        this.projectName = AzureConfig.getProjectName();
        this.personalAccessToken = AzureConfig.getPersonalAccessToken();
        this.httpClient = HttpClients.createDefault();
    }
    
    /**
     * Construtor do cliente com parâmetros personalizados (útil para testes)
     */
    public AzureTestPlanClientImpl(String organizationUrl, String projectName, String personalAccessToken) {
        this.organizationUrl = organizationUrl;
        this.projectName = projectName;
        this.personalAccessToken = personalAccessToken;
        this.httpClient = HttpClients.createDefault();
    }
    
    @Override
    public String createTestRun(TestRunDto testRun) {
        try {
            String url = String.format("%s/%s/_apis/test/runs?%s", 
                    organizationUrl, projectName, API_VERSION);
            
            HttpPost request = new HttpPost(url);
            setAuthorizationHeader(request);
            request.setHeader("Content-Type", "application/json");
            
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("name", testRun.getName());
            jsonBody.put("plan", new JSONObject().put("id", testRun.getTestPlanId()));
            jsonBody.put("startedDate", testRun.getStartedDate());
            
            request.setEntity(new StringEntity(jsonBody.toString(), StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(request);
            String responseBody = EntityUtils.toString(response.getEntity());
            
            if (response.getStatusLine().getStatusCode() >= 200 && response.getStatusLine().getStatusCode() < 300) {
                JSONObject jsonResponse = new JSONObject(responseBody);
                String testRunId = jsonResponse.getString("id");
                LOGGER.info("Execução de testes criada com sucesso. ID: {}", testRunId);
                return testRunId;
            } else {
                LOGGER.error("Erro ao criar execução de testes: {}", responseBody);
                return null;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao criar execução de testes", e);
            return null;
        }
    }
    
    @Override
    public boolean updateTestResults(String testRunId, TestResultDto testResult) {
        try {
            String url = String.format("%s/%s/_apis/test/runs/%s/results?%s", 
                    organizationUrl, projectName, testRunId, API_VERSION);
            
            HttpPatch request = new HttpPatch(url);
            setAuthorizationHeader(request);
            request.setHeader("Content-Type", "application/json");
            
            JSONArray resultsArray = new JSONArray();
            JSONObject resultObject = new JSONObject();
            
            resultObject.put("testCaseTitle", testResult.getTestName());
            resultObject.put("outcome", testResult.getOutcome());
            resultObject.put("startedDate", testResult.getStartedDate());
            resultObject.put("completedDate", testResult.getCompletedDate());
            resultObject.put("durationInMs", testResult.getDurationInMs());
            
            if (testResult.getErrorMessage() != null) {
                resultObject.put("errorMessage", testResult.getErrorMessage());
            }
            
            if (testResult.getStackTrace() != null) {
                resultObject.put("stackTrace", testResult.getStackTrace());
            }
            
            if (testResult.getComment() != null) {
                resultObject.put("comment", testResult.getComment());
            }
            
            resultsArray.put(resultObject);
            
            request.setEntity(new StringEntity(resultsArray.toString(), StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(request);
            String responseBody = EntityUtils.toString(response.getEntity());
            
            if (response.getStatusLine().getStatusCode() >= 200 && response.getStatusLine().getStatusCode() < 300) {
                LOGGER.info("Resultados de teste atualizados com sucesso");
                
                // Se houver anexos, adiciona-os ao resultado
                if (testResult.getAttachments() != null && !testResult.getAttachments().isEmpty()) {
                    JSONObject jsonResponse = new JSONObject(responseBody);
                    JSONArray responseResults = jsonResponse.getJSONArray("value");
                    if (responseResults.length() > 0) {
                        String testResultId = responseResults.getJSONObject(0).getString("id");
                        for (TestAttachmentDto attachment : testResult.getAttachments()) {
                            addAttachmentToTestResult(testRunId, testResultId, attachment);
                        }
                    }
                }
                
                return true;
            } else {
                LOGGER.error("Erro ao atualizar resultados de teste: {}", responseBody);
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao atualizar resultados de teste", e);
            return false;
        }
    }
    
    @Override
    public boolean addAttachmentToTestResult(String testRunId, String testResultId, TestAttachmentDto attachment) {
        try {
            String url = String.format("%s/%s/_apis/test/runs/%s/results/%s/attachments?%s", 
                    organizationUrl, projectName, testRunId, testResultId, API_VERSION);
            
            HttpPost request = new HttpPost(url);
            setAuthorizationHeader(request);
            request.setHeader("Content-Type", "application/json");
            
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("fileName", attachment.getFileName());
            jsonBody.put("contentType", attachment.getContentType());
            jsonBody.put("description", attachment.getDescription());
            jsonBody.put("stream", attachment.getBase64Content());
            jsonBody.put("attachmentType", attachment.getAttachmentType().getValue());
            
            request.setEntity(new StringEntity(jsonBody.toString(), StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(request);
            
            if (response.getStatusLine().getStatusCode() >= 200 && response.getStatusLine().getStatusCode() < 300) {
                LOGGER.info("Anexo adicionado com sucesso: {}", attachment.getFileName());
                return true;
            } else {
                String responseBody = EntityUtils.toString(response.getEntity());
                LOGGER.error("Erro ao adicionar anexo: {}", responseBody);
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao adicionar anexo", e);
            return false;
        }
    }
    
    @Override
    public boolean completeTestRun(String testRunId) {
        try {
            String url = String.format("%s/%s/_apis/test/runs/%s?%s", 
                    organizationUrl, projectName, testRunId, API_VERSION);
            
            HttpPatch request = new HttpPatch(url);
            setAuthorizationHeader(request);
            request.setHeader("Content-Type", "application/json");
            
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("state", "Completed");
            jsonBody.put("completedDate", LocalDateTime.now().toString());
            
            request.setEntity(new StringEntity(jsonBody.toString(), StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(request);
            
            if (response.getStatusLine().getStatusCode() >= 200 && response.getStatusLine().getStatusCode() < 300) {
                LOGGER.info("Execução de testes completada com sucesso");
                return true;
            } else {
                String responseBody = EntityUtils.toString(response.getEntity());
                LOGGER.error("Erro ao completar execução de testes: {}", responseBody);
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao completar execução de testes", e);
            return false;
        }
    }
    
    @Override
    public JSONObject getTestCaseById(String testCaseId) {
        try {
            String url = String.format("%s/%s/_apis/test/testcases/%s?%s", 
                    organizationUrl, projectName, testCaseId, API_VERSION);
            
            HttpGet request = new HttpGet(url);
            setAuthorizationHeader(request);
            
            HttpResponse response = httpClient.execute(request);
            HttpEntity entity = response.getEntity();
            String responseBody = EntityUtils.toString(entity);
            
            if (response.getStatusLine().getStatusCode() >= 200 && response.getStatusLine().getStatusCode() < 300) {
                return new JSONObject(responseBody);
            } else {
                LOGGER.error("Erro ao obter caso de teste: {}", responseBody);
                return null;
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao obter caso de teste", e);
            return null;
        }
    }
    
    /**
     * Define o cabeçalho de autorização para as requisições
     * @param request Requisição HTTP
     */
    private void setAuthorizationHeader(HttpGet request) {
        String auth = ":" + personalAccessToken;
        byte[] encodedAuth = Base64.getEncoder().encode(auth.getBytes(StandardCharsets.UTF_8));
        String authHeader = "Basic " + new String(encodedAuth, StandardCharsets.UTF_8);
        request.setHeader("Authorization", authHeader);
    }
    
    /**
     * Define o cabeçalho de autorização para as requisições
     * @param request Requisição HTTP
     */
    private void setAuthorizationHeader(HttpPost request) {
        String auth = ":" + personalAccessToken;
        byte[] encodedAuth = Base64.getEncoder().encode(auth.getBytes(StandardCharsets.UTF_8));
        String authHeader = "Basic " + new String(encodedAuth, StandardCharsets.UTF_8);
        request.setHeader("Authorization", authHeader);
    }
    
    /**
     * Define o cabeçalho de autorização para as requisições
     * @param request Requisição HTTP
     */
    private void setAuthorizationHeader(HttpPatch request) {
        String auth = ":" + personalAccessToken;
        byte[] encodedAuth = Base64.getEncoder().encode(auth.getBytes(StandardCharsets.UTF_8));
        String authHeader = "Basic " + new String(encodedAuth, StandardCharsets.UTF_8);
        request.setHeader("Authorization", authHeader);
    }
    
    /**
     * Gera um nome para a execução de testes
     * @return Nome da execução
     */
    public static String generateTestRunName() {
        return "Automated Test Run - " + java.util.UUID.randomUUID().toString().substring(0, 8);
    }
}