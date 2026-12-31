
package com.omkar.automation.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "searchTestData")
    public Object[][] getSearchTestData() {

        return new Object[][] {

            {"T-shirt"},
            {"Dress"},
            {"Jeans"},
            {"Top"}

        };
    }
}
