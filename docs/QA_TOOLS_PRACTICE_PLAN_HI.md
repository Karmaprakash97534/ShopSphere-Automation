# ShopSphere QA Tools Practice Plan (Hindi)

## Day 1–2: Framework basics
- `mvn clean test` chalayein. Maven lifecycle, dependency, Surefire aur TestNG suite samjhein.
- `FrameworkSmokeTest` mein assertion add karein.

## Day 3–5: Selenium + POM
- `LoginTest` chalayein; `LoginPage` ke locators/methods dekhein.
- Ek invalid-login test add karein; failure screenshot `target/screenshots` aur Allure attachment check karein.

## Day 6: Cucumber + Allure
- `src/test/resources/features/login.feature` mein scenario steps padhein.
- `mvn -Dtestng.suite=src/test/resources/testng-cucumber.xml test` chalayein; feature → step definition → page object flow explain karein.

## Day 7: API testing (REST Assured)
- HTTP methods, status code, headers, JSON path aur negative assertions practice karein.
- `UsersApiTest` ko tab enable karein jab external API access/contract verify ho; API failure ko app defect samajhne se pehle service status check karein.

## Day 8: Database testing (JDBC/MySQL)
- Local MySQL mein `tools/sql/sample-test-data.sql` execute karein.
- PowerShell mein `SHOPSPHERE_DB_URL`, `SHOPSPHERE_DB_USER`, `SHOPSPHERE_DB_PASSWORD` set karke `mvn -Dtestng.suite=src/test/resources/testng-database.xml test` chalayein.

## Day 9: JMeter
- GUI se `tools/jmeter/shopsphere-smoke.jmx` open karein. Pehle 1 user/1 iteration.
- Response time, throughput, error % aur assertion failure report samjhein. Load badhane se pehle written permission lein.

## Day 10: ZAP security baseline
- Sirf apne local/staging test app par baseline scan karein. HTML/JSON alerts ko severity ke hisaab se review karein; scan ko full penetration test na samjhein.

## Day 11: Grid / BrowserStack
- Local Grid: Docker Compose se Selenium Chrome container start karein aur `SELENIUM_REMOTE_URL` use karein.
- BrowserStack: `.env.example` se env vars set karein; credentials source code/ZIP mein kabhi na daalein.

## Day 12: Jenkins + Jira + Git
- Jenkins mein JDK17, Maven3, Git credentials aur Allure/JUnit report publishing configure karein.
- Jira script se apne Jira project mein sample bug create karein; API token environment variable mein rakhein.
- Git commit mein tests, report screenshot (sensitive data ke bina) aur test evidence include karein.

Interview-ready project explanation: “I built a Java Maven QA automation framework using Selenium, TestNG, Page Object Model, REST Assured, JDBC/MySQL, Cucumber and Allure. I added JMeter/ZAP test assets, remote browser execution via Selenium Grid/BrowserStack, and Jenkins/Jira starter integrations. I validate each integration in an authorized test environment and keep secrets in environment variables.”
