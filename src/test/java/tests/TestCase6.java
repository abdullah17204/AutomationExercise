package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class TestCase6 extends BaseTests {
    @Test
    public void testCase6()
    {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible());
        ContactUsPage contactUsPage = homePage.clickContactUsLink();
        Assert.assertTrue(contactUsPage.isInTouchBannerVisible());
        contactUsPage.fillContactDetailsForm(UserRegistrationData.validUser());
        contactUsPage.fillUploadForm("C:\\Users\\abdul\\IdeaProjects\\AutomationExercise\\Screenshot 2026-12-05 131946.png");
        contactUsPage.clickSubmitButton();
        contactUsPage.clickOkPopup();
        Assert.assertTrue(contactUsPage.isSuccessMessageDisplayed());
        contactUsPage.clickHomeButton();
        Assert.assertTrue(homePage.isCarouselVisible());
    }
}
