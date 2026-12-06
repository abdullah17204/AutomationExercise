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
        clickButton(signupLink);
        return new LoginPage(driver);
    }
    public ContactUsPage clickContactUsLink(){
        clickButton(contactUsLink);
        return new ContactUsPage(driver);
    }
    public ProductsPage clickProductsLink(){
        clickButton(productsLink);
        return new ProductsPage(driver);
    }
    public TestCasesPage clickCasesLink(){
        clickButton(testCasesLink);
        return new TestCasesPage(driver);
    }
    public LoginPage clickLogoutLink(){
        clickButton(logOutLink);
        return new LoginPage(driver);
    }
    public boolean isCarouselVisible(){
        return  isElementVisible(Carousel);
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
