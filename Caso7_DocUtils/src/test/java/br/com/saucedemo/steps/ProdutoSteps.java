package br.com.saucedemo.steps;

import br.com.saucedemo.pageobjects.LoginPage;
import br.com.saucedemo.pageobjects.ProductDetailPage;
import br.com.saucedemo.pageobjects.ProductsPage;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.E;
import net.thucydides.core.annotations.Steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe de steps para os cenários de teste de produtos
 */
public class ProdutoSteps {

    @Steps
    LoginPage loginPage;
    
    @Steps
    ProductsPage productsPage;
    
    @Steps
    ProductDetailPage productDetailPage;

    @Dado("que estou logado no sistema com usuário {string} e senha {string}")
public void queEstouLogadoNoSistemaComUsuarioESenha(String usuario, String senha) {
    loginPage.open();
    /*productsPage = */ loginPage.fazerLogin(usuario, senha);
}

    @E("estou na página de produtos")
public void estouNaPaginaDeProdutos() {
    assertTrue("Página de produtos não foi carregada", productsPage.isPageLoaded());
}

    @Quando("clico no produto {string}")
public void clicoNoProduto(String nomeProduto) {
    /*productDetailPage =*/ productsPage.clickOnProduct(nomeProduto);
}

    @Então("devo ver a página de detalhes do produto")
    public void devoVerAPaginaDeDetalhesDoProduto() {
        assertTrue("Página de detalhes do produto não foi carregada", productDetailPage.isPageLoaded());
    }

    @E("o nome do produto deve ser {string}")
    public void oNomeDoProdutoDeveSer(String nomeProduto) {
        assertEquals("Nome do produto incorreto", nomeProduto, productDetailPage.getProductName());
    }

    @E("o preço do produto deve ser exibido")
    public void oPrecoDoProdutoDeveSerExibido() {
        assertTrue("Preço do produto não está sendo exibido", 
                   productDetailPage.getProductPrice() != null && 
                   !productDetailPage.getProductPrice().isEmpty());
    }

    @E("a descrição do produto deve ser exibida")
    public void aDescricaoDoProdutoDeveSerExibida() {
        assertTrue("Descrição do produto não está sendo exibida", 
                   productDetailPage.getProductDescription() != null && 
                   !productDetailPage.getProductDescription().isEmpty());
    }
}