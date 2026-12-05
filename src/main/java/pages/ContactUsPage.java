package pages;

import models.UserRegistrationData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage{
    public ContactUsPage(WebDriver driver) {
        super(driver);
    }
    private By getInTouchBanner = By.cssSelector(".contact-form h2");
    private By nameField = By.cssSelector("[data-qa='name']");
    private By emailField = By.cssSelector("[data-qa='email']");
    private By subjectField = By.cssSelector("[data-qa='subject']");
    private By messageField = By.cssSelector("[data-qa='message']");

    public String getInTouchBannerText(){
        return getText(getInTouchBanner);
    }

    /**
     * uses place-holder subject and message
     * @param userRegistrationData
     */
    public void fillContactDetailsForm(UserRegistrationData userRegistrationData){
        String subject = "QA placeholder default subject";
        String message = "QA placeholder default Message";
        enterData(nameField,userRegistrationData.name());
        enterData(emailField,userRegistrationData.email());
        enterData(subjectField,subject);
        enterData(messageField,message);
    }
}
