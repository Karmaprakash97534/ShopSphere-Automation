# ShopSphere: complete QA tools practice map

This project includes working starter integrations and safe templates. A tool is not “fully operational” until you configure your own target, accounts, environment and run it.

## Tools included in the ZIP

| Tool | Starter included | How to use |
|---|---|---|
| Java 17 + Maven | `pom.xml`, Maven lifecycle | `mvn clean test` |
| Selenium WebDriver | Page Object Model + demo login | `mvn -Dtestng.suite=src/test/resources/testng-ui.xml test` |
| TestNG | suite, assertions, listener | `mvn test` |
| Allure | TestNG + Cucumber adapters, failure screenshots | Generate report; see `ALLURE_FAILURE_SCREENSHOTS.md` |
| Log4j2 | `log4j2.xml` | Logs in `logs/` |
| REST Assured | API sample test | See README; enable/run after checking API availability |
| JDBC + MySQL | `DatabaseUtil`, optional DB smoke test, SQL sample | Set `SHOPSPHERE_DB_*`, run `mvn -Dtestng.suite=src/test/resources/testng-database.xml test` |
| Playwright (TypeScript) | `tools/playwright` test/config | `cd tools/playwright; npm install; npx playwright install chromium; npm test` |
| Postman + Newman | Collection with request assertions | Import collection; `newman run tools/postman/shopsphere-api-practice.postman_collection.json` |
| Cucumber | Feature, steps, TestNG runner | `mvn -Dtestng.suite=src/test/resources/testng-cucumber.xml test` |
| JMeter | `tools/jmeter/shopsphere-smoke.jmx` | Open in JMeter GUI or `jmeter -n -t tools/jmeter/shopsphere-smoke.jmx -l target/jmeter-results.jtl` |
| OWASP ZAP | Baseline scan PowerShell script | `.\tools\zap\baseline-scan.ps1 -TargetUrl https://YOUR-AUTHORIZED-TEST-HOST` |
| BrowserStack | RemoteDriver support + `.env.example` | PowerShell: `$env:BROWSERSTACK_USERNAME="..."; $env:BROWSERSTACK_ACCESS_KEY="..."; mvn -Dtestng.suite=src/test/resources/testng-ui.xml test` |
| Selenium Grid / Docker | `docker-compose.yml`, Dockerfile | `docker compose up -d selenium-chrome`; set `SELENIUM_REMOTE_URL=http://localhost:4444/wd/hub` then `mvn -Dtestng.suite=src/test/resources/testng-ui.xml test` |
| GitHub Actions | `.github/workflows/maven-tests.yml` | Push/PR to trigger Maven workflow |
| Jenkins | `Jenkinsfile` | Configure JDK17/Maven tools and run Pipeline |
| Jira | REST API PowerShell issue creator | Set Jira env vars then `.\tools\jira\create-issue.ps1` |
| Git / GitHub | project repository workflow docs | `git status`, `git add`, `git commit`, push to your repo |

## Recommended practice order

1. Run framework smoke tests and understand Maven/TestNG.
2. Run Selenium login; inspect Page Objects and failure screenshot.
3. Run Cucumber scenario and view Allure report.
4. Enable REST Assured test only after checking the API contract/service.
5. Set up a local test DB, load `tools/sql/sample-test-data.sql`, then run JDBC test.
6. Run JMeter with one virtual user first; increase load only with permission and a safe test environment.
7. Run ZAP baseline only against a system you own or have written permission to scan.
8. Try Selenium Grid in Docker; then configure BrowserStack credentials.
9. Push to Git and execute through Jenkins. Use Jira script to file a sample bug in your own project.

## Security notes

- Never commit passwords, API tokens, DB credentials, or BrowserStack keys.
- Do not run load tests or security scans against public/production systems without explicit authorization.
- BrowserStack/Jira require accounts and network access. Jenkins requires a configured agent/plugins.
- JMeter and ZAP are separate tools and must be installed or run via Docker.
- The project uses sample/demo targets; replace them with your approved test environment before job use.
