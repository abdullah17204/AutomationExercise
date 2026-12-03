package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import models.UserRegistrationData;

public class TestCase5 extends BaseTests{
    @Test
    public void TestCase5(){
        UserRegistrationData userRegistrationData = UserRegistrationData.validUser();
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(),"Carousel is not visible"); //3. Verify that home page is visible successfully

        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getNewUserBanner(),"New User Signup!"); //5. Verify 'New User Signup!' is visible

        loginPage.enterNameAndEmail(userRegistrationData.name(),  userRegistrationData.email());
        loginPage.clickSignUpButton();
        Assert.assertEquals(loginPage.getErrorMessage(),"Email Address already exist!"); //8. Verify error 'Email Address already exist!' is visible
    }
}
