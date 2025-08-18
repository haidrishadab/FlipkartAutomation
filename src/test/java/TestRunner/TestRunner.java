package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {"src/test/resources/Features/flipkart.feature"},
    glue = {"stepDefinitions", "Hooks"},
    tags = "@tc001",
    plugin = {
        "pretty",
        "html:target/cucumber-html-report.html",
//        "json:target/cucumber.json",
        "rerun:target/rerun.txt",
        "TestRunner.CucumberExtentReportPlugin"
//        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"   // <-- Use this for Extent Reports
    },
    monochrome = true,
    dryRun = false   // set true only for step definition check
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // Empty, TestNG will pick it up
}
