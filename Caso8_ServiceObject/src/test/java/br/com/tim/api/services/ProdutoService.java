package br.com.tim.api.services;

import br.com.tim.api.models.Produto;
import br.com.tim.api.models.ProdutosResponse;
import br.com.tim.api.models.ResponseMessage;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Step;

import java.util.List;
import java.util.Map;

/**
 * Service Object para operações relacionadas a produtos
 */
public class ProdutoService extends BaseService {

    private static final String PRODUTOS_ENDPOINT = "/produtos";

    /**
     * Construtor padrão
     */
    public ProdutoService() {
        super();
    }

    /**
     * Busca todos os produtos
     * @return Resposta da requisição
     */
    @Step("Buscar todos os produtos")
    public Response buscarTodosProdutos() {
        return get(PRODUTOS_ENDPOINT);
    }

    /**
     * Busca um produto pelo ID
     * @param id ID do produto
     * @return Resposta da requisição
     */
    @Step("Buscar produto com ID: {0}")
    public Response buscarProdutoPorId(String id) {
        return get(PRODUTOS_ENDPOINT + "/" + id);
    }

    /**
     * Busca produtos com filtros
     * @param filtros Mapa de filtros
     * @return Resposta da requisição
     */
    @Step("Buscar produtos com filtros")
    public Response buscarProdutosComFiltro(Map<String, Object> filtros) {
        return get(PRODUTOS_ENDPOINT, filtros);
    }

    /**
     * Cria um novo produto
     * @param produto Dados do produto a ser criado
     * @return Resposta da requisição
     */
    @Step("Criar novo produto: {0.nome}")
    public Response criarProduto(Produto produto) {
        return post(PRODUTOS_ENDPOINT, produto);
    }

    /**
     * Atualiza um produto existente
     * @param id ID do produto
     * @param produto Novos dados do produto
     * @return Resposta da requisição
     */
    @Step("Atualizar produto com ID {0}")
    public Response atualizarProduto(String id, Produto produto) {
        return put(PRODUTOS_ENDPOINT + "/" + id, produto);
    }

    /**
     * Exclui um produto
     * @param id ID do produto
     * @return Resposta da requisição
     */
    @Step("Excluir produto com ID: {0}")
    public Response excluirProduto(String id) {
        return delete(PRODUTOS_ENDPOINT + "/" + id);
    }

    /**
     * Extrai a lista de produtos da resposta
     * @return Lista de produtos
     */
    @Step("Extrair lista de produtos da resposta")
    public List<Produto> extrairListaDeProdutos() {
        ProdutosResponse response = lastResponse.as(ProdutosResponse.class);
        return response.getProdutos();
    }

    /**
     * Extrai a quantidade de produtos da resposta
     * @return Quantidade de produtos
     */
    @Step("Extrair quantidade de produtos da resposta")
    public Integer extrairQuantidadeDeProdutos() {
        ProdutosResponse response = lastResponse.as(ProdutosResponse.class);
        return response.getQuantidade();
    }

    /**
     * Extrai um produto da resposta
     * @return Produto
     */
    @Step("Extrair produto da resposta")
    public Produto extrairProduto() {
        return lastResponse.as(Produto.class);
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
     * Extrai o ID do produto criado da resposta
     * @return ID do produto criado
     */
    @Step("Extrair ID do produto criado")
    public String extrairIdProdutoCriado() {
        ResponseMessage response = lastResponse.as(ResponseMessage.class);
        return response.get_id();
    }

    /**
     * Verifica se o produto existe na resposta
     * @param id ID do produto
     * @return true se o produto existir, false caso contrário
     */
    @Step("Verificar se o produto com ID {0} existe")
    public boolean produtoExiste(String id) {
        return responseStatusCodeIs(200);
    }
}