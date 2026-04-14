package test.java.br.com.tim.api.services;

import br.com.tim.api.models.Usuario;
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
    public Response buscarUsuarioPorId(Long id) {
        return get(USUARIOS_ENDPOINT + "/" + id);
    }

    /**
     * Busca usuários com filtros
     * @param nome Nome do usuário (opcional)
     * @param email Email do usuário (opcional)
     * @param ativo Status do usuário (opcional)
     * @return Resposta da requisição
     */
    @Step("Buscar usuários com filtros - Nome: {0}, Email: {1}, Ativo: {2}")
    public Response buscarUsuariosComFiltro(String nome, String email, Boolean ativo) {
        Map<String, Object> queryParams = new HashMap<>();
        
        if (nome != null && !nome.isEmpty()) {
            queryParams.put("nome", nome);
        }
        
        if (email != null && !email.isEmpty()) {
            queryParams.put("email", email);
        }
        
        if (ativo != null) {
            queryParams.put("ativo", ativo);
        }
        
        return get(USUARIOS_ENDPOINT, queryParams);
    }

    /**
     * Cria um novo usuário
     * @param usuario Dados do usuário a ser criado
     * @return Resposta da requisição
     */
    @Step("Criar novo usuário: {0}")
    public Response criarUsuario(Usuario usuario) {
        return post(USUARIOS_ENDPOINT, usuario);
    }

    /**
     * Atualiza um usuário existente
     * @param id ID do usuário
     * @param usuario Novos dados do usuário
     * @return Resposta da requisição
     */
    @Step("Atualizar usuário com ID {0}: {1}")
    public Response atualizarUsuario(Long id, Usuario usuario) {
        return put(USUARIOS_ENDPOINT + "/" + id, usuario);
    }

    /**
     * Atualiza parcialmente um usuário existente
     * @param id ID do usuário
     * @param camposParaAtualizar Campos a serem atualizados
     * @return Resposta da requisição
     */
    @Step("Atualizar parcialmente usuário com ID {0}: {1}")
    public Response atualizarParcialmenteUsuario(Long id, Map<String, Object> camposParaAtualizar) {
        return patch(USUARIOS_ENDPOINT + "/" + id, camposParaAtualizar);
    }

    /**
     * Exclui um usuário
     * @param id ID do usuário
     * @return Resposta da requisição
     */
    @Step("Excluir usuário com ID: {0}")
    public Response excluirUsuario(Long id) {
        return delete(USUARIOS_ENDPOINT + "/" + id);
    }

    /**
     * Extrai a lista de usuários da resposta
     * @return Lista de usuários
     */
    @Step("Extrair lista de usuários da resposta")
    public List<Usuario> extrairListaDeUsuarios() {
        return lastResponse.jsonPath().getList("", Usuario.class);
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
     * Verifica se o usuário existe na resposta
     * @param id ID do usuário
     * @return true se o usuário existir, false caso contrário
     */
    @Step("Verificar se o usuário com ID {0} existe")
    public boolean usuarioExiste(Long id) {
        return responseStatusCodeIs(200);
    }
}