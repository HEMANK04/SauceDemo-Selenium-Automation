package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test(description = "TC04 - Products page shows 6 products")
    public void productCountTest() {
        ProductsPage productsPage = loginAsValidUser();

        Assert.assertEquals(productsPage.getProductCount(), 6);
    }

    @Test(description = "TC05 - Sort products by price low to high")
    public void sortByPriceLowToHighTest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.sortBy("Price (low to high)");

        List<Double> actualPrices = productsPage.getAllPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices, "Prices are not sorted low to high");
    }

    @Test(description = "TC06 - Sort products by name Z to A")
    public void sortByNameZToATest() {
        ProductsPage productsPage = loginAsValidUser();
        productsPage.sortBy("Name (Z to A)");

        Assert.assertEquals(productsPage.getFirstProductName(), "Test.allTheThings() T-Shirt (Red)");
    }
}
