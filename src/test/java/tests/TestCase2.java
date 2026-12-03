package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class TestCase2 extends BaseTests{
    @Test
    public void testCaseTwo(){
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isCarouselVisible(), "Carousel is not visible"); //
    }
}
