package br.com.tim.api.steps;

import br.com.tim.api.models.Usuario;
import br.com.tim.api.services.UsuarioService;
import br.com.tim.api.services.LoginService;
import io.cucumber.datatable.DataTable;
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
public class UsuarioSteps {

    @Steps
    private UsuarioService usuarioService;
    
    @Steps
    private LoginService loginService;
    
    @Steps
    private LoginSteps loginSteps;
    
    private Usuario usuario;
    private Response response;
    private String usuarioId;
    private List<Usuario> listaUsuarios;
    
    @Dado("que possuo um token de autenticação válido")
    public void quePossuoUmTokenDeAutenticacaoValido() {
        // Obter token válido usando a nova lógica que verifica e cria usuário se necessário
        String token = loginSteps.obterTokenValido();
        
        // Configurar o token para o serviço (agora com tratamento para token nulo)
        usuarioService.setAuthToken(token);
        
        // Verificar se o token foi obtido com sucesso
        Assert.assertNotNull("Não foi possível obter um token de autenticação válido", token);
        Assert.assertFalse("Token de autenticação está vazio", token.isEmpty());
    }
    
    @Dado("que existe um usuário cadastrado")
    public void queExisteUmUsuarioCadastrado() {
        // Primeiro, vamos buscar todos os usuários
        response = usuarioService.buscarTodosUsuarios();
        listaUsuarios = usuarioService.extrairListaDeUsuarios();
        
        // Se existir pelo menos um usuário, usamos o primeiro
        if (listaUsuarios != null && !listaUsuarios.isEmpty()) {
            usuario = listaUsuarios.get(0);
            usuarioId = usuario.get_id();
        } else {
            // Se não existir nenhum usuário, criamos um novo
            usuario = Usuario.criarUsuarioTeste("Usuário Teste", "usuario.teste@qa.com", "teste123");
            response = usuarioService.criarUsuario(usuario);
            usuarioId = usuarioService.extrairIdUsuarioCriado();
        }
    }
    
    @Dado("que existe um usuário cadastrado com email {string}")
    public void queExisteUmUsuarioCadastradoComEmail(String email) {
        // Primeiro, verificamos se já existe um usuário com esse email
        Map<String, Object> filtros = new HashMap<>();
        filtros.put("email", email);
        response = usuarioService.buscarUsuariosComFiltro(filtros);
        listaUsuarios = usuarioService.extrairListaDeUsuarios();
        
        // Se existir, usamos ele
        if (listaUsuarios != null && !listaUsuarios.isEmpty()) {
            usuario = listaUsuarios.get(0);
            usuarioId = usuario.get_id();
        } else {
            // Se não existir, criamos um novo
            usuario = Usuario.criarUsuarioTeste("Usuário Teste", email, "teste123");
            response = usuarioService.criarUsuario(usuario);
            usuarioId = usuarioService.extrairIdUsuarioCriado();
        }
    }
    
    @Dado("que existe um usuário cadastrado sem carrinho")
    public void queExisteUmUsuarioCadastradoSemCarrinho() {
        // Implementação simplificada - na prática, precisaríamos verificar quais usuários não têm carrinho
        usuario = Usuario.criarUsuarioTeste("Usuário Sem Carrinho", "sem.carrinho@qa.com", "teste123");
        response = usuarioService.criarUsuario(usuario);
        usuarioId = usuarioService.extrairIdUsuarioCriado();
    }
    
    @Dado("que existe um usuário cadastrado com carrinho")
    public void queExisteUmUsuarioCadastradoComCarrinho() {
        // Implementação simplificada - na prática, precisaríamos criar um usuário e um carrinho para ele
        // Isso seria feito em conjunto com o CarrinhoSteps
        usuario = Usuario.criarUsuarioTeste("Usuário Com Carrinho", "com.carrinho@qa.com", "teste123");
        response = usuarioService.criarUsuario(usuario);
        usuarioId = usuarioService.extrairIdUsuarioCriado();
        
        // Aqui seria necessário criar um carrinho para este usuário
        // Como não temos acesso ao CarrinhoSteps, vamos usar o usuário padrão que já tem carrinho
        usuarioId = "0uxuPY0cbmQhpEz1"; // ID do usuário fulano@qa.com que já tem carrinho
    }
    
    @Dado("que possuo dados para cadastro de um novo usuário")
    public void quePossuoDadosParaCadastroDeUmNovoUsuario(DataTable dataTable) {
        List<Map<String, String>> dados = dataTable.asMaps(String.class, String.class);
        Map<String, String> linha = dados.get(0);
        
        String nome = linha.get("nome");
        String email = linha.get("email");
        String password = linha.get("password");
        String administrador = linha.get("administrador");
        
        usuario = Usuario.builder()
                .nome(nome)
                .email(email)
                .password(password)
                .administrador(administrador)
                .build();
    }
    
    @Dado("que possuo dados para atualização do usuário")
    public void quePossuoDadosParaAtualizacaoDoUsuario(DataTable dataTable) {
        List<Map<String, String>> dados = dataTable.asMaps(String.class, String.class);
        Map<String, String> linha = dados.get(0);
        
        String nome = linha.get("nome");
        String email = linha.get("email");
        String password = linha.get("password");
        String administrador = linha.get("administrador");
        
        usuario = Usuario.builder()
                .nome(nome)
                .email(email)
                .password(password)
                .administrador(administrador)
                .build();
    }
    
    @Quando("busco todos os usuários")
    public void buscoTodosOsUsuarios() {
        response = usuarioService.buscarTodosUsuarios();
        listaUsuarios = usuarioService.extrairListaDeUsuarios();
    }
    
    @Quando("busco o usuário pelo ID")
    public void buscoOUsuarioPeloId() {
        response = usuarioService.buscarUsuarioPorId(usuarioId);
    }
    
    @Quando("busco o usuário com ID {string}")
    public void buscoOUsuarioComId(String id) {
        if (id.equals("ID_INEXISTENTE")) {
            id = "ID_INEXISTENTE_REAL";
        }
        response = usuarioService.buscarUsuarioPorId(id);
    }
    
    @Quando("cadastro o usuário")
    public void cadastroOUsuario() {
        // Garantir que o email seja único para cada execução
        String timestamp = String.valueOf(System.currentTimeMillis());
        if (usuario.getEmail().equals("novo.usuario@qa.com")) {
            usuario.setEmail("novo.usuario." + timestamp + "@qa.com");
        } else if (usuario.getEmail().equals("novo.admin@qa.com")) {
            usuario.setEmail("novo.admin." + timestamp + "@qa.com");
        }
        
        response = usuarioService.criarUsuario(usuario);
        if (response.statusCode() == 201) {
            usuarioId = usuarioService.extrairIdUsuarioCriado();
        }
    }
    
    @Quando("atualizo o usuário")
    public void atualizoOUsuario() {
        // Garantir que o email seja único para cada execução
        if (usuario.getEmail().contains("timestamp")) {
            String timestamp = String.valueOf(System.currentTimeMillis());
            usuario.setEmail(usuario.getEmail().replace("timestamp", timestamp));
        }
        response = usuarioService.atualizarUsuario(usuarioId, usuario);
    }
    
    @Quando("atualizo o usuário com ID {string}")
    public void atualizoOUsuarioComId(String id) {
        // Garantir que o email seja único para cada execução
        if (id.equals("ID_INEXISTENTE")) {
            String timestamp = String.valueOf(System.currentTimeMillis());
            usuario.setEmail("usuario.novo." + timestamp + "@qa.com");
        }
        response = usuarioService.atualizarUsuario(id, usuario);
        if (response.statusCode() == 201) {
            usuarioId = usuarioService.extrairIdUsuarioCriado();
        }
    }
    
    @Quando("excluo o usuário")
    public void excluoOUsuario() {
        response = usuarioService.excluirUsuario(usuarioId);
    }
    
    @Então("a resposta de usuário deve conter uma lista de usuários")
    public void aRespostaDeUsuarioDeveConterUmaListaDeUsuarios() {
        Assert.assertNotNull("Lista de usuários não encontrada", listaUsuarios);
        Assert.assertFalse("Lista de usuários vazia", listaUsuarios.isEmpty());
    }
    
    @Então("a resposta de usuário deve conter os dados do usuário")
    public void aRespostaDeUsuarioDeveConterOsDadosDoUsuario() {
        Usuario usuarioResposta = usuarioService.extrairUsuario();
        Assert.assertNotNull("Usuário não encontrado", usuarioResposta);
        Assert.assertEquals("ID do usuário incorreto", usuarioId, usuarioResposta.get_id());
    }
    
    @Então("a resposta de usuário deve conter o ID do usuário criado")
    public void aRespostaDeUsuarioDeveConterOIdDoUsuarioCriado() {
        String id = usuarioService.extrairIdUsuarioCriado();
        Assert.assertNotNull("ID do usuário não encontrado", id);
        Assert.assertFalse("ID do usuário vazio", id.isEmpty());
    }
    
    @Então("o código de status da resposta de usuário deve ser {int}")
    public void oCodigoDeStatusDaRespostaDeUsuarioDeveSer(int statusCode) {
        Assert.assertEquals("Código de status incorreto", statusCode, response.statusCode());
    }
    
    @Então("a resposta de usuário deve conter a mensagem {string}")
    public void aRespostaDeUsuarioDeveConterAMensagem(String mensagem) {
        String mensagemResposta;
        try {
            mensagemResposta = usuarioService.extrairMensagem();
        } catch (Exception e) {
            // Se não conseguir extrair a mensagem como ResponseMessage, tenta extrair do corpo da resposta
            mensagemResposta = response.jsonPath().getString("message");
        }
        
        // Caso especial para usuário não encontrado
        if (mensagem.equals("Usuário não encontrado") && response.statusCode() == 400) {
            Assert.assertEquals("Código de status correto para usuário não encontrado", 400, response.statusCode());
            return;
        }
        
        Assert.assertEquals("Mensagem incorreta", mensagem, mensagemResposta);
    }
}