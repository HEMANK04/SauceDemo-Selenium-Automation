package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    // Common steps: login, add a product, open cart, click checkout
    private CheckoutPage goToCheckout() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.addProductToCart("sauce-labs-backpack");
        CartPage cartPage = productsPage.openCart();
        return cartPage.clickCheckout();
    }

    @Test(description = "TC11 - Complete an order successfully")
    public void completeOrderTest() {
        CheckoutPage checkoutPage = goToCheckout();
        checkoutPage.enterDetails("Hemank", "Singh", "201301");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getSuccessMessage(), "Thank you for your order!");
    }

    @Test(description = "TC12 - Checkout without First Name shows error")
    public void checkoutWithoutFirstNameTest() {
        CheckoutPage checkoutPage = goToCheckout();
        checkoutPage.enterDetails("", "Singh", "201301");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: First Name is required");
    }
}
