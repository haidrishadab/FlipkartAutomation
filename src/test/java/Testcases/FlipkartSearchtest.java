package Testcases;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseclass.LibraryClass;
import pages.FlipkartSearchPage;
import utilities.ReusableFunctions;

public class FlipkartSearchtest extends LibraryClass {
    
    ReusableFunctions re;
    FlipkartSearchPage search;
    private static final Logger logger = LogManager.getLogger(FlipkartSearchtest.class);

    @BeforeTest
    public void openapp() {
        initializeBrowser();
        openApplication();
        logger.info("Application Launched");
        
        re = new ReusableFunctions(driver);
        search = new FlipkartSearchPage(driver);
    }

    @Test(priority = 1)
    public void searchmobile() throws IOException {
        search.search("Mobiles");
        search.clickSearchButton(); 
        logger.info("Searched Mobiles");
        
        re.takeScreenshot("src/test/resources/screenshot/flipkartsearch.png");
        logger.info("Screenshot captured: flipkartsearch.png");
    }

    @AfterTest
    public void closeapp() {
        logger.info("Page title: " + re.getTitle());
        closeBrowser();
        logger.info("Browser Closed");
    }
}
