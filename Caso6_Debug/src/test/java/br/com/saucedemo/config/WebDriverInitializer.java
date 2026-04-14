package br.com.saucedemo.config;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.DriverManagerType;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Classe responsável por inicializar o WebDriverManager antes da execução dos testes
 */
public class WebDriverInitializer {

    /**
     * Método executado antes de cada teste para configurar o ChromeDriver
     */
    @Before
    public void setupDriver() {
        // Configura o ChromeDriver usando WebDriverManager com a versão mais recente
        // Força o uso da versão mais recente do ChromeDriver
        WebDriverManager.chromedriver().clearDriverCache().clearResolutionCache().setup();
        
        // Define variáveis de sistema para garantir compatibilidade
        System.setProperty("webdriver.chrome.silentOutput", "true");
    }
}