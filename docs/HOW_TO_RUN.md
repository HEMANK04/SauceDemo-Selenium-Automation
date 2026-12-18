# How to Run This Project (Step by Step)

## 1. Install the requirements (only once)
| Software | Check if installed | Download |
|---|---|---|
| Java JDK 11 or higher | Open Command Prompt and type `java -version` | https://www.oracle.com/java/technologies/downloads/ |
| Eclipse IDE for Java Developers | – | https://www.eclipse.org/downloads/ |
| Google Chrome | – | https://www.google.com/chrome/ |

You do **not** need to download ChromeDriver. Selenium 4 downloads it automatically.

## 2. Install the TestNG plugin in Eclipse (only once)
1. Eclipse → **Help → Eclipse Marketplace**
2. Search **TestNG**, then install **TestNG for Eclipse**
3. Restart Eclipse

## 3. Import the project
1. Unzip the project folder.
2. Eclipse → **File → Import → Maven → Existing Maven Projects → Next**
3. **Browse** → select the `SauceDemo-Selenium-Automation` folder → **Finish**
4. Wait 1–3 minutes. Maven downloads Selenium and TestNG (you will see progress at the bottom right).
5. If you see red errors, right-click the project → **Maven → Update Project → OK**.

## 4. Run the tests
- **All tests:** right-click `testng.xml` → **Run As → TestNG Suite**
- **One class:** open a test file (for example `LoginTest.java`) → right-click → **Run As → TestNG Test**

Chrome opens and closes for every test. **Do not use the mouse or keyboard while tests are running.**

## 5. See the results
- Eclipse shows the **Results of running suite** tab (green = pass, red = fail).
- HTML report: refresh the project (F5), then open `test-output/index.html` in a browser.
- If a test fails, its screenshot is saved in the `screenshots` folder.

## 6. Run from the command line (optional, needs Maven installed)
```bash
mvn test
```
Report: `target/surefire-reports/index.html`

## Common problems
| Problem | Fix |
|---|---|
| `package org.openqa.selenium does not exist` | Right-click project → Maven → Update Project |
| Chrome opens and closes immediately with an error | Update Google Chrome to the latest version |
| "Run As → TestNG" option missing | Install the TestNG plugin (step 2) |
| Tests fail because the site is slow | Check your internet and run again |
