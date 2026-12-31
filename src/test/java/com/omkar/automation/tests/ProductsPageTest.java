
package com.omkar.automation.tests;

import com.omkar.automation.base.BaseTest;
import com.omkar.automation.pages.HomePage;
import com.omkar.automation.pages.ProductsPage;
import com.omkar.automation.utils.TestDataProvider;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsPageTest extends BaseTest {

    @Test(
        dataProvider = "searchTestData",
        dataProviderClass = TestDataProvider.class
    )
    public void verifyProductSearch(String productName) {

        // Open homepage
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();

        // Navigate to Products page
        homePage.clickProductsLink();

        // Search product
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.searchProduct(productName);

        // Validate search results heading
        String actualHeading = productsPage.getSearchResultsHeading();

        System.out.println(
            "Search Term: " + productName +
            " | Heading: " + actualHeading
        );

        Assert.assertEquals(
        actualHeading.trim().toUpperCase(),
        "SEARCHED PRODUCTS",
        "Product search validation failed for: " + productName
        );
    }
}
