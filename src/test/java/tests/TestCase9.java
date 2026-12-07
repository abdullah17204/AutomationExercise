package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetail1Page;
import pages.ProductsPage;

public class TestCase9 extends BaseTests{
    @Test
    public void testCase8(){
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProductsLink();
        Assert.assertEquals(productsPage.getProductsBanner(),"ALL PRODUCTS");
        productsPage.searchProduct("shirt");
        Assert.assertEquals(productsPage.getProductsBanner(),"SEARCHED PRODUCTS");

    }
}
