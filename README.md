# Cucumber BDD Selenium Automation Framework

## Project Overview
A Java-based Selenium automation framework implementing Behaviour-Driven Development (BDD) using Cucumber, TestNG, and Maven.

The framework follows the Page Object Model (POM) design pattern and supports reusable test steps, scenario-based execution, failure screenshots, and automated reporting.

## Technology Stack
- Java 21
- Selenium WebDriver 4.38.0
- Cucumber 7.20.1
- TestNG 7.11.0
- Maven 3.10.3
- Allure Reports 2.29.1
- AssertJ
- IntelliJ IDEA
- Git and GitHub

## Framework Features
- BDD implementation using Gherkin feature files.
- Page Object Model architecture.
- ThreadLocal WebDriver management.
- Cucumber Hooks for browser setup and teardown.
- Externalized test data and configuration.
- Tag-based and individual scenario execution.
- Automatic failure screenshot capture.
- Cucumber HTML and JSON reports.
- Allure reporting integration.

## Configuration
1. Copy `src/main/resources/Dataproperties.example`.
2. Rename the copied file to `Dataproperties`.
3. Provide your own test credentials and configuration values.
4. Never commit the local `Dataproperties` file.

## Execution Commands

Run all scenarios:

```bash
mvn clean test
```

Run negative scenarios:

```bash
mvn clean test -Dcucumber.filter.tags="@Negative"
```

Run positive scenarios:

```bash
mvn clean test -Dcucumber.filter.tags="@Positive"
```

Run the complete Login feature:

```bash
mvn clean test -Dcucumber.features=src/test/resources/Login.feature
```

## Reporting

### Cucumber Reports
Generated under:

`target/cucumber-reports/`

- cucumber.html
- cucumber.json

### Allure Reports

Generate and open the report:

```bash
allure serve allure-results
```

## Failure Handling
When a scenario fails, the framework captures a browser screenshot and attaches it to the Cucumber scenario and Allure report.

## Project Status
Framework development and local regression validation are in progress.