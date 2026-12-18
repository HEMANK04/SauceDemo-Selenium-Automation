package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {

    @Test(description = "TC01 - Login with valid username and password")
    public void validLoginTest() {
        ProductsPage productsPage = loginAsValidUser();

        Assert.assertEquals(productsPage.getPageTitle(), "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    // Each row = username, password, expected error message
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            { "standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service" },
            { "locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out." },
            { "", "secret_sauce", "Epic sadface: Username is required" },
            { "standard_user", "", "Epic sadface: Password is required" }
        };
    }

    @Test(dataProvider = "invalidLoginData",
          description = "TC02 - Login with invalid data shows the correct error message")
    public void invalidLoginTest(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }

    @Test(description = "TC03 - User can log out")
    public void logoutTest() {
        ProductsPage productsPage = loginAsValidUser();
        LoginPage loginPage = productsPage.logout();

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be visible after logout");
    }
}
