package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class TestCase10 extends BaseTests {
    @Test
    public void testCase10(){
        HomePage homePage = new HomePage(driver);
        UserRegistrationData userRegistrationData = UserRegistrationData.validUser();
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel isn't visible");

        Assert.assertTrue(homePage.footer().isSubscriptionTextVisible(), "Subscription text isn't visible");
        homePage.footer().subscribe(userRegistrationData.email());
        Assert.assertTrue(homePage.footer().isSubscribed(), "Subscription failed");
    }
}
