package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

import java.util.List;

/**
 * Page Object para a página inicial não logada
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/home.html")
public class HomeNaoLogadaPage extends BasePage {

    @FindBy(id = "btnLogin")
    private WebElementFacade btnLogin;

    @FindBy(id = "btnCadastrar")
    private WebElementFacade btnCadastrar;

    @FindBy(id = "btnCarrinho")
    private WebElementFacade btnCarrinho;

    @FindBy(css = ".produto")
    private List<WebElementFacade> listaProdutos;

    @FindBy(id = "campoBusca")
    private WebElementFacade campoBusca;

    @FindBy(id = "btnBuscar")
    private WebElementFacade btnBuscar;

    @FindBy(css = ".banner-promocao")
    private WebElementFacade bannerPromocao;

    /**
     * Clica no botão de login
     * @return A página de login
     */
    public LoginPage clicarBotaoLogin() {
        clicarElemento(btnLogin);
        return new LoginPage();
    }

    /**
     * Clica no botão "Cadastrar"
     */
    public void clicarCadastrar() {
        clicarElemento(btnCadastrar);
    }

    /**
     * Clica no botão do carrinho
     * @return A página do carrinho
     */
    public CarrinhoPage acessarCarrinho() {
        clicarElemento(btnCarrinho);
        return new CarrinhoPage();
    }

    /**
     * Clica em um produto da lista pelo índice
     * @param indice Índice do produto na lista (começando em 0)
     */
    public void clicarProduto(int indice) {
        if (indice >= 0 && indice < listaProdutos.size()) {
            clicarElemento(listaProdutos.get(indice));
        } else {
            throw new IndexOutOfBoundsException("Índice de produto inválido: " + indice);
        }
    }

    /**
     * Realiza uma busca de produtos
     * @param termoBusca Termo a ser buscado
     */
    public void buscarProdutos(String termoBusca) {
        limparEInserirTexto(campoBusca, termoBusca);
        clicarElemento(btnBuscar);
    }

    /**
     * Verifica se o banner de promoção está visível
     * @return true se o banner estiver visível, false caso contrário
     */
    public boolean bannerPromocaoEstaVisivel() {
        return bannerPromocao.isVisible();
    }

    /**
     * Obtém a quantidade de produtos exibidos na página
     * @return A quantidade de produtos
     */
    public int obterQuantidadeProdutos() {
        return listaProdutos.size();
    }
}