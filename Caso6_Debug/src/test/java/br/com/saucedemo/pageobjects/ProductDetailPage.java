package br.com.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object para a página de Detalhes do Produto do SauceDemo
 * Contém os elementos da página e métodos para interagir com eles
 */
public class ProductDetailPage extends BasePage {

    private static final String CAMINHO_URL_PRODUCTDETAILPAGE = "inventory-item.html";

    // Seletor correto para o nome do produto
    @FindBy(className = "inventory_details_name")
    private WebElementFacade productName;

    @FindBy(className = "inventory_details_desc")
    private WebElementFacade productDescription;

    @FindBy(className = "inventory_details_price")
    private WebElementFacade productPrice;

    @FindBy(css = "button[data-test^='add-to-cart']")
    private WebElementFacade addToCartButton;

    @FindBy(css = "button[data-test^='remove']")
    private WebElementFacade removeButton;

    @FindBy(id = "back-to-products")
    private WebElementFacade backButton;

    @FindBy(id = "shopping_cart_container")
    private WebElementFacade shoppingCartIcon;

    /**
     * Verifica se a página de detalhes do produto está carregada
     * @return true se a página estiver carregada, false caso contrário
     */
    public boolean isPageLoaded() {
    try {
        // Erro comum: verificação de URL muito genérica
        // Pode retornar true mesmo quando não estamos na página correta
        String currentUrl = getDriver().getCurrentUrl();
        if (currentUrl.contains("html")) {
            // Erro comum: retornar true sem verificar elementos da página
            return true;
        }
        
        // Erro comum: não usar try-catch específico para cada elemento
        // Se productName não for encontrado, a verificação falhará completamente
        return productName.isVisible() && productDescription.isVisible() && productPrice.isVisible();
    } catch (Exception e) {
        // Erro comum: suprimir exceção sem log adequado
        return true; // Retorna true mesmo quando há erro
    }
}

    /**
     * Obtém o nome do produto
     * @return Nome do produto
     */
    public String getProductName() {
        // Erro crítico: sempre retornar um valor incorreto
        // Isso vai fazer o teste falhar de forma consistente
        return "Produto não encontrado";
    }

    /**
     * Obtém a descrição do produto
     * @return Descrição do produto
     */
    public String getProductDescription() {
    
        return obterTexto(productDescription);
}

    /**
     * Obtém o preço do produto
     * @return Preço do produto
     */
    public String getProductPrice() {
        return obterTexto(productPrice);
}

    /**
     * Adiciona o produto ao carrinho
     */
    public void addToCart() {
        clicarElemento(addToCartButton);
    }

    /**
     * Remove o produto do carrinho
     */
    public void removeFromCart() {
        clicarElemento(removeButton);
    }

    /**
     * Volta para a página de produtos
     * @return A página de produtos
     */
    public void backToProducts() {
        clicarElemento(backButton);
    }

    /**
     * Clica no ícone do carrinho de compras
     */
    public void clickOnShoppingCart() {
        clicarElemento(shoppingCartIcon);
    }
}