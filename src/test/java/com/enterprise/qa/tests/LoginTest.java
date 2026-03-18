package com.enterprise.qa.tests;

import com.enterprise.qa.base.BaseTest;
import com.enterprise.qa.pages.LoginPage;
import com.enterprise.qa.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return JsonDataReader.getJsonData("src/test/resources/testData/loginUsers.json");
    }

    @Test(dataProvider = "loginData", description = "Verify various login scenarios iteratively using DataProvider", groups = {"smoke", "regression"})
    public void testLoginScenarios(Map<String, Object> data) {
        String scenario = (String) data.get("scenario");
        String username = (String) data.get("username");
        String password = (String) data.get("password");
        boolean expectedSuccess = (Boolean) data.get("expectedSuccess");
        String expectedError = (String) data.get("expectedError");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        if (expectedSuccess) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Expected successful login but inventory page wasn't displayed for: " + scenario);
        } else {
            String actualError = loginPage.getErrorMessage();
            Assert.assertTrue(actualError.contains(expectedError), 
                "Error mismatch for scenario: " + scenario + ". Expected: '" + expectedError + "' Actual: '" + actualError + "'");
        }
    }
}
