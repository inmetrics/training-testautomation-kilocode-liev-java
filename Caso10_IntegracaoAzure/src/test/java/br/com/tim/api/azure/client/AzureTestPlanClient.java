package br.com.tim.api.azure.client;

import br.com.tim.api.azure.dto.TestAttachmentDto;
import br.com.tim.api.azure.dto.TestResultDto;
import br.com.tim.api.azure.dto.TestRunDto;
import org.json.JSONObject;

/**
 * Interface que define o contrato para comunicação com o Azure Test Plans
 * Parte do padrão Adapter (GoF)
 */
public interface AzureTestPlanClient {
    
    /**
     * Cria uma nova execução de testes no Azure Test Plans
     * @param testRun Dados da execução de testes
     * @return ID da execução criada
     */
    String createTestRun(TestRunDto testRun);
    
    /**
     * Atualiza os resultados de uma execução de testes
     * @param testRunId ID da execução de testes
     * @param testResult Resultado do teste
     * @return true se a atualização foi bem-sucedida, false caso contrário
     */
    boolean updateTestResults(String testRunId, TestResultDto testResult);
    
    /**
     * Adiciona um anexo a um resultado de teste
     * @param testRunId ID da execução de testes
     * @param testResultId ID do resultado de teste
     * @param attachment Anexo a ser adicionado
     * @return true se o anexo foi adicionado com sucesso, false caso contrário
     */
    boolean addAttachmentToTestResult(String testRunId, String testResultId, TestAttachmentDto attachment);
    
    /**
     * Completa uma execução de testes
     * @param testRunId ID da execução de testes
     * @return true se a execução foi completada com sucesso, false caso contrário
     */
    boolean completeTestRun(String testRunId);
    
    /**
     * Obtém informações de um caso de teste pelo ID
     * @param testCaseId ID do caso de teste
     * @return Informações do caso de teste em formato JSON
     */
    JSONObject getTestCaseById(String testCaseId);
}