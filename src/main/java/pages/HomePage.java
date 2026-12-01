package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By LoginLink = By.linkText("Login");

    private LoginPage clickLoginLink(){
        clickLink(LoginLink);
        return new LoginPage(driver);
    }
    private void clickLink(By LinkTest) {
        driver.findElement(LinkTest).click();
    }
}
