package SeleniumScripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutTest {

    public static void main(String[] args) {
        System.out.println("Starting Checkout Tests (POM)...");
        try {
            testEmptyAddress();
            testInvalidPhoneNumber();
            testSuccessfulCheckoutNavigation();
            System.out.println("All Checkout Tests Passed Successfully!");
        } catch (Exception e) {
            System.out.println("Checkout Test Suite Encountered Failures: " + e.getMessage());
        }
    }

    private static void setupCheckoutEnv(WebDriver driver) {
        driver.get(BrowserSetup.BASE_URL + "login.html");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("localStorage.clear();");
        js.executeScript("localStorage.setItem('isLoggedIn', 'true');");
        js.executeScript("localStorage.setItem('username', 'admin');");
        js.executeScript("localStorage.setItem('cartTotal', '150.00');");
    }

    public static void testEmptyAddress() {
        WebDriver driver = BrowserSetup.startBrowser();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        try {
            setupCheckoutEnv(driver);
            checkoutPage.navigateToCheckout();

            checkoutPage.enterPhone("1234567890");
            checkoutPage.clickContinue();

            if (!checkoutPage.getFormError().contains("Address cannot be empty")) {
                throw new RuntimeException("Empty address validation failed.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testEmptyAddress_Pass");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Empty Address", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testEmptyAddress_Fail");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Empty Address", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testInvalidPhoneNumber() {
        WebDriver driver = BrowserSetup.startBrowser();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        try {
            setupCheckoutEnv(driver);
            checkoutPage.navigateToCheckout();

            checkoutPage.enterAddress("123 Main St");
            checkoutPage.enterPhone("12345");
            checkoutPage.clickContinue();

            if (!checkoutPage.getFormError().contains("valid 10-digit phone number")) {
                throw new RuntimeException("Invalid phone number validation failed.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testInvalidPhoneNumber_Pass");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Invalid Phone Number", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testInvalidPhoneNumber_Fail");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Invalid Phone Number", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testSuccessfulCheckoutNavigation() {
        WebDriver driver = BrowserSetup.startBrowser();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        try {
            setupCheckoutEnv(driver);
            checkoutPage.navigateToCheckout();

            checkoutPage.enterAddress("123 Main St, Tech City");
            checkoutPage.enterPhone("1234567890");
            checkoutPage.clickContinue();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.urlContains("payment.html"));

            String screenshot = BrowserSetup.takeScreenshot("testSuccessfulCheckoutNavigation_Pass");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Successful Navigation", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testSuccessfulCheckoutNavigation_Fail");
            HtmlReporter.addTestResult("UI Automation", "Checkout - Successful Navigation", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }
}
