package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage extends BasePage{
    private By testCasebanner = By.cssSelector(".text-center");
    public TestCasesPage(WebDriver driver) {
        super(driver);
    }
    public boolean isTestCasesPageDisplayed(){
        return getText(testCasebanner).equalsIgnoreCase("test Cases");
    }
}
