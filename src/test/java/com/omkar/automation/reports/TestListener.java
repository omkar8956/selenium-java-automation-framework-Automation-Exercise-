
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

        createExtentTest(result);
        extentTest.get().info("Test execution started");
    }

    private void createExtentTest(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        if (result.getParameters().length > 0) {
            testName += " | Data-driven test case";
        }

        ExtentTest test = ExtentReportManager
                .getReportInstance()
                .createTest(testName);

        extentTest.set(test);
    }

    private ExtentTest getOrCreateExtentTest(ITestResult result) {

        ExtentTest test = extentTest.get();

        if (test == null) {
            createExtentTest(result);
            test = extentTest.get();
        }

        return test;
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest test = getOrCreateExtentTest(result);

        long duration = result.getEndMillis()
                - result.getStartMillis();

        test.pass(
                "Test passed successfully | Duration: "
                + duration + " ms"
        );

        extentTest.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = getOrCreateExtentTest(result);

        long duration = result.getEndMillis()
                - result.getStartMillis();

        test.fail(result.getThrowable());

        test.info("Test failed | Duration: " + duration + " ms");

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

                test.addScreenCaptureFromPath(
                        screenshotPath.toString()
                );

                test.info("Failure screenshot captured");

            } catch (Exception e) {

                test.warning(
                        "Screenshot capture failed: "
                        + e.getMessage()
                );
            }

        } else {

            test.warning(
                    "WebDriver unavailable. Screenshot not captured."
            );
        }

        extentTest.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = getOrCreateExtentTest(result);

        test.skip(
                "Test skipped: " + result.getName()
        );

        extentTest.remove();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        ExtentReportManager
                .getReportInstance()
                .flush();

        System.out.println(
                "Extent Report generated successfully!"
        );
    }
}
