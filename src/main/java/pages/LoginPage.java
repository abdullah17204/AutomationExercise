package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    public LoginPage(WebDriver driver) {this.driver = driver;}
    private By NewUserBanner = By.cssSelector(".signup-form h2");

    public String getNewUserBanner(){
        return driver.findElement(NewUserBanner).getText();
    }

    }

