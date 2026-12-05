package pages;

import models.UserRegistrationData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage{
    public ContactUsPage(WebDriver driver) {
        super(driver);
    }
    private By inTouchBanner = By.cssSelector(".contact-form h2");
    private By nameField = By.cssSelector("[data-qa='name']");
    private By emailField = By.cssSelector("[data-qa='email']");
    private By subjectField = By.cssSelector("[data-qa='subject']");
    private By messageField = By.cssSelector("[data-qa='message']");
    private By uploadField = By.cssSelector("[type=file]");

    public Boolean isInTouchBannerVisible(){
        return getText(inTouchBanner) == "Get In Touch";
    }

    /**
     * uses place-holder subject and message
     * @param userRegistrationData record containing user data
     */
    public void fillContactDetailsForm(UserRegistrationData userRegistrationData){
        String subject = "QA placeholder default subject";
        String message = "QA placeholder default Message";
        enterData(nameField,userRegistrationData.name());
        enterData(emailField,userRegistrationData.email());
        enterData(subjectField,subject);
        enterData(messageField,message);
    }
    public void fillUploadForm(String filePath){
        enterData(uploadField,filePath);
    }
}
