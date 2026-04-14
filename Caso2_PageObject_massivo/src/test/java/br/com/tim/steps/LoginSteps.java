package br.com.tim.steps;

import br.com.tim.pageobjects.HomeLogadaPage;
import br.com.tim.pageobjects.HomeNaoLogadaPage;
import br.com.tim.pageobjects.LoginPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.E;
import net.thucydides.core.annotations.Steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe de steps para os cenários de teste de login
 */
public class LoginSteps {

    @Steps
    private LoginPage loginPage;
    
    @Steps
    private HomeLogadaPage homeLogadaPage;
    
    @Steps
    private HomeNaoLogadaPage homeNaoLogadaPage;

    @Dado("que estou na página de login")
    public void queEstouNaPaginaDeLogin() {
        loginPage.open();
    }

    @Quando("preencho o campo de usuário com {string}")
    public void preenchoOCampoDeUsuarioCom(String usuario) {
        loginPage.preencherUsername(usuario);
    }

    @Quando("preencho o campo de senha com {string}")
    public void preenchoOCampoDeSenhaCom(String senha) {
        loginPage.preencherPassword(senha);
    }

    @Quando("clico no botão de login")
    public void clicoNoBotaoDeLogin() {
        homeLogadaPage = loginPage.clicarBotaoLogin();
    }

    @Quando("faço login com usuário {string} e senha {string}")
    public void facoLoginComUsuarioESenha(String usuario, String senha) {
        loginPage.open();
        homeLogadaPage = loginPage.fazerLogin(usuario, senha);
    }

    @Quando("clico no botão de logout")
    public void clicoNoBotaoDeLogout() {
        homeNaoLogadaPage = homeLogadaPage.fazerLogout();
    }

    @Então("devo ser redirecionado para a página inicial logada")
    public void devoSerRedirecionadoParaAPaginaInicialLogada() {
        assertTrue("Usuário deveria estar logado", homeLogadaPage.usuarioEstaLogado());
    }

    @Então("devo ver o nome do usuário {string} no cabeçalho")
    public void devoVerONomeDoUsuarioNoCabecalho(String nomeUsuario) {
        assertEquals("Nome do usuário incorreto", nomeUsuario, homeLogadaPage.obterNomeUsuario());
    }

    @Então("devo permanecer na página de login")
    public void devoPermanecerNaPaginaDeLogin() {
        // Verificamos se estamos na página de login verificando se elementos específicos da página estão presentes
        assertTrue("Deveria estar na página de login", loginPage.getDriver().getCurrentUrl().contains("login.html"));
        assertTrue("Campo de usuário deveria estar visível", loginPage.elementoEstaVisivel("username"));
        assertTrue("Campo de senha deveria estar visível", loginPage.elementoEstaVisivel("password"));
    }

    @Então("devo ver uma mensagem de erro informando que as credenciais são inválidas")
    public void devoVerUmaMensagemDeErroInformandoQueAsCredenciaisSaoInvalidas() {
        assertTrue("Mensagem de erro deveria estar visível", loginPage.mensagemErroEstaVisivel());
    }

    @Então("devo ver uma mensagem de erro")
    public void devoVerUmaMensagemDeErro() {
        assertTrue("Mensagem de erro deveria estar visível", loginPage.mensagemErroEstaVisivel());
    }

    @Então("devo ser redirecionado para a página inicial não logada")
    public void devoSerRedirecionadoParaAPaginaInicialNaoLogada() {
        // Verificamos se estamos na página inicial não logada verificando a URL e elementos específicos
        assertTrue("Deveria estar na página inicial não logada", homeNaoLogadaPage.getDriver().getCurrentUrl().contains("home.html"));
        assertTrue("Botão de login deveria estar visível", homeNaoLogadaPage.elementoEstaVisivel("btnLogin"));
        assertTrue("Botão de cadastro deveria estar visível", homeNaoLogadaPage.elementoEstaVisivel("btnCadastrar"));
    }
}