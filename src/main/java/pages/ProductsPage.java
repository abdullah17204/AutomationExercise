package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
        private By allProductsBanner = By.cssSelector(".features_items h2.title");
    private By viewProduct = By.cssSelector("a[href='/product_details/1']");
    private By searchField = By.id("search_product");
    private By searchButton = By.id("submit_search");

    public String getProductsBanner(){
        return getText(allProductsBanner);
    }
    public ProductDetail1Page clickviewProduct (){
        clickButton(viewProduct);
        return new ProductDetail1Page(driver);
    }
    public void searchProduct(String productName){
        driver.findElement(searchField).sendKeys(productName);
        clickButton(searchButton);
    }
}
