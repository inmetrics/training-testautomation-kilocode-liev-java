package br.com.tim.api.azure.service;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.adapter.AzureTestResultAdapter;
import br.com.tim.api.azure.client.AzureTestPlanClient;
import br.com.tim.api.azure.client.AzureTestPlanClientImpl;
import br.com.tim.api.azure.reporter.TestResultReporter;
import net.thucydides.core.model.TestOutcome;

/**
 * Serviço para integração com o Azure Test Plans
 * Refatorado para usar o padrão Adapter (GoF)
 */
public class AzureTestPlanService {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestPlanService.class);
    
    private final TestResultReporter reporter;
    private String testRunId;
    
    /**
     * Construtor do serviço
     */
    public AzureTestPlanService() {
        this.reporter = new AzureTestResultAdapter();
    }
    
    /**
     * Construtor do serviço com reporter personalizado (útil para testes)
     * @param reporter Reporter personalizado
     */
    public AzureTestPlanService(TestResultReporter reporter) {
        this.reporter = reporter;
    }
    
    /**
     * Inicializa uma nova execução de testes
     * @return true se a inicialização foi bem-sucedida, false caso contrário
     */
    public boolean initializeTestRun() {
        if (!reporter.isEnabled()) {
            LOGGER.info("Integração com Azure Test Plans está desabilitada");
            return false;
        }
        
        String testRunName = generateTestRunName();
        testRunId = reporter.initializeTestRun(testRunName);
        
        return testRunId != null;
    }
    
    /**
     * Reporta o resultado de um teste
     * @param testOutcome Resultado do teste
     * @return true se o relatório foi enviado com sucesso, false caso contrário
     */
    public boolean reportTestResult(TestOutcome testOutcome) {
        if (!reporter.isEnabled() || testRunId == null) {
            return false;
        }
        
        return reporter.reportTestResult(testRunId, testOutcome);
    }
    
    /**
     * Finaliza a execução de testes
     * @return true se a finalização foi bem-sucedida, false caso contrário
     */
    public boolean finalizeTestRun() {
        if (!reporter.isEnabled() || testRunId == null) {
            return false;
        }
        
        return reporter.finalizeTestRun(testRunId);
    }
    
    /**
     * Obtém o ID da execução de testes atual
     * @return ID da execução de testes
     */
    public String getTestRunId() {
        return testRunId;
    }
    
    /**
     * Verifica se o serviço está habilitado
     * @return true se o serviço estiver habilitado, false caso contrário
     */
    public boolean isEnabled() {
        return reporter.isEnabled();
    }
    
    /**
     * Gera um nome para a execução de testes
     * @return Nome da execução
     */
    public static String generateTestRunName() {
        return "Automated Test Run - " + UUID.randomUUID().toString().substring(0, 8);
    }
}