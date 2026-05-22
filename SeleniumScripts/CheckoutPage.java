package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutPage {
    private WebDriver driver;

    private By addressInput = By.id("address");
    private By phoneInput = By.id("phone");
    private By continueBtn = By.id("continue-payment-btn");
    private By formErrorMsg = By.id("form-error");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToCheckout() {
        driver.get(BrowserSetup.BASE_URL + "checkout.html");
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public String getFormError() {
        WebElement el = driver.findElement(formErrorMsg);
        if (el.isDisplayed()) return el.getText();
        return "";
    }
}
