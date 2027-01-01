
package com.omkar.automation.tests;

import com.omkar.automation.base.BaseTest;
import com.omkar.automation.pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.omkar.automation.utils.ConfigReader;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        HomePage homePage = new HomePage(driver);

        homePage.openHomePage();

        String actualTitle = homePage.getHomePageTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertTrue(
            actualTitle.contains("Automation Exercise"),
            "Homepage title validation failed!"
        );
    }

    @Test
    public void verifyProductsNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.openHomePage();

        homePage.clickProductsLink();

        String currentUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + currentUrl);

        Assert.assertTrue(
            currentUrl.contains("/products"),
            "Products navigation failed!"
        );
    }
}
