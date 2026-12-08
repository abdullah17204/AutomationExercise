package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FooterComponent extends BasePage{
    public FooterComponent(WebDriver driver){super(driver);}

    private By subscribtionText = By.cssSelector(".single-widget h2");
    private By subscribtionMailField = By.cssSelector("[type='email']");
    private By subscribtionButton = By.cssSelector("[type='submit']");
    private By subscribtionSuccess = By.id("success-subscribe");

    public boolean isSubscriptionTextVisible(){return isElementVisible(subscribtionText);}

    public void subscribe(String subscriptionMail){
        driver.findElement(subscribtionMailField).sendKeys(subscriptionMail);
        clickButton(subscribtionButton);
    }

    public boolean isSubscribed(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(subscribtionSuccess));
        return  isElementVisible(subscribtionSuccess);
    }
}
