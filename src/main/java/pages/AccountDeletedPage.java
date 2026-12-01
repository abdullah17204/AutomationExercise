package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDeletedPage extends BasePage {
    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }
    private By AccountDeletedBanner = By.cssSelector("[data-qa='account-deleted']");
    private By ContinueButton = By.cssSelector("[data-qa='continue-button']");

    public String getAccountDeletedBanner(){
        return getText(AccountDeletedBanner);
    }
    public HomePage clickContinueButton(){
        clickButton(ContinueButton);
        return new HomePage(driver);
    }
}
