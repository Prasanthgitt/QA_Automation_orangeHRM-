# OrangeHRM Automation Framework

End-to-end UI test automation framework for the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com/), built with **Selenium WebDriver + Java + Cucumber (BDD) + TestNG**, following the **Page Object Model**.

## Tech Stack
- Java 17
- Selenium WebDriver 4
- Cucumber (Gherkin / BDD)
- TestNG
- Maven
- WebDriverManager (auto driver binary management)
- Log4j2
- ExtentReports / Cucumber HTML reports

## Framework Design
- **Page Object Model (POM)** — each page (`LoginPage`, `DashboardPage`, `PimPage`) encapsulates its own locators and actions, all extending a shared `BasePage` with reusable explicit-wait helpers.
- **ThreadLocal WebDriver** via `DriverFactory` — safe for parallel execution, no shared driver state across threads.
- **Externalized config** — `config.properties` holds the base URL, browser choice, and headless flag, so nothing is hardcoded.
- **Cucumber + TestNG bridge** — `TestRunner` extends `AbstractTestNGCucumberTests`, so scenarios run under TestNG's runner/reporting while still being authored in Gherkin.
- **Hooks** — automatic driver setup/teardown per scenario, with a screenshot attached to the report on any failure.

## Project Structure
```
orangehrm-automation-framework/
├── pom.xml
├── testng.xml
├── src/
│   ├── main/java/com/orangehrm/
│   │   ├── pages/          # Page Object classes (LoginPage, DashboardPage, PimPage, BasePage)
│   │   └── utils/          # DriverFactory, ConfigReader
│   └── test/
│       ├── java/com/orangehrm/
│       │   ├── stepdefinitions/   # Cucumber step definitions + Hooks
│       │   └── runners/           # TestRunner (Cucumber-TestNG bridge)
│       └── resources/
│           ├── features/          # Gherkin .feature files
│           ├── config.properties
│           └── log4j2.xml
```

## Scenarios Covered
- **Login** — valid login redirects to dashboard; invalid credential combinations show the expected error (data-driven via `Scenario Outline`).
- **PIM (employee management)** — add a new employee and verify the saved record; search for an employee by name and verify it appears in results.

## Getting Started

### Prerequisites
- JDK 17+
- Maven 3.8+
- Chrome or Firefox installed (driver binaries are handled automatically by WebDriverManager)

### Clone & Run
```bash
git clone https://github.com/<your-username>/orangehrm-automation-framework.git
cd orangehrm-automation-framework
mvn clean test
```

### Run a specific tag
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

### Reports
After a run, open:
- `target/cucumber-reports/cucumber-report.html` — Cucumber HTML report
- `target/logs/automation.log` — execution log

## Notes
This project targets OrangeHRM's public demo instance, which is reset periodically and shared by many users worldwide — so data-dependent scenarios (like PIM search) may occasionally need re-running if demo data has been changed by another user. This is expected behavior for a public demo environment, not a framework defect.

## Possible Extensions
- Add a `RestAssured` module to cover OrangeHRM's API endpoints alongside the UI layer
- Wire up a `Jenkinsfile` for CI/CD execution on every push
- Add Allure reporting as an alternative to the default Cucumber HTML report
- Parameterize browser/environment via Maven profiles for cross-browser runs
