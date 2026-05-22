package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaymentPage {
    private WebDriver driver;

    private By nameOnCardInput = By.id("name-on-card");
    private By cardNumberInput = By.id("card-number");
    private By expiryInput = By.id("expiry");
    private By cvvInput = By.id("cvv");
    private By payBtn = By.id("pay-btn");
    private By formErrorMsg = By.id("form-error");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPayment() {
        driver.get(BrowserSetup.BASE_URL + "payment.html");
    }

    public void fillPaymentDetails(String name, String cardNum, String expiry, String cvv) {
        driver.findElement(nameOnCardInput).sendKeys(name);
        driver.findElement(cardNumberInput).sendKeys(cardNum);
        driver.findElement(expiryInput).sendKeys(expiry);
        driver.findElement(cvvInput).sendKeys(cvv);
    }

    public void clickPay() {
        driver.findElement(payBtn).click();
    }

    public String getFormError() {
        WebElement el = driver.findElement(formErrorMsg);
        if (el.isDisplayed()) return el.getText();
        return "";
    }
}
