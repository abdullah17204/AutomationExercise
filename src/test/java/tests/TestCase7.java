package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TestCasesPage;

public class TestCase7 extends BaseTests{
    @Test
    public void testCase7(){
        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = homePage.clickCasesLink();
        Assert.assertTrue(testCasesPage.isTestCasesPageDisplayed());
    }
}
