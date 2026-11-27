
package com.shopsphere.pages;

import org.openqa.selenium.By;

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

    public InventoryPage openMenu() {
        click(MENU_BUTTON);
        return this;
    }

    public LoginPage clickLogout() {
        click(LOGOUT_BUTTON);

        wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(By.id("login-button"))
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
            org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(
                    By.className("cart_list")
                )
        );

        return new CartPage();
    }
}
