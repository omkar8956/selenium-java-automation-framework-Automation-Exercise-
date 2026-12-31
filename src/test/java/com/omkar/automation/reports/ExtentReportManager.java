
package com.omkar.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extentReports;

    public static ExtentReports getReportInstance() {

        if (extentReports == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            sparkReporter.config().setDocumentTitle("Selenium Automation Report");
            sparkReporter.config().setReportName("Automation Test Execution Report");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            extentReports.setSystemInfo("Tester", "Omkar");
            extentReports.setSystemInfo("Framework", "Selenium + Java + TestNG");
            extentReports.setSystemInfo("Browser", "Chrome");
        }

        return extentReports;
    }
}
