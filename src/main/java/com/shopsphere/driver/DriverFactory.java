package com.shopsphere.driver;

import com.shopsphere.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.MutableCapabilities;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() { }

    public static void startDriver() {
        if (DRIVER.get() != null) {
            return;
        }

        String browser = System.getenv().getOrDefault(
                "BROWSER", ConfigReader.getOrDefault("browser", "chrome")).trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(ConfigReader.getOrDefault("headless", "false"));
        WebDriver driver;

        // Remote execution can target Selenium Grid or BrowserStack using env vars.
        String remoteUrl = System.getenv("SELENIUM_REMOTE_URL");
        String bsUser = System.getenv("BROWSERSTACK_USERNAME");
        String bsKey = System.getenv("BROWSERSTACK_ACCESS_KEY");
        if (bsUser != null && !bsUser.isBlank() && bsKey != null && !bsKey.isBlank()) {
            MutableCapabilities options = new MutableCapabilities();
            Map<String, Object> bstack = new HashMap<>();
            bstack.put("userName", bsUser);
            bstack.put("accessKey", bsKey);
            bstack.put("projectName", "ShopSphere QA Portfolio");
            bstack.put("buildName", System.getenv().getOrDefault("BROWSERSTACK_BUILD_NAME", "ShopSphere local run"));
            bstack.put("sessionName", "ShopSphere " + browser + " UI test");
            options.setCapability("bstack:options", bstack);
            options.setCapability("browserName", browser.equals("edge") ? "MicrosoftEdge" : browser);
            try { driver = new RemoteWebDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), options); }
            catch (Exception e) { throw new IllegalStateException("Could not create BrowserStack session. Check credentials/network.", e); }
        } else if (remoteUrl != null && !remoteUrl.isBlank()) {
            MutableCapabilities options = new MutableCapabilities();
            options.setCapability("browserName", browser.equals("edge") ? "MicrosoftEdge" : browser);
            try { driver = new RemoteWebDriver(new URL(remoteUrl), options); }
            catch (Exception e) { throw new IllegalStateException("Invalid SELENIUM_REMOTE_URL: " + remoteUrl, e); }
        } else switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--window-size=1440,900");
                driver = new ChromeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                driver = new FirefoxDriver(options);
            }
            case "edge" -> {
                org.openqa.selenium.edge.EdgeOptions options = new org.openqa.selenium.edge.EdgeOptions();
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--window-size=1440,900");
                driver = new EdgeDriver(options);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call startDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
