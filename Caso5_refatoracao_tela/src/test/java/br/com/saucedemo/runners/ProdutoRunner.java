package br.com.saucedemo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de produto
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/produto_detalhe.feature",
    glue = {"br.com.saucedemo.steps", "br.com.saucedemo.config"},
    plugin = {"pretty"},
    tags = "@CT001"
)
public class ProdutoRunner {
}