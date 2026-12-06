package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetail1Page extends ProductsPage {
    public ProductDetail1Page(WebDriver driver) {
        super(driver);
    }
    private By productName = By.cssSelector(".product-information > h2");
    private By category = By.cssSelector(".product-information > p:nth-of-type(1)");
    private By price = By.cssSelector(".product-information > span > span");
    private By availability = By.xpath("//div[@class='product-information']//p[b[contains(text(),'Availability')]]");
    private By condition = By.xpath("//div[@class='product-information']//p[b[contains(text(),'Condition')]]");
    private By brand = By.xpath("//div[@class='product-information']//p[b[contains(text(),'Brand')]]");

    public boolean areProductDetailsVisible() {
        return isElementVisible(productName)
                && isElementVisible(category)
                && isElementVisible(price)
                && isElementVisible(availability)
                && isElementVisible(condition)
                && isElementVisible(brand);
    }
}
