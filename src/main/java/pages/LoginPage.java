package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;
    public LoginPage(WebDriver driver) {   // Constructor
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By NewUserBanner = By.cssSelector(".signup-form h2");
    private By EnterAccountBanner = By.cssSelector(".text-center");
    private By SignUpNameField = By.cssSelector(".signup-form input[name=name]");
    private By SignUpEmailField = By.cssSelector(".signup-form input[name=email]");
    private By SignUpButton = By.cssSelector(".signup-form button");

    public String getNewUserBanner(){
        return getBannerText(NewUserBanner);
    }
    public String getEnterAccountBanner(){
        return getBannerText(EnterAccountBanner);
    }
    public void enterNameAndEmail(String username, String email){
        enterData(SignUpNameField,username);
        enterData(SignUpEmailField,email);
    }
    public void clickSignUpButton(){
        driver.findElement(SignUpButton).click();
    }

    //helper methods
    private String getBannerText(By bannerLocator){
        wait.until(ExpectedConditions.presenceOfElementLocated(bannerLocator));
        return driver.findElement(bannerLocator).getText();
    }

    private void enterData(By inputFieldLocator , String inputValue){
        wait.until(ExpectedConditions.visibilityOfElementLocated(inputFieldLocator));
        driver.findElement(inputFieldLocator).sendKeys(inputValue);
    }
}
