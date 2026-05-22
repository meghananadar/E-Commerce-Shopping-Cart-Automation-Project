package SeleniumScripts;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class HtmlReporter {
    private static int totalPassed = 0;
    private static int totalFailed = 0;
    private static StringBuilder rows = new StringBuilder();
    private static final String REPORT_FILE = "test-report.html";

    public static void initializeReport() {
        System.out.println("Initializing HTML Report...");
        totalPassed = 0;
        totalFailed = 0;
        rows.setLength(0);
    }

    public static void addTestResult(String testingType, String testName, boolean isPassed, String screenshotPath) {
        if (isPassed) {
            totalPassed++;
        } else {
            totalFailed++;
        }

        String statusHtml = isPassed 
            ? "<span style='color: green; font-weight: bold;'>PASS</span>" 
            : "<span style='color: red; font-weight: bold;'>FAIL</span>";

        String imageHtml = (screenshotPath != null && !screenshotPath.isEmpty()) 
            ? "<a href='file:///" + screenshotPath.replace("\\", "/") + "' target='_blank'><img src='file:///" + screenshotPath.replace("\\", "/") + "' height='100' style='border: 1px solid #ccc; border-radius: 4px;'/></a>" 
            : "No Screenshot";

        String browserName = BrowserSetup.getProperty("browser", "chrome").toUpperCase();

        rows.append("<tr>")
            .append("<td style='padding: 12px; border: 1px solid #ddd;'>").append(testingType).append("</td>")
            .append("<td style='padding: 12px; border: 1px solid #ddd;'>").append(browserName).append("</td>")
            .append("<td style='padding: 12px; border: 1px solid #ddd;'>").append(testName).append("</td>")
            .append("<td style='padding: 12px; border: 1px solid #ddd; text-align: center;'>").append(statusHtml).append("</td>")
            .append("<td style='padding: 12px; border: 1px solid #ddd; text-align: center;'>").append(imageHtml).append("</td>")
            .append("</tr>\n");
    }

    public static String generateReport() {
        String htmlTemplate = "<!DOCTYPE html>\n" +
            "<html lang='en'>\n" +
            "<head>\n" +
            "    <meta charset='UTF-8'>\n" +
            "    <title>Automation Test Report</title>\n" +
            "    <style>\n" +
            "        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 20px; background-color: #f4f7f6; color: #333; }\n" +
            "        .container { max-width: 1200px; margin: 0 auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }\n" +
            "        h1 { text-align: center; color: #4F46E5; }\n" +
            "        .summary { display: flex; justify-content: space-around; margin: 20px 0; padding: 20px; background: #eef2ff; border-radius: 8px; }\n" +
            "        .summary div { text-align: center; font-size: 1.2rem; font-weight: bold; }\n" +
            "        table { width: 100%; border-collapse: collapse; margin-top: 20px; }\n" +
            "        th { background-color: #4F46E5; color: white; padding: 15px; text-align: left; border: 1px solid #ddd; }\n" +
            "        tr:nth-child(even) { background-color: #f9fafb; }\n" +
            "        tr:hover { background-color: #f3f4f6; }\n" +
            "    </style>\n" +
            "</head>\n" +
            "<body>\n" +
            "    <div class='container'>\n" +
            "        <h1>Automation Test Report</h1>\n" +
            "        <div class='summary'>\n" +
            "            <div>Total Tests: <span style='color: #4F46E5;'>" + (totalPassed + totalFailed) + "</span></div>\n" +
            "            <div>Passed: <span style='color: green;'>" + totalPassed + "</span></div>\n" +
            "            <div>Failed: <span style='color: red;'>" + totalFailed + "</span></div>\n" +
            "        </div>\n" +
            "        <div style='text-align: center; margin-bottom: 20px; font-size: 1.1rem; color: #4F46E5; font-weight: 500;'>\n" +
            "            <strong>Testing Types Performed:</strong> Data-Driven Testing (DDT) | Cross-Browser Testing | UI Automation | Functional Testing | Regression Testing\n" +
            "        </div>\n" +
            "        <table>\n" +
            "            <thead>\n" +
            "                <tr>\n" +
            "                    <th>Testing Type</th>\n" +
            "                    <th>Browser</th>\n" +
            "                    <th>Test Scenario</th>\n" +
            "                    <th style='text-align: center;'>Status</th>\n" +
            "                    <th style='text-align: center;'>Screenshot</th>\n" +
            "                </tr>\n" +
            "            </thead>\n" +
            "            <tbody>\n" +
            "                " + rows.toString() + "\n" +
            "            </tbody>\n" +
            "        </table>\n" +
            "    </div>\n" +
            "</body>\n" +
            "</html>";

        try {
            File file = new File(REPORT_FILE);
            FileWriter writer = new FileWriter(file);
            writer.write(htmlTemplate);
            writer.close();
            System.out.println("HTML Report successfully generated at: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        } catch (IOException e) {
            System.out.println("Failed to write HTML report: " + e.getMessage());
            return null;
        }
    }
}
