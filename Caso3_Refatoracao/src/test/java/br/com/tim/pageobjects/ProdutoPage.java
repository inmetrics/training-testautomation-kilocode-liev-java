package br.com.tim.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;

/**
 * Page Object para a página de Produto
 * Contém os elementos da página e métodos para interagir com eles
 */
@DefaultUrl("file:///#{webdriver.base.url}/webpages/produto.html")
public class ProdutoPage extends BasePage {

    @FindBy(id = "nomeProduto")
    private WebElementFacade inputNomeProduto;

    @FindBy(id = "skuProduto")
    private WebElementFacade inputSkuProduto;

    @FindBy(id = "precoProduto")
    private WebElementFacade inputPrecoProduto;

    @FindBy(id = "categoriaProduto")
    private WebElementFacade selectCategoriaProduto;

    @FindBy(id = "descricaoProduto")
    private WebElementFacade textareaDescricaoProduto;

    @FindBy(id = "estoqueProduto")
    private WebElementFacade inputEstoqueProduto;

    @FindBy(id = "statusAtivo")
    private WebElementFacade radioStatusAtivo;

    @FindBy(id = "statusInativo")
    private WebElementFacade radioStatusInativo;

    @FindBy(id = "btnSalvar")
    private WebElementFacade btnSalvar;

    @FindBy(id = "btnCancelar")
    private WebElementFacade btnCancelar;

    @FindBy(id = "precoPromocional")
    private WebElementFacade inputPrecoPromocional;

    @FindBy(id = "precoFinal")
    private WebElementFacade spanPrecoFinal;

    @FindBy(id = "precoParcelado")
    private WebElementFacade spanPrecoParcelado;

    /**
     * Preenche o campo de nome do produto
     * @param nome Nome do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherNomeProduto(String nome) {
        limparEInserirTexto(inputNomeProduto, nome);
        return this;
    }

    /**
     * Preenche o campo de SKU do produto
     * @param sku SKU do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherSkuProduto(String sku) {
        limparEInserirTexto(inputSkuProduto, sku);
        return this;
    }

    /**
     * Preenche o campo de preço do produto
     * @param preco Preço do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherPrecoProduto(String preco) {
        limparEInserirTexto(inputPrecoProduto, preco);
        return this;
    }

    /**
     * Preenche o campo de preço promocional do produto
     * @param preco Preço promocional do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherPrecoPromocional(String preco) {
        limparEInserirTexto(inputPrecoPromocional, preco);
        return this;
    }

    /**
     * Seleciona a categoria do produto
     * @param categoria Categoria do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage selecionarCategoria(String categoria) {
        selecionarOpcaoPorTexto(selectCategoriaProduto, categoria);
        return this;
    }

    /**
     * Preenche o campo de descrição do produto
     * @param descricao Descrição do produto
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherDescricaoProduto(String descricao) {
        limparEInserirTexto(textareaDescricaoProduto, descricao);
        return this;
    }

    /**
     * Preenche o campo de estoque do produto
     * @param estoque Quantidade em estoque
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage preencherEstoqueProduto(String estoque) {
        limparEInserirTexto(inputEstoqueProduto, estoque);
        return this;
    }

    /**
     * Seleciona o status do produto como Ativo
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage selecionarStatusAtivo() {
        clicarElemento(radioStatusAtivo);
        return this;
    }

    /**
     * Seleciona o status do produto como Inativo
     * @return A própria página para encadeamento de métodos
     */
    public ProdutoPage selecionarStatusInativo() {
        clicarElemento(radioStatusInativo);
        return this;
    }

    /**
     * Clica no botão de salvar
     */
    public void clicarBotaoSalvar() {
        clicarElemento(btnSalvar);
    }

    /**
     * Clica no botão de cancelar
     */
    public void clicarBotaoCancelar() {
        clicarElemento(btnCancelar);
    }

    /**
     * Obtém o preço final formatado
     * @return Preço final formatado
     */
    public String obterPrecoFinalFormatado() {
        double preco = Double.parseDouble(obterTexto(spanPrecoFinal).replace("R$ ", "").replace(",", "."));
        return formatarValorMonetario(preco);
    }

    /**
     * Obtém o preço parcelado formatado
     * @param numeroParcelas Número de parcelas
     * @return Preço parcelado formatado
     */
    public String obterPrecoParceladoFormatado(int numeroParcelas) {
        double precoTotal = Double.parseDouble(obterTexto(spanPrecoFinal).replace("R$ ", "").replace(",", "."));
        double valorParcela = precoTotal / numeroParcelas;
        return String.format("%dx de %s", numeroParcelas, formatarValorMonetario(valorParcela));
    }

    /**
     * Calcula o desconto aplicado
     * @param precoOriginal Preço original
     * @param precoComDesconto Preço com desconto
     * @return Percentual de desconto formatado
     */
    public String calcularPercentualDesconto(double precoOriginal, double precoComDesconto) {
        double percentualDesconto = ((precoOriginal - precoComDesconto) / precoOriginal) * 100;
        return String.format("%.0f%% de desconto", percentualDesconto);
    }
}