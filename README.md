# 🚀 Enterprise Selenium Automation Framework (RICE POT Template)

![Java version](https://img.shields.io/badge/Java-17-blue)
![Selenium version](https://img.shields.io/badge/Selenium-4.18.1-brightgreen)
![TestNG version](https://img.shields.io/badge/TestNG-7.9.0-orange)
![Build](https://img.shields.io/badge/build-passing-brightgreen)

A robust, production-ready UI Automation Framework built for absolute scale and simplicity. This framework uses **Java**, **Maven**, and **TestNG**, following the **Page Object Model (POM)** design pattern. It is designed to be easily adopted by anyone, from junior QA engineers to senior automation architects.

---

## ✨ Core Features
- **Page Object Model (POM)**: Complete physical separation of test logic from UI locators, keeping maintenance effortless.
- **Thread-Safe Parallel Execution**: Powered by `ThreadLocal<WebDriver>` to prevent session collisions when running hundreds of tests simultaneously.
- **Data-Driven (JSON)**: Easily test dozens of scenarios by simply appending data to a JSON file—no Java code duplication required.
- **Auto-Retries for Flakiness**: Automatically re-runs randomly failed tests (due to network drops) gracefully before failing the build.
- **Rich HTML Reporting**: Fully integrated with **ExtentReports** and **Log4j2** for beautiful dashboards.
- **Evidence Screenshots**: Captures full-page HTML/Chrome physical screenshots automatically upon any test failure and embeds them seamlessly into the reports.
- **Historical Audit Trails**: ExtentReports dynamically generate unique timestamped file names (e.g., `ExtentReport_20260318_...html`) to preserve historic QA runs.
- **CI/CD Cloud Ready**: Native GitHub Actions pipeline included for automated testing on pull requests.

---

## 🛠️ Prerequisites

Before you start, ensure you have the following installed on your machine:
1. **Java Development Kit (JDK) 11 or higher** (JDK 17 recommended)
2. **Apache Maven** (3.6.0 or higher)
3. **Google Chrome Browser**
4. **An IDE** (IntelliJ IDEA, Eclipse, or VS Code)
5. **Git**

---

## 📁 Detailed Project Structure

```text
├── src/main/java/com/enterprise/qa
│   ├── base/BaseTest.java           # ThreadLocal Driver initialization and teardown
│   ├── pages/LoginPage.java         # Example POM using pure XPath
│   ├── utils/WaitUtils.java         # Synchronization mechanisms
│   ├── utils/PropertiesUtils.java   # Config file reader
│   ├── utils/ExtentManager.java     # ExtentReports initialization
│   ├── utils/JsonDataReader.java    # JSON File Parameterization logic
│   ├── utils/CaptureUtil.java       # Automated Screenshot Evidence utility
│   ├── listeners/TestListener.java  # ExtentReports TestNG execution map
│   ├── listeners/RetryAnalyzer.java # Auto-Retry flaky tests logic
│   └── listeners/AnnotationTransformer.java # TestNG hook for Retries
├── src/main/resources
│   ├── config.properties            # Environment properties (browser, url)
│   └── log4j2.xml                   # Log4j console & file tracking logic
├── src/test/java/com/enterprise/qa/tests
│   └── LoginTest.java               # Test Executions driven by JSON DataProvider
├── src/test/resources/testData
│   └── loginUsers.json              # Physical mapped data execution combos
├── .github/workflows
│   └── maven.yml                    # Automated GitHub CI/CD Actions pipeline
├── testng.xml                       # Master executing test suite trigger via Maven
├── pom.xml                          # ExtentReports, Log4j, Jackson core & Selenium dependencies
└── README.md
```

---

## 🏃‍♂️ Getting Started (Step-by-Step Setup)

### Step 1: Clone the Repository
Open your terminal and clone the framework to your local machine:
```bash
git clone https://github.com/bappichok/selenium_framework_using_RICE_POT_Template.git
cd selenium_framework_using_RICE_POT_Template
```

### Step 2: Import into Your IDE
- **IntelliJ IDEA**: Open IntelliJ -> `File` -> `Open` -> Select the `pom.xml` file -> Choose `Open as Project`.
- **Eclipse**: `File` -> `Import` -> `Existing Maven Projects` -> Select the newly cloned folder.

### Step 3: Ensure Maven Downloads Dependencies
Once opened, your IDE will automatically detect the `pom.xml` and download Selenium, TestNG, and all reporting libraries securely from the internet. 
*(If using a pure terminal, you can manually trigger this by running `mvn clean compile`).*

---

## 💻 How to Run the Tests

You can run the test suite in a few different ways:

**Method 1: Using Maven (Recommended for CI/CD & Terminal)**
Open your terminal in the project root folder and execute:
```bash
# Run tests normally in Google Chrome
mvn clean test

# Run tests headlessly (without opening a visible browser window)
mvn clean test -Dheadless=true
```

**Method 2: Using TestNG XML (Recommended in IDE)**
1. Open the `testng.xml` file inside your IDE.
2. Right-click anywhere in the code window.
3. Select **"Run '.../testng.xml'"**.

---

## 📖 How to Write a New Test

Adding a new test to this framework is incredibly simple and standardized. Follow these 3 easy steps:

### 1. Create a Page Object (`src/main/java/com/enterprise/qa/pages/`)
Create a new Java class for the webpage you are testing. Define your locators using **XPath** and write interaction methods using the built-in `WaitUtils` to avoid `Thread.sleep()`!
```java
public class HomePage {
    private WebDriver driver;
    private By welcomeMessage = By.xpath("//h2[@class='welcome']");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public String getMessage() {
        return WaitUtils.waitForElementVisible(driver, welcomeMessage, 10).getText();
    }
}
```

### 2. Supply Test Data (`src/test/resources/testData/`)
If your test relies on specific data (like usernames or search queries), add it directly to `loginUsers.json` or create a new JSON mapping file.

### 3. Create the Test Script (`src/test/java/com/enterprise/qa/tests/`)
Create a new Test class extending `BaseTest`. Instantiate your Page Object and perform your physical TestNG assertions here.
```java
public class HomeTest extends BaseTest {
    @Test
    public void verifyWelcomeMessage() {
        HomePage home = new HomePage(getDriver());  // Always use getDriver() !
        Assert.assertEquals(home.getMessage(), "Welcome Back!");
    }
}
```
*Don't forget to link your newly created test class inside the `testng.xml` file so the suite executes it!*

---

## 📊 Viewing Reports & Logs

After a test execution stops:
- **Rich HTML Dashboard**: Navigate securely to `reports/ExtentReport.html`. Right-click and choose "Open in Browser" to view stunning, detailed visual pass/fail metrics.
- **Detailed Execution Logs**: Open `logs/automation.log` inside your IDE to see step-by-step console prints of the entire workflow.

---

## 🏛️ Framework Design Decisions
- **DriverFactory Pattern**: Provides an extensible foundation to seamlessly swap target browsers or toggle graphics visibility natively via `-D` arguments (e.g. `-Dbrowser=firefox`).
- **Configuration Layering**: Avoids hardcoding configurations. Extrapolates environment logic via the Classpath parsing (`config.properties` + custom `config-qa.properties`), massively improving CI/CD pipeline portability.
- **ThreadLocal Injection**: Ensures perfect multi-threading safely baked directly into `testng.xml` using `parallel="methods"` logic natively instantiating dynamic scaled `ChromeDriver` allocations completely disjointed.

---
**Happy Testing! 🚀**
