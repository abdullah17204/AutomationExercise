package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountDeletedPage;
import pages.HomePage;
import pages.LoginPage;

public class TestCase1 extends BaseTests{
    @Test
    public void TestCaseOne() {
        UserRegistrationData userRegistrationData = UserRegistrationData.newUser();
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible"); //3. Verify that home page is visible successfully

        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getNewUserBanner(), "New User Signup!"); //5. Verify 'New User Signup!' is visible

        loginPage.startAccountCreation(userRegistrationData);
        Assert.assertEquals(loginPage.getEnterAccountBanner(), "ENTER ACCOUNT INFORMATION"); //8. Verify that 'ENTER ACCOUNT INFORMATION' is visible

        loginPage.fillUserInfo(userRegistrationData);
        Assert.assertEquals(loginPage.getAccountCreatedBanner(), "ACCOUNT CREATED!"); //14. Verify that 'ACCOUNT CREATED!' is visible

        loginPage.clickContinueButton();
        Assert.assertEquals(homePage.getUserName(), userRegistrationData.name()); //16. Verify that 'Logged in as username' is visible

        AccountDeletedPage accountDeletedPage= homePage.clickDeleteAccountButton();
        Assert.assertEquals(accountDeletedPage.getAccountDeletedBanner(), "ACCOUNT DELETED!");//18. Verify that 'ACCOUNT DELETED!' is visible

        accountDeletedPage.clickContinueButton();
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible"); // Verify back to home Page.
    }
}
