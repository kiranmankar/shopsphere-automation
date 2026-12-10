# ShopSphere – E-commerce Automation Framework

A Java-based UI test automation framework for validating core e-commerce workflows using Selenium WebDriver, TestNG and Maven.

## Tech Stack

- Java 17
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Maven
- Log4j2
- Allure Reporting
- Page Object Model (POM)

## Application Under Test

[Automation Exercise](https://automationexercise.com/)

## Key Features

- User registration and login validation
- Data-driven authentication testing using TestNG DataProviders
- Product catalogue and search validation
- Product details verification
- Shopping cart operations
- Checkout and order placement
- Explicit waits and synchronization
- Centralized browser and configuration management
- ThreadLocal WebDriver management
- TestNG listeners
- Logging with Log4j2
- Allure reporting integration
- Configurable browser execution

## Framework Architecture

```text
shopsphere-automation
│
├── src/main/java/com/shopsphere
│   ├── config
│   │   └── ConfigManager.java
│   ├── driver
│   │   └── DriverFactory.java
│   ├── pages
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── RegistrationPage.java
│   │   ├── ProductsPage.java
│   │   ├── ProductDetailsPage.java
│   │   ├── CartPage.java
│   │   ├── CheckoutPage.java
│   │   └── PaymentPage.java
│   └── utils
│       └── WaitUtils.java
│
├── src/test/java/com/shopsphere
│   ├── base
│   ├── dataproviders
│   ├── listeners
│   └── tests
│       ├── authentication
│       ├── cart
│       ├── checkout
│       ├── configuration
│       ├── products
│       └── smoke
│
├── src/test/resources
│   ├── config.properties
│   ├── log4j2.xml
│   └── testng.xml
│
├── pom.xml
└── README.md
```

## Prerequisites

- Java JDK 17 or later
- Maven
- Eclipse IDE or another Java IDE
- Google Chrome browser

## Setup

Clone the repository:

```bash
git clone https://github.com/kiranmankar/shopsphere-automation.git
```

Navigate into the project:

```bash
cd shopsphere-automation
```

Install dependencies and compile:

```bash
mvn clean install -DskipTests
```

## Configuration

Update `src/test/resources/config.properties`:

```properties
base.url=https://automationexercise.com
environment=qa
browser=chrome
headless=false
implicit.wait=0
explicit.wait=20
page.load.timeout=60
screenshot.on.failure=true
```

### ChromeDriver Configuration

The framework supports an optional `CHROMEDRIVER_PATH` environment variable.

Windows CMD example:

```cmd
set CHROMEDRIVER_PATH=C:\path\to\chromedriver.exe
```

If not configured, Selenium Manager handles driver resolution.

## Test Execution

Run the complete test suite:

```bash
mvn clean test
```

Run a specific test class:

```bash
mvn -Dtest=LoginTest test
```

## Test Execution Results

**Latest verified full regression run: December 9, 2026**

| Metric | Result |
|---|---:|
| Total tests | 15 |
| Passed | 15 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

Chrome was used for the verified regression execution. Firefox and Edge driver configuration is present but has not yet been validated through equivalent full test runs.

## Reporting and Logging

- TestNG manages test execution.
- Allure TestNG integration supports test reporting.
- Log4j2 provides execution logs.
- TestNG listeners manage test lifecycle events and failure handling.

## Project Scope

This project focuses on web UI automation. API automation is maintained as a separate project.

## Author

**Kiran Mankar**

GitHub: https://github.com/kiranmankar

---

*This project is developed for practical learning and demonstration of software test automation engineering concepts.*