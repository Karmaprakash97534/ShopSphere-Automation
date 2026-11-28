
package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    private static final By MENU_BUTTON =
            By.id("react-burger-menu-btn");

    private static final By LOGOUT_BUTTON =
            By.id("logout_sidebar_link");

    private static final By ADD_BACKPACK =
            By.id("add-to-cart-sauce-labs-backpack");

    private static final By CART_BADGE =
            By.className("shopping_cart_badge");

    private static final By CART_ICON =
            By.className("shopping_cart_link");

    private static final By LOGIN_BUTTON =
            By.id("login-button");


public InventoryPage openMenu() {

    // Check whether menu is already open
    boolean menuAlreadyOpen = driver.findElements(LOGOUT_BUTTON)
            .stream()
            .anyMatch(element -> element.isDisplayed());

    // Click menu button only when menu is closed
    if (!menuAlreadyOpen) {
        wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .elementToBeClickable(MENU_BUTTON)
        );

        click(MENU_BUTTON);
    }

    wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
            .visibilityOfElementLocated(LOGOUT_BUTTON)
    );

    return this;
}

public LoginPage clickLogout() {

    // Open menu only if it is not already open
    openMenu();

    wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
            .elementToBeClickable(LOGOUT_BUTTON)
    );

    click(LOGOUT_BUTTON);

    wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
            .visibilityOfElementLocated(
                By.id("login-button")
            )
    );

    return new LoginPage();
}


    public InventoryPage addBackpackToCart() {
        click(ADD_BACKPACK);
        return this;
    }

    public String getCartCount() {
        return textOf(CART_BADGE);
    }

    public CartPage openCart() {
        click(CART_ICON);

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("cart_list")
            )
        );

        return new CartPage();
    }
}
