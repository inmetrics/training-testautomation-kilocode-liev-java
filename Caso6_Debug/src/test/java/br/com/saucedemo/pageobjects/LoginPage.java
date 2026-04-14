package br.com.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

/**
 * Page Object para a página de Login do SauceDemo
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")
    private WebElementFacade inputUsername;

    @FindBy(id = "password")
    private WebElementFacade inputPassword;

    @FindBy(id = "login-button")
    private WebElementFacade btnLogin;

    @FindBy(css = "h3[data-test='error']")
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
     * @return A página de produtos
     */
    public ProductsPage clicarBotaoLogin() {
        clicarElemento(btnLogin);
        return new ProductsPage();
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
     * @return A página de produtos
     */
    public ProductsPage fazerLogin(String username, String password) {
        preencherUsername(username);
        preencherPassword(password);
        return clicarBotaoLogin();
    }
}