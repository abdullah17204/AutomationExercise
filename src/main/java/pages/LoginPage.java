package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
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
    private By newsLetterButton = By.cssSelector("label[for=newsletter]");
    private By optInButton = By.cssSelector("label[for=optin]");
    private By birthDayDropDown = By.id("days");
    private By birthMonthDropDown = By.id("months");
    private By birthYearDropDown = By.id("years");
    private By firstNameField = By.id("first_name");
    private By lastNameField = By.id("last_name");
    private By companyNameField = By.id("company");
    private By addressField = By.id("address1");
    private By CountryDropDown = By.id("country");
    private By Statefield = By.id("state");
    private By Cityfield = By.id("city");
    private By ZipCodefield = By.id("zipcode");
    private By MobileNumberField = By.id("mobile_number");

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
    public void clickOptInButton(){
        clickButton(optInButton);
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

    /**
     * Enter user Birthdate
     * @param year between 1900 and 2021
     * @param month by its number (ie Jan = 1, Feb = 2, etc...)
     * @param day between 1 and 31
     */
    public void fillBirthDate(String year, int month, String day){
        getDropDown(birthDayDropDown).selectByValue(day);
        getDropDown(birthMonthDropDown).selectByIndex((month));
        getDropDown(birthYearDropDown).selectByValue(year);
    }
    public void fillName(String FirstName, String LastName){
        enterData(firstNameField,FirstName);
        enterData(lastNameField,LastName);
    }
    public void fillCompanyData(String CompanyName, String CompanyAddress){
        enterData(companyNameField,CompanyName);
        enterData(addressField,CompanyAddress);
    }
    public void selectCountry(String Country){
        getDropDown(CountryDropDown).selectByValue(Country);
    }
    public void enterAddress(String State, String City, String ZipCode){
        enterData(Statefield,State);
        enterData(Cityfield,City);
        enterData(ZipCodefield,ZipCode);
    }
    public void enterMobileNumber(String MobileNumber){
        enterData(MobileNumberField,MobileNumber);
    }

    //helper methods
    private String getBannerText(By bannerLocator){
        scrollIntoView(waitForElement(bannerLocator));
        return driver.findElement(bannerLocator).getText();
    }
    private void enterData(By inputFieldLocator , String inputValue){
        scrollIntoView(waitForElement(inputFieldLocator));
        driver.findElement(inputFieldLocator).sendKeys(inputValue);
    }
    private void clickButton(By buttonLocator){
        scrollIntoView(waitForElement(buttonLocator));
        driver.findElement(buttonLocator).click();
    }
    private Select getDropDown(By dropDownLocator){
        var webElement = waitForElement(dropDownLocator);
        scrollIntoView(webElement);
        return new Select(webElement);
    }
    private void scrollIntoView(WebElement webElement){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", webElement);
    }
    private WebElement waitForElement(By locator){
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
}
