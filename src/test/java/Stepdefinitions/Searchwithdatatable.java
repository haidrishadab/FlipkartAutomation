package stepDefinitions;

import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import baseclass.LibraryClass;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlipkartSearchPage;
import utilities.ReusableFunctions;

public class SearchWithDataTable extends LibraryClass {

    ReusableFunctions re;
    FlipkartSearchPage search;
    private static final Logger logger = LogManager.getLogger(SearchWithDataTable.class);

    @Given("To launch browser and enter url")
    public void to_launch_browser_and_enter_url() {
        openApplication();   // ✅ make sure driver initialized
        re = new ReusableFunctions(driver);
        search = new FlipkartSearchPage(driver);
        logger.info("Application Launched");
    }

    @When("Enter the following text in the Search field")
    public void enter_the_following_text_in_the_search_field(DataTable dataTable) {
        List<String> searchItems = dataTable.asList(String.class);

        for (String text : searchItems) {
            search.search(text);           // enter text
            search.clickSearchButton();    // click search
            logger.info("Searched for: " + text);

            driver.navigate().back();      // go back
//            re.waitForElementToBeClickable(search.getSearchBoxElement());  // ✅ correct element
        }
    }

    @Then("Search results should get displayed for each product")
    public void search_results_should_get_displayed_for_each_product() {
        String title = re.getTitle();
        logger.info("Navigated to result page with title: " + title);
    }

    @Then("Take screenshot close browser")
    public void take_screenshot_close_browser() throws IOException {
        re.takeScreenshot(".\\src\\test\\resources\\screenshot\\flipkartsearch.png");
        logger.info("Took screenshot and closing browser");
        driver.quit();
    }
}
