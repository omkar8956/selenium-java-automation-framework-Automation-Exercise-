
package com.omkar.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.omkar.automation.utils.ConfigReader;
import com.omkar.automation.utils.WaitUtils;

public class HomePage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    private final By productsLink =
            By.xpath("//a[@href='/products']");

    public void openHomePage() {
        String homePageUrl =
                ConfigReader.getProperty("baseUrl");

        driver.get(homePageUrl);
    }

    public String getHomePageTitle() {
        return driver.getTitle();
    }

    public void clickProductsLink() {

        String baseUrl = ConfigReader.getProperty("baseUrl");

        String productsUrl = baseUrl.endsWith("/")
                ? baseUrl + "products"
                : baseUrl + "/products";

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page title: " + driver.getTitle());

        int productsLinkCount =
                driver.findElements(productsLink).size();

        System.out.println(
                "Products links found: " + productsLinkCount
        );

        if (productsLinkCount == 0) {

            System.out.println(
                    "Products link not found. Navigating directly."
            );

            driver.get(productsUrl);

        } else {

            waitUtils
                    .waitForElementToBeClickable(productsLink)
                    .click();
        }

        WebDriverWait navigationWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10)
                );

        try {

            navigationWait.until(
                    ExpectedConditions.or(
                            ExpectedConditions.urlContains("/products"),
                            ExpectedConditions.urlContains("#google_vignette")
                    )
            );

        } catch (TimeoutException e) {

            System.out.println(
                    "Navigation timed out. Current URL: "
                    + driver.getCurrentUrl()
            );
        }

        if (driver.getCurrentUrl().contains("#google_vignette")) {

            System.out.println(
                    "Google Vignette detected. Navigating directly."
            );

            driver.get(productsUrl);
        }

        waitUtils.waitForUrlContains("/products");

        System.out.println(
                "Products page opened successfully: "
                + driver.getCurrentUrl()
        );
    }
}
