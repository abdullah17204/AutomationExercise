package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
        private By allProductsBanner = By.cssSelector(".features_items h2.title");
    private By viewProduct = By.cssSelector("a[href='/product_details/1']");
    private By searchField = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By productCards = By.cssSelector(".features_items .product-image-wrapper");
    private By productNames = By.cssSelector(".features_items .productinfo > p");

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
    // 1. Confirms at least 1 product card rendered and every card is visible on screen
    public boolean areSearchResultsVisible() {
        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productCards)
        );
        return !cards.isEmpty() && cards.stream().allMatch(WebElement::isDisplayed);
    }

    // 2. Extracts the text title of every returned product so the test can verify relevance
    public List<String> getSearchResultProductNames() {
        List<WebElement> nameElements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames)
        );
        return nameElements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
