package br.com.tim.api.services;

import br.com.tim.api.models.Usuario;
import br.com.tim.api.models.UsuariosResponse;
import br.com.tim.api.models.ResponseMessage;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Step;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service Object para operações relacionadas a usuários
 */
public class UsuarioService extends BaseService {

    private static final String USUARIOS_ENDPOINT = "/usuarios";

    /**
     * Construtor padrão
     */
    public UsuarioService() {
        super();
    }

    /**
     * Busca todos os usuários
     * @return Resposta da requisição
     */
    @Step("Buscar todos os usuários")
    public Response buscarTodosUsuarios() {
        return get(USUARIOS_ENDPOINT);
    }

    /**
     * Busca um usuário pelo ID
     * @param id ID do usuário
     * @return Resposta da requisição
     */
    @Step("Buscar usuário com ID: {0}")
    public Response buscarUsuarioPorId(String id) {
        return get(USUARIOS_ENDPOINT + "/" + id);
    }

    /**
     * Busca usuários com filtros
     * @param filtros Mapa de filtros
     * @return Resposta da requisição
     */
    @Step("Buscar usuários com filtros")
    public Response buscarUsuariosComFiltro(Map<String, Object> filtros) {
        return get(USUARIOS_ENDPOINT, filtros);
    }

    /**
     * Cria um novo usuário
     * @param usuario Dados do usuário a ser criado
     * @return Resposta da requisição
     */
    @Step("Criar novo usuário: {0.nome}")
    public Response criarUsuario(Usuario usuario) {
        return post(USUARIOS_ENDPOINT, usuario);
    }

    /**
     * Atualiza um usuário existente
     * @param id ID do usuário
     * @param usuario Novos dados do usuário
     * @return Resposta da requisição
     */
    @Step("Atualizar usuário com ID {0}")
    public Response atualizarUsuario(String id, Usuario usuario) {
        return put(USUARIOS_ENDPOINT + "/" + id, usuario);
    }

    /**
     * Exclui um usuário
     * @param id ID do usuário
     * @return Resposta da requisição
     */
    @Step("Excluir usuário com ID: {0}")
    public Response excluirUsuario(String id) {
        return delete(USUARIOS_ENDPOINT + "/" + id);
    }

    /**
     * Extrai a lista de usuários da resposta
     * @return Lista de usuários
     */
    @Step("Extrair lista de usuários da resposta")
    public List<Usuario> extrairListaDeUsuarios() {
        UsuariosResponse response = lastResponse.as(UsuariosResponse.class);
        return response.getUsuarios();
    }

    /**
     * Extrai a quantidade de usuários da resposta
     * @return Quantidade de usuários
     */
    @Step("Extrair quantidade de usuários da resposta")
    public Integer extrairQuantidadeDeUsuarios() {
        UsuariosResponse response = lastResponse.as(UsuariosResponse.class);
        return response.getQuantidade();
    }

    /**
     * Extrai um usuário da resposta
     * @return Usuário
     */
    @Step("Extrair usuário da resposta")
    public Usuario extrairUsuario() {
        return lastResponse.as(Usuario.class);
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
     * Extrai o ID do usuário criado da resposta
     * @return ID do usuário criado
     */
    @Step("Extrair ID do usuário criado")
    public String extrairIdUsuarioCriado() {
        ResponseMessage response = lastResponse.as(ResponseMessage.class);
        return response.get_id();
    }

    /**
     * Verifica se o usuário existe na resposta
     * @param id ID do usuário
     * @return true se o usuário existir, false caso contrário
     */
    @Step("Verificar se o usuário com ID {0} existe")
    public boolean usuarioExiste(String id) {
        return responseStatusCodeIs(200);
    }
}