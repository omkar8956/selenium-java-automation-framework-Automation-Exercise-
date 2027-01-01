
package com.omkar.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import com.omkar.automation.utils.ConfigReader;

public class ExtentReportManager {

    private static ExtentReports extentReports;

    public static synchronized ExtentReports getReportInstance() {

        if (extentReports == null) {

            // Create report directory
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(
                            "reports/ExtentReport.html"
                    );

            // Report configuration
            sparkReporter.config().setDocumentTitle(
                    "Selenium Automation Framework Report"
            );

            sparkReporter.config().setReportName(
                    "Automation Exercise - Test Execution Report"
            );

            sparkReporter.config().setTimeStampFormat(
                    "dd-MM-yyyy HH:mm:ss"
            );

            // Initialize ExtentReports
            extentReports = new ExtentReports();

            extentReports.attachReporter(sparkReporter);

            // System information
            String browser = System.getProperty(
                    "browser",
                    ConfigReader.getProperty("browser")
            );

            extentReports.setSystemInfo(
                    "Tester",
                    "Omkar Panditrao"
            );

            extentReports.setSystemInfo(
                    "Framework",
                    "Selenium + Java + TestNG"
            );

            extentReports.setSystemInfo(
                    "Browser",
                    browser.toUpperCase()
            );

            extentReports.setSystemInfo(
                    "Java Version",
                    System.getProperty("java.version")
            );

            extentReports.setSystemInfo(
                    "Operating System",
                    System.getProperty("os.name")
            );

            extentReports.setSystemInfo(
                    "Environment",
                    "QA"
            );

            extentReports.setSystemInfo(
                    "Application",
                    ConfigReader.getProperty("baseUrl")
            );

            extentReports.setSystemInfo(
                    "Execution Mode",
                    "Parallel"
            );
        }

        return extentReports;
    }
}
