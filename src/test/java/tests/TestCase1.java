package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestCase1 extends BaseTests{
    @Test
    public void TestCase1(){
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.CarouselVisible(), "Carousel is not visible");
        LoginPage loginPage = homePage.clickLoginLink();
        Assert.assertEquals(loginPage.getNewUserBanner(),"New User Signup!");
        loginPage.enterNameAndEmail("JohnDoe","john@doe.com5");  //TODO: Implement data providers!
        loginPage.clickSignUpButton();
        Assert.assertEquals(loginPage.getEnterAccountBanner(),"ENTER ACCOUNT INFORMATION");
        loginPage.fillUserInformation("Mr","SuperSecretPassword!");
        loginPage.clickNewsLetterButton();
        loginPage.clickOptInButton();
        loginPage.fillBirthDate("2004","February","17");

    }
}
