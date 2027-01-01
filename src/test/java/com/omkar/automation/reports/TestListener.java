
package com.omkar.automation.reports;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.omkar.automation.base.BaseTest;

public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        Object[] parameters = result.getParameters();

        if (parameters.length > 0) {
            testName += " | Data-driven test case";
        }

        ExtentTest test = ExtentReportManager
                .getReportInstance()
                .createTest(testName);

        extentTest.set(test);

        extentTest.get().info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        long duration = result.getEndMillis()
                - result.getStartMillis();

        extentTest.get().pass(
                "Test passed successfully | Duration: "
                + duration + " ms"
        );

        extentTest.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        long duration = result.getEndMillis()
                - result.getStartMillis();

        extentTest.get().fail(result.getThrowable());

        extentTest.get().info(
                "Test failed | Duration: " + duration + " ms"
        );

        WebDriver driver = BaseTest.getDriver();

        if (driver != null) {

            try {

                Path screenshotDirectory =
                        Paths.get("reports", "screenshots");

                Files.createDirectories(screenshotDirectory);

                String screenshotName =
                        result.getMethod().getMethodName()
                        + "_" + Thread.currentThread().getId()
                        + "_" + System.currentTimeMillis() + ".png";

                Path screenshotPath =
                        screenshotDirectory.resolve(screenshotName);

                File screenshotFile =
                        ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.FILE);

                Files.copy(
                        screenshotFile.toPath(),
                        screenshotPath
                );

                extentTest.get().addScreenCaptureFromPath(
                        screenshotPath.toString()
                );

                extentTest.get().info(
                        "Failure screenshot captured"
                );

            } catch (Exception e) {

                extentTest.get().warning(
                        "Screenshot capture failed: "
                        + e.getMessage()
                );
            }
        }

        extentTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        extentTest.get().skip(
                "Test skipped: " + result.getName()
        );

        extentTest.remove();
    }

    @Override
    public void onFinish(
            org.testng.ITestContext context
    ) {

        ExtentReportManager
                .getReportInstance()
                .flush();

        System.out.println(
                "Extent Report generated successfully!"
        );
    }
}
