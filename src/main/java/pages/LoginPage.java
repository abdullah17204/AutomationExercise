package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    public LoginPage(WebDriver driver) {this.driver = driver;}
    private By NewUserBanner = By.cssSelector(".signup-form h2");
    private By EnterAccountBanner = By.cssSelector(".text-center");
    private By SignUpNameField = By.cssSelector(".signup-form input[name=name]");
    private By SignUpEmailField = By.cssSelector(".signup-form input[name=email]");
    private By SignUpButton = By.cssSelector(".signup-form button");

    public String getNewUserBanner(){
        return driver.findElement(NewUserBanner).getText();
    }
    public String getEnterAccountBanner(){
        return driver.findElement(EnterAccountBanner).getText();
    }
    public void enterNameAndEmail(String username, String email){
        driver.findElement(SignUpNameField).sendKeys(username);
        driver.findElement(SignUpEmailField).sendKeys(email);
    }
    public void clickSignUpButton(){
        driver.findElement(SignUpButton).click();
    }
}

