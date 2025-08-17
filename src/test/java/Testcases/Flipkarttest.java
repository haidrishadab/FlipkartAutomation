package Testcases;

import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import  Baseclass.libarrayclass;

public class Flipkarttest {
		
		private static Properties p ;
//		p.loadConfig();
		
		@Test
	    public void runOnSauceLabs() throws Exception {

	        String sauceUserName = "oauth-shadabhaidri.work-58841";
//	        String sauceUserName = System.getenv("SAUCE_USERNAME");
//	        String sauceUserName = p.getProperty("sauceUserName");

	        String sauceAccessKey = "bd237008-b958-4953-acdb-df00b7c91086";
	        
//	        String sauceAccessKey=System.getenv("SAUCE_ACCESS_KEY");
//	        String sauceAccessKey=p.getProperty("sauceAccessKey");

	        // Sauce Labs URL

	        String sauceURL = "https://" + sauceUserName + ":" + sauceAccessKey +

	                  "@ondemand.eu-central-1.saucelabs.com/wd/hub";

	        // Desired capabilities

	        DesiredCapabilities caps = new DesiredCapabilities();

	        caps.setCapability("browserName", "safari");

	        caps.setCapability("platformName", "macOS 13");

	        caps.setCapability("browserVersion", "latest");

	        // Sauce-specific options

	        caps.setCapability("sauce:options", new java.util.HashMap<String, Object>() {{

	            put("name", "Filpkart Test");

	            put("build", "Build-103");

	        }});

	        // Start remote driver

	        WebDriver driver = new RemoteWebDriver(new URL(sauceURL), caps);

	        driver.get("https://www.flipkart.com/");

	        driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div/div/header/div[1]/div[2]/form/div/div/input")).sendKeys("mobiles");	        

	        System.out.println("Title: " + driver.getTitle());

	        driver.quit();

	    }

}



