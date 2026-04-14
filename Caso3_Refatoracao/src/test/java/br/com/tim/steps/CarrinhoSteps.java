package br.com.tim.steps;

import br.com.tim.pageobjects.CarrinhoPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import net.thucydides.core.annotations.Steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe de steps para os cenários de teste de carrinho
 */
public class CarrinhoSteps {

    @Steps
    private CarrinhoPage carrinhoPage;

    @Dado("que estou na página do carrinho")
    public void queEstouNaPaginaDoCarrinho() {
        carrinhoPage.open();
    }

    @Quando("removo o produto na posição {int}")
    public void removoOProdutoNaPosicao(int posicao) {
        carrinhoPage.removerProduto(posicao - 1); // Ajuste para índice base 0
    }

    @Quando("altero a quantidade do produto na posição {int} para {int}")
    public void alteroAQuantidadeDoProdutoNaPosicaoParaQuantidade(int posicao, int quantidade) {
        carrinhoPage.alterarQuantidadeProduto(posicao - 1, quantidade); // Ajuste para índice base 0
    }

    @Quando("clico no botão de finalizar compra")
    public void clicoNoBotaoDeFinalizarCompra() {
        carrinhoPage.clicarFinalizarCompra();
    }

    @Quando("clico no botão de continuar comprando")
    public void clicoNoBotaoDeContinuarComprando() {
        carrinhoPage.clicarContinuarComprando();
    }

    @Então("o carrinho deve estar vazio")
    public void oCarrinhoDeveEstarVazio() {
        assertTrue("Carrinho deveria estar vazio", carrinhoPage.carrinhoEstaVazio());
    }

    @Então("o carrinho deve conter {int} produtos")
    public void oCarrinhoDeveConterProdutos(int quantidade) {
        assertEquals("Quantidade de produtos incorreta", quantidade, carrinhoPage.obterQuantidadeProdutos());
    }

    @Então("o valor total do carrinho deve ser {string}")
    public void oValorTotalDoCarrinhoDeveSer(String valorTotal) {
        assertEquals("Valor total incorreto", valorTotal, carrinhoPage.obterValorTotalCarrinho());
    }

    @Então("o valor do frete deve ser calculado corretamente")
    public void oValorDoFreteDeveSerCalculadoCorretamente() {
        String valorFrete = carrinhoPage.calcularValorFrete();
        assertEquals("Valor do frete incorreto",valorFrete, "5.00");
        // Verificação do valor do frete
    }

    @Então("o valor total com frete deve ser calculado corretamente")
    public void oValorTotalComFreteDeveSerCalculadoCorretamente() {
        String valorTotalComFrete = carrinhoPage.calcularValorTotalComFrete();
        Double valorObtido = Double.valueOf(carrinhoPage.obterValorTotalCarrinho()) + 5.00;
        assertEquals("Valor do total com frete incorreto",valorTotalComFrete, valorObtido);
        // Verificação do valor total com frete
    }

    @Então("o valor total formatado deve ser exibido corretamente")
    public void oValorTotalFormatadoDeveSerExibidoCorretamente() {
        String valorFormatado = carrinhoPage.formatarValorTotalCarrinho();
        String valorTotal = carrinhoPage.obterValorTotalCarrinho();
        assertEquals("Formato do Valor incorreto", valorFormatado,"R$"+valorTotal);
        // Verificação do valor formatado
    }
}