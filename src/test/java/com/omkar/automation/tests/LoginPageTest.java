
package com.omkar.automation.tests;

import com.omkar.automation.base.BaseTest;
import com.omkar.automation.pages.LoginPage;
import com.omkar.automation.utils.ConfigReader;
import com.omkar.automation.utils.ExcelDataProvider;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    // Test 1: Verify login page
    @Test
    public void verifyLoginPageDisplayed() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        String actualHeading = loginPage.getLoginHeading();

        Assert.assertEquals(
            actualHeading.trim(),
            "Login to your account",
            "Login page heading validation failed!"
        );
    }

    // Test 2: Verify invalid login
    @Test
    public void verifyInvalidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.login(
            "invaliduser123@gmail.com",
            "WrongPassword123"
        );

        String actualError = loginPage.getInvalidLoginError();

        Assert.assertEquals(
            actualError.trim(),
            "Your email or password is incorrect!",
            "Invalid login error validation failed!"
        );
    }

    // Test 3: Verify successful login
    @Test
    public void verifySuccessfulLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        String email = ConfigReader.getProperty("testEmail");
        String password = ConfigReader.getProperty("testPassword");

        loginPage.login(email, password);

        Assert.assertTrue(
            loginPage.isLoggedIn(),
            "Successful login validation failed!"
        );
    }

    // Test 4: Verify logout
    @Test
    public void verifyLogout() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        String email = ConfigReader.getProperty("testEmail");
        String password = ConfigReader.getProperty("testPassword");

        loginPage.login(email, password);

        Assert.assertTrue(
            loginPage.isLoggedIn(),
            "Login failed before logout!"
        );

        loginPage.logout();

        String actualHeading = loginPage.getLoginHeading();

        Assert.assertEquals(
            actualHeading.trim(),
            "Login to your account",
            "Logout validation failed!"
        );
    }

    // Test 5: Excel-driven login testing
    @Test(
        dataProvider = "loginExcelData",
        dataProviderClass = ExcelDataProvider.class
    )
    public void verifyLoginUsingExcelData(
            String email,
            String password,
            String scenario
    ) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        // Valid login uses credentials from config.properties
        if (scenario.equalsIgnoreCase("Valid Login")) {

            email = ConfigReader.getProperty("testEmail");
            password = ConfigReader.getProperty("testPassword");
        }

        loginPage.login(email, password);

        System.out.println(
            "Executing Scenario: " + scenario
        );

        // Validate successful login
        if (scenario.equalsIgnoreCase("Valid Login")) {

            Assert.assertTrue(
                loginPage.isLoggedIn(),
                "Valid login failed!"
            );

        }

        // Validate empty credentials
        else if (scenario.equalsIgnoreCase("Empty Credentials")) {

            String validationMessage =
                    loginPage.getEmailValidationMessage();

            Assert.assertFalse(
                validationMessage.isEmpty(),
                "Email required validation was not displayed!"
            );

            System.out.println(
                "Empty credentials validation: "
                + validationMessage
            );

        }

        // Validate invalid email and password
        else {

            String actualError =
                    loginPage.getInvalidLoginError();

            Assert.assertEquals(
                actualError.trim(),
                "Your email or password is incorrect!",
                "Invalid login validation failed for: " + scenario
            );
        }
    }
}
