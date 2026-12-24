# ShopSphere Regression Test Strategy

## Purpose

Define a repeatable regression approach for the ShopSphere learning and portfolio framework. This is a proposed test strategy; execute the relevant suites against a running, configured application before reporting results.

## Test layers

| Layer | Main coverage | When to run |
|---|---|---|
| Smoke | Application opens, login page loads, core API health responds | Every build or deployment |
| Sanity | A focused change works in its target feature | After a small bug fix or feature change |
| Regression | Existing critical flows still work across affected areas | Before merge/release and after shared-component changes |
| API | Status codes, response schema, required fields, negative inputs, CRUD behavior | Every API change |
| UI | Login, inventory/product listing, cart, checkout, navigation | UI changes and release candidates |
| Cross-browser | Critical user journeys in supported browsers | Before release, where browser coverage is configured |

## Critical regression areas

| Area | Positive checks | Negative / boundary checks | Priority |
|---|---|---|---|
| Login | Valid active user can sign in | Invalid password, empty fields, malformed email, locked/unknown user behavior | High |
| Inventory / product listing | Products load and details are consistent | Empty result, unavailable item, sort/filter edge cases where supported | High |
| Cart | Add, remove, update quantity, totals recalculate | Quantity zero/negative/above stock; stale product price | High |
| Checkout | Valid order can be submitted once | Missing address/payment data, duplicate submission, unavailable item | High |
| API | Correct status and response contract | Invalid payload, missing fields, unauthorized request, server error handling | High |
| Session / navigation | Refresh and back navigation preserve expected state | Expired session, direct access to protected pages | Medium |

Only test behavior actually implemented by the application. Mark unsupported cases as not applicable rather than assuming a feature exists.

## Change-based test selection

- Login, authentication, session, or authorization code: run login UI tests, authentication API tests, and protected-route checks.
- Product or inventory code: run product listing/detail tests, inventory API checks, cart compatibility tests.
- Cart or pricing code: run add/remove/update quantity, total calculation, and checkout total consistency tests.
- Checkout or order code: run the full purchase flow, invalid-input cases, duplicate-submit protection, and order API checks.
- Shared page objects, browser setup, configuration, or test utilities: run the complete UI suite plus smoke/API suites.
- API models, clients, or shared request specifications: run all API tests and UI flows that depend on those endpoints.

## Release / regression exit criteria

1. All selected critical tests have a recorded result.
2. No unresolved critical or high-severity defects remain.
3. Failed tests are triaged as product defect, automation defect, environment issue, or test-data issue.
4. Fixes have targeted retests and the impacted regression set has passed.
5. Evidence (TestNG/Surefire report, screenshots, traces, or API response logs) is retained without secrets or personal data.
6. Any skipped or blocked tests are documented with a reason.

## AI-assisted failure triage

Use the [Playwright failure analyzer](../tools/ai-test-assistant/README.md) to summarize a Playwright JSON report. AI root-cause suggestions are hypotheses only. Confirm them using application logs, Playwright traces, and a rerun. The analyzer does not repair code or execute regression tests.

## Current scope and limitations

This strategy documents coverage and selection guidance. It does not claim that all listed scenarios are implemented or that the application is bug-free. Keep the matrix aligned with actual features and automated test files as the project evolves.
