package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de produtos
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/produtos.feature",
        glue = {"br.com.tim.api.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/produtos-report.html"},
        tags = "@api and @produtos"
)
public class ProdutoRunner {
}