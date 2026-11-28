# ShopSphere Enterprise Automation Framework

An Eclipse-ready Maven-based QA automation portfolio framework. It includes Selenium UI automation using the Page Object Model (POM), TestNG, Cucumber BDD, REST Assured examples, optional JDBC/MySQL connectivity, Log4j2 logging, Allure reporting, GitHub Actions CI, and a Jenkins pipeline template.

> **Important:** This is a learning and portfolio framework, not a production application. The UI/Cucumber examples use a public demo site and need internet access; API and database examples are optional and may depend on external services or local setup. A local run on November 27, 2026 completed with 9 tests passed and 0 failures. Re-run tests in your own environment before relying on results. Never commit real credentials or production data.

## Requirements
- Windows 10/11
- JDK 17 or newer (not only a JRE; the project compiles for Java release 17)
- Eclipse IDE with Maven support (m2e)
- Internet connection for the first Maven dependency download
- Chrome browser for the sample UI test

## Import into Eclipse
1. Extract the ZIP to a simple path, e.g. `C:\\QA\\ShopSphere-Automation`.
2. Open Eclipse.
3. Select **File → Import → Maven → Existing Maven Projects**.
4. Browse to the extracted `ShopSphere-Automation` folder.
5. Select the detected `pom.xml`, then **Finish**.
6. Right-click the project → **Maven → Update Project** → select **Force Update** only if dependencies are not resolving.
7. Set Eclipse JRE: **Window → Preferences → Java → Installed JREs** and select a JDK 17 or newer installation.

## Verify the starter project
Open Command Prompt in the project folder and run:

```bat
java -version
javac -version
mvn -version
mvn clean test
```

Expected result: **BUILD SUCCESS** when Maven dependencies download successfully and the public demo site is reachable. The default suite includes framework smoke checks and demo UI/BDD tests; offline runs may fail at browser/site setup.

## Run the demo UI test
The sample uses the public SauceDemo training site and publicly documented demo credentials. Run the dedicated suite:
```bat
mvn -Dtestng.suite=src/test/resources/testng-ui.xml test
```

Selenium Manager (included with Selenium 4) normally resolves the browser driver automatically. Network/proxy restrictions or browser incompatibility can prevent driver setup.

## Run the optional API example
The sample API test targets `https://reqres.in` and is disabled by default to keep the default suite deterministic:
1. Open `src/test/java/com/shopsphere/tests/api/UsersApiTest.java` and change `@Test(enabled = false)` to `@Test`.
2. Run `mvn -Dtestng.suite=src/test/resources/testng-api.xml test`.

The external API may change, require an API key, rate-limit, or be unavailable. Treat failures caused by the external service separately from framework defects.

## Configuration
Edit `src/test/resources/config.properties`.
- `browser`: chrome / firefox / edge
- `baseUrl`: application URL
- `headless`: true / false
- `implicitWaitSeconds`: implicit wait setting (prefer explicit waits in page objects)

For real environments, use environment variables or a secrets manager for passwords and tokens. Do not commit secrets.

## Database testing
`DatabaseUtil` reads connection details from environment variables:
- `SHOPSPHERE_DB_URL`
- `SHOPSPHERE_DB_USER`
- `SHOPSPHERE_DB_PASSWORD`

Example (PowerShell, current terminal only):

```powershell
$env:SHOPSPHERE_DB_URL="jdbc:mysql://localhost:3306/shopsphere"
$env:SHOPSPHERE_DB_USER="root"
$env:SHOPSPHERE_DB_PASSWORD="your-local-password"
```

No database is created automatically. Create a local test database and schema before writing DB assertions.

## Reports and logs
- TestNG results: `target/surefire-reports/`
- Allure raw results: `target/allure-results/` (generated after test execution)
- Logs: `logs/shopsphere.log`

Generate and open the Allure HTML report with the Maven plugin (a separately installed `allure` command is not required):
```bat
mvn io.qameta.allure:allure-maven:3.1.0:serve
```

## Git
```bat
git init
git add .
git commit -m "Initial ShopSphere automation framework"
```

## Jenkins
`Jenkinsfile` is a minimal declarative pipeline. Configure a Jenkins agent with JDK 17 and Maven available, then create a Pipeline job pointing to this repository.

## Folder map
```text
src/main/java/com/shopsphere/
  config/       Configuration reader
  driver/       WebDriver factory
  pages/        Page Object classes
  utils/        JDBC helper
src/test/java/com/shopsphere/
  api/          REST Assured examples
  smoke/        Deterministic framework smoke tests
  ui/           Selenium UI examples
  cucumber/     Cucumber runner and step definitions
  database/     JDBC smoke test
src/test/resources/
  config.properties
  testng.xml
  log4j2.xml
```

## Next development stages
1. Keep the README, architecture notes and test evidence aligned with the current code.
2. Expand API tests against a controlled test API.
3. Add database assertions after configuring a local test database.
4. Add cross-browser and parallel execution where the test environment supports it.
5. Expand manual test cases and performance/security test plans for authorized environments.
6. Review GitHub Actions runs and publish current test reports as workflow artifacts.

A test framework cannot be honestly guaranteed “bug-free”; run the checks in your own environment and investigate every failure.
## Failure screenshots in Allure

The TestNG listener saves a screenshot under `target/screenshots/` and attaches it to
the failed test in Allure. See `docs/ALLURE_FAILURE_SCREENSHOTS.md` for run and
verification steps.

## All QA tools included (practice pack)
This enhanced ZIP includes starter assets for Cucumber, Playwright, Postman/Newman, JMeter, OWASP ZAP, BrowserStack, Selenium Grid/Docker, Jira, JDBC/MySQL, Jenkins and GitHub Actions in addition to Selenium, TestNG, Maven, REST Assured, Allure and Log4j2. Open `docs/TOOLS_ROADMAP.md` for exact commands and prerequisites.

### Quick start (Windows PowerShell)
```powershell
mvn clean test
mvn io.qameta.allure:allure-maven:3.1.0:serve
# Cucumber only
mvn -Dtestng.suite=src/test/resources/testng-cucumber.xml test
# Optional JDBC test (set SHOPSPHERE_DB_URL / USER / PASSWORD first)
mvn -Dtestng.suite=src/test/resources/testng-database.xml test
```

### Docker Selenium Grid (optional)
```powershell
docker compose up -d selenium-chrome
$env:SELENIUM_REMOTE_URL='http://localhost:4444/wd/hub'
mvn -Dtestng.suite=src/test/resources/testng-ui.xml test
docker compose down
```

### JMeter / ZAP / Jira / BrowserStack
Starter files and commands are in `tools/`. Configure your own target and accounts; keep secrets in environment variables. Use performance/security tools only on systems you own or are authorized to test.

### Playwright TypeScript (additional practice module)
```powershell
cd tools/playwright
npm install
npx playwright install chromium
npm test
```

### Postman / Newman
Import `tools/postman/shopsphere-api-practice.postman_collection.json` in Postman, or run it with Newman as described in `tools/postman/README.md`.


---

## Professional portfolio enhancements

This project is structured as a practical QA Automation Engineer portfolio. It includes:

- Selenium WebDriver with Java 17 and Maven
- TestNG suites and Page Object Model (POM)
- Explicit waits and thread-local WebDriver lifecycle
- UI scenarios for login, logout, cart and checkout, including invalid-login validation
- REST Assured API test starter (external API example is disabled by default)
- Cucumber BDD example
- Allure attachments and failure screenshots
- GitHub Actions CI and Jenkins pipeline examples
- Optional Selenium Grid / Docker and JDBC practice assets

### Prerequisites

- JDK 17 (configure `JAVA_HOME` and add `%JAVA_HOME%\\bin` to `PATH` on Windows)
- Maven 3.8+
- Chrome, Edge or Firefox browser
- Git (for version control)
- Docker Desktop only for optional Selenium Grid execution

Verify your setup:

```powershell
java -version
mvn -version
```

### Run from Windows PowerShell

```powershell
# From the project root (the folder containing pom.xml)
mvn clean test

# UI suite only
mvn -Dtestng.suite=src/test/resources/testng-ui.xml clean test

# API suite (example is disabled until you configure a live test API)
mvn -Dtestng.suite=src/test/resources/testng-api.xml clean test

# Cucumber suite only
mvn -Dtestng.suite=src/test/resources/testng-cucumber.xml clean test
```

### Runtime configuration

Defaults are in `src/test/resources/config.properties`. Environment variables override
supported settings. Examples:

```powershell
$env:SHOPSPHERE_BROWSER = "chrome"
$env:SHOPSPHERE_HEADLESS = "true"
$env:SHOPSPHERE_BASE_URL = "https://www.saucedemo.com"
mvn clean test
```

For Selenium Grid, set:

```powershell
$env:SELENIUM_REMOTE_URL = "http://localhost:4444/wd/hub"
mvn -Dtestng.suite=src/test/resources/testng-ui.xml clean test
```

For Docker Compose, start the grid with `docker compose up -d selenium-chrome`,
then use the remote URL above. Stop it with `docker compose down`.

### Reports and evidence

- TestNG / Surefire: `target/surefire-reports/`
- Allure raw results: `target/allure-results/`
- Failure screenshots: `target/screenshots/`
- Application logs: `logs/`

Generate and open the Allure report using the Maven plugin (no separately installed Allure CLI is required):

```powershell
mvn io.qameta.allure:allure-maven:3.1.0:serve
```

### Latest verified local test execution

On November 27, 2026, the complete Maven test run reported:

| Metric | Result |
|---|---:|
| Tests run | 9 |
| Passed | 9 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | BUILD SUCCESS |

This is a recorded local result, not a guarantee that every future run or environment will produce the same outcome.

### Portfolio presentation checklist

1. Run `mvn clean test` locally and review every failure.
2. Confirm the GitHub Actions workflow passes in your own repository.
3. Add screenshots of successful CI and Allure reports to your portfolio README.
4. Replace demo credentials only with credentials for an authorized test environment.
5. Keep API keys, database passwords and cloud-testing credentials in environment variables or CI secrets. Never commit secrets.
6. Describe which scenarios you personally implemented and can explain in an interview.

**Important:** Browser, network, external API, database and CI behavior must be verified in your environment. The 9/9 result above records one successful local execution; it does not guarantee future runs or external-service availability.
