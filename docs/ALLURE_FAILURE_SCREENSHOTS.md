# Allure failure screenshot attachment

The existing `ShopSphereTestListener` now does both actions when a TestNG test fails:

1. Saves a PNG to `target/screenshots/`.
2. Adds the PNG as an attachment to that test's Allure result.

## Run

From the project root in Windows Command Prompt:

```bat
mvn clean test
mvn io.qameta.allure:allure-maven:2.15.0:serve
```

Keep the command window running while viewing the report. In Allure, open the failed
case and look under its **Attachments** section for **Failure Screenshot**.

## Verify the feature

Temporarily make an assertion fail in a UI test that has started a WebDriver, run the
suite, and confirm that a PNG appears in `target/screenshots/` and in the Allure test
attachments. Restore the assertion after checking. Do not commit generated screenshots
or test reports.
