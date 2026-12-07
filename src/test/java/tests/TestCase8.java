package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetail1Page;
import pages.ProductsPage;

public class TestCase8 extends BaseTests{
    @Test
    public void testCase8(){
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProductsLink();
        Assert.assertEquals(productsPage.getProductsBanner(),"ALL PRODUCTS");
        ProductDetail1Page productDetail1Page = productsPage.clickviewProduct();
        Assert.assertTrue(productDetail1Page.areProductDetailsVisible(),
                "One or more product details (name, category, price, availability, condition, brand) are not visible.");
    }
}
