package br.com.tim.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para executar os testes de produto
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/produto.feature",
        glue = {"br.com.tim.steps"},
        plugin = {"pretty"},
        tags = "@produto"
)
public class ProdutoRunner {
}