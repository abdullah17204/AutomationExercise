package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
//    private WebDriver driver;
    private By Username = By.cssSelector(".fa-user+b");
    private By DeleteAccountButton = By.cssSelector(".fa-trash-o");

    public HomePage(WebDriver driver) {
//        this.driver = driver;
        super(driver);
    }
    private By Carousel = By.id("slider-carousel");

    public LoginPage clickLoginLink(){
        clickLink("Signup / Login");
        return new LoginPage(driver);
    }
    public boolean CarouselVisible(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Carousel));
        return driver.findElement(Carousel).isDisplayed();
    }
    public String getUserName(){
        return getText(Username);
    }
    public AccountDeletedPage clickDeleteAccountButton(){
        clickButton(DeleteAccountButton);
        return new AccountDeletedPage(driver);
    }


    private void clickLink(String linkText) {
        driver.findElement(By.linkText(linkText)).click();
    }
}
