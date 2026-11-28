
package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By PAGE_TITLE = By.className("title");
    private static final By ERROR_MESSAGE =
            By.cssSelector("[data-test='error']");

    public void open(String url) {
        driver.get(url);
    }

    public String getPageTitle() {
        return textOf(PAGE_TITLE);
    }

    public LoginPage enterUsername(String username) {
        type(USERNAME, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    public LoginPage clickLogin() {

        click(LOGIN_BUTTON);

        return this;
    }

    public LoginPage loginAs(String username, String password) {

        enterUsername(username);
        enterPassword(password);

        clickLogin();

        // Wait for either successful login or error message
        wait.until(driver ->

            driver.findElements(By.className("inventory_list"))
                .stream()
                .anyMatch(element -> element.isDisplayed())

            ||

            driver.findElements(ERROR_MESSAGE)
                .stream()
                .anyMatch(element -> element.isDisplayed())

        );

        return this;
    }

    public String getErrorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(ERROR_MESSAGE).isEmpty()
                && driver.findElement(ERROR_MESSAGE).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    LOGIN_BUTTON
                )
            ).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
        
    }
    
}
