package br.com.tim.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner para todos os testes de API
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"br.com.tim.api.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/api-tests-report.html"},
        tags = "@CT001"
)
public class TestRunner {
}