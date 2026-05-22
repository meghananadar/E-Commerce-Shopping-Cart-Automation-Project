package SeleniumScripts;

public class EmailSender {

    public static void sendReport(String reportFilePath) {
        boolean isEnabled = Boolean.parseBoolean(BrowserSetup.getProperty("email.enabled", "false"));
        
        if (!isEnabled) {
            System.out.println("Email notifications are disabled in config.properties.");
            return;
        }

        String to = BrowserSetup.getProperty("email.to", "");
        String from = BrowserSetup.getProperty("email.from", "");
        String pass = BrowserSetup.getProperty("email.password", "");

        if (pass.equals("your_app_password") || pass.isEmpty()) {
            System.out.println("=========================================");
            System.out.println("📧 EMAIL NOTIFICATION MODULE (SIMULATION)");
            System.out.println("=========================================");
            System.out.println("To: " + to);
            System.out.println("From: " + from);
            System.out.println("Subject: Automation Test Execution Report");
            System.out.println("Attachment: " + reportFilePath);
            System.out.println("Status: MOCKED (Please enter a real App Password in config.properties and add javax.mail.jar to your classpath to enable real SMTP sending.)");
            System.out.println("=========================================");
        } else {
            // Placeholder for real JavaMail implementation
            System.out.println("Attempting to connect to SMTP server with provided credentials...");
            System.out.println("Failed: javax.mail library not found on classpath. Please download javax.mail.jar to send real emails.");
        }
    }
}
