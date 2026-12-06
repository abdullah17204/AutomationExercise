package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    private By allProductsBanner = By.cssSelector(".features_items h2.title");
    private By viewProduct = By.cssSelector("a[href='/product_details/1']");

    public boolean isProductsBannerDisplayed(){
        return driver.findElement(allProductsBanner).isDisplayed();
    }
    public ProductDetail1Page clickviewProduct (){
        clickButton(viewProduct);
        return new ProductDetail1Page(driver);
    }
}
