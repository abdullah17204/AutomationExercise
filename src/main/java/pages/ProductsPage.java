package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    private By allProductsBanner = By.cssSelector(".features_items h2.title");
    public boolean isProductsBannerDisplayed(){
        return driver.findElement(allProductsBanner).isDisplayed();
    }
}
