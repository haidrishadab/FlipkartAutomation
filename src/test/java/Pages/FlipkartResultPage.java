package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ReusableFunctions;

public class FlipkartResultPage {
    
    private WebDriver driver;
    private ReusableFunctions re;
    
    @FindBy(xpath = "//div[contains(text(),'CMF by Nothing Phone 2 Pro')]")
    private WebElement firstSearchResult;
    
    public FlipkartResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        re = new ReusableFunctions(driver);
    }
    
    public void clickFirstResult() {
        re.waitForElementToBeClickable(firstSearchResult);
        firstSearchResult.click();
        System.out.println("Clicked on the first search result.");
    }
    
    
}
