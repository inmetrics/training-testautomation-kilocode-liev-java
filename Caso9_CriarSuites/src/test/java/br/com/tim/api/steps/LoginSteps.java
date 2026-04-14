package br.com.tim.api.steps;

import br.com.tim.api.models.Login;
import br.com.tim.api.models.Usuario;
import br.com.tim.api.services.LoginService;
import br.com.tim.api.services.UsuarioService;
import br.com.tim.api.utils.ConfigManager;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

/**
 * Classe de steps para os cenários de teste de login
 */
public class LoginSteps {

    @Steps
    private LoginService loginService;
    
    @Steps
    private UsuarioService usuarioService;
    
    private Login login;
    private Response response;
    private String token;
    private Usuario usuario;
    private String usuarioEmail;
    private String usuarioSenha;
    
    @Dado("que possuo dados para cadastro de um novo usuário para login")
    public void quePossuoDadosParaCadastroDeUmNovoUsuarioParaLogin() {
        // Gerar email único
        String timestamp = String.valueOf(System.currentTimeMillis());
        usuarioEmail = "usuario." + timestamp + "@qa.com";
        usuarioSenha = "teste123";
        
        // Criar dados do usuário
        usuario = Usuario.criarUsuarioTeste("Usuário Teste", usuarioEmail, usuarioSenha);
    }
    
    @Dado("cadastro esse usuário com sucesso")
    public void cadastroEsseUsuarioComSucesso() {
        // Cadastrar o usuário
        response = usuarioService.criarUsuario(usuario);
        
        // Verificar se o cadastro foi bem-sucedido
        Assert.assertEquals("Falha ao cadastrar usuário", 201, response.statusCode());
        
        // Atualizar as credenciais no arquivo de configuração
        ConfigManager.updateUserCredentials(usuarioEmail, usuarioSenha);
    }
    
    @Dado("que possuo um usuário cadastrado com email do usuário criado")
    public void quePossuoUmUsuarioCadastradoComEmailDoUsuarioCriado() {
        login = Login.criarLoginTeste(usuarioEmail, usuarioSenha);
    }
    
    @Dado("que possuo um usuário cadastrado com email {string} e senha {string}")
    public void quePossuoUmUsuarioCadastrado(String email, String senha) {
        login = Login.criarLoginTeste(email, senha);
    }
    
    @Dado("que possuo credenciais com email {string} e senha {string}")
    public void quePossuoCredenciais(String email, String senha) {
        login = Login.criarLoginTeste(email, senha);
    }
    
    @Quando("realizo login com essas credenciais")
    public void realizoLoginComEssasCredenciais() {
        response = loginService.realizarLogin(login);
        if (response.statusCode() == 200) {
            token = loginService.extrairToken();
        }
    }
    
    @Então("o código de status da resposta de login deve ser {int}")
    public void oCodigoDeStatusDaRespostaDeLoginDeveSer(int statusCode) {
        Assert.assertEquals("Código de status incorreto", statusCode, response.statusCode());
    }
    
    @Então("a resposta de login deve conter a mensagem {string}")
    public void aRespostaDeLoginDeveConterAMensagem(String mensagem) {
        String mensagemResposta;
        try {
            mensagemResposta = loginService.extrairMensagem();
        } catch (Exception e) {
            // Se não conseguir extrair a mensagem, verificamos se a resposta contém a mensagem esperada
            String responseBody = response.getBody().asString();
            if (responseBody.contains(mensagem)) {
                return; // Se contém a mensagem, o teste passa
            }
            mensagemResposta = null; // Caso contrário, definimos como null para falhar o teste
        }
        Assert.assertEquals("Mensagem incorreta", mensagem, mensagemResposta);
    }
    
    @Então("a resposta de login deve conter um token de autorização")
    public void aRespostaDeLoginDeveConterUmTokenDeAutorizacao() {
        Assert.assertNotNull("Token de autorização não encontrado", token);
        Assert.assertFalse("Token de autorização vazio", token.isEmpty());
    }
    
    @Então("a resposta de login deve conter mensagens de validação")
    public void aRespostaDeLoginDeveConterMensagensDeValidacao() {
        // Implementação depende do formato exato da resposta de erro
        String responseBody = response.asString();
        System.out.println("Resposta: " + responseBody);
        Assert.assertTrue("Resposta não contém mensagens de validação",
                responseBody.contains("email") ||
                responseBody.contains("password") ||
                responseBody.contains("não pode ficar em branco"));
    }
    
    /**
     * Método utilitário para obter um token válido para outros testes
     * @return Token de autorização
     */
    public String obterTokenValido() {
        // 1. Obter credenciais do arquivo de propriedades
        String email = ConfigManager.getUserEmail();
        String senha = ConfigManager.getUserPassword();
        
        // 2. Verificar se as credenciais são válidas
        Login loginUser = Login.criarLoginTeste(email, senha);
        response = loginService.realizarLogin(loginUser);
        String token = loginService.extrairToken();
        
        // 3. Se as credenciais não forem válidas, criar um novo usuário
        if (token == null || token.isEmpty()) {
            // Gerar email único
            String timestamp = String.valueOf(System.currentTimeMillis());
            String novoEmail = "usuario." + timestamp + "@qa.com";
            String novaSenha = "teste123";
            
            // Criar novo usuário
            Usuario novoUsuario = Usuario.criarUsuarioTeste("Usuário Teste", novoEmail, novaSenha);
            Response criacaoResponse = usuarioService.criarUsuario(novoUsuario);
            
            // Se o usuário foi criado com sucesso
            if (criacaoResponse.statusCode() == 201) {
                // 4.1 Atualizar o arquivo de propriedades
                ConfigManager.updateUserCredentials(novoEmail, novaSenha);
                
                // 4.2 Fazer login com o novo usuário
                loginUser = Login.criarLoginTeste(novoEmail, novaSenha);
                response = loginService.realizarLogin(loginUser);
                token = loginService.extrairToken();
            }
        }
        
        return token;
    }
    
    /**
     * Método utilitário para obter um token de administrador válido para outros testes
     * @return Token de autorização de administrador
     */
    public String obterTokenAdminValido() {
        // 1. Obter credenciais do arquivo de propriedades
        String email = ConfigManager.getAdminEmail();
        String senha = ConfigManager.getAdminPassword();
        
        // 2. Verificar se as credenciais são válidas
        Login loginAdmin = Login.criarLoginTeste(email, senha);
        response = loginService.realizarLogin(loginAdmin);
        String token = loginService.extrairToken();
        
        // 3. Se as credenciais não forem válidas, criar um novo usuário administrador
        if (token == null || token.isEmpty()) {
            // Gerar email único
            String timestamp = String.valueOf(System.currentTimeMillis());
            String novoEmail = "admin." + timestamp + "@qa.com";
            String novaSenha = "teste123";
            
            // Criar novo usuário administrador
            Usuario novoAdmin = Usuario.criarAdminTeste("Admin Teste", novoEmail, novaSenha);
            Response criacaoResponse = usuarioService.criarUsuario(novoAdmin);
            
            // Se o usuário foi criado com sucesso
            if (criacaoResponse.statusCode() == 201) {
                // 4.1 Atualizar o arquivo de propriedades
                ConfigManager.updateAdminCredentials(novoEmail, novaSenha);
                
                // 4.2 Fazer login com o novo usuário
                loginAdmin = Login.criarLoginTeste(novoEmail, novaSenha);
                response = loginService.realizarLogin(loginAdmin);
                token = loginService.extrairToken();
            }
        }
        
        return token;
    }
}