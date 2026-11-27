
package com.shopsphere.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private static final By CART_ITEM =
        By.className("inventory_item_name");

    private static final By CHECKOUT_BUTTON =
        By.id("checkout");

    public String getProductName() {
        return textOf(CART_ITEM);
    }
    public CheckoutPage clickCheckout() {
        click(CHECKOUT_BUTTON);

        wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(By.id("first-name"))
        );

        return new CheckoutPage();
    }
}
