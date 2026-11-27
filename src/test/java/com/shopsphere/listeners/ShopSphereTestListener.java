package com.shopsphere.listeners;

import com.shopsphere.driver.DriverFactory;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures evidence when a TestNG test fails.
 * The screenshot is saved under target/screenshots and attached to Allure.
 */
public class ShopSphereTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (driver == null) {
                System.err.println("Screenshot skipped: WebDriver is null.");
                return;
            }

            byte[] screenshotBytes = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            Path directory = Paths.get("target", "screenshots");
            Files.createDirectories(directory);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );
            String safeTestName = result.getName().replaceAll("[^a-zA-Z0-9._-]", "_");
            Path destination = directory.resolve(
                    safeTestName + "_" + timestamp + ".png"
            );
            Files.write(destination, screenshotBytes);

            // Attach the same screenshot to the current Allure test result.
            Allure.addAttachment(
                    "Failure Screenshot - " + result.getName(),
                    "image/png",
                    new ByteArrayInputStream(screenshotBytes),
                    ".png"
            );

            System.out.println("Screenshot saved and attached to Allure: "
                    + destination.toAbsolutePath());

        } catch (IOException | RuntimeException e) {
            System.err.println("Failure screenshot capture/attachment failed: "
                    + e.getMessage());
            try {
                if (result.getThrowable() != null) {
                    Allure.addAttachment("Screenshot capture error", "text/plain",
                            e.toString());
                }
            } catch (RuntimeException ignored) {
                // Preserve the original test failure if reporting also fails.
            }
        }
    }
}
