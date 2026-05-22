package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentTest {

    public static void main(String[] args) {
        System.out.println("Starting Payment Tests (POM)...");
        try {
            testEmptyPaymentFields();
            testInvalidCardNumber();
            testValidPaymentAndOrderPlacement();
            System.out.println("All Payment Tests Passed Successfully!");
        } catch (Exception e) {
            System.out.println("Payment Test Suite Encountered Failures: " + e.getMessage());
        }
    }

    private static void setupPaymentEnv(WebDriver driver) {
        driver.get(BrowserSetup.BASE_URL + "login.html");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("localStorage.clear();");
        js.executeScript("localStorage.setItem('isLoggedIn', 'true');");
        js.executeScript("localStorage.setItem('username', 'admin');");
        js.executeScript("localStorage.setItem('cartTotal', '150.00');");
        js.executeScript("localStorage.setItem('shippingAddress', '123 Main St');");
    }

    public static void testEmptyPaymentFields() {
        WebDriver driver = BrowserSetup.startBrowser();
        PaymentPage paymentPage = new PaymentPage(driver);
        try {
            setupPaymentEnv(driver);
            paymentPage.navigateToPayment();

            paymentPage.clickPay();

            if (!paymentPage.getFormError().contains("cannot be empty")) {
                throw new RuntimeException("Empty payment fields validation failed.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testEmptyPaymentFields_Pass");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Empty Fields", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testEmptyPaymentFields_Fail");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Empty Fields", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testInvalidCardNumber() {
        WebDriver driver = BrowserSetup.startBrowser();
        PaymentPage paymentPage = new PaymentPage(driver);
        try {
            setupPaymentEnv(driver);
            paymentPage.navigateToPayment();

            paymentPage.fillPaymentDetails("John Doe", "1234", "12/26", "123");
            paymentPage.clickPay();

            if (!paymentPage.getFormError().contains("Invalid card number")) {
                throw new RuntimeException("Invalid card number validation failed.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testInvalidCardNumber_Pass");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Invalid Card Number", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testInvalidCardNumber_Fail");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Invalid Card Number", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }

    public static void testValidPaymentAndOrderPlacement() {
        WebDriver driver = BrowserSetup.startBrowser();
        PaymentPage paymentPage = new PaymentPage(driver);
        try {
            setupPaymentEnv(driver);
            paymentPage.navigateToPayment();

            paymentPage.fillPaymentDetails("John Doe", "1234567890123456", "12/26", "123");
            paymentPage.clickPay();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.urlContains("orders.html"));

            // Verification
            WebElement orderMessage = driver.findElement(By.tagName("h1"));
            if (!orderMessage.getText().contains("Order Successful!")) {
                throw new RuntimeException("Order success message not found.");
            }

            String screenshot = BrowserSetup.takeScreenshot("testValidPaymentAndOrderPlacement_Pass");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Valid Order Placement", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testValidPaymentAndOrderPlacement_Fail");
            HtmlReporter.addTestResult("Regression Testing", "Payment - Valid Order Placement", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }
}
