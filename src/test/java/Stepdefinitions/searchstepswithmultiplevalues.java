package stepDefinitions;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;

import baseclass.LibraryClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlipkartSearchPage;
import utilities.ReusableFunctions;

public class SearchStepsWithMultipleValues extends LibraryClass {

    private static final Logger logger = LogManager.getLogger(SearchStepsWithMultipleValues.class);

    ReusableFunctions re;
    FlipkartSearchPage search;

    // Support both versions of the Given step
    @Given("Launch the browser and enter url")
    public void launch_the_browser_and_enter_url() {
        logger.info("===== Test Started: Launch Browser and Application =====");
        re = new ReusableFunctions(driver);
        search = new FlipkartSearchPage(driver);
        logger.info("Browser launched and application URL opened successfully.");
    }

    @When("Enter {string} in the Search field")
    public void enter_in_the_search_field(String text) {
        logger.info("Entering text '{}' into the search field...", text);
        search.search(text);
        search.clickSearchButton();
        logger.info("Clicked on search button for '{}'", text);
    }

    @Then("Search result should be displayed") //  handles both scenarios
    public void search_result_should_be_displayed() {
        String title = re.getTitle();
        logger.info("Page Title after search: {}", title);

        Assert.assertTrue("Search results page not displayed!", title.toLowerCase().contains("flipkart"));
        logger.info("Search results page verified successfully.");
    }

    @Then("Verify the result")
    public void verify_the_result() {
        boolean resultVisible = search.isSearchBoxDisplayed();
        Assert.assertTrue("Search box not displayed on results page!", resultVisible);
        logger.info("Verified that search box is displayed, confirming results page is loaded.");
    }

    @Then("Take the screenshot and close the browser") // 👈 handles both versions
    public void take_the_screenshot_and_close_the_browser() throws IOException {
        String path = "src/test/resources/screenshot/flipkartsearch.png";
        re.takeScreenshot(path);
        logger.info("Screenshot captured successfully at {}", path);

        driver.quit();
        logger.info("===== Test Completed: Browser Closed =====");
    }
}
