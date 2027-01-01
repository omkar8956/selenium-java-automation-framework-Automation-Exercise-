
package com.omkar.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.omkar.automation.utils.ConfigReader;
import com.omkar.automation.utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Login page locators
    private final By loginEmail =
            By.cssSelector("input[data-qa='login-email']");

    private final By loginPassword =
            By.cssSelector("input[data-qa='login-password']");

    private final By loginButton =
            By.cssSelector("button[data-qa='login-button']");

    private final By loginHeading =
            By.xpath("//h2[text()='Login to your account']");

    private final By loggedInAs =
            By.xpath("//a[contains(text(),'Logged in as')]");

    private final By logoutLink =
            By.xpath("//a[@href='/logout']");

    private final By invalidLoginError =
            By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Open login page
    public void openLoginPage() {
        driver.get(ConfigReader.getProperty("baseUrl") + "login");
    }

    // Get login heading
    public String getLoginHeading() {
        return waitUtils
                .waitForElementToBeVisible(loginHeading)
                .getText();
    }

    // Enter email
    public void enterEmail(String email) {
        waitUtils
                .waitForElementToBeVisible(loginEmail)
                .sendKeys(email);
    }

    // Enter password
    public void enterPassword(String password) {
        waitUtils
                .waitForElementToBeVisible(loginPassword)
                .sendKeys(password);
    }

    // Click login button
    public void clickLoginButton() {
        waitUtils
                .waitForElementToBeClickable(loginButton)
                .click();
    }

    // Login method
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    // Verify successful login
    public boolean isLoggedIn() {
        return waitUtils
                .waitForElementToBeVisible(loggedInAs)
                .isDisplayed();
    }

    // Get invalid login error
    public String getInvalidLoginError() {
        return waitUtils
                .waitForElementToBeVisible(invalidLoginError)
                .getText();
    }

    // Get browser validation message for empty email
    public String getEmailValidationMessage() {
        return driver.findElement(loginEmail)
                .getAttribute("validationMessage");
    }

    // Logout
    public void logout() {
        waitUtils
                .waitForElementToBeClickable(logoutLink)
                .click();
    }
}
