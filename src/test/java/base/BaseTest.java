package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.ScreenshotUtil;

/**
 * Every test class extends this class.
 * It opens the browser before each test and closes it after each test.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Turn off Chrome's "save password" and "password breach" popups,
        // otherwise they can block the page during the test
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        // Selenium Manager downloads the correct ChromeDriver automatically
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        // URL comes from config.properties
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // If the test failed, save a screenshot in the "screenshots" folder
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.takeScreenshot(driver, result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }

    // Helper used by many tests: log in with the user from config.properties
    protected ProductsPage loginAsValidUser() {
        LoginPage loginPage = new LoginPage(driver);
        return loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
}
