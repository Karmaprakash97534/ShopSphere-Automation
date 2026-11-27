
package com.shopsphere.pages;

import org.openqa.selenium.By;

public class CheckoutOverviewPage extends BasePage {

    private static final By FINISH_BUTTON =
            By.id("finish");

    private static final By PAGE_TITLE =
            By.className("title");

    public String getPageTitle() {
        return textOf(PAGE_TITLE);
    }

    public OrderConfirmationPage clickFinish() {
        click(FINISH_BUTTON);

        wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(
                    By.className("complete-header")
                )
        );

        return new OrderConfirmationPage();
    }
}
