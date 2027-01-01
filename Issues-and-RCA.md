
# Issues and Root Cause Analysis (RCA)

## Selenium Java Automation Framework

**Application Under Test:** Automation Exercise  
**Framework:** Selenium WebDriver + Java + TestNG + Maven  
**CI Platform:** GitHub Actions  
**Browser:** Chrome, Firefox and Edge

This document records the technical issues encountered during framework development, their root causes, corrective actions and preventive measures.

---

## Issue 1: Maven and Java Environment Setup

**Problem**

Maven commands and Java compilation were initially unavailable or not correctly configured in the development environment.

**Root Cause**

Java JDK and Maven installation paths and environment variables needed to be configured.

**Resolution**

- Installed and configured JDK 17.
- Installed Apache Maven.
- Configured system environment variables.
- Verified Java and Maven using their version commands.

**Validation**

```powershell
java -version
javac -version
mvn -version
```

**Preventive Action**

Document the required Java and Maven versions and validate the environment before running the framework.

---

## Issue 2: Selenium Browser Driver Compatibility

**Problem**

Browser automation required a compatible browser and WebDriver setup.

**Root Cause**

Browser automation depends on compatibility between the installed browser and its corresponding driver.

**Resolution**

- Configured ChromeDriver, FirefoxDriver and EdgeDriver.
- Used Selenium 4.55.0.
- Added browser selection through configuration.
- Configured Chrome options for CI execution.

**Preventive Action**

Keep browser and driver versions compatible and review browser compatibility when updating dependencies.

---

## Issue 3: TestNG Test Execution Configuration

**Problem**

Test execution and suite configuration required corrections during framework setup.

**Root Cause**

TestNG suite configuration and test discovery needed to match the framework's package structure.

**Resolution**

- Configured `testng.xml`.
- Added package-based test discovery.
- Registered the custom TestNG listener.
- Configured Maven Surefire to execute the TestNG suite.

**Preventive Action**

Validate TestNG XML syntax and test discovery whenever test packages or suite configuration change.

---

## Issue 4: TestNG Parallel Execution NullPointerException

**Problem**

Parallel test execution resulted in an exception:

```text
NullPointerException:
Cannot invoke IWorker.getTasks() because worker is null
```

**Root Cause**

The failure occurred in TestNG's parallel worker execution path. The exact internal cause was not conclusively established.

**Resolution**

- Disabled parallel execution in `testng.xml`.
- Retained sequential test execution.
- Kept ThreadLocal WebDriver management and ThreadLocal ExtentTest management for thread-safe design.

**Preventive Action**

Reintroduce parallel execution only after validating the TestNG version, listener behavior, WebDriver lifecycle and execution stability.

---

## Issue 5: TestNG Listener ExtentTest NullPointerException

**Problem**

The ExtentReports listener encountered a null ExtentTest reference during CI execution.

**Root Cause**

The listener attempted to update a test report without a valid ExtentTest instance in the current thread.

**Resolution**

- Added defensive ExtentTest initialization.
- Implemented a `getOrCreateExtentTest()` method.
- Added null checks before screenshot capture.
- Removed ThreadLocal report references after test completion.

**Preventive Action**

Ensure that every listener callback safely handles missing report objects and unavailable WebDriver instances.

---

## Issue 6: Excel Test Data File Not Available in GitHub Actions

**Problem**

Excel-based test data execution was not reliable in GitHub Actions.

**Root Cause**

The `.gitignore` configuration excluded the test data workbook, preventing it from being included in the repository.

**Resolution**

- Identified the ignored workbook using Git.
- Removed the conflicting ignore rule.
- Force-added the required Excel workbook to version control.
- Verified that CI could execute the data-driven tests.

**Preventive Action**

Review `.gitignore` rules carefully and confirm that required test resources are tracked using:

```powershell
git status
git ls-files src/test/resources/testdata/
```

---

## Issue 7: Empty Login Credentials and HTML5 Validation

**Problem**

The empty-credentials login test did not behave as expected because the browser performed native form validation.

**Root Cause**

HTML5 input validation prevented form submission when mandatory fields were empty.

**Resolution**

- Added `getEmailValidationMessage()` in `LoginPage.java`.
- Used the browser's validation message to verify the empty email scenario.
- Kept invalid login and empty input scenarios separate.

**Preventive Action**

Identify whether form validation is browser-native or application-generated before designing negative test assertions.

---

## Issue 8: TestNG XML Parsing Error

**Problem**

TestNG reported an XML parsing issue when loading the suite configuration.

**Root Cause**

An extra blank line or whitespace before the XML declaration caused the XML declaration not to appear at the beginning of the document.

**Resolution**

Moved the XML declaration to the first character of `testng.xml`.

```xml
<?xml version="1.0" encoding="UTF-8"?>
```

**Preventive Action**

Ensure that XML declarations are placed at the beginning of XML files without preceding whitespace.

---

## Issue 9: Products Page Navigation Timeout

**Problem**

Products page tests intermittently failed while navigating from the homepage.

**Observed Error**

```text
TimeoutException:
Expected condition failed while waiting for the Products link to be clickable.
```

**Root Cause**

The Products navigation behavior was not reliable in the CI environment. The application sometimes redirected to a Google Vignette URL, and in a later failure the expected Products link was not present in the page DOM.

**Resolution**

Updated `HomePage.java` to:

- Check whether the Products link exists before attempting to click it.
- Click the link when it is available.
- Navigate directly to the Products URL when the link is unavailable.
- Detect the Google Vignette URL and retry using direct navigation.
- Wait for the Products URL before continuing the test.

**Preventive Action**

- Log the current URL and page title during navigation failures.
- Record whether the expected navigation element is present.
- Monitor third-party redirects and application availability.
- Reassess the fallback if the website changes its navigation behavior.

**Important Note**

Direct navigation is a resilience workaround. It does not prove that the original Products navigation link works when the link is absent.

---

## Issue 10: Website Behavior Differences Between Local and CI

**Problem**

The homepage loaded successfully in both environments, but Products navigation behaved differently during GitHub Actions execution.

**Root Cause**

The exact external cause of the different navigation behavior was not conclusively identified. The investigation identified the missing Products element and Google Vignette redirects as observed failure conditions.

**Resolution**

Added browser diagnostics in `BaseTest.java`:

- CI environment status
- Browser name
- Current URL
- Page title
- Page source length
- Presence of expected application text
- Google Vignette URL detection

Used the diagnostic output to distinguish homepage loading from subsequent navigation failures.

**Preventive Action**

Retain useful CI diagnostics and capture screenshots and page information when navigation fails.

---

## Issue 11: GitHub Actions Browser Setup

**Problem**

The CI environment needed a reliable browser setup for headless Selenium execution.

**Root Cause**

GitHub-hosted Linux runners require browser installation and suitable headless browser options.

**Resolution**

- Added Google Chrome installation to the GitHub Actions workflow.
- Configured headless Chrome for CI.
- Added `--no-sandbox` and `--disable-dev-shm-usage`.
- Configured the CI window size.
- Set up Java 17 using the Temurin distribution.

**Preventive Action**

Keep the browser installation and Java setup steps explicit in the workflow and review them when GitHub runner images change.

---

## Issue 12: Configuration Management Across Local and CI Environments

**Problem**

The framework needed to use different configuration values locally and in GitHub Actions without exposing credentials.

**Root Cause**

Local configuration files and CI environment variables needed a consistent configuration-loading mechanism.

**Resolution**

- Implemented `ConfigReader.java`.
- Added environment-variable overrides.
- Configured GitHub Secrets for test credentials.
- Used environment variables for application URL and browser settings.
- Excluded the local configuration file from Git tracking.

**Preventive Action**

Never commit real credentials. Continue using GitHub Secrets and environment-variable overrides for CI execution.

---

## Issue 13: Java Compilation Error in HomePage.java

**Problem**

Maven compilation failed with:

```text
reached end of file while parsing
```

**Root Cause**

A closing curly brace was missing in the Java source file after editing the Products navigation method.

**Resolution**

Replaced the incomplete `HomePage.java` implementation with a complete class containing correctly balanced braces.

**Preventive Action**

Use IDE formatting and compilation checks after replacing or editing complete Java methods and classes.

---

## Final Validation

The following validation activities were completed during framework development:

- Java and Maven environment verification.
- Selenium browser setup.
- TestNG suite configuration.
- Page Object Model implementation.
- Excel-based data-driven testing.
- Login positive and negative scenarios.
- ExtentReports integration.
- Failure screenshot capture.
- Cross-browser execution.
- GitHub Secrets configuration.
- GitHub Actions CI setup.
- Local Maven test execution.
- GitHub Actions execution after Products navigation changes.

**Final outcome:** Local execution passed and the latest GitHub Actions workflow passed after the Products navigation resilience changes.

---

## Lessons Learned

1. A test passing locally does not guarantee that it will pass in CI.
2. Explicit waits should be combined with reliable element and navigation checks.
3. Test data files must be included in version control when CI depends on them.
4. Test listeners should handle null objects and thread lifecycle carefully.
5. Parallel execution should be enabled only after framework stability is verified.
6. Environment variables and secrets provide safer configuration management.
7. Diagnostic logging makes CI failures easier to investigate.
8. Workarounds should be documented separately from confirmed root causes.

**Document:** Issues and Root Cause Analysis  
**Project:** Selenium Java Automation Framework
