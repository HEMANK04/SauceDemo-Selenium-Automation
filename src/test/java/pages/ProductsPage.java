package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/** Products (Inventory) page shown after login */
public class ProductsPage extends BasePage {

    // Locators
    private By pageTitle = By.className("title");
    private By productItems = By.className("inventory_item");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By sortDropdown = By.className("product_sort_container");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productItems));
        return driver.findElements(productItems).size();
    }

    // productId is the last part of the button id, e.g. "sauce-labs-backpack"
    public void addProductToCart(String productId) {
        click(By.id("add-to-cart-" + productId));
    }

    public void removeProductFromCart(String productId) {
        click(By.id("remove-" + productId));
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    public CartPage openCart() {
        click(cartIcon);
        return new CartPage(driver);
    }

    // Sort options visible in the dropdown, e.g. "Price (low to high)"
    public void sortBy(String visibleText) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)));
        select.selectByVisibleText(visibleText);
    }

    public List<Double> getAllPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement price : driver.findElements(productPrices)) {
            // "$29.99" -> 29.99
            prices.add(Double.parseDouble(price.getText().replace("$", "")));
        }
        return prices;
    }

    public String getFirstProductName() {
        return driver.findElements(productNames).get(0).getText();
    }

    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage(driver);
    }
}
