package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

/**
 * Page Object para a página de Login
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/login.html")
public class LoginPage extends BasePage {

    @FindBy(id = "username")
    private WebElementFacade inputUsername;

    @FindBy(id = "password")
    private WebElementFacade inputPassword;

    @FindBy(id = "btnLogin")
    private WebElementFacade btnLogin;

    @FindBy(id = "btnEsqueceuSenha")
    private WebElementFacade btnEsqueceuSenha;

    @FindBy(id = "btnCadastrar")
    private WebElementFacade btnCadastrar;

    @FindBy(css = ".error-message")
    private WebElementFacade mensagemErro;

    /**
     * Preenche o campo de usuário
     * @param username Nome de usuário
     * @return A própria página para encadeamento de métodos
     */
    public LoginPage preencherUsername(String username) {
        limparEInserirTexto(inputUsername, username);
        return this;
    }

    /**
     * Preenche o campo de senha
     * @param password Senha
     * @return A própria página para encadeamento de métodos
     */
    public LoginPage preencherPassword(String password) {
        limparEInserirTexto(inputPassword, password);
        return this;
    }

    /**
     * Clica no botão de login
     * @return A página inicial logada
     */
    public HomeLogadaPage clicarBotaoLogin() {
        clicarElemento(btnLogin);
        return new HomeLogadaPage();
    }

    /**
     * Clica no botão "Esqueceu a senha"
     */
    public void clicarEsqueceuSenha() {
        clicarElemento(btnEsqueceuSenha);
    }

    /**
     * Clica no botão "Cadastrar"
     */
    public void clicarCadastrar() {
        clicarElemento(btnCadastrar);
    }

    /**
     * Verifica se a mensagem de erro está visível
     * @return true se a mensagem de erro estiver visível, false caso contrário
     */
    public boolean mensagemErroEstaVisivel() {
        return mensagemErro.isVisible();
    }

    /**
     * Obtém o texto da mensagem de erro
     * @return O texto da mensagem de erro
     */
    public String obterTextoMensagemErro() {
        return obterTexto(mensagemErro);
    }

    /**
     * Realiza o login com as credenciais fornecidas
     * @param username Nome de usuário
     * @param password Senha
     * @return A página inicial logada
     */
    public HomeLogadaPage fazerLogin(String username, String password) {
        preencherUsername(username);
        preencherPassword(password);
        return clicarBotaoLogin();
    }
}