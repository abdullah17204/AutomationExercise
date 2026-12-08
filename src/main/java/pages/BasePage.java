package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }
    protected String getText(By Locator){
        scrollIntoView(waitForElement(Locator));
        return driver.findElement(Locator).getText();
    }
    protected void enterData(By inputFieldLocator , String inputValue){
        scrollIntoView(waitForElement(inputFieldLocator));
        driver.findElement(inputFieldLocator).sendKeys(inputValue);
    }
    protected void clickButton(By buttonLocator){
        scrollIntoView(waitForElement(buttonLocator));
        driver.findElement(buttonLocator).click();
    }
    protected Select getDropDown(By dropDownLocator){
        var webElement = waitForElement(dropDownLocator);
        scrollIntoView(webElement);
        return new Select(webElement);
    }
    protected void scrollIntoView(WebElement webElement){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", webElement);
    }
    protected WebElement waitForElement(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    protected boolean isElementVisible(By locator){
        scrollIntoView(waitForElement(locator));
        return driver.findElement(locator).isDisplayed();
    }
    public FooterComponent footer() {
        return new FooterComponent(driver);
    }
}
