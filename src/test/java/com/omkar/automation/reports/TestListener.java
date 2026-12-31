
package com.omkar.automation.reports;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.omkar.automation.base.BaseTest;

public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest test = ExtentReportManager
                .getReportInstance()
                .createTest(result.getMethod().getMethodName());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extentTest.get().pass("Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable());

        WebDriver driver = BaseTest.getDriver();

        if (driver != null) {
            try {
                Path screenshotDirectory =
                        Paths.get("reports", "screenshots");

                Files.createDirectories(screenshotDirectory);

                String screenshotName =
                        result.getMethod().getMethodName()
                        + "_" + System.currentTimeMillis() + ".png";

                Path screenshotPath =
                        screenshotDirectory.resolve(screenshotName);

                File screenshotFile =
                        ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.FILE);

                Files.copy(screenshotFile.toPath(), screenshotPath);

                extentTest.get().addScreenCaptureFromPath(
                        screenshotPath.toString()
                );

                System.out.println(
                        "Failure screenshot saved: " + screenshotPath
                );

            } catch (Exception e) {
                extentTest.get().warning(
                        "Could not capture screenshot: " + e.getMessage()
                );
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.getReportInstance().flush();
    }
}
