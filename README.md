# API Test Automation Framework

A production-grade API test automation framework built with Java, Rest Assured, and Cucumber BDD. Designed to demonstrate scalable test architecture for enterprise-level applications.

## Tech Stack

| Tool | Purpose |
|------|---------|
| Java 17 | Core language |
| Rest Assured 5.4 | API testing library |
| Cucumber 7 | BDD framework |
| JUnit 4 | Test runner |
| Maven | Build and dependency management |
| GitHub Actions | CI/CD pipeline |

## Design Decisions

- **BDD with Cucumber** — test scenarios written in plain English so non-technical stakeholders can review and validate coverage
- **Layered architecture** — ApiClient handles all HTTP concerns, StepDefs handle business logic, keeping code clean and maintainable
- **ConfigReader** — environment-specific config externalized from code, making it easy to switch between dev/staging/prod environments
- **CI/CD integration** — tests run automatically on every push, catching regressions before they reach production

## Prerequisites

- Java 17+
- Maven 3.9+

## Setup and Run

Clone the repository and run:

    git clone https://github.com/urvipatel15/api-test-automation-framework.git
    cd api-test-automation-framework
    mvn clean test

## Test Reports

After execution, reports are generated at target/cucumber-reports/report.html

CI/CD reports are uploaded as artifacts on every GitHub Actions run.

## Author

**Urvi Patel** — Senior SDET | 10+ years in QA Engineering
Specializing in test automation architecture for fintech and banking domains.
