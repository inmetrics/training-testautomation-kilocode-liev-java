package br.com.tim.api.azure.listener;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.config.AzureConfig;
import br.com.tim.api.azure.service.AzureTestPlanService;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.model.DataTable;
import net.thucydides.core.model.Story;
import net.thucydides.core.model.TestOutcome;
import net.thucydides.core.steps.ExecutedStepDescription;
import net.thucydides.core.steps.StepEventBus;
import net.thucydides.core.steps.StepFailure;
import net.thucydides.core.steps.StepListener;

/**
 * Listener para capturar eventos de teste e enviar para o Azure Test Plans
 */
public class AzureTestPlanListener implements StepListener {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestPlanListener.class);
    private final AzureTestPlanService azureService;
    
    /**
     * Construtor do listener
     */
    public AzureTestPlanListener() {
        this.azureService = new AzureTestPlanService();
        
        if (AzureConfig.isAzureIntegrationEnabled()) {
            initializeTestRun();
        }
    }
    
    /**
     * Construtor do listener com serviço personalizado (útil para testes)
     * @param azureService Serviço Azure personalizado
     */
    public AzureTestPlanListener(AzureTestPlanService azureService) {
        this.azureService = azureService;
        
        if (azureService.isEnabled()) {
            initializeTestRun();
        }
    }
    
    /**
     * Inicializa uma nova execução de testes no Azure Test Plans
     */
    private void initializeTestRun() {
        try {
            boolean success = azureService.initializeTestRun();
            
            if (success) {
                LOGGER.info("Execução de testes iniciada no Azure Test Plans. ID: {}", azureService.getTestRunId());
            } else {
                LOGGER.error("Falha ao iniciar execução de testes no Azure Test Plans");
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao inicializar execução de testes no Azure Test Plans", e);
        }
    }
    
    /**
     * Finaliza a execução de testes no Azure Test Plans
     */
    public void finalizeTestRun() {
        if (!azureService.isEnabled()) {
            return;
        }
        
        try {
            boolean success = azureService.finalizeTestRun();
            
            if (success) {
                LOGGER.info("Execução de testes finalizada no Azure Test Plans. ID: {}", azureService.getTestRunId());
            } else {
                LOGGER.error("Falha ao finalizar execução de testes no Azure Test Plans");
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao finalizar execução de testes no Azure Test Plans", e);
        }
    }
    
    /**
     * Envia o resultado de um teste para o Azure Test Plans
     * @param testOutcome Resultado do teste
     */
    private void sendTestResultToAzure(TestOutcome testOutcome) {
        if (!azureService.isEnabled()) {
            return;
        }
        
        try {
            boolean success = azureService.reportTestResult(testOutcome);
            
            if (success) {
                LOGGER.info("Resultado do teste enviado para o Azure Test Plans: {}", testOutcome.getTitle());
            } else {
                LOGGER.error("Falha ao enviar resultado do teste para o Azure Test Plans: {}", testOutcome.getTitle());
            }
        } catch (Exception e) {
            LOGGER.error("Erro ao enviar resultado do teste para o Azure Test Plans", e);
        }
    }
    
    /**
     * Registra o listener no Serenity
     */
    public static void registerListener() {
        if (AzureConfig.isAzureIntegrationEnabled()) {
            AzureTestPlanListener listener = new AzureTestPlanListener();
            StepEventBus.getEventBus().registerListener(listener);
            
            // Registra um hook para finalizar a execução de testes quando a JVM for encerrada
            Runtime.getRuntime().addShutdownHook(new Thread(listener::finalizeTestRun));
            
            LOGGER.info("AzureTestPlanListener registrado com sucesso");
        }
    }
    
    /**
     * Registra o listener no Serenity com um serviço personalizado
     * @param azureService Serviço Azure personalizado
     */
    public static void registerListener(AzureTestPlanService azureService) {
        if (azureService.isEnabled()) {
            AzureTestPlanListener listener = new AzureTestPlanListener(azureService);
            StepEventBus.getEventBus().registerListener(listener);
            
            // Registra um hook para finalizar a execução de testes quando a JVM for encerrada
            Runtime.getRuntime().addShutdownHook(new Thread(listener::finalizeTestRun));
            
            LOGGER.info("AzureTestPlanListener registrado com sucesso com serviço personalizado");
        }
    }
    
    // Implementação dos métodos da interface StepListener
    
    @Override
    public void testSuiteStarted(Class<?> storyClass) {
        // Não é necessário implementar
    }
    
    @Override
    public void testSuiteStarted(Story story) {
        // Não é necessário implementar
    }
    
    @Override
    public void testSuiteFinished() {
        // Não é necessário implementar
    }
    
    @Override
    public void testStarted(String description) {
        // Não é necessário implementar
    }
    
    @Override
    public void testFinished(TestOutcome result) {
        sendTestResultToAzure(result);
    }
    
    @Override
    public void testRetried() {
        // Não é necessário implementar
    }
    
    @Override
    public void stepStarted(ExecutedStepDescription description) {
        // Não é necessário implementar
    }
    
    @Override
    public void skippedStepStarted(ExecutedStepDescription description) {
        // Não é necessário implementar
    }
    
    @Override
    public void stepFailed(StepFailure failure) {
        // Não é necessário implementar
    }
    
    @Override
    public void lastStepFailed(StepFailure failure) {
        // Não é necessário implementar
    }
    
    @Override
    public void stepIgnored() {
        // Não é necessário implementar
    }
    
    @Override
    public void stepPending() {
        // Não é necessário implementar
    }
    
    @Override
    public void stepPending(String message) {
        // Não é necessário implementar
    }
    
    @Override
    public void stepFinished() {
        // Não é necessário implementar
    }
    
    @Override
    public void testFailed(TestOutcome testOutcome, Throwable cause) {
        // O método testFinished já trata este caso
    }
    
    @Override
    public void testIgnored() {
        // Não é necessário implementar
    }
    
    @Override
    public void testSkipped() {
        // Não é necessário implementar
    }
    
    @Override
    public void testPending() {
        // Não é necessário implementar
    }
    
    @Override
    public void notifyScreenChange() {
        // Não é necessário implementar
    }
    
    @Override
    public void useExamplesFrom(DataTable table) {
        // Não é necessário implementar
    }
    
    @Override
    public void exampleStarted(Map<String, String> data) {
        // Não é necessário implementar
    }
    
    @Override
    public void exampleFinished() {
        // Não é necessário implementar
    }
    
    @Override
    public void assumptionViolated(String message) {
        // Não é necessário implementar
    }
    
    @Override
    public void testRunFinished() {
        finalizeTestRun();
    }
}