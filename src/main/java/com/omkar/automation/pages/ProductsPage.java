
package com.omkar.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.omkar.automation.utils.WaitUtils;

public class ProductsPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Locators
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");

    private final By searchedProductsHeading =
            By.xpath("//h2[contains(text(),'Searched Products')]");

    // Search product
    public void searchProduct(String productName) {

        waitUtils.waitForElementToBeVisible(searchInput)
                .sendKeys(productName);

        waitUtils.waitForElementToBeClickable(searchButton)
                .click();
    }

    // Get search results heading
    public String getSearchResultsHeading() {

        return waitUtils.waitForElementToBeVisible(
                searchedProductsHeading
        ).getText();
    }
}
