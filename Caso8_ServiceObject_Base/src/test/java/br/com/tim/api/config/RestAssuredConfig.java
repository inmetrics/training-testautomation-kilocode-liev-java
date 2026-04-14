package test.java.br.com.tim.api.config;

import io.cucumber.java.Before;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.util.SystemEnvironmentVariables;

/**
 * Classe de configuração para o RestAssured
 * Configura o RestAssured antes da execução dos testes
 */
public class RestAssuredConfig {

    private EnvironmentVariables environmentVariables;

    /**
     * Configura o RestAssured antes da execução dos testes
     */
    @Before
    public void configureRestAssured() {
        environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
        
        // Configuração de timeout
        int timeout = Integer.parseInt(environmentVariables.getProperty("api.timeout", "30000"));
        
        // Configuração do RestAssured
        RestAssured.config = RestAssured.config()
                .logConfig(LogConfig.logConfig().enablePrettyPrinting(true))
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", timeout)
                        .setParam("http.socket.timeout", timeout)
                        .setParam("http.connection.manager.timeout", timeout));
        
        // Adiciona filtros para logging
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        
        // Configuração de URL base
        String baseUrl = environmentVariables.getProperty("environments.default.base.url");
        if (baseUrl != null && !baseUrl.isEmpty()) {
            RestAssured.baseURI = baseUrl;
        }
        
        // Configuração de versão da API
        String apiVersion = environmentVariables.getProperty("environments.default.api.version");
        if (apiVersion != null && !apiVersion.isEmpty()) {
            RestAssured.basePath = "/" + apiVersion;
        }
    }
}