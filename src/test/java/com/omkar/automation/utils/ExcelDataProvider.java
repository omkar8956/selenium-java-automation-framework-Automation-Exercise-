package com.omkar.automation.utils;

import org.testng.annotations.DataProvider;

public class ExcelDataProvider {

    @DataProvider(name = "loginExcelData")
    public static Object[][] getLoginExcelData() {

        return ExcelUtils.getExcelData("LoginData");
    }
}