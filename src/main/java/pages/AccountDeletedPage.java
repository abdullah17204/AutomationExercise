package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDeletedPage extends BasePage {
    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }
    private By accountDeletedBanner = By.cssSelector("[data-qa='account-deleted']");
    private By continueButton = By.cssSelector("[data-qa='continue-button']");

    public boolean isAccountDeletedBannerVisible(){
        return isElementVisible(accountDeletedBanner);
    }
    public HomePage clickContinueButton(){
        clickButton(continueButton);
        return new HomePage(driver);
    }
}
