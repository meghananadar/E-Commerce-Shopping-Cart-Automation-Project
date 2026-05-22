package SeleniumScripts;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Properties;

public class BrowserSetup {
    private static WebDriver driver;
    // Keep absolute path for local files
    public static final String BASE_URL = "file:///C:/Users/vigne/Downloads/E-commerce Shopping Cart Automation Testing Project/Frontend/";
    
    private static Properties config;

    static {
        config = new Properties();
        try {
            FileInputStream fis = new FileInputStream("SeleniumScripts/config.properties");
            config.load(fis);
        } catch (IOException e) {
            System.out.println("Could not load config.properties. Using default settings.");
        }
    }

    public static String getProperty(String key, String defaultValue) {
        return config.getProperty(key, defaultValue);
    }

    public static void setProperty(String key, String value) {
        config.setProperty(key, value);
    }

    public static WebDriver startBrowser() {
        String browserName = getProperty("browser", "chrome").toLowerCase();
        boolean isHeadless = Boolean.parseBoolean(getProperty("headless", "false"));

        System.out.println("Starting browser: " + browserName + " | Headless: " + isHeadless);

        if (browserName.equals("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            if (isHeadless) options.addArguments("--headless");
            driver = new FirefoxDriver(options);
        } else if (browserName.equals("edge")) {
            EdgeOptions options = new EdgeOptions();
            if (isHeadless) options.addArguments("--headless");
            driver = new EdgeDriver(options);
        } else {
            // Default to Chrome
            ChromeOptions options = new ChromeOptions();
            if (isHeadless) options.addArguments("--headless");
            // Allow loading local files
            options.addArguments("--allow-file-access-from-files");
            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public static String takeScreenshot(String testName) {
        if (driver instanceof TakesScreenshot) {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File("../Screenshots/" + testName + "_" + System.currentTimeMillis() + ".png");
            try {
                File dir = new File("../Screenshots");
                if (!dir.exists()) dir.mkdirs();
                
                Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Screenshot saved: " + destination.getAbsolutePath());
                return destination.getAbsolutePath();
            } catch (IOException e) {
                System.out.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
        return null;
    }

    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
