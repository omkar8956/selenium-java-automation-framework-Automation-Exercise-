
package com.omkar.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.omkar.automation.utils.ConfigReader;
import com.omkar.automation.utils.WaitUtils;

public class HomePage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locators
    private final By productsLink = By.xpath("//a[@href='/products']");

    // Open homepage using configuration URL
    public void openHomePage() {

        String homePageUrl = ConfigReader.getProperty("baseUrl");

        driver.get(homePageUrl);
    }

    // Get page title
    public String getHomePageTitle() {
        return driver.getTitle();
    }

   public void clickProductsLink() {

    waitUtils.waitForElementToBeClickable(productsLink).click();

    waitUtils.waitForUrlContains("/products");
}
}
