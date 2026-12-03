package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestCase3 extends BaseTests{
    @Test
    public void testCaseThree(){
        UserRegistrationData userRegistrationData //All data needed for account creation
                = new UserRegistrationData("Testtest","Test@tests","Mr","Testtest123", "11"
                ,11,"2011",false,false,"Test","test",
                "Test.co","Testville","India","Tests","NTC","11111","0123456789");

        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible"); //3. Verify that home page is visible successfully

        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getLoginBanner(),"Login to your account"); //5. Verify 'Login to your account' is visible

        loginPage.enterEmailAndPassword(userRegistrationData.email()+System.currentTimeMillis(),
                userRegistrationData.password()+System.currentTimeMillis());
        Assert.assertEquals(loginPage.getincorrectEmailPasswordMessage(),
                "Your email or password is incorrect!"); //8. Verify error 'Your email or password is incorrect!' is visible
    }
}
