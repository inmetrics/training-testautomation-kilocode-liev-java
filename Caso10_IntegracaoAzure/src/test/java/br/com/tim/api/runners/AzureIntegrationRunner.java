package br.com.tim.api.runners;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import br.com.tim.api.azure.AzureTestPlanIntegration;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

/**
 * Runner para executar testes com integração ao Azure Test Plans
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"br.com.tim.api.steps"},
    plugin = {"pretty", "json:target/cucumber-reports/cucumber.json"},
    tags = "@azure"
)
public class AzureIntegrationRunner {
    
    /**
     * Inicializa a integração com o Azure Test Plans antes da execução dos testes
     */
    @BeforeClass
    public static void setup() {
        // Inicializa a integração com o Azure Test Plans
        AzureTestPlanIntegration.initialize();
    }
}