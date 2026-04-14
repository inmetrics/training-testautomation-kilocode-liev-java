package br.com.saucedemo.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.thucydides.core.webdriver.DriverSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Classe que implementa DriverSource para permitir que o Serenity use o WebDriverManager
 * para gerenciar o ChromeDriver
 */
public class SerenityWebDriverInitializer implements DriverSource {

    @Override
    public WebDriver newDriver() {
        // Configura o WebDriverManager para o ChromeDriver
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver configurado com WebDriverManager para o Serenity");
        
        // Configura as opções do Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        
        // Retorna uma nova instância do ChromeDriver
        return new ChromeDriver(options);
    }

    @Override
    public boolean takesScreenshots() {
        // Indica que este driver pode tirar screenshots
        return true;
    }
}