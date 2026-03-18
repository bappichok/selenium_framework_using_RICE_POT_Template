package com.enterprise.qa.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    public static WebDriver createDriver(String browserName) {
        WebDriver driver;
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        switch (browserName.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fOptions = new FirefoxOptions();
                if (isHeadless) fOptions.addArguments("-headless");
                driver = new FirefoxDriver(fOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions cOptions = new ChromeOptions();
                cOptions.addArguments("--remote-allow-origins=*");
                if (isHeadless) cOptions.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080");
                driver = new ChromeDriver(cOptions);
                break;
        }
        return driver;
    }
}
