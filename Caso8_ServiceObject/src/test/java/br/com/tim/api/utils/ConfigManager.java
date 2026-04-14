package br.com.tim.api.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

/**
 * Classe utilitária para gerenciar configurações e propriedades
 */
public class ConfigManager {
    
    private static final String CONFIG_FILE = "src/test/resources/config.properties";
    private static Properties properties;
    
    static {
        loadProperties();
    }
    
    /**
     * Carrega as propriedades do arquivo de configuração
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Obtém uma propriedade pelo nome
     * @param propertyName Nome da propriedade
     * @return Valor da propriedade
     */
    public static String getProperty(String propertyName) {
        return properties.getProperty(propertyName);
    }
    
    /**
     * Atualiza uma propriedade no arquivo de configuração
     * @param propertyName Nome da propriedade
     * @param propertyValue Novo valor da propriedade
     */
    public static void updateProperty(String propertyName, String propertyValue) {
        properties.setProperty(propertyName, propertyValue);
        try (OutputStream output = new FileOutputStream(CONFIG_FILE)) {
            properties.store(output, "Credenciais de usuário para testes");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Obtém o email do usuário padrão
     * @return Email do usuário
     */
    public static String getUserEmail() {
        return getProperty("user.email");
    }
    
    /**
     * Obtém a senha do usuário padrão
     * @return Senha do usuário
     */
    public static String getUserPassword() {
        return getProperty("user.password");
    }
    
    /**
     * Obtém o email do usuário administrador
     * @return Email do administrador
     */
    public static String getAdminEmail() {
        return getProperty("user.admin.email");
    }
    
    /**
     * Obtém a senha do usuário administrador
     * @return Senha do administrador
     */
    public static String getAdminPassword() {
        return getProperty("user.admin.password");
    }
    
    /**
     * Atualiza as credenciais do usuário padrão
     * @param email Novo email
     * @param password Nova senha
     */
    public static void updateUserCredentials(String email, String password) {
        updateProperty("user.email", email);
        updateProperty("user.password", password);
    }
    
    /**
     * Atualiza as credenciais do usuário administrador
     * @param email Novo email
     * @param password Nova senha
     */
    public static void updateAdminCredentials(String email, String password) {
        updateProperty("user.admin.email", email);
        updateProperty("user.admin.password", password);
    }
}