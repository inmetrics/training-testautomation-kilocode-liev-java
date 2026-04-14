package test.java.br.com.tim.api.services;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import net.thucydides.core.annotations.Step;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.util.SystemEnvironmentVariables;

import java.util.Map;

/**
 * Classe base para todos os Service Objects
 * Contém métodos comuns para interação com APIs
 */
public class BaseService {

    protected EnvironmentVariables environmentVariables;
    protected String baseUrl;
    protected String apiVersion;
    protected RequestSpecification requestSpec;
    protected Response lastResponse;

    /**
     * Construtor padrão
     * Inicializa as variáveis de ambiente e configurações básicas
     */
    public BaseService() {
        this.environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
        this.baseUrl = environmentVariables.getProperty("environments.default.base.url");
        this.apiVersion = environmentVariables.getProperty("environments.default.api.version");
        
        // Configuração básica para todas as requisições
        this.requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setBasePath("/" + apiVersion)
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }

    /**
     * Configura o token de autenticação para as requisições
     * @param token Token de autenticação
     * @return O próprio objeto para encadeamento de métodos
     */
    @Step("Configurar token de autenticação: {0}")
    public BaseService setAuthToken(String token) {
        requestSpec.header("Authorization", "Bearer " + token);
        return this;
    }

    /**
     * Adiciona um header à requisição
     * @param name Nome do header
     * @param value Valor do header
     * @return O próprio objeto para encadeamento de métodos
     */
    @Step("Adicionar header: {0}={1}")
    public BaseService addHeader(String name, String value) {
        requestSpec.header(name, value);
        return this;
    }

    /**
     * Executa uma requisição GET
     * @param endpoint Endpoint da API
     * @return Resposta da requisição
     */
    @Step("Executar GET em {0}")
    public Response get(String endpoint) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .when()
                .get(endpoint);
        return lastResponse;
    }

    /**
     * Executa uma requisição GET com parâmetros de consulta
     * @param endpoint Endpoint da API
     * @param queryParams Parâmetros de consulta
     * @return Resposta da requisição
     */
    @Step("Executar GET em {0} com parâmetros {1}")
    public Response get(String endpoint, Map<String, Object> queryParams) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .queryParams(queryParams)
                .when()
                .get(endpoint);
        return lastResponse;
    }

    /**
     * Executa uma requisição POST
     * @param endpoint Endpoint da API
     * @param body Corpo da requisição
     * @return Resposta da requisição
     */
    @Step("Executar POST em {0}")
    public Response post(String endpoint, Object body) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post(endpoint);
        return lastResponse;
    }

    /**
     * Executa uma requisição PUT
     * @param endpoint Endpoint da API
     * @param body Corpo da requisição
     * @return Resposta da requisição
     */
    @Step("Executar PUT em {0}")
    public Response put(String endpoint, Object body) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put(endpoint);
        return lastResponse;
    }

    /**
     * Executa uma requisição PATCH
     * @param endpoint Endpoint da API
     * @param body Corpo da requisição
     * @return Resposta da requisição
     */
    @Step("Executar PATCH em {0}")
    public Response patch(String endpoint, Object body) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch(endpoint);
        return lastResponse;
    }

    /**
     * Executa uma requisição DELETE
     * @param endpoint Endpoint da API
     * @return Resposta da requisição
     */
    @Step("Executar DELETE em {0}")
    public Response delete(String endpoint) {
        lastResponse = SerenityRest.given()
                .spec(requestSpec)
                .when()
                .delete(endpoint);
        return lastResponse;
    }

    /**
     * Obtém a última resposta recebida
     * @return Última resposta recebida
     */
    public Response getLastResponse() {
        return lastResponse;
    }

    /**
     * Verifica se a última resposta tem o status code esperado
     * @param statusCode Status code esperado
     * @return true se o status code for o esperado, false caso contrário
     */
    @Step("Verificar se o status code é {0}")
    public boolean responseStatusCodeIs(int statusCode) {
        return lastResponse.statusCode() == statusCode;
    }

    /**
     * Extrai um valor específico da resposta usando JsonPath
     * @param jsonPath Caminho para o valor desejado
     * @return Valor extraído da resposta
     */
    @Step("Extrair valor do caminho {0}")
    public Object extractValueFromResponse(String jsonPath) {
        return lastResponse.jsonPath().get(jsonPath);
    }
}