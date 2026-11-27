
package com.shopsphere.pages;

import org.openqa.selenium.By;

public class OrderConfirmationPage extends BasePage {

    private static final By CONFIRMATION_MESSAGE =
            By.className("complete-header");

    public String getConfirmationMessage() {
        return textOf(CONFIRMATION_MESSAGE);
    }
}
