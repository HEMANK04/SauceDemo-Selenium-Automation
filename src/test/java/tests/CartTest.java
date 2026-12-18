package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test(description = "TC07 - Add one product to cart, badge shows 1")
    public void addOneProductTest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.addProductToCart("sauce-labs-backpack");

        Assert.assertEquals(productsPage.getCartCount(), "1");
    }

    @Test(description = "TC08 - Add two products to cart, badge shows 2")
    public void addTwoProductsTest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");

        Assert.assertEquals(productsPage.getCartCount(), "2");
    }

    @Test(description = "TC09 - Remove product from cart, badge disappears")
    public void removeProductTest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.removeProductFromCart("sauce-labs-backpack");

        Assert.assertFalse(productsPage.isCartBadgeDisplayed(), "Cart badge should not be visible");
    }

    @Test(description = "TC10 - Added product is shown in the cart")
    public void productShownInCartTest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.addProductToCart("sauce-labs-backpack");
        CartPage cartPage = productsPage.openCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 1);
        Assert.assertEquals(cartPage.getFirstItemName(), "Sauce Labs Backpack");
    }
}
