# Enterprise Selenium Automation Framework

This is a production-ready enterprise Selenium automation framework built with **Java**, **Maven**, and **TestNG**. It strictly follows the **Page Object Model (POM)** pattern, uses only **XPath locators**, and implements thread-safe parallel execution capabilities.

## 🚀 Key Features
- **Page Object Model (POM)**: Complete physical separation of test scripts and page locators.
- **Robust Synchronization**: Completely eradicates `Thread.sleep()` in favor of dynamic explicit waits (`WebDriverWait` with `ExpectedConditions`).
- **Parallel Execution Support**: Utilizes `ThreadLocal<WebDriver>` to support concurrent execution safely.
- **Advanced HTML Reporting**: Incorporates `ExtentReports` via a custom TestNG `ITestListener` to automatically generate rich, embeddable HTML reports.
- **Detailed Logging**: Integrates `Log4j2` for robust console and system logging (`logs/automation.log`).

## 📁 Project Structure

```text
├── src/main/java/com/enterprise/qa
│   ├── base/BaseTest.java           # ThreadLocal Driver initialization and teardown
│   ├── pages/LoginPage.java         # Example POM using pure XPath
│   ├── utils/WaitUtils.java         # Synchronization utilities
│   ├── utils/PropertiesUtils.java   # Properties reader
│   ├── utils/ExtentManager.java     # ExtentReports configuration
│   └── listeners/TestListener.java  # Custom TestNG listener for reporting
├── src/main/resources
│   ├── config.properties            # Configurations (browser, url, etc.)
│   └── log4j2.xml                   # Log4j configurations
├── src/test/java/com/enterprise/qa
│   └── tests/LoginTest.java         # TestNG test scenarios
├── testng.xml                       # Execution suite and listener link
├── pom.xml                          # Project dependencies
└── README.md                        # Documentation
```

## 🛠 Prerequisites
- **Java 11+**
- **Maven 3.6+**

## 🏃‍♂️ How to Run
1. **Using Maven (Command Line):**
   ```bash
   mvn clean test
   ```
2. **Using your IDE:**
   Right-click `testng.xml` and select **Run configuration**.

## 📊 Reports & Logs
- **HTML Report:** After execution, open `reports/ExtentReport.html`.
- **Logs:** Review step actions inside `logs/automation.log`.
