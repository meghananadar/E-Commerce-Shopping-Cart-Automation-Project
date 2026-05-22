package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    // Locators
    private By usernameInput = By.id("username");
    private By passwordInput = By.id("password");
    private By loginBtn = By.id("login-btn");
    private By formErrorMsg = By.id("form-error");
    private By usernameErrorMsg = By.id("username-error");
    private By passwordErrorMsg = By.id("password-error");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void navigateToLogin() {
        driver.get(BrowserSetup.BASE_URL + "login.html");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public String getFormError() {
        WebElement el = driver.findElement(formErrorMsg);
        if (el.isDisplayed()) return el.getText();
        return "";
    }

    public boolean isUsernameErrorDisplayed() {
        return driver.findElement(usernameErrorMsg).isDisplayed();
    }

    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(passwordErrorMsg).isDisplayed();
    }

    public void loginAs(String username, String password) {
        navigateToLogin();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
