package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import models.UserRegistrationData;

public class TestCase5 extends BaseTests{
    @Test
    public void TestCase5(){
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(),"Carousel is not visible"); //3. Verify that home page is visible successfully

        LoginPage loginPage = homePage.clickLoginLink();
        loginPage
    }
}
