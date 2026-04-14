package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

import java.util.List;

/**
 * Page Object para a página do carrinho de compras
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/carrinho.html")
public class CarrinhoPage extends BasePage {

    @FindBy(css = ".item-carrinho")
    private List<WebElementFacade> itensCarrinho;

    @FindBy(css = ".btn-remover")
    private List<WebElementFacade> botoesRemover;

    @FindBy(css = ".quantidade-input")
    private List<WebElementFacade> camposQuantidade;

    @FindBy(id = "valorTotal")
    private WebElementFacade labelValorTotal;

    @FindBy(id = "btnContinuarComprando")
    private WebElementFacade btnContinuarComprando;

    @FindBy(id = "btnFinalizarCompra")
    private WebElementFacade btnFinalizarCompra;

    @FindBy(id = "carrinhoVazio")
    private WebElementFacade mensagemCarrinhoVazio;

    /**
     * Obtém a quantidade de itens no carrinho
     * @return A quantidade de itens
     */
    public int obterQuantidadeItens() {
        return itensCarrinho.size();
    }

    /**
     * Remove um item do carrinho pelo índice
     * @param indice Índice do item a ser removido (começando em 0)
     */
    public void removerItem(int indice) {
        if (indice >= 0 && indice < botoesRemover.size()) {
            clicarElemento(botoesRemover.get(indice));
        } else {
            throw new IndexOutOfBoundsException("Índice de item inválido: " + indice);
        }
    }

    /**
     * Altera a quantidade de um item pelo índice
     * @param indice Índice do item (começando em 0)
     * @param quantidade Nova quantidade
     */
    public void alterarQuantidade(int indice, int quantidade) {
        if (indice >= 0 && indice < camposQuantidade.size()) {
            WebElementFacade campoQuantidade = camposQuantidade.get(indice);
            limparEInserirTexto(campoQuantidade, String.valueOf(quantidade));
        } else {
            throw new IndexOutOfBoundsException("Índice de item inválido: " + indice);
        }
    }

    /**
     * Obtém o valor total da compra
     * @return O valor total formatado como string
     */
    public String obterValorTotal() {
        return obterTexto(labelValorTotal);
    }

    /**
     * Clica no botão "Continuar Comprando"
     * @return A página inicial
     */
    public HomeNaoLogadaPage continuarComprando() {
        clicarElemento(btnContinuarComprando);
        return new HomeNaoLogadaPage();
    }

    /**
     * Clica no botão "Finalizar Compra"
     */
    public void finalizarCompra() {
        clicarElemento(btnFinalizarCompra);
    }

    /**
     * Verifica se o carrinho está vazio
     * @return true se o carrinho estiver vazio, false caso contrário
     */
    public boolean carrinhoEstaVazio() {
        return mensagemCarrinhoVazio.isVisible();
    }

    /**
     * Obtém o nome de um produto no carrinho pelo índice
     * @param indice Índice do item (começando em 0)
     * @return O nome do produto
     */
    public String obterNomeProduto(int indice) {
        if (indice >= 0 && indice < itensCarrinho.size()) {
            WebElementFacade item = itensCarrinho.get(indice);
            WebElementFacade nomeProduto = item.findBy(".nome-produto");
            return obterTexto(nomeProduto);
        } else {
            throw new IndexOutOfBoundsException("Índice de item inválido: " + indice);
        }
    }

    /**
     * Obtém o preço de um produto no carrinho pelo índice
     * @param indice Índice do item (começando em 0)
     * @return O preço do produto
     */
    public String obterPrecoProduto(int indice) {
        if (indice >= 0 && indice < itensCarrinho.size()) {
            WebElementFacade item = itensCarrinho.get(indice);
            WebElementFacade precoProduto = item.findBy(".preco-produto");
            return obterTexto(precoProduto);
        } else {
            throw new IndexOutOfBoundsException("Índice de item inválido: " + indice);
        }
    }
}