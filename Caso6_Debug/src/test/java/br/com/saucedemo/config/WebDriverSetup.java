package br.com.saucedemo.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.BeforeClass;

/**
 * Classe responsável por configurar o WebDriverManager para o ChromeDriver
 */
public class WebDriverSetup {

    /**
     * Método estático para configurar o ChromeDriver usando WebDriverManager
     * Este método é chamado antes da execução dos testes
     */
    @BeforeClass
    public static void setupDriver() {
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver configurado com WebDriverManager");
    }
}