package br.com.tim.api.azure.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Classe de configuração para integração com Azure DevOps
 */
public class AzureConfig {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AzureConfig.class);
    private static final String CONFIG_FILE = "src/test/resources/azure.properties";
    private static Properties properties;
    
    static {
        loadProperties();
    }
    
    /**
     * Carrega as propriedades do arquivo de configuração do Azure
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
            LOGGER.info("Configurações do Azure carregadas com sucesso");
        } catch (IOException e) {
            LOGGER.error("Erro ao carregar configurações do Azure: {}", e.getMessage());
        }
    }
    
    /**
     * Obtém a URL da organização do Azure DevOps
     * @return URL da organização
     */
    public static String getOrganizationUrl() {
        return properties.getProperty("azure.organization.url");
    }
    
    /**
     * Obtém o token de acesso pessoal (PAT) para autenticação
     * @return Token de acesso pessoal
     */
    public static String getPersonalAccessToken() {
        return properties.getProperty("azure.pat");
    }
    
    /**
     * Obtém o ID do projeto no Azure DevOps
     * @return ID do projeto
     */
    public static String getProjectId() {
        return properties.getProperty("azure.project.id");
    }
    
    /**
     * Obtém o nome do projeto no Azure DevOps
     * @return Nome do projeto
     */
    public static String getProjectName() {
        return properties.getProperty("azure.project.name");
    }
    
    /**
     * Obtém o ID do plano de teste no Azure Test Plans
     * @return ID do plano de teste
     */
    public static String getTestPlanId() {
        return properties.getProperty("azure.testplan.id");
    }
    
    /**
     * Obtém o ID da suíte de teste no Azure Test Plans
     * @return ID da suíte de teste
     */
    public static String getTestSuiteId() {
        return properties.getProperty("azure.testsuite.id");
    }
    
    /**
     * Verifica se a integração com o Azure está habilitada
     * @return true se a integração estiver habilitada, false caso contrário
     */
    public static boolean isAzureIntegrationEnabled() {
        return Boolean.parseBoolean(properties.getProperty("azure.integration.enabled", "false"));
    }
}