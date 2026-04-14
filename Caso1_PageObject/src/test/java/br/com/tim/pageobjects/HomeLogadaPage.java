package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

import java.util.List;

/**
 * Page Object para a página inicial logada
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/home_logada.html")
public class HomeLogadaPage extends BasePage {

    @FindBy(id = "nomeUsuario")
    private WebElementFacade labelNomeUsuario;

    @FindBy(id = "btnMinhaConta")
    private WebElementFacade btnMinhaConta;

    @FindBy(id = "btnSair")
    private WebElementFacade btnSair;

    @FindBy(id = "btnCarrinho")
    private WebElementFacade btnCarrinho;

    @FindBy(css = ".produto")
    private List<WebElementFacade> listaProdutos;

    @FindBy(id = "btnCadastrarProduto")
    private WebElementFacade btnCadastrarProduto;

    @FindBy(id = "campoBusca")
    private WebElementFacade campoBusca;

    @FindBy(id = "btnBuscar")
    private WebElementFacade btnBuscar;

    /**
     * Obtém o nome do usuário logado
     * @return O nome do usuário logado
     */
    public String obterNomeUsuario() {
        return obterTexto(labelNomeUsuario);
    }

    /**
     * Clica no botão "Minha Conta"
     */
    public void clicarMinhaConta() {
        clicarElemento(btnMinhaConta);
    }

    /**
     * Clica no botão "Sair" para fazer logout
     * @return A página inicial não logada
     */
    public HomeNaoLogadaPage fazerLogout() {
        clicarElemento(btnSair);
        return new HomeNaoLogadaPage();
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
     * Clica no botão "Cadastrar Produto"
     */
    public void clicarCadastrarProduto() {
        clicarElemento(btnCadastrarProduto);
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
     * Verifica se o usuário está logado
     * @return true se o usuário estiver logado, false caso contrário
     */
    public boolean usuarioEstaLogado() {
        return labelNomeUsuario.isVisible() && !obterTexto(labelNomeUsuario).isEmpty();
    }

    /**
     * Obtém a quantidade de produtos exibidos na página
     * @return A quantidade de produtos
     */
    public int obterQuantidadeProdutos() {
        return listaProdutos.size();
    }
}