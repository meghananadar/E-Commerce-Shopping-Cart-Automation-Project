package SeleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CartTest {

    public static void main(String[] args) {
        System.out.println("Starting Cart Tests (POM)...");
        try {
            testAddToCart();
            testIncreaseQuantity();
            testRemoveProduct();
            testVerifyTotalPrice();
            System.out.println("All Cart Tests Passed Successfully!");
        } catch (Exception e) {
            System.out.println("Cart Test Suite Encountered Failures: " + e.getMessage());
        }
    }

    private static void setupEnvironment(WebDriver driver) {
        driver.get(BrowserSetup.BASE_URL + "login.html");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("localStorage.clear();");
        js.executeScript("localStorage.setItem('isLoggedIn', 'true');");
        js.executeScript("localStorage.setItem('username', 'admin');");
    }

    public static void testAddToCart() throws InterruptedException {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        try {
            setupEnvironment(driver);
            homePage.navigateToHome();

            homePage.clickAddToCart(1);
            
            cartPage.navigateToCart();
            if (cartPage.getCartItems().size() != 1) {
                throw new RuntimeException("Item not found in cart page.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testAddToCart_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Add Product", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testAddToCart_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Add Product", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testIncreaseQuantity() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        try {
            setupEnvironment(driver);
            homePage.navigateToHome();

            homePage.clickAddToCart(1);
            homePage.clickAddToCart(1);

            cartPage.navigateToCart();
            
            if (!cartPage.getQuantityDisplay().equals("2")) {
                throw new RuntimeException("Quantity did not increase correctly.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testIncreaseQuantity_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Increase Quantity", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testIncreaseQuantity_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Increase Quantity", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testRemoveProduct() {
        WebDriver driver = BrowserSetup.startBrowser();
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        try {
            setupEnvironment(driver);
            homePage.navigateToHome();

            homePage.clickAddToCart(1);
            
            cartPage.navigateToCart();
            cartPage.clickRemoveButton();

            if (!cartPage.getEmptyCartMessage().contains("Your cart is empty")) {
                throw new RuntimeException("Product was not removed from cart.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testRemoveProduct_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Remove Product", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testRemoveProduct_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Remove Product", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testVerifyTotalPrice() {
        WebDriver driver = BrowserSetup.startBrowser();
        CartPage cartPage = new CartPage(driver);
        try {
            setupEnvironment(driver);
            
            JavascriptExecutor js = (JavascriptExecutor) driver;
            String mockCart = "[{\"id\":1,\"name\":\"Item 1\",\"price\":100.00,\"quantity\":2}, {\"id\":2,\"name\":\"Item 2\",\"price\":50.00,\"quantity\":1}]";
            js.executeScript("localStorage.setItem('cart', '" + mockCart + "');");
            
            cartPage.navigateToCart();

            if (!cartPage.getCartTotal().equals("$250.00")) {
                throw new RuntimeException("Total price calculated incorrectly.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testVerifyTotalPrice_Pass");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Verify Total Price", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testVerifyTotalPrice_Fail");
            HtmlReporter.addTestResult("Functional Testing", "Cart - Verify Total Price", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }
}
