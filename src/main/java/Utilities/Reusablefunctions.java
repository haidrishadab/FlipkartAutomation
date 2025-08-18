package utilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableFunctions {

    private WebDriver driver;

    public ReusableFunctions(WebDriver driver) {
        this.driver = driver;
    }

    // Wait for visibility
    public void waitForElementToBeVisible(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(element));
    }

    // Wait for clickable
    public void waitForElementToBeClickable(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(element));
    }

    // Click element
    public void clickElement(WebElement element) {
        waitForElementToBeClickable(element);
        element.click();
    }

    // Enter text
    public void enterText(WebElement element, String text) {
        waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }

    // Take Screenshot
    public void takeScreenshot(String path) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File(path));
        System.out.println("Screenshot saved at: " + path);
    }

    // Scroll and click
    public void scrollDownAndClick(String xpath) {
        WebElement element = driver.findElement(By.xpath(xpath));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    // Window Handling
    public void handleWindows(String elementXpath, boolean switchBackToMain) {
        driver.findElement(By.xpath(elementXpath)).click();
        String mainWindow = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                System.out.println("Switched to window: " + driver.getTitle());
            }
        }

        if (switchBackToMain) {
            driver.switchTo().window(mainWindow);
            System.out.println("Switched back to main window");
        }
    }

    // Alert Handling
    public void handleAlert(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(value);
        alert.accept();
        System.out.println("Alert handled with value: " + value);
    }

    // Get Title
    public String getTitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        return title;
    }
}
