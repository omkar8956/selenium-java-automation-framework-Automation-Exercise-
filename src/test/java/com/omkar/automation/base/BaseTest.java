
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

    private static final ThreadLocal<WebDriver> driverThread =
            new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    @BeforeMethod
    public void setUp() {

        String browser = System.getProperty(
                "browser",
                ConfigReader.getProperty("browser")
        ).toLowerCase();

        switch (browser) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.addArguments(
                        "--disable-notifications",
                        "--disable-popup-blocking",
                        "--disable-infobars"
                );

                if ("true".equalsIgnoreCase(System.getenv("CI"))) {

                    chromeOptions.addArguments(
                            "--headless=new",
                            "--no-sandbox",
                            "--disable-dev-shm-usage",
                            "--window-size=1920,1080"
                    );
                }

                driver = new ChromeDriver(chromeOptions);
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

        driverThread.set(driver);

        driver.manage().window().maximize();

        // CI Diagnostic
        driver.get(ConfigReader.getProperty("baseUrl"));

        System.out.println(
                "========== BROWSER DIAGNOSTICS =========="
        );

        System.out.println(
                "CI Environment: " + System.getenv("CI")
        );

        System.out.println(
                "Browser: " + browser
        );

        System.out.println(
                "Current URL: " + driver.getCurrentUrl()
        );

        System.out.println(
                "Page Title: " + driver.getTitle()
        );

        System.out.println(
                "Page Source Length: " + driver.getPageSource().length()
        );

        System.out.println(
                "Contains Automation Exercise: "
                + driver.getPageSource().contains("Automation Exercise")
        );

        System.out.println(
                "Contains Google Vignette: "
                + driver.getCurrentUrl().contains("google_vignette")
        );

        System.out.println(
                "========================================="
        );

        System.out.println(
                "Browser launched: " + browser
                + " | Thread: " + Thread.currentThread().getId()
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            driverThread.remove();

            driver = null;

            System.out.println(
                    "Browser closed successfully!"
            );
        }
    }
}
