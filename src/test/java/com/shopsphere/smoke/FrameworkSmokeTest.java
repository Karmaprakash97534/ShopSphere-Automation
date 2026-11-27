
package com.shopsphere.smoke;

import com.shopsphere.config.ConfigReader;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FrameworkSmokeTest {

    @Test
    public void configurationLoadsExpectedBrowser() {

        Allure.step("Read browser configuration", () -> {
            String browser = ConfigReader.get("browser");

            Assert.assertTrue(
                browser.equalsIgnoreCase("chrome")
                || browser.equalsIgnoreCase("firefox")
                || browser.equalsIgnoreCase("edge"),
                "browser must be chrome, firefox, or edge"
            );
        });
    }

    @Test
    public void applicationUrlIsConfigured() {

        String baseUrl = ConfigReader.get("baseUrl");

        Allure.step("Verify application base URL", () -> {
            Assert.assertNotNull(baseUrl, "Base URL must not be null");

            Assert.assertTrue(
                baseUrl.startsWith("https://")
                || baseUrl.startsWith("http://"),
                "Application URL must start with HTTP or HTTPS"
            );
        });
    }
}
