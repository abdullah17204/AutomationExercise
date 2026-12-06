package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

public class TestCase8 extends BaseTests{
    @Test
    public void testCase8(){
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProductsLink();
        Assert.assertTrue(productsPage.isProductsBannerDisplayed());
    }
}
