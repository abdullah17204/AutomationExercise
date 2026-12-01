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
    private By newUserBanner = By.cssSelector(".signup-form h2");
    private By enterAccountBanner = By.cssSelector(".text-center");
    private By signUpNameField = By.cssSelector(".signup-form input[name=name]");
    private By signUpEmailField = By.cssSelector(".signup-form input[name=email]");
    private By signUpButton = By.cssSelector(".signup-form button");
    private By radioButtonGender1 = By.id("uniform-id_gender1");
    private By radioButtonGender2 = By.id("uniform-id_gender2");
    private By passwordField = By.id("password");
    private By newsLetterButton = By.id("uniform-newsletter");
    private By optinButton = By.id("uniform-optin");

    public String getNewUserBanner(){
        return getBannerText(newUserBanner);
    }
    public String getEnterAccountBanner(){
        return getBannerText(enterAccountBanner);
    }
    public void enterNameAndEmail(String username, String email){
        enterData(signUpNameField,username);
        enterData(signUpEmailField,email);
    }
    public void clickSignUpButton(){
        clickButton(signUpButton);
    }
    public void clickNewsLetterButton(){
        clickButton(newsLetterButton);
    }
    public void clickOptinButton(){
        clickButton(optinButton);
    }
    /**
     * Choose prefered title while keeping the previously entered name and mail
     * @param Title Either Mr or Ms
     * @param password enter your password
     */
    public void fillUserInformation(String Title,String password){
        if (Title == "Mr" || Title == "mr") {
            clickButton(radioButtonGender1);
        }else if (Title == "Ms" || Title == "ms") {
            clickButton(radioButtonGender2);
        }
        enterData(passwordField,password);
    }
    /**
     * Used to enter Title, Name and Email Fields
     * @param Title Either Mr or Ms
     * @param name if you need to change the previously entered named
     * @param email if you need to change the previously entered mail
     * @param password enter your password
     */
    public void fillUserInformation(String Title,String name, String email,String password){
        fillUserInformation(Title,password);
        enterData(signUpNameField,name);
        enterData(signUpEmailField,email);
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
    private void clickButton(By buttonLocator){
        driver.findElement(buttonLocator).click();
    }
}
