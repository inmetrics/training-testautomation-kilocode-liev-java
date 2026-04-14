package test.java.br.com.tim.api.azure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.tim.api.azure.adapter.AzureTestResultAdapter;
import br.com.tim.api.azure.client.AzureTestPlanClient;
import br.com.tim.api.azure.client.AzureTestPlanClientImpl;
import br.com.tim.api.azure.config.AzureConfig;
import br.com.tim.api.azure.listener.AzureTestPlanListener;
import br.com.tim.api.azure.reporter.TestResultReporter;
import br.com.tim.api.azure.service.AzureTestPlanService;

/**
 * Classe para inicializar a integração com o Azure Test Plans
 * Utilizando o padrão Adapter (GoF)
 */
public class AzureTestPlanIntegration {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureTestPlanIntegration.class);
    private static boolean initialized = false;
    
    /**
     * Inicializa a integração com o Azure Test Plans
     */
    public static void initialize() {
        if (initialized) {
            return;
        }
        
        if (AzureConfig.isAzureIntegrationEnabled()) {
            try {
                LOGGER.info("Inicializando integração com Azure Test Plans");
                AzureTestPlanListener.registerListener();
                initialized = true;
                LOGGER.info("Integração com Azure Test Plans inicializada com sucesso");
            } catch (Exception e) {
                LOGGER.error("Erro ao inicializar integração com Azure Test Plans", e);
            }
        } else {
            LOGGER.info("Integração com Azure Test Plans está desabilitada");
        }
    }
    
    /**
     * Inicializa a integração com o Azure Test Plans usando componentes personalizados
     * @param client Cliente Azure personalizado
     */
    public static void initializeWithCustomClient(AzureTestPlanClient client) {
        if (initialized) {
            return;
        }
        
        try {
            LOGGER.info("Inicializando integração com Azure Test Plans usando cliente personalizado");
            
            // Cria o adapter com o cliente personalizado
            TestResultReporter reporter = new AzureTestResultAdapter(client);
            
            // Cria o serviço com o reporter
            AzureTestPlanService service = new AzureTestPlanService(reporter);
            
            // Registra o listener com o serviço personalizado
            AzureTestPlanListener.registerListener(service);
            
            initialized = true;
            LOGGER.info("Integração com Azure Test Plans inicializada com sucesso usando cliente personalizado");
        } catch (Exception e) {
            LOGGER.error("Erro ao inicializar integração com Azure Test Plans", e);
        }
    }
    
    /**
     * Inicializa a integração com o Azure Test Plans usando um reporter personalizado
     * @param reporter Reporter personalizado
     */
    public static void initializeWithCustomReporter(TestResultReporter reporter) {
        if (initialized) {
            return;
        }
        
        try {
            LOGGER.info("Inicializando integração com Azure Test Plans usando reporter personalizado");
            
            // Cria o serviço com o reporter personalizado
            AzureTestPlanService service = new AzureTestPlanService(reporter);
            
            // Registra o listener com o serviço personalizado
            AzureTestPlanListener.registerListener(service);
            
            initialized = true;
            LOGGER.info("Integração com Azure Test Plans inicializada com sucesso usando reporter personalizado");
        } catch (Exception e) {
            LOGGER.error("Erro ao inicializar integração com Azure Test Plans", e);
        }
    }
    
    /**
     * Verifica se a integração está inicializada
     * @return true se a integração estiver inicializada, false caso contrário
     */
    public static boolean isInitialized() {
        return initialized;
    }
    
    /**
     * Reinicia o estado da integração
     */
    public static void reset() {
        initialized = false;
    }
}