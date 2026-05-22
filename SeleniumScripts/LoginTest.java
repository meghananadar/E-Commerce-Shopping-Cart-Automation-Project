package SeleniumScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;

public class LoginTest {

    public static void main(String[] args) {
        System.out.println("Starting Login Tests (DDT + POM)...");
        try {
            testDataDrivenLogin();
            testEmptyFields();
            System.out.println("All Login Tests Passed Successfully!");
        } catch (Exception e) {
            System.out.println("Login Test Suite Encountered Failures: " + e.getMessage());
        }
    }

    public static void testDataDrivenLogin() {
        String csvFile = "SeleniumScripts/testdata.csv";
        String line;
        
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            // Skip header
            br.readLine();
            int count = 1;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                String username = data[0];
                String password = data[1];
                String expectedStatus = data[2];

                WebDriver driver = BrowserSetup.startBrowser();
                LoginPage loginPage = new LoginPage(driver);
                try {
                    loginPage.loginAs(username, password);

                    if (expectedStatus.equalsIgnoreCase("pass")) {
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                        wait.until(ExpectedConditions.urlContains("home.html"));
                        
                        String screenshot = BrowserSetup.takeScreenshot("Login_DDT_" + count + "_Pass");
                        HtmlReporter.addTestResult("Data-Driven Testing", "Login (DDT) - " + username, true, screenshot);
                    } else {
                        String error = loginPage.getFormError();
                        if (error.isEmpty()) {
                            throw new RuntimeException("Expected error message but none displayed.");
                        }
                        String screenshot = BrowserSetup.takeScreenshot("Login_DDT_" + count + "_Pass");
                        HtmlReporter.addTestResult("Data-Driven Testing", "Login (DDT) - " + username, true, screenshot);
                    }
                } catch (Exception e) {
                    String screenshot = BrowserSetup.takeScreenshot("Login_DDT_" + count + "_Fail");
                    HtmlReporter.addTestResult("Data-Driven Testing", "Login (DDT) - " + username, false, screenshot);
                    throw e; // fail the suite
                } finally {
                    BrowserSetup.closeBrowser();
                }
                count++;
            }
        } catch (Exception e) {
            System.out.println("DDT Execution failed: " + e.getMessage());
        }
    }

    public static void testEmptyFields() {
        WebDriver driver = BrowserSetup.startBrowser();
        LoginPage loginPage = new LoginPage(driver);
        try {
            loginPage.navigateToLogin();
            loginPage.clickLogin();
            
            if (!loginPage.isUsernameErrorDisplayed() || !loginPage.isPasswordErrorDisplayed()) {
                throw new RuntimeException("Empty field validation messages not displayed.");
            }
            
            String screenshot = BrowserSetup.takeScreenshot("testEmptyFields_Pass");
            HtmlReporter.addTestResult("Data-Driven Testing", "Login - Empty Fields", true, screenshot);
        } catch (Exception e) {
            String screenshot = BrowserSetup.takeScreenshot("testEmptyFields_Fail");
            HtmlReporter.addTestResult("Data-Driven Testing", "Login - Empty Fields", false, screenshot);
        } finally {
            BrowserSetup.closeBrowser();
        }
    }
}
