package Testcases;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseclass.LibraryClass;
import pages.FlipkartResultPage;
import pages.FlipkartSearchPage;
import utilities.ReusableFunctions;

public class FlipkartResultTest extends LibraryClass {

    ReusableFunctions re;
    FlipkartSearchPage search;
    FlipkartResultPage result;
    private static final Logger logger = LogManager.getLogger(FlipkartResultTest.class);

    @BeforeTest
    public void openApp() {
        initializeBrowser();
        openApplication();
        re = new ReusableFunctions(driver);
        search = new FlipkartSearchPage(driver);
        result = new FlipkartResultPage(driver);
        logger.info("Browser launched and application opened");
    }

    @Test(priority = 1)
    public void searchMobile() throws IOException {
        search.search("Mobiles");
        logger.info("Entered text 'Mobiles' in search box");

        search.clickSearchButton();
        logger.info("Clicked on search button");

        re.takeScreenshot("src/test/resources/screenshots/flipkart_search.png");
        logger.info("Screenshot taken after search");
    }

    @Test(priority = 2)
    public void resultClick() throws IOException {
        result.clickFirstResult();
        logger.info("Clicked on first result");

        re.takeScreenshot("src/test/resources/screenshots/result.png");
        logger.info("Screenshot taken after clicking result");
    }

    @AfterTest
    public void closeApp() {
        String title = re.getTitle();
        logger.info("Navigated to page with title: " + title);

        closeBrowser();
        logger.info("Browser closed");
    }
}
