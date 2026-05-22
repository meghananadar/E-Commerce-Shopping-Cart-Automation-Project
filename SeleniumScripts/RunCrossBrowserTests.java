package SeleniumScripts;

import java.awt.Desktop;
import java.io.File;

public class RunCrossBrowserTests {
    public static void main(String[] args) {
        String[] browsers = {"chrome", "edge", "firefox"};
        
        System.out.println("=========================================");
        System.out.println("   CROSS-BROWSER AUTOMATION TEST SUITE");
        System.out.println("=========================================");

        HtmlReporter.initializeReport();

        for (String browser : browsers) {
            System.out.println("\n>>> RUNNING TEST SUITE ON: " + browser.toUpperCase() + " <<<");
            
            // Set browser to current iteration
            BrowserSetup.setProperty("browser", browser);
            BrowserSetup.setProperty("headless", "true"); // Force headless for cleaner cross-browser runs

            try {
                LoginTest.main(args);
                SearchTest.main(args);
                CartTest.main(args);
                CheckoutTest.main(args);
                PaymentTest.main(args);
            } catch (Exception e) {
                System.out.println("Test Execution Stopped for " + browser + ": " + e.getMessage());
            }
        }

        System.out.println("=========================================");
        System.out.println("   ALL CROSS-BROWSER SUITES EXECUTED");
        System.out.println("=========================================");
        
        String reportPath = HtmlReporter.generateReport();
        EmailSender.sendReport(reportPath);

        // Automatically open the report
        try {
            File htmlFile = new File("test-report.html");
            if (htmlFile.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(htmlFile.toURI());
            }
        } catch (Exception e) {
            System.out.println("Could not open the browser automatically: " + e.getMessage());
        }
    }
}
