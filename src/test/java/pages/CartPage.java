package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Cart page: https://www.saucedemo.com/cart.html */
public class CartPage extends BasePage {

    // Locators
    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public String getFirstItemName() {
        return getText(itemName);
    }

    public CheckoutPage clickCheckout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }
}
