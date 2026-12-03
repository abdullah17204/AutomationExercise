package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestCase4 extends BaseTests{
    @Test
    public void testCaseTwo(){
        UserRegistrationData userRegistrationData //All data needed for account creation
                = new UserRegistrationData("Testtest","Test@tests","Mr","Testtest123", "11"
                ,11,"2011",false,false,"Test","test",
                "Test.co","Testville","India","Tests","NTC","11111","0123456789");

        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible"); //3. Verify that home page is visible successfully

        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getLoginBanner(),"Login to your account"); //5. Verify 'Login to your account' is visible

        loginPage.enterEmailAndPassword(userRegistrationData.email(), userRegistrationData.password());
        Assert.assertEquals(homePage.getUserName(),userRegistrationData.name()); //8. Verify that 'Logged in as username' is visible

        homePage.clickLogoutLink();
        Assert.assertEquals(loginPage.getLoginBanner(),"Login to your account"); //10. Verify that user is navigated to login page
    }
}
