package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"src/test/resources/Features/flipkart.feature"}, // Path to feature files
    glue = {"Stepdefinitions", "Hooks"},
    tags = "@tc003",
    plugin = {
        "pretty",
        "html:target/cucumber-html-report",
        "json:target/cucumber.json",
        "rerun:target/rerun.txt",
        "TestRunner.CucumberExtentReportPlugin"
    },
    monochrome = false
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No need for @RunWith
}
