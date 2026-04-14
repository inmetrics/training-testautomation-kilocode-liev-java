package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para os testes de smoke
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"br.com.tim.api.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/smoke-tests-report.html"},
        tags = "@api and @smoke"
)
public class SmokeTestsRunner {
}