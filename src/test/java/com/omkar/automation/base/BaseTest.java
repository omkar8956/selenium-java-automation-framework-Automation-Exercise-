
package com.omkar.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.omkar.automation.utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;

    private static WebDriver currentDriver;

    public static WebDriver getDriver() {
        return currentDriver;
    }

    @BeforeMethod
    public void setUp() {

        String browser = ConfigReader
                .getProperty("browser")
                .toLowerCase();

        switch (browser) {

            case "chrome":

                ChromeOptions options = new ChromeOptions();

                // Run Chrome headlessly in GitHub Actions
                if ("true".equalsIgnoreCase(System.getenv("CI"))) {
                    options.addArguments(
                            "--headless=new",
                            "--no-sandbox",
                            "--disable-dev-shm-usage",
                            "--window-size=1920,1080"
                    );
                }

                driver = new ChromeDriver(options);
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }

        currentDriver = driver;

        driver.manage().window().maximize();

        System.out.println("Browser launched: " + browser);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            currentDriver = null;

            System.out.println("Browser closed successfully!");
        }
    }
}
