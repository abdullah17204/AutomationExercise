package tests;

import models.UserRegistrationData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;

public class TestCase11 extends BaseTests{
    @Test
    public void HomePageTest(){
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible");
        CartPage cartPage = homePage.clickCartPage();
        Assert.assertTrue(cartPage.footer().isSubscriptionTextVisible());
        cartPage.footer().subscribe(UserRegistrationData.validUser().email());
        Assert.assertTrue(cartPage.footer().isSubscribed(), "Subscription text is not visible");
    }
}
