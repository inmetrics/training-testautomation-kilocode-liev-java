package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de usuário
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/usuarios.feature",
        glue = {"br.com.tim.api.steps", "br.com.tim.api.config"},
        plugin = {"pretty", "html:target/cucumber-reports/usuario-report.html"},
        tags = "@usuario_example"
)
public class ExampleUsuarioRunner {
    // A classe está vazia intencionalmente
    // A configuração é feita através das anotações
}