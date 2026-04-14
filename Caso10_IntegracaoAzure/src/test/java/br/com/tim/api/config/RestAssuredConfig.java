package br.com.tim.api.config;

import io.cucumber.java.Before;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

/**
 * Classe de configuração para o RestAssured
 * Configura o RestAssured antes da execução dos testes
 */
public class RestAssuredConfig {

    /**
     * Configura o RestAssured antes da execução dos testes
     */
    @Before
    public void configureRestAssured() {
        // Configuração de timeout
        int timeout = 30000;
        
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
        RestAssured.baseURI = "https://serverest.dev";
    }
}