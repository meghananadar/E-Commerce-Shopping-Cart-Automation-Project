package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    private By cartItems = By.className("cart-item");
    private By cartCount = By.id("cart-count");
    private By cartTotal = By.id("cart-total");
    private By emptyCartMsg = By.id("cart-items");
    private By checkoutBtn = By.id("checkout-btn");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToCart() {
        driver.get(BrowserSetup.BASE_URL + "cart.html");
    }

    public String getCartCount() {
        return driver.findElement(cartCount).getText();
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    public String getCartTotal() {
        return driver.findElement(cartTotal).getText();
    }

    public String getEmptyCartMessage() {
        return driver.findElement(emptyCartMsg).getText();
    }

    public void clickRemoveButton() {
        driver.findElement(By.xpath("//button[contains(text(), 'Remove')]")).click();
    }
    
    public String getQuantityDisplay() {
        return driver.findElement(By.xpath("//div[@class='cart-item-actions']/span")).getText();
    }

    public void proceedToCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
