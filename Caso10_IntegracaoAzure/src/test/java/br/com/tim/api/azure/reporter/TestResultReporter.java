package br.com.tim.api.azure.reporter;

import net.thucydides.core.model.TestOutcome;

/**
 * Interface que define o contrato para relatório de resultados de testes
 * Seguindo o padrão Adapter (GoF)
 */
public interface TestResultReporter {
    
    /**
     * Inicializa uma nova execução de testes
     * @param testRunName Nome da execução de testes
     * @return ID da execução de testes criada
     */
    String initializeTestRun(String testRunName);
    
    /**
     * Reporta o resultado de um teste
     * @param testRunId ID da execução de testes
     * @param testOutcome Resultado do teste
     * @return true se o relatório foi enviado com sucesso, false caso contrário
     */
    boolean reportTestResult(String testRunId, TestOutcome testOutcome);
    
    /**
     * Finaliza uma execução de testes
     * @param testRunId ID da execução de testes
     * @return true se a execução foi finalizada com sucesso, false caso contrário
     */
    boolean finalizeTestRun(String testRunId);
    
    /**
     * Verifica se o reporter está habilitado
     * @return true se o reporter estiver habilitado, false caso contrário
     */
    boolean isEnabled();
}