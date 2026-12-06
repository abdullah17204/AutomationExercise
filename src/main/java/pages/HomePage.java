package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {
//    private WebDriver driver;
    private By Username = By.cssSelector(".fa-user+b");
    private By DeleteAccountButton = By.cssSelector(".fa-trash-o");
//    private By logoutButton = By.linkText("Logout");
    private By productsLink = By.cssSelector("a[href='/products']");
    private By signupLink = By.cssSelector("a[href='/login']");
    private By logOutLink = By.cssSelector("a[href='/logout']");
    private By testCasesLink = By.cssSelector("a[href='/test_cases']");
    private By contactUsLink = By.cssSelector("a[href='/contact_us']");

    public HomePage(WebDriver driver) {
//        this.driver = driver;
        super(driver);
    }
    private By Carousel = By.id("slider-carousel");

    public LoginPage clickLoginLink(){
        waitForElement(signupLink);
        driver.findElement(signupLink).click();
        return new LoginPage(driver);
    }
    public ContactUsPage clickContactUsLink(){
        waitForElement(contactUsLink);
        driver.findElement(contactUsLink).click();
        return new ContactUsPage(driver);
    }
    public ProductsPage clickProductsLink(){
        waitForElement(productsLink);
        driver.findElement(productsLink).click();
        return new ProductsPage(driver);
    }
    public TestCasesPage clickCasesLink(){
        waitForElement(testCasesLink);
        driver.findElement(testCasesLink).click();
        return new TestCasesPage(driver);
    }
    public LoginPage clickLogoutLink(){
        waitForElement(logOutLink);
        driver.findElement(logOutLink).click();
        return new LoginPage(driver);
    }
    public boolean isCarouselVisible(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Carousel));
        return driver.findElement(Carousel).isDisplayed();
    }
    public String getUserName(){
        return getText(Username);
    }
    public AccountDeletedPage clickDeleteAccountButton(){
        clickButton(DeleteAccountButton);
        return new AccountDeletedPage(driver);
    }


//    private void clickLink(String linkText) {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(linkText)));
//        driver.findElement(By.partialLinkText(linkText)).click();
//    }
}
