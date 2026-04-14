package test.java.br.com.saucedemo.utils;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Classe utilitária para manipulação de elementos web
 */
public class WebElementUtils {

    private static final int DEFAULT_TIMEOUT = 30;
    private static final int DEFAULT_POLLING_INTERVAL = 500;

    /**
     * Aguarda até que um elemento esteja visível
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @param timeout Tempo máximo de espera em segundos
     * @return WebElement visível
     */
    public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Aguarda até que um elemento esteja visível usando o timeout padrão
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return WebElement visível
     */
    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        return waitForElementVisible(driver, locator, DEFAULT_TIMEOUT);
    }

    /**
     * Aguarda até que um elemento esteja clicável
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @param timeout Tempo máximo de espera em segundos
     * @return WebElement clicável
     */
    public static WebElement waitForElementClickable(WebDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Aguarda até que um elemento esteja clicável usando o timeout padrão
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return WebElement clicável
     */
    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        return waitForElementClickable(driver, locator, DEFAULT_TIMEOUT);
    }

    /**
     * Aguarda até que um elemento esteja presente no DOM
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @param timeout Tempo máximo de espera em segundos
     * @return WebElement presente
     */
    public static WebElement waitForElementPresent(WebDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Aguarda até que um elemento esteja presente no DOM usando o timeout padrão
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return WebElement presente
     */
    public static WebElement waitForElementPresent(WebDriver driver, By locator) {
        return waitForElementPresent(driver, locator, DEFAULT_TIMEOUT);
    }

    /**
     * Verifica se um elemento está presente na página
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return true se o elemento estiver presente
     */
    public static boolean isElementPresent(WebDriver driver, By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Verifica se um elemento está visível na página
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return true se o elemento estiver visível
     */
    public static boolean isElementVisible(WebDriver driver, By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Rola até um elemento
     * 
     * @param driver  WebDriver
     * @param element Elemento até o qual rolar
     */
    public static void scrollToElement(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        
        // Pequena pausa para garantir que a rolagem foi concluída
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Rola até um elemento usando seu localizador
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     */
    public static void scrollToElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        scrollToElement(driver, element);
    }

    /**
     * Clica em um elemento com JavaScript
     * 
     * @param driver  WebDriver
     * @param element Elemento a ser clicado
     */
    public static void clickWithJS(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Clica em um elemento com JavaScript usando seu localizador
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     */
    public static void clickWithJS(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        clickWithJS(driver, element);
    }

    /**
     * Destaca um elemento na página
     * 
     * @param driver  WebDriver
     * @param element Elemento a ser destacado
     */
    public static void highlightElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String originalStyle = element.getAttribute("style");
        
        js.executeScript(
            "arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');",
            element
        );
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        js.executeScript(
            "arguments[0].setAttribute('style', '" + originalStyle + "');",
            element
        );
    }

    /**
     * Destaca um elemento na página usando seu localizador
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     */
    public static void highlightElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        highlightElement(driver, element);
    }

    /**
     * Seleciona uma opção em um dropdown pelo texto visível
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento select
     * @param text    Texto da opção a ser selecionada
     */
    public static void selectByVisibleText(WebDriver driver, By locator, String text) {
        WebElement element = driver.findElement(locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    /**
     * Seleciona uma opção em um dropdown pelo valor
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento select
     * @param value   Valor da opção a ser selecionada
     */
    public static void selectByValue(WebDriver driver, By locator, String value) {
        WebElement element = driver.findElement(locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    /**
     * Seleciona uma opção em um dropdown pelo índice
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento select
     * @param index   Índice da opção a ser selecionada
     */
    public static void selectByIndex(WebDriver driver, By locator, int index) {
        WebElement element = driver.findElement(locator);
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    /**
     * Obtém o texto de um elemento com espera
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @param timeout Tempo máximo de espera em segundos
     * @return Texto do elemento
     */
    public static String getTextWithWait(WebDriver driver, By locator, int timeout) {
        WebElement element = waitForElementVisible(driver, locator, timeout);
        return element.getText();
    }

    /**
     * Obtém o texto de um elemento com espera usando o timeout padrão
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @return Texto do elemento
     */
    public static String getTextWithWait(WebDriver driver, By locator) {
        return getTextWithWait(driver, locator, DEFAULT_TIMEOUT);
    }

    /**
     * Limpa um campo e insere texto
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     * @param text    Texto a ser inserido
     */
    public static void clearAndType(WebDriver driver, By locator, String text) {
        WebElement element = waitForElementVisible(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Aguarda até que uma condição personalizada seja satisfeita
     * 
     * @param <T>      Tipo de retorno da condição
     * @param driver   WebDriver
     * @param condition Condição a ser verificada
     * @param timeout  Tempo máximo de espera em segundos
     * @return Resultado da condição
     */
    public static <T> T waitForCondition(WebDriver driver, Function<WebDriver, T> condition, int timeout) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(timeout))
            .pollingEvery(Duration.ofMillis(DEFAULT_POLLING_INTERVAL))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class);
        
        return wait.until(condition);
    }

    /**
     * Aguarda até que uma condição personalizada seja satisfeita usando o timeout padrão
     * 
     * @param <T>      Tipo de retorno da condição
     * @param driver   WebDriver
     * @param condition Condição a ser verificada
     * @return Resultado da condição
     */
    public static <T> T waitForCondition(WebDriver driver, Function<WebDriver, T> condition) {
        return waitForCondition(driver, condition, DEFAULT_TIMEOUT);
    }

    /**
     * Aguarda até que a página seja carregada completamente
     * 
     * @param driver  WebDriver
     * @param timeout Tempo máximo de espera em segundos
     */
    public static void waitForPageLoad(WebDriver driver, int timeout) {
        ExpectedCondition<Boolean> pageLoadCondition = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
            }
        };
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(pageLoadCondition);
    }

    /**
     * Aguarda até que a página seja carregada completamente usando o timeout padrão
     * 
     * @param driver WebDriver
     */
    public static void waitForPageLoad(WebDriver driver) {
        waitForPageLoad(driver, DEFAULT_TIMEOUT);
    }

    /**
     * Realiza uma ação de hover sobre um elemento
     * 
     * @param driver  WebDriver
     * @param element Elemento alvo do hover
     */
    public static void hoverOverElement(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Realiza uma ação de hover sobre um elemento usando seu localizador
     * 
     * @param driver  WebDriver
     * @param locator Localizador do elemento
     */
    public static void hoverOverElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        hoverOverElement(driver, element);
    }

    /**
     * Obtém todos os elementos de uma tabela
     * 
     * @param driver     WebDriver
     * @param tableLocator Localizador da tabela
     * @return Lista de listas representando as linhas e colunas da tabela
     */
    public static List<List<WebElement>> getTableElements(WebDriver driver, By tableLocator) {
        WebElement table = driver.findElement(tableLocator);
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        
        return rows.stream()
            .map(row -> row.findElements(By.tagName("td")))
            .toList();
    }

    /**
     * Verifica se um elemento contém uma classe CSS específica
     * 
     * @param element    Elemento a ser verificado
     * @param className  Nome da classe CSS
     * @return true se o elemento contiver a classe
     */
    public static boolean hasClass(WebElement element, String className) {
        String classes = element.getAttribute("class");
        for (String c : classes.split("\\s+")) {
            if (c.equals(className)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Executa uma ação com retry em caso de exceções específicas
     * 
     * @param action    Ação a ser executada
     * @param maxRetries Número máximo de tentativas
     * @param retryDelay Tempo de espera entre tentativas em milissegundos
     */
    public static void executeWithRetry(Runnable action, int maxRetries, long retryDelay) {
        int retries = 0;
        while (retries < maxRetries) {
            try {
                action.run();
                return;
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                retries++;
                if (retries >= maxRetries) {
                    throw e;
                }
                
                try {
                    Thread.sleep(retryDelay);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Thread interrupted during retry delay", ie);
                }
            }
        }
    }

    /**
     * Executa uma ação com retry usando valores padrão
     * 
     * @param action Ação a ser executada
     */
    public static void executeWithRetry(Runnable action) {
        executeWithRetry(action, 3, 1000);
    }
}