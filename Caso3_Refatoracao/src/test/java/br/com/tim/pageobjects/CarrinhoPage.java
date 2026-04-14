package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

import java.util.List;

/**
 * Page Object para a página de Carrinho
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/carrinho.html")
public class CarrinhoPage extends BasePage {

    @FindBy(css = ".produto-item")
    private List<WebElementFacade> listaProdutos;

    @FindBy(id = "btnFinalizarCompra")
    private WebElementFacade btnFinalizarCompra;

    @FindBy(id = "btnContinuarComprando")
    private WebElementFacade btnContinuarComprando;

    @FindBy(id = "totalCarrinho")
    private WebElementFacade spanTotalCarrinho;

    @FindBy(css = ".btn-remover")
    private List<WebElementFacade> btnRemoverProdutos;

    @FindBy(css = ".quantidade-produto")
    private List<WebElementFacade> inputQuantidadeProdutos;

    /**
     * Verifica se o carrinho está vazio
     * @return true se o carrinho estiver vazio, false caso contrário
     */
    public boolean carrinhoEstaVazio() {
        return listaProdutos.isEmpty();
    }

    /**
     * Obtém a quantidade de produtos no carrinho
     * @return Quantidade de produtos
     */
    public int obterQuantidadeProdutos() {
        return listaProdutos.size();
    }

    /**
     * Clica no botão de finalizar compra
     */
    public void clicarFinalizarCompra() {
        clicarElemento(btnFinalizarCompra);
    }

    /**
     * Clica no botão de continuar comprando
     */
    public void clicarContinuarComprando() {
        clicarElemento(btnContinuarComprando);
    }

    /**
     * Remove um produto do carrinho pelo índice
     * @param indice Índice do produto a ser removido
     */
    public void removerProduto(int indice) {
        if (indice >= 0 && indice < btnRemoverProdutos.size()) {
            clicarElemento(btnRemoverProdutos.get(indice));
        }
    }

    /**
     * Altera a quantidade de um produto no carrinho
     * @param indice Índice do produto
     * @param quantidade Nova quantidade
     */
    public void alterarQuantidadeProduto(int indice, int quantidade) {
        if (indice >= 0 && indice < inputQuantidadeProdutos.size()) {
            WebElementFacade input = inputQuantidadeProdutos.get(indice);
            limparEInserirTexto(input, String.valueOf(quantidade));
        }
    }

    /**
     * Obtém o valor total do carrinho
     * @return Valor total formatado
     */
    public String obterValorTotalCarrinho() {
        return obterTexto(spanTotalCarrinho);
    }

    /**
     * Formata o valor total do carrinho para exibição
     * @return Valor total formatado
     */
    public String formatarValorTotalCarrinho() {
        double valorTotal = Double.parseDouble(obterTexto(spanTotalCarrinho).replace("R$ ", "").replace(",", "."));
        return formatarValorMonetario(valorTotal);
    }

    /**
     * Calcula o valor do frete com base no valor total do carrinho
     * @return Valor do frete formatado
     */
    public String calcularValorFrete() {
        double valorTotal = Double.parseDouble(obterTexto(spanTotalCarrinho).replace("R$ ", "").replace(",", "."));
        double valorFrete = 0.0;
        
        if (valorTotal < 100.0) {
            valorFrete = 15.0;
        } else if (valorTotal < 200.0) {
            valorFrete = 10.0;
        }
        
        return formatarValorMonetario(valorFrete);
    }

    /**
     * Calcula o valor total com frete
     * @return Valor total com frete formatado
     */
    public String calcularValorTotalComFrete() {
        double valorTotal = Double.parseDouble(obterTexto(spanTotalCarrinho).replace("R$ ", "").replace(",", "."));
        double valorFrete = 0.0;
        
        if (valorTotal < 100.0) {
            valorFrete = 15.0;
        } else if (valorTotal < 200.0) {
            valorFrete = 10.0;
        }
        
        return formatarValorMonetario(valorTotal + valorFrete);
    }
}