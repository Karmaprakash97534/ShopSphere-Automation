
package com.shopsphere.pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME =
        By.id("first-name");

    private static final By LAST_NAME =
        By.id("last-name");

    private static final By POSTAL_CODE =
        By.id("postal-code");

    private static final By CONTINUE_BUTTON =
        By.id("continue");

    private static final By PAGE_TITLE =
        By.className("title");
    

    public CheckoutPage enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
        return this;
    }

    public CheckoutPage enterLastName(String lastName) {
        type(LAST_NAME, lastName);
        return this;
    }

    public CheckoutPage enterPostalCode(String postalCode) {
        type(POSTAL_CODE, postalCode);
        return this;
    }

    public CheckoutPage clickContinue() {
        click(CONTINUE_BUTTON);
        return this;
    }

    public String getPageTitle() {
        return textOf(PAGE_TITLE);
    }
    private static final By ERROR_MESSAGE =
            By.cssSelector("[data-test='error']");
    public String getErrorMessage() {
        return textOf(ERROR_MESSAGE);
    }
    

public boolean isErrorMessageDisplayed() {
    return !driver.findElements(ERROR_MESSAGE).isEmpty()
            && driver.findElement(ERROR_MESSAGE).isDisplayed();
}

}
