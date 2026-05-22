package SeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage {
    private WebDriver driver;

    // Locators
    private By searchInput = By.id("search-input");
    private By searchBtn = By.id("search-btn");
    private By categoryFilter = By.id("category-filter");
    private By productCards = By.className("product-card");
    private By productListContainer = By.id("product-list");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToHome() {
        driver.get(BrowserSetup.BASE_URL + "home.html");
    }

    public void enterSearchQuery(String query) {
        driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys(query);
    }

    public void clickSearch() {
        driver.findElement(searchBtn).click();
    }

    public void selectCategory(String category) {
        driver.findElement(categoryFilter).sendKeys(category);
    }

    public List<WebElement> getProducts() {
        return driver.findElements(productCards);
    }

    public String getProductListText() {
        return driver.findElement(productListContainer).getText();
    }

    public void clickAddToCart(int productId) {
        driver.findElement(By.id("add-to-cart-" + productId)).click();
    }

    public void clickAddToWishlist(int productId) {
        driver.findElement(By.id("add-to-wishlist-" + productId)).click();
    }
}
