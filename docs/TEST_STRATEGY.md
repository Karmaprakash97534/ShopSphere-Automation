# Test Strategy (Starter)

## Scope
UI functional testing, API contract checks, database validation, regression, browser compatibility, and non-functional test planning for the ShopSphere sample e-commerce workflow.

## Test levels
- Unit/component: application-owned unit tests (requires application source).
- API: REST Assured against a controlled test API.
- UI: Selenium + TestNG using Page Objects.
- Database: JDBC checks against a dedicated test database.
- Performance: JMeter plans to be added after service endpoints and workload are known.
- Security: OWASP ZAP baseline scan only against an explicitly authorized test environment.

## Entry criteria
Stable test environment, test accounts, test data, accessible endpoints, approved scope.

## Exit criteria
Planned tests executed; failures triaged; critical/high defects resolved or formally accepted; report reviewed.

## Risks
External demo systems can change or become unavailable. Keep test data isolated. Never run load or security tests against systems without written authorization.
