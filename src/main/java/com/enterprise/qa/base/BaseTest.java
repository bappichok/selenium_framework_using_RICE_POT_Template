package com.enterprise.qa.base;

import com.enterprise.qa.utils.PropertiesUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected Properties prop;
    private static final Logger logger = LogManager.getLogger(BaseTest.class);

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        prop = PropertiesUtils.getProperties();
        String browserName = prop.getProperty("browser", "chrome");
        
        logger.info("Initializing {} browser on {} environment", browserName, prop.getProperty("env", "qa"));
        driver.set(DriverFactory.createDriver(browserName));

        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(prop.getProperty("implicitWait", "10"))));
        
        logger.info("Navigating to URL: " + prop.getProperty("url"));
        getDriver().get(prop.getProperty("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
            logger.info("Browser closed and ThreadLocal driver instance safely removed.");
        }
    }
}
