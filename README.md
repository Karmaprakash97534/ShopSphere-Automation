# ShopSphere Enterprise Automation Framework 🧪

**Java · Selenium WebDriver · TestNG · Maven · Cucumber BDD · REST Assured · Allure**

A portfolio-focused QA automation framework demonstrating maintainable UI automation, API test examples, reusable Page Objects, reporting, and CI pipeline templates.

> **Project type:** Learning and portfolio framework. The examples use public demo services and optional local database setup. External sites can change or become unavailable; always run the suite in your own environment before using its results as evidence.

## ✨ Highlights

- Selenium WebDriver UI automation with Page Object Model (POM)
- TestNG suites, assertions, listeners, and failure screenshots
- Cucumber BDD runner and step definitions
- REST Assured API testing example
- Optional JDBC / MySQL helper and database smoke test
- Allure reporting and Log4j2 logging
- GitHub Actions workflow and Jenkins pipeline template
- Optional Playwright TypeScript practice module and Docker Selenium Grid setup

## 🧰 Technology Stack

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A?style=flat-square&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-Testing-FF6C37?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-23D96C?style=flat-square&logo=cucumber&logoColor=white)
![REST Assured](https://img.shields.io/badge/REST_Assured-API_Testing-6DB33F?style=flat-square)
![Allure](https://img.shields.io/badge/Allure-Reports-FF4B4B?style=flat-square)

## 🚀 Quick Start

### Prerequisites
- JDK 17 or newer
- Maven
- Chrome for the sample UI test
- Internet access for first dependency download and public demo targets

### Run the default suite

```bash
mvn clean test
```

### Run the UI suite

```bash
mvn -Dtestng.suite=src/test/resources/testng-ui.xml test
```

### Run the Cucumber suite

```bash
mvn -Dtestng.suite=src/test/resources/testng-cucumber.xml test
```

### Generate the Allure report

```bash
mvn io.qameta.allure:allure-maven:3.1.0:serve
```

TestNG reports are written under `target/surefire-reports/`; Allure raw results are written under `target/allure-results/`.

## 🗂️ Project Structure

```text
src/
├── main/java/com/shopsphere/
│   ├── config/       # Configuration reader
│   ├── driver/       # WebDriver factory
│   ├── pages/        # Page Object classes
│   └── utils/        # JDBC helper
└── test/
    ├── java/com/shopsphere/
    │   ├── api/      # REST Assured examples
    │   ├── smoke/    # Framework smoke tests
    │   ├── ui/       # Selenium UI tests
    │   ├── cucumber/ # BDD runner and step definitions
    │   └── database/ # JDBC smoke test
    └── resources/    # TestNG suites and configuration
```

## 🖥️ React & Angular Storefront Demos

Two responsive frontend portfolio demos are included separately from the Java QA automation framework:

- **React + Vite:** [React storefront](frontend/react-storefront/README.md) — product search, category filters, interactive bag, INR pricing, and responsive layout.
- **Angular:** [Angular storefront](frontend/angular-storefront/README.md) — standalone component, typed product model, search, category filters, and interactive bag.

Both use sample product data. Backend integration, authentication, checkout, and payments are not connected. Run each frontend independently using the instructions in its folder. These demos are suitable for frontend practice and Playwright UI test scenarios; build and browser tests should be run before presenting them as verified.

### Frontend E2E Testing

Playwright regression tests for both storefront demos cover initial rendering, product search, category filters, shopping-bag interactions, price display, and mobile viewport smoke checks. See [Frontend Playwright Tests](frontend/e2e/README.md). GitHub Actions runs these tests and uploads the HTML report as an artifact.


### Latest CI Test Report · Showcase

![ShopSphere CI test report](docs/images/showcase2-ci-report.svg)

Latest verified GitHub Actions run: **React build passed · Angular build passed · Playwright 8/8 passed · Selenium/TestNG Maven workflow passed**. [View workflow run and uploaded Playwright evidence](https://github.com/Karmaprakash97534/ShopSphere-Automation/actions/runs/51644987944). This graphic summarizes that specific CI run; it is not a claim that every possible application defect has been eliminated.

## 🔍 What this project demonstrates

| QA skill | Evidence in project |
|---|---|
| UI automation | Selenium WebDriver and Page Objects |
| Test organization | TestNG suites and reusable utilities |
| BDD | Cucumber feature and step-definition structure |
| API testing | REST Assured example |
| Reporting | Allure results and failure screenshots |
| Logging | Log4j2 |
| Database basics | Optional JDBC / MySQL helper |
| CI practice | GitHub Actions and Jenkins templates |

## ⚙️ Configuration & Safety

Update `src/test/resources/config.properties` for browser, base URL, headless mode, and wait settings. Database examples read credentials from environment variables:

- `SHOPSPHERE_DB_URL`
- `SHOPSPHERE_DB_USER`
- `SHOPSPHERE_DB_PASSWORD`

Never commit passwords, tokens, customer data, or production credentials. Use only systems you own or are authorized to test.

## 🤖 AI-Assisted QA Toolkit

The `tools/ai-test-assistant/` folder contains two review-first utilities:

- **Test case generator:** turns a written requirement into structured positive, negative, boundary, and security test ideas.
- **Playwright failure analyzer:** reads a Playwright JSON report, extracts failed/timed-out/interrupted results, and can request debugging hypotheses from local Ollama.

Example:

```bash
npx playwright test --reporter=json > playwright-report.json
python tools/ai-test-assistant/analyze_playwright_failures.py --report playwright-report.json
```

Use `--no-ai` to create a deterministic failure summary without contacting an AI endpoint. These tools do not execute or repair tests. Review AI suggestions and verify them with traces, logs, and reruns. See [AI assistant documentation](tools/ai-test-assistant/README.md).

## 🧪 Regression Test Strategy

A documented regression matrix covers login, product inventory, cart, checkout, API, change-based test selection, and release exit criteria. See [Regression Test Strategy](docs/regression-test-strategy.md). The matrix is a test-planning guide; execute and record the relevant tests before claiming coverage or release readiness.

## 📌 Next Improvements

- Expand controlled API coverage and schema assertions
- Add cross-browser execution and parallel test strategy
- Publish fresh CI test reports as workflow artifacts
- Add test data management and environment-specific configuration
- Add more negative, boundary, and accessibility scenarios

## 👨‍💻 Author

**Prakash Vishwakarma**  
[GitHub](https://github.com/Karmaprakash97534) · [LinkedIn](https://www.linkedin.com/in/prakash-vishwakarma-b01a891a0) · [QA Portfolio](https://karmaprakash97534.github.io/prakash-qa-portfolio/)

