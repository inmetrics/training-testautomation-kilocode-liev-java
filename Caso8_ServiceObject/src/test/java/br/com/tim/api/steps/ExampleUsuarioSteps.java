package br.com.tim.api.steps;

import br.com.tim.api.models.Usuario;
import br.com.tim.api.services.UsuarioService;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe de steps para os cenários de teste de usuários
 */
public class ExampleUsuarioSteps {

    private static final String TOKEN1 = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IlRlc3RlIEF1dG9tYXRpemFkbyIsImlhdCI6MTUxNjIzOTAyMn0.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c";

    @Steps
    private UsuarioService usuarioService;
    
    private Usuario usuario;
    private Response response;
    private List<Usuario> listaUsuarios;
    
    @Dado("que possuo um token de autenticação válido exemplo")
    public void quePossuoUmTokenDeAutenticacaoValidoExemplo() {
        // Aqui seria implementada a lógica para obter um token válido
        String token = TOKEN1;
        usuarioService.setAuthToken(token);
    }
    
    @Dado("que possuo um usuário para cadastro com nome {string}, email {string} e senha {string}")
    public void quePossuoUmUsuarioParaCadastro(String nome, String email, String senha) {
        usuario = Usuario.criarUsuarioTeste(nome, email, senha);
    }
    
    @Quando("busco todos os usuários exemplo")
    public void buscoTodosOsUsuariosExemplo() {
        response = usuarioService.buscarTodosUsuarios();
        listaUsuarios = usuarioService.extrairListaDeUsuarios();
    }
    
    @Quando("busco o usuário com ID {long}")
    public void buscoOUsuarioComId(Long id) {
        response = usuarioService.buscarUsuarioPorId(id.toString());
    }
    
    @Quando("busco usuários com nome {string}")
    public void buscoUsuariosComNome(String nome) {
        Map<String, Object> filtros = new HashMap<>();
        filtros.put("nome", nome);
        response = usuarioService.buscarUsuariosComFiltro(filtros);
        listaUsuarios = usuarioService.extrairListaDeUsuarios();
    }
    
    @Quando("cadastro o usuário exemplo")
    public void cadastroOUsuarioExemplo() {
        response = usuarioService.criarUsuario(usuario);
        if (response.statusCode() == 201) {
            usuario = usuarioService.extrairUsuario();
        }
    }
    
    @Quando("atualizo o usuário com ID {long}")
    public void atualizoOUsuarioComId(Long id) {
        response = usuarioService.atualizarUsuario(id.toString(), usuario);
    }
    
    @Quando("atualizo parcialmente o usuário com ID {long} alterando o campo {string} para {string}")
    public void atualizoParcialmenteOUsuarioComId(Long id, String campo, String valor) {
        Map<String, Object> camposParaAtualizar = new HashMap<>();
        camposParaAtualizar.put(campo, valor);
        // Usando o método put para atualização parcial
        response = usuarioService.atualizarUsuario(id.toString(), usuario);
    }
    
    @Quando("excluo o usuário com ID {long}")
    public void excluoOUsuarioComId(Long id) {
        response = usuarioService.excluirUsuario(id.toString());
    }
    
    @Então("o código de status da resposta do usuário deve ser {int}")
    public void oCodigoDeStatusDaRespostaDoUsuarioDeveSer(int statusCode) {
        Assert.assertEquals("Código de status incorreto", statusCode, response.statusCode());
    }
    
    @Então("a resposta deve conter {int} usuários")
    public void aRespostaDeveConterUsuarios(int quantidade) {
        Assert.assertEquals("Quantidade de usuários incorreta", quantidade, listaUsuarios.size());
    }
    
    @Então("a resposta deve conter um usuário com nome {string}")
    public void aRespostaDeveConterUmUsuarioComNome(String nome) {
        Usuario usuarioResposta = usuarioService.extrairUsuario();
        Assert.assertEquals("Nome do usuário incorreto", nome, usuarioResposta.getNome());
    }
    
    @Então("a resposta deve conter um usuário com email {string}")
    public void aRespostaDeveConterUmUsuarioComEmail(String email) {
        Usuario usuarioResposta = usuarioService.extrairUsuario();
        Assert.assertEquals("Email do usuário incorreto", email, usuarioResposta.getEmail());
    }
    
    @Então("o usuário deve ter sido criado com sucesso")
    public void oUsuarioDeveTerSidoCriadoComSucesso() {
        Assert.assertEquals("Código de status incorreto para criação", 201, response.statusCode());
        Assert.assertNotNull("ID do usuário não foi gerado", usuario.get_id());
    }
    
    @Então("o usuário deve ter sido atualizado com sucesso")
    public void oUsuarioDeveTerSidoAtualizadoComSucesso() {
        Assert.assertEquals("Código de status incorreto para atualização", 200, response.statusCode());
    }
    
    @Então("o usuário deve ter sido excluído com sucesso")
    public void oUsuarioDeveTerSidoExcluidoComSucesso() {
        Assert.assertEquals("Código de status incorreto para exclusão", 204, response.statusCode());
    }
}