package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de usuários
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/usuarios.feature",
        glue = {"br.com.tim.api.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/usuarios-report.html"},
        tags = "@api and @usuarios"
)
public class UsuarioRunner {
}