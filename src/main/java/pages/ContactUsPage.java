package pages;

import models.UserRegistrationData;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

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
    private By submitButton = By.cssSelector("[data-qa='submit-button']");
    private By successMessage = By.cssSelector(".status.alert-success");
    private By homeBUtton =  By.cssSelector(".btn-success");

    public Boolean isInTouchBannerVisible(){
        return (getText(inTouchBanner).equals("Get In Touch"));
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
    public void clickSubmitButton(){
        clickButton(submitButton);
    }
    public void clickOkPopup(){
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }
    public boolean isSuccessMessageDisplayed(){
        return (getText(successMessage).equals("Success"));
    }
    public HomePage clickHomeButton(){
        clickButton(homeBUtton);
        return new HomePage(driver);
    }
}
