package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetail1Page;
import pages.ProductsPage;

import java.util.List;

public class TestCase9 extends BaseTests{
    @Test
    public void testCase8(){
        String searchKeyword = "T shirt";
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProductsLink();
        Assert.assertEquals(productsPage.getProductsBanner(),"ALL PRODUCTS");
        productsPage.searchProduct(searchKeyword);
        Assert.assertEquals(productsPage.getProductsBanner(),"SEARCHED PRODUCTS");
        Assert.assertTrue(productsPage.areSearchResultsVisible(),"No results found for" +  searchKeyword );
        List<String> productNames = productsPage.getSearchResultProductNames();
        for (String name : productNames){
            Assert.assertTrue(name.toLowerCase().contains(searchKeyword.toLowerCase()),"Searched product "+name+" not found");
        }

    }
}
