package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountDeletedPage;
import pages.HomePage;
import pages.LoginPage;

public class TestCase1 extends BaseTests{
    @Test
    public void TestCase1() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.CarouselVisible(), "Carousel is not visible");
        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getNewUserBanner(), "New User Signup!");
        loginPage.enterNameAndEmail("JohnDoe", "john@doe"+System.currentTimeMillis());  //TODO: Implement data providers!
        loginPage.clickSignUpButton();
        Assert.assertEquals(loginPage.getEnterAccountBanner(), "ENTER ACCOUNT INFORMATION");
        loginPage.fillUserInformation("Mr", "SuperSecretPassword!");
        loginPage.fillBirthDate("2000", 9, "29");
        loginPage.clickNewsLetterButton();
        loginPage.clickOptInButton();
        loginPage.fillName("John", "Doe");
        loginPage.fillCompanyData("JohnDoe.CO", "London,3rd floor");
        loginPage.selectCountry("United States");
        loginPage.enterAddress("New York", "NYC", "88888");
        loginPage.enterMobileNumber("0123456789");
        loginPage.clickCreateAccountButton();
        Assert.assertEquals(loginPage.getAccountCreatedBanner(), "ACCOUNT CREATED!");
        loginPage.clickContinueButton();
        Assert.assertEquals(homePage.getUserName(), "JohnDoe");
        AccountDeletedPage accountDeletedPage= homePage.clickDeleteAccountButton();
        Assert.assertEquals(accountDeletedPage.getAccountDeletedBanner(), "ACCOUNT DELETED!");
        accountDeletedPage.clickContinueButton();
        Assert.assertTrue(homePage.CarouselVisible(), "Carousel is not visible");
    }
}
