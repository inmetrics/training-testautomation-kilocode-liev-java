package br.com.saucedemo.pageobjects;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;

import java.util.List;

/**
 * Page Object para a página de Produtos do SauceDemo
 * Contém os elementos da página e métodos para interagir com eles
 */
public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElementFacade pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElementFacade> productItems;

    @FindBy(id = "shopping_cart_container")
    private WebElementFacade shoppingCartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElementFacade menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElementFacade logoutLink;

    private final By inventoryItemNameLocator = By.className("inventory_item_name");
    private final By addToCartButtonLocator = By.cssSelector("button[data-test^='add-to-cart']");

    /**
     * Verifica se a página de produtos está carregada
     * @return true se a página estiver carregada, false caso contrário
     */
    public boolean isPageLoaded() {
    try {
        // Verificar se estamos na página correta verificando a URL
        String currentUrl = getDriver().getCurrentUrl();
        if (currentUrl.contains("inventory.html")) {
            return true;
        }
        
        // Tentar verificar pelo título da página como fallback
        try {
            return pageTitle.isVisible() && pageTitle.getText().equals("Products");
        } catch (Exception e) {
            // Se não conseguir encontrar o título, verifica se há outros elementos característicos da página
            return shoppingCartIcon.isVisible();
        }
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

    /**
     * Obtém o número de produtos exibidos na página
     * @return Número de produtos
     */
    public int getNumberOfProducts() {
        return productItems.size();
    }

    /**
     * Clica em um produto pelo nome
     * @param productName Nome do produto
     * @return A página de detalhes do produto
     */
    public ProductDetailPage clickOnProduct(String productName) {
    try {
        // Usar o locator productItems já declarado via @FindBy
        for (WebElementFacade product : productItems) {
            WebElementFacade productNameElement = product.find(inventoryItemNameLocator);
            if (productNameElement.getText().equals(productName)) {
                clicarElemento(productNameElement);
                return new ProductDetailPage();
                
            }
        }
        throw new RuntimeException("Produto não encontrado: " + productName);
    } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("Erro ao clicar no produto: " + e.getMessage());
    }
}

    /**
     * Clica no primeiro produto da lista
     * @return A página de detalhes do produto
     */
    public ProductDetailPage clickOnFirstProduct() {
        try {
            // Usar o locator productItems já declarado via @FindBy
            if (!productItems.isEmpty()) {
                WebElementFacade firstProduct = productItems.get(0).find(inventoryItemNameLocator);
                clicarElemento(firstProduct);
                return new ProductDetailPage();
            }
            throw new RuntimeException("Nenhum produto encontrado na página");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao clicar no primeiro produto: " + e.getMessage());
        }
    }

    /**
     * Adiciona um produto ao carrinho pelo nome
     * @param productName Nome do produto
     */
    public void addProductToCart(String productName) {
        try {
            // Usar o locator productItems já declarado via @FindBy
            for (WebElementFacade product : productItems) {
                WebElementFacade productNameElement = product.find(inventoryItemNameLocator);
                if (productNameElement.getText().equals(productName)) {
                    WebElementFacade addToCartButton = product.find(addToCartButtonLocator);
                    clicarElemento(addToCartButton);
                    return;
                }
            }
            throw new RuntimeException("Produto não encontrado: " + productName);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erro ao adicionar produto ao carrinho: " + e.getMessage());
        }
    }

    /**
     * Clica no ícone do carrinho de compras
     */
    public void clickOnShoppingCart() {
        clicarElemento(shoppingCartIcon);
    }

    /**
     * Realiza logout
     * @return A página de login
     */
    public LoginPage logout() {
        clicarElemento(menuButton);
        aguardarElementoVisivel(logoutLink, 5);
        clicarElemento(logoutLink);
        return new LoginPage();
    }
}