# Selenium Java Automation Framework

A Selenium automation testing framework built using Java, TestNG, Maven, and Page Object Model (POM). This project automates test scenarios on the Automation Exercise website.

## Tech Stack

- Java 17
- Selenium WebDriver 4.55.0
- TestNG 7.12.0
- Maven
- Page Object Model (POM)
- Extent Reports
- Git & GitHub

## Framework Features

- Page Object Model design pattern
- TestNG test execution
- Data-driven testing using TestNG DataProvider
- Configurable browser execution
- Explicit waits
- Extent HTML reporting
- Automatic screenshots on test failure
- Maven-based test execution
- GitHub version control

## Project Structure

```text
selenium-java-automation-framework
├── src
│   ├── main
│   │   └── java
│   │       └── com/omkar/automation
│   │           ├── pages
│   │           └── utils
│   └── test
│       ├── java
│       │   └── com/omkar/automation
│       │       ├── base
│       │       ├── reports
│       │       ├── tests
│       │       └── utils
│       └── resources
│           ├── config.properties
│           └── testng.xml
├── pom.xml
└── .gitignore