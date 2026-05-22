package SeleniumScripts;

import java.awt.Desktop;
import java.io.File;

public class RunAllTests {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   E-COMMERCE AUTOMATION TEST SUITE");
        System.out.println("=========================================");

        HtmlReporter.initializeReport();

        try {
            LoginTest.main(args);
            SearchTest.main(args);
            CartTest.main(args);
            CheckoutTest.main(args);
            PaymentTest.main(args);

            System.out.println("=========================================");
            System.out.println("   ALL TEST SUITES EXECUTED");
            System.out.println("=========================================");
            
            String reportPath = HtmlReporter.generateReport();
            
            // Send email notification
            EmailSender.sendReport(reportPath);
        } catch (Exception e) {
            System.out.println("Test Execution Stopped: " + e.getMessage());
        } finally {
            
            // Automatically open the report in the default browser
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
}
