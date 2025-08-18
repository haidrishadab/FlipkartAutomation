package stepDefinitions;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import baseclass.LibraryClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlipkartSearchPage;
import pages.FlipkartResultPage;
import utilities.ReusableFunctions;

public class FilpkartSearchteststeps extends LibraryClass {
	
	ReusableFunctions re;
    FlipkartSearchPage search;
    FlipkartResultPage resultPage;
    private static final Logger logger = LogManager.getLogger(FilpkartSearchteststeps.class);
   
	@Given("To launch the browser and enter url")
	public void to_launch_the_browser_and_enter_url() {
	    logger.info("Application Launched");
	    re = new ReusableFunctions(driver);
	    search = new FlipkartSearchPage(driver);
	    resultPage = new FlipkartResultPage(driver);
	}

	@When("Enter text in the Search field")
	public void enter_text_in_the_search_field() {
	    search.search("Mobiles");
	    logger.info("Searched Mobiles");
	    search.clickSearchButton();
	    logger.info("Clicked Search");
	}
	
	@Then("Search result should get displayed")
	public void search_result_should_get_displayed() {
	    re.getTitle();
	    logger.info("Navigated to result page");
	    
	    // ✅ Using FlipkartResultPage to click on first search result
	    resultPage.clickFirstResult();
	    logger.info("Clicked on first search result");
	}

	@Then("Take screenshot and close browser")
	public void take_screenshot_and_close_browser() throws IOException {
	    re.takeScreenshot("src/test/resources/screenshot/flipkartsearch.png");
	    logger.info("Took screenshot");
	    
	    driver.quit();
	    logger.info("Closed Browser");
	}
}
