package br.com.tim.api.services;

import br.com.tim.api.models.Carrinho;
import br.com.tim.api.models.CarrinhoRequest;
import br.com.tim.api.models.CarrinhosResponse;
import br.com.tim.api.models.ResponseMessage;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Step;

import java.util.List;
import java.util.Map;

/**
 * Service Object para operações relacionadas a carrinhos
 */
public class CarrinhoService extends BaseService {

    private static final String CARRINHOS_ENDPOINT = "/carrinhos";
    private static final String CONCLUIR_COMPRA_ENDPOINT = "/carrinhos/concluir-compra";
    private static final String CANCELAR_COMPRA_ENDPOINT = "/carrinhos/cancelar-compra";

    /**
     * Construtor padrão
     */
    public CarrinhoService() {
        super();
    }

    /**
     * Busca todos os carrinhos
     * @return Resposta da requisição
     */
    @Step("Buscar todos os carrinhos")
    public Response buscarTodosCarrinhos() {
        return get(CARRINHOS_ENDPOINT);
    }

    /**
     * Busca um carrinho pelo ID
     * @param id ID do carrinho
     * @return Resposta da requisição
     */
    @Step("Buscar carrinho com ID: {0}")
    public Response buscarCarrinhoPorId(String id) {
        return get(CARRINHOS_ENDPOINT + "/" + id);
    }

    /**
     * Busca carrinhos com filtros
     * @param filtros Mapa de filtros
     * @return Resposta da requisição
     */
    @Step("Buscar carrinhos com filtros")
    public Response buscarCarrinhosComFiltro(Map<String, Object> filtros) {
        return get(CARRINHOS_ENDPOINT, filtros);
    }

    /**
     * Cria um novo carrinho
     * @param carrinhoRequest Dados do carrinho a ser criado
     * @return Resposta da requisição
     */
    @Step("Criar novo carrinho")
    public Response criarCarrinho(CarrinhoRequest carrinhoRequest) {
        return post(CARRINHOS_ENDPOINT, carrinhoRequest);
    }

    /**
     * Conclui a compra (exclui o carrinho)
     * @return Resposta da requisição
     */
    @Step("Concluir compra")
    public Response concluirCompra() {
        return delete(CONCLUIR_COMPRA_ENDPOINT);
    }

    /**
     * Cancela a compra (exclui o carrinho e retorna produtos ao estoque)
     * @return Resposta da requisição
     */
    @Step("Cancelar compra")
    public Response cancelarCompra() {
        return delete(CANCELAR_COMPRA_ENDPOINT);
    }

    /**
     * Extrai a lista de carrinhos da resposta
     * @return Lista de carrinhos
     */
    @Step("Extrair lista de carrinhos da resposta")
    public List<Carrinho> extrairListaDeCarrinhos() {
        CarrinhosResponse response = lastResponse.as(CarrinhosResponse.class);
        return response.getCarrinhos();
    }

    /**
     * Extrai a quantidade de carrinhos da resposta
     * @return Quantidade de carrinhos
     */
    @Step("Extrair quantidade de carrinhos da resposta")
    public Integer extrairQuantidadeDeCarrinhos() {
        CarrinhosResponse response = lastResponse.as(CarrinhosResponse.class);
        return response.getQuantidade();
    }

    /**
     * Extrai um carrinho da resposta
     * @return Carrinho
     */
    @Step("Extrair carrinho da resposta")
    public Carrinho extrairCarrinho() {
        return lastResponse.as(Carrinho.class);
    }

    /**
     * Extrai a mensagem da resposta
     * @return Mensagem da resposta
     */
    @Step("Extrair mensagem da resposta")
    public String extrairMensagem() {
        try {
            ResponseMessage response = lastResponse.as(ResponseMessage.class);
            return response.getMessage();
        } catch (Exception e) {
            // Se não conseguir extrair a mensagem como ResponseMessage, tenta extrair do corpo da resposta
            String responseBody = lastResponse.getBody().asString();
            if (responseBody.contains("message")) {
                return lastResponse.jsonPath().getString("message");
            }
            return null;
        }
    }

    /**
     * Extrai o ID do carrinho criado da resposta
     * @return ID do carrinho criado
     */
    @Step("Extrair ID do carrinho criado")
    public String extrairIdCarrinhoCriado() {
        ResponseMessage response = lastResponse.as(ResponseMessage.class);
        return response.get_id();
    }

    /**
     * Verifica se o carrinho existe na resposta
     * @param id ID do carrinho
     * @return true se o carrinho existir, false caso contrário
     */
    @Step("Verificar se o carrinho com ID {0} existe")
    public boolean carrinhoExiste(String id) {
        return responseStatusCodeIs(200);
    }
}