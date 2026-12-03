package pages;

import models.UserRegistrationData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

public class LoginPage extends BasePage {
//    private WebDriver driver;
//    private WebDriverWait wait;
    public LoginPage(WebDriver driver) {   // Constructor
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        super(driver);
    }
    private By newUserBanner = By.cssSelector(".signup-form h2");
    private By loginBanner = By.cssSelector(".login-form h2");
    private By enterAccountBanner = By.cssSelector(".text-center");
    private By signUpNameField = By.cssSelector(".signup-form input[name=name]");
    private By signUpEmailField = By.cssSelector(".signup-form input[name=email]");
    private By incorrectEmailPasswordMessage = By.cssSelector(".col-sm-4 p");
    private By loginEmailField = By.cssSelector("[data-qa='login-email']");
    private By loginPasswordField = By.cssSelector("[data-qa='login-password']");
    private By loginButton = By.cssSelector("[data-qa='login-button']");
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
    private By CreateAccountButton = By.cssSelector("[data-qa='create-account']");
    private By AccountCreatedBanner = By.cssSelector("[data-qa='account-created']");
    private By ContinueButton = By.cssSelector(".btn-primary");


    public String getNewUserBanner(){
        return getText(newUserBanner);
    }
    public String getLoginBanner(){return getText(loginBanner);}
    public String getEnterAccountBanner(){
        return getText(enterAccountBanner);
    }
    protected void enterNameAndEmail(String username, String email){
        enterData(signUpNameField,username);
        enterData(signUpEmailField,email);
    }
    public HomePage enterEmailAndPassword(String email, String password){
        enterData(loginEmailField,email);
        enterData(loginPasswordField,password);
        clickButton(loginButton);
        return new HomePage(driver);
    }
    public String getincorrectEmailPasswordMessage(){
        return getText(incorrectEmailPasswordMessage);
    }
    protected void clickSignUpButton(){
        clickButton(signUpButton);
    }
    protected void clickNewsLetterButton(){
        clickButton(newsLetterButton);
    }
    protected void clickOptInButton(){
        clickButton(optInButton);
    }
    /**
     * Choose prefered title while keeping the previously entered name and mail
     * @param Title Either Mr or Ms
     * @param password enter your password
     */
    protected void fillTitleAndPassword(String Title, String password){
        if (Objects.equals(Title, "Mr") || Objects.equals(Title, "mr")) {
            clickButton(radioButtonGender1);
        }else if (Objects.equals(Title, "Ms") || Objects.equals(Title, "ms")) {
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
    protected void fillTitleAndPassword(String Title, String name, String email, String password){
        fillTitleAndPassword(Title,password);
        enterData(signUpNameField,name);
        enterData(signUpEmailField,email);
    }

    /**
     * Enter user Birthdate
     * @param year between 1900 and 2021
     * @param month by its number (ie Jan = 1, Feb = 2, etc...)
     * @param day between 1 and 31
     */
    protected void fillBirthDate(String year, int month, String day){
        getDropDown(birthDayDropDown).selectByValue(day);
        getDropDown(birthMonthDropDown).selectByIndex((month));
        getDropDown(birthYearDropDown).selectByValue(year);
    }
    protected void fillName(String FirstName, String LastName){
        enterData(firstNameField,FirstName);
        enterData(lastNameField,LastName);
    }
    protected void fillCompanyData(String CompanyName, String CompanyAddress){
        enterData(companyNameField,CompanyName);
        enterData(addressField,CompanyAddress);
    }
    protected void selectCountry(String Country){
        getDropDown(CountryDropDown).selectByValue(Country);
    }
    protected void enterAddress(String State, String City, String ZipCode){
        enterData(Statefield,State);
        enterData(Cityfield,City);
        enterData(ZipCodefield,ZipCode);
    }
    protected void enterMobileNumber(String MobileNumber){
        enterData(MobileNumberField,MobileNumber);
    }
    protected void clickCreateAccountButton(){
        clickButton(CreateAccountButton);
    }
    public String getAccountCreatedBanner(){
        return getText(AccountCreatedBanner);
    }
    public HomePage clickContinueButton(){
        clickButton(ContinueButton);
        return new HomePage(driver);
    }

    //public methods to be called

    public void startAccountCreation (UserRegistrationData user){
        enterNameAndEmail(user.name(),user.email());
        clickSignUpButton();
    }
    public void fillUserInfo(UserRegistrationData user) {
        fillTitleAndPassword(user.title(), user.password());
        fillBirthDate(user.birthYear(), user.birthMonth(), user.birthDay());
        clickNewsLetterButton();
        clickOptInButton();
        fillName(user.firstName(), user.lastName());
        fillCompanyData(user.company(), user.address());
        selectCountry(user.country());
        enterAddress(user.state(),user.city() , user.zipcode());
        enterMobileNumber(user.mobileNumber());
        clickCreateAccountButton();
    }

}
