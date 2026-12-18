# Interview Questions on This Project (with simple answers)

### 1. Explain your project.
I automated the main flows of SauceDemo, a demo shopping website: login, products, cart and checkout. I used Java, Selenium WebDriver, TestNG and Maven with the Page Object Model. There are 12 test cases. The invalid login test is data-driven with 4 data sets, and a screenshot is taken automatically when a test fails.

### 2. What is Page Object Model (POM)? Why did you use it?
POM is a design pattern where every web page has its own Java class. That class keeps the page's locators and actions (for example `LoginPage` has `enterUsername()` and `clickLogin()`).
Benefits: if a locator changes, I update it in one place only, the code is reusable, and the tests are easy to read.

### 3. Explain your framework structure.
- `base/BaseTest` opens Chrome before each test and closes it after, and takes a screenshot on failure.
- `pages/` holds one class per page, plus `BasePage` with common methods (click, type, getText) that use explicit wait.
- `tests/` holds the test classes, which only call page methods and check results with assertions.
- `utils/ConfigReader` reads URL, username and password from `config.properties`.
- `utils/ScreenshotUtil` saves screenshots.
- `pom.xml` holds the dependencies and `testng.xml` runs all tests.

### 4. Which locators did you use?
Mostly `id` (fastest and unique), `className` and `cssSelector` (for example `[data-test='error']`). Other locators are name, xpath, linkText, partialLinkText and tagName.

### 5. Difference between findElement and findElements?
| findElement | findElements |
|---|---|
| Returns one WebElement | Returns a List of WebElements |
| Throws `NoSuchElementException` if not found | Returns an empty list if not found |

I used `findElements` to count products and to check whether the cart badge is present without an exception.

### 6. Difference between implicit wait and explicit wait?
- **Implicit wait:** one global wait time for all elements.
- **Explicit wait:** waits for a specific condition on a specific element (for example "element is clickable"), using `WebDriverWait` and `ExpectedConditions`.

I used explicit wait in `BasePage` because it is more reliable. Mixing both is not recommended.

### 7. What is the order of TestNG annotations?
`@BeforeSuite → @BeforeTest → @BeforeClass → @BeforeMethod → @Test → @AfterMethod → @AfterClass → @AfterTest → @AfterSuite`
In my project, `@BeforeMethod` opens the browser and `@AfterMethod` closes it.

### 8. What is DataProvider?
A TestNG feature that runs the same test with different data. My `invalidLoginTest` runs 4 times: wrong password, locked user, empty username and empty password.

### 9. Difference between assertEquals and assertTrue? Hard vs soft assert?
- `assertEquals(actual, expected)` compares two values. `assertTrue(condition)` checks that a condition is true.
- **Hard assert** (`Assert`) stops the test at the first failure. **Soft assert** (`SoftAssert`) continues and reports all failures at the end with `assertAll()`.

I used hard asserts.

### 10. How do you take a screenshot when a test fails?
In `@AfterMethod` I get `ITestResult`. If `result.getStatus() == ITestResult.FAILURE`, I cast the driver to `TakesScreenshot`, call `getScreenshotAs(OutputType.FILE)` and copy the file to the `screenshots` folder.

### 11. Why did you use testng.xml?
To run all test classes together as one suite. I can also include or exclude classes, set parallel runs and pass parameters.

### 12. Difference between driver.close() and driver.quit()?
`close()` closes only the current window. `quit()` closes all windows and ends the WebDriver session. I used `quit()`.

### 13. How did you handle the dropdown?
With the `Select` class: `new Select(element).selectByVisibleText("Price (low to high)")`. Other methods are `selectByIndex()` and `selectByValue()`.

### 14. How did you check that prices are sorted?
I read all prices into a list, made a copy, sorted the copy with `Collections.sort()`, and compared both lists with `assertEquals`.

### 15. Why Maven?
Maven downloads and manages libraries like Selenium and TestNG from `pom.xml`, so I don't add jar files manually. It also runs tests with `mvn test`.

### 16. How do you set up ChromeDriver?
Selenium 4.6+ has **Selenium Manager**, which downloads the right ChromeDriver automatically. I just write `new ChromeDriver()`.

### 17. What challenges did you face?
Chrome can show a "change your password / password breach" popup after login on SauceDemo, which blocks the page. I disabled it with ChromeOptions preferences. I also used explicit waits instead of `Thread.sleep()` to avoid timing failures.

(Add any real problem you faced while running the project here. Interviewers like real examples.)

### 18. What would you add next?
Extent Reports for better reports, reading test data from Excel, cross-browser testing (Firefox, Edge), parallel execution and running tests in Jenkins (CI/CD).

### 19. What utilities are in your project?
- **ConfigReader:** reads values like URL, username and password from `src/test/resources/config.properties` using the Java `Properties` class.
- **ScreenshotUtil:** saves a screenshot when a test fails.
- **BasePage:** common actions (click, type, getText) with explicit wait, used by all page classes.

### 20. Why did you use a config.properties file?
So that test settings are not hardcoded in Java code. If the URL or login details change, I update only the properties file and the code stays the same.

### 21. How does ConfigReader work?
It creates a `Properties` object, opens the file with `FileInputStream`, and loads it with `properties.load()`. This happens once in a `static` block. Then `ConfigReader.get("url")` returns the value with `getProperty()`.
