package br.com.tim.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para executar os testes de login
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/login.feature",
        glue = {"br.com.tim.steps"},
        plugin = {"pretty"},
        tags = "@login"
)
public class LoginRunner {
}