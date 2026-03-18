package com.enterprise.qa.pages;

import com.enterprise.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriver driver;

    // Locators - using ONLY XPath
    private By usernameInput = By.xpath("//input[@id='user-name']");
    private By passwordInput = By.xpath("//input[@id='password']");
    private By loginButton = By.xpath("//input[@id='login-button']");
    private By errorMessage = By.xpath("//h3[@data-test='error']");
    private By inventoryContainer = By.xpath("//div[@id='inventory_container']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        WebElement element = WaitUtils.waitForElementVisible(driver, usernameInput, 10);
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement element = WaitUtils.waitForElementVisible(driver, passwordInput, 10);
        element.clear();
        element.sendKeys(password);
    }

    public void clickLogin() {
        WebElement element = WaitUtils.waitForElementClickable(driver, loginButton, 10);
        element.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        WebElement element = WaitUtils.waitForElementVisible(driver, errorMessage, 10);
        return element.getText();
    }
    
    public boolean isLoginSuccessful() {
        try {
            WebElement element = WaitUtils.waitForElementVisible(driver, inventoryContainer, 10);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
