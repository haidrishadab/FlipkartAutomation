package pages;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ReusableFunctions;

public class FlipkartSearchPage {

    private WebDriver driver;
    private ReusableFunctions re;

    @FindBy(xpath = "//input[@name='q' and @type='text']")
    private WebElement searchBox;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(css = "_30XB9F")
    private WebElement closeLoginPopup;
    
//    @FindBy(xpath="//div[@class='JFPqaw']//span[@class='_30XB9F']")
    

    public FlipkartSearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        re = new ReusableFunctions(driver);
    }

    // Close login popup if present
    public void closePopupIfPresent() {
        try {
            if (closeLoginPopup.isDisplayed()) {
                closeLoginPopup.click();
                System.out.println("Closed login popup.");
            }
        } catch (NoSuchElementException | ElementNotInteractableException ignored) {
            System.out.println("Login popup not found or not interactable.");
        }
    }

    // Enter text into search box
    public void search(String text) {
        closePopupIfPresent();
        searchBox.clear();
        searchBox.sendKeys(text);
        System.out.println("Entered text in search box: " + text);
    }

    // Click the search button
    public void clickSearchButton() {
        try {
            re.waitForElementToBeClickable(searchButton);
            searchButton.click();
            System.out.println("Clicked search button.");
        } catch (NoSuchElementException e) {
            System.out.println("Search button not found.");
        } catch (ElementNotInteractableException e) {
            System.out.println("Search button found but not interactable.");
        }
    }
    public boolean isSearchBoxDisplayed() {
    	re.waitForElementToBeVisible(searchBox);
    	boolean status = searchBox.isDisplayed();
    	return status;	
    }
    
    public WebElement isSearchBoxClickable() {
    	re.waitForElementToBeClickable(searchBox);
    	
    	return searchBox;
    }
    
    
}
