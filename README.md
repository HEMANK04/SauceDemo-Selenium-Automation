# SauceDemo – Selenium Automation Project

UI test automation of **[SauceDemo](https://www.saucedemo.com/)**, a demo e-commerce website, using **Java, Selenium WebDriver, TestNG and Maven** with the **Page Object Model (POM)**.

![Java](https://img.shields.io/badge/Java-11+-orange) ![Selenium](https://img.shields.io/badge/Selenium-4-green) ![TestNG](https://img.shields.io/badge/TestNG-7-red) ![Maven](https://img.shields.io/badge/Build-Maven-blue) ![POM](https://img.shields.io/badge/Design-Page%20Object%20Model-purple)

---

## 📌 Project Overview
| Item | Details |
|---|---|
| Application | SauceDemo (demo online shopping site) |
| Language | Java |
| Tools | Selenium WebDriver 4, TestNG, Maven |
| Design Pattern | Page Object Model (POM) |
| Browser | Google Chrome |
| Test Cases | 12 test cases (15 test runs including data-driven login tests) |

## ✨ Features
- **Page Object Model:** each page has its own class with its locators and actions.
- **Explicit Waits:** every action waits for the element, so tests are stable.
- **Data-Driven Testing:** invalid login tests run with 4 data sets using TestNG `@DataProvider`.
- **Config file:** URL and login details are read from `config.properties` using `ConfigReader`, not hardcoded in tests.
- **Screenshot on Failure:** a screenshot is saved automatically in `/screenshots` when a test fails.
- **TestNG Assertions:** each test checks the expected result.
- **testng.xml:** runs the full suite in one click.
- **Selenium Manager:** ChromeDriver is downloaded automatically, so no manual driver setup is needed.

## 📂 Project Structure
```
SauceDemo-Selenium-Automation/
├── pom.xml                      # Maven dependencies (Selenium, TestNG)
├── testng.xml                   # Test suite
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java        # Opens and closes the browser, screenshot on failure
│   ├── pages/
│   │   ├── BasePage.java        # Common actions with explicit wait (click, type, getText)
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   ├── tests/
│   │   ├── LoginTest.java
│   │   ├── ProductsTest.java
│   │   ├── CartTest.java
│   │   └── CheckoutTest.java
│   ├── utils/
│   │   ├── ConfigReader.java    # Reads settings from config.properties
│   │   └── ScreenshotUtil.java  # Saves screenshots
├── src/test/resources/
│   └── config.properties        # URL, username, password
├── screenshots/                 # Failure screenshots
└── docs/
    ├── HOW_TO_RUN.md
    └── INTERVIEW_QUESTIONS.md
```

## 🧪 Test Cases
| ID | Module | Test Case |
|---|---|---|
| TC01 | Login | Login with valid username and password |
| TC02 | Login | Invalid login shows the correct error (wrong password, locked user, empty username, empty password) – data-driven |
| TC03 | Login | User can log out |
| TC04 | Products | Products page shows 6 products |
| TC05 | Products | Sort products by price (low to high) |
| TC06 | Products | Sort products by name (Z to A) |
| TC07 | Cart | Add one product – cart badge shows 1 |
| TC08 | Cart | Add two products – cart badge shows 2 |
| TC09 | Cart | Remove product – cart badge disappears |
| TC10 | Cart | Added product is shown in the cart |
| TC11 | Checkout | Complete an order successfully |
| TC12 | Checkout | Checkout without First Name shows an error |

## ▶️ How to Run
**Requirements:** Java JDK 11 or higher, Maven (or Eclipse/IntelliJ), Google Chrome.

```bash
git clone https://github.com/HEMANK04/SauceDemo-Selenium-Automation.git
cd SauceDemo-Selenium-Automation
mvn test
```
Or in Eclipse: right-click `testng.xml` → **Run As → TestNG Suite**.

Step-by-step guide: [docs/HOW_TO_RUN.md](docs/HOW_TO_RUN.md)

## 📊 Reports
After the run, TestNG creates an HTML report:
- Maven run: `target/surefire-reports/index.html`
- Eclipse run: `test-output/index.html`

## 🛠️ Skills Demonstrated
Selenium WebDriver · Java · TestNG · Maven · Page Object Model · Properties file · Locators (id, className, cssSelector) · Explicit Wait · DataProvider · Assertions · Screenshot on failure

## 👤 Author
**Hemank** – QA / Software Tester · [GitHub](https://github.com/HEMANK04)
