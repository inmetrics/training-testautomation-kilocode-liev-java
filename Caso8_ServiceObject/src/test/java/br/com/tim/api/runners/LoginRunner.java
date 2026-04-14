package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de login
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/login.feature",
        glue = {"br.com.tim.api.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/login-report.html"},
        tags = "@api and @login"
)
public class LoginRunner {
}