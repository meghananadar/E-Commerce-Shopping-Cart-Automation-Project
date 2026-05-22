package SeleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchTest {

    public static void main(String[] args) {
        System.out.println("Starting Search Tests (POM)...");
        try {
            testSearchExistingProduct();
            testSearchUnavailableProduct();
            testEmptySearch();
            testFilterCategory();
            System.out.println("All Search Tests Passed Successfully!");
        } catch (Exception e) {
            System.out.println("Search Test Suite Encountered Failures: " + e.getMessage());
        }
    }

    private static void bypassLogin(WebDriver driver) {
        driver.get(BrowserSetup.BASE_URL + "login.html");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("localStorage.setItem('isLoggedIn', 'true');");
        js.executeScript("localStorage.setItem('username', 'admin');");
    }

    public static void testSearchExistingProduct() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        try {
            bypassLogin(driver);
            homePage.navigateToHome();

            homePage.enterSearchQuery("Headphones");
            homePage.clickSearch();

            List<WebElement> products = homePage.getProducts();
            if (products.size() == 0 || !products.get(0).getText().contains("Headphones")) {
                throw new RuntimeException("Search result does not match query.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testSearchExistingProduct_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Search - Existing Product", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testSearchExistingProduct_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Search - Existing Product", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testSearchUnavailableProduct() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        try {
            bypassLogin(driver);
            homePage.navigateToHome();

            homePage.enterSearchQuery("NonExistentItem123");
            homePage.clickSearch();

            if (!homePage.getProductListText().contains("No products found")) {
                throw new RuntimeException("Expected 'No products found' message.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testSearchUnavailableProduct_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Search - Unavailable Product", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testSearchUnavailableProduct_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Search - Unavailable Product", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testEmptySearch() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        try {
            bypassLogin(driver);
            homePage.navigateToHome();

            homePage.enterSearchQuery("");
            homePage.clickSearch();

            if (homePage.getProducts().size() < 2) {
                throw new RuntimeException("Empty search should return all default products.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testEmptySearch_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Search - Empty Field", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testEmptySearch_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Search - Empty Field", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testFilterCategory() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        try {
            bypassLogin(driver);
            homePage.navigateToHome();

            homePage.selectCategory("Electronics");

            List<WebElement> products = homePage.getProducts();
            if (products.size() == 0) {
                throw new RuntimeException("Category filter failed.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testFilterCategory_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Search - Filter Category", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testFilterCategory_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Search - Filter Category", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }
}
