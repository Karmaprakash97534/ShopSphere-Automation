package com.shopsphere.pages;

import com.shopsphere.config.ConfigReader;
import com.shopsphere.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
	protected WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        int seconds = Integer.parseInt(ConfigReader.getOrDefault("explicitWaitSeconds", "10"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        if (value == null) {
            throw new IllegalArgumentException("Input value cannot be null");
        }

        var element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);
    }

    protected String textOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}
