package com.enterprise.qa.tests;

import com.enterprise.qa.base.BaseTest;
import com.enterprise.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");
        
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful, inventory page not displayed.");
    }

    @Test(priority = 2, description = "Verify error message on invalid login credentials")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("invalid_user", "invalid_password");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Epic sadface: Username and password do not match any user in this service"), 
                "Error message did not match expected text. Actual: " + errorMessage);
    }

    @Test(priority = 3, description = "Verify error message when login with locked out user")
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("locked_out_user", "secret_sauce");
        
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Epic sadface: Sorry, this user has been locked out."), 
                "Error message did not match expected text. Actual: " + errorMessage);
    }
}
