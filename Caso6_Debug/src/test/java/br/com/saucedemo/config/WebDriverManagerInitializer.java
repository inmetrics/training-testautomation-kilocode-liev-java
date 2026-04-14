package br.com.saucedemo.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.BeforeClass;

/**
 * Classe responsável por inicializar o WebDriverManager antes da execução dos testes
 */
public class WebDriverManagerInitializer {

    /**
     * Método executado antes de todos os testes para configurar o ChromeDriver
     */
    @BeforeClass
    public static void setupChromeDriver() {
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver configurado com WebDriverManager");
    }
}