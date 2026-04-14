package br.com.tim.steps;

import br.com.tim.pageobjects.ProdutoPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import net.thucydides.core.annotations.Steps;

import static org.junit.Assert.assertEquals;

/**
 * Classe de steps para os cenários de teste de produto
 */
public class ProdutoSteps {

    @Steps
    private ProdutoPage produtoPage;

    @Dado("que estou na página de cadastro de produto")
    public void queEstouNaPaginaDeCadastroDeProduto() {
        produtoPage.open();
    }

    @Quando("preencho o campo de nome do produto com {string}")
    public void preenchoOCampoDeNomeDoProdutoCom(String nome) {
        produtoPage.preencherNomeProduto(nome);
    }

    @Quando("preencho o campo de SKU com {string}")
    public void preenchoOCampoDeSkuCom(String sku) {
        produtoPage.preencherSkuProduto(sku);
    }

    @Quando("preencho o campo de preço com {string}")
    public void preenchoOCampoDePrecoCom(String preco) {
        produtoPage.preencherPrecoProduto(preco);
    }

    @Quando("preencho o campo de preço promocional com {string}")
    public void preenchoOCampoDePrecoPromocionalCom(String preco) {
        produtoPage.preencherPrecoPromocional(preco);
    }

    @Quando("seleciono a categoria {string}")
    public void selecionoACategoria(String categoria) {
        produtoPage.selecionarCategoria(categoria);
    }

    @Quando("preencho o campo de descrição com {string}")
    public void preenchoOCampoDeDescricaoCom(String descricao) {
        produtoPage.preencherDescricaoProduto(descricao);
    }

    @Quando("preencho o campo de estoque com {string}")
    public void preenchoOCampoDeEstoqueCom(String estoque) {
        produtoPage.preencherEstoqueProduto(estoque);
    }

    @Quando("seleciono o status como {string}")
    public void selecionoOStatusComo(String status) {
        if (status.equalsIgnoreCase("Ativo")) {
            produtoPage.selecionarStatusAtivo();
        } else if (status.equalsIgnoreCase("Inativo")) {
            produtoPage.selecionarStatusInativo();
        }
    }

    @Quando("clico no botão de salvar")
    public void clicoNoBotaoDeSalvar() {
        produtoPage.clicarBotaoSalvar();
    }

    @Quando("clico no botão de cancelar")
    public void clicoNoBotaoDeCancelar() {
        produtoPage.clicarBotaoCancelar();
    }

    @Então("o preço final deve ser exibido como {string}")
    public void oPrecoFinalDeveSerExibidoComo(String precoFormatado) {
        assertEquals("Preço final incorreto", precoFormatado, produtoPage.obterPrecoFinalFormatado());
    }

    @Então("o preço parcelado em {int} vezes deve ser exibido corretamente")
    public void oPrecoParceladoEmVezesDeveSerExibidoCorretamente(int numeroParcelas) {
        String precoParceladoEsperado = produtoPage.obterPrecoParceladoFormatado(numeroParcelas);
        assertEquals("Preço parcelado não é igual", precoParceladoEsperado, produtoPage.obterPrecoFinalFormatado());
        // Verificação do preço parcelado exibido na tela
    }

    @Então("o percentual de desconto deve ser calculado corretamente")
    public void oPercentualDeDescontoDeveSerCalculadoCorretamente() {
        double precoOriginal = 100.0; // Exemplo
        double precoComDesconto = 80.0; // Exemplo
        String descontoEsperado = "20% de desconto";
        assertEquals("Percentual de desconto incorreto", descontoEsperado, 
                     produtoPage.calcularPercentualDesconto(precoOriginal, precoComDesconto));
    }
}