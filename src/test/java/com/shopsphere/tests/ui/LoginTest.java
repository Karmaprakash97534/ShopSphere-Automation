
package com.shopsphere.tests.ui;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.shopsphere.listeners.ShopSphereTestListener;
import com.shopsphere.config.ConfigReader;
import com.shopsphere.driver.DriverFactory;

import com.shopsphere.pages.LoginPage;
import com.shopsphere.pages.InventoryPage;
import com.shopsphere.pages.CartPage;
import com.shopsphere.pages.CheckoutPage;
import com.shopsphere.pages.CheckoutOverviewPage;
import com.shopsphere.pages.OrderConfirmationPage;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

@Listeners(ShopSphereTestListener.class)
@Epic("ShopSphere E-Commerce Application")
@Feature("Authentication and Checkout")

public class LoginTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.startDriver();
    }

    // TEST CASE 1: VALID LOGIN

    @Test(description = "Verify valid user can login")
    @Story("Valid User Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that a registered user can login successfully and access the Products page.")
    public void validUserCanLogIn() {

        LoginPage loginPage = new LoginPage();

        Allure.step("Open SauceDemo login page", () -> {
            loginPage.open(ConfigReader.get("baseUrl"));
        });

        Allure.step("Enter valid username", () -> {
            loginPage.enterUsername("standard_user");
        });

        Allure.step("Enter valid password", () -> {
            loginPage.enterPassword("secret_sauce");
        });

        Allure.step("Click login button", () -> {
            loginPage.clickLogin();
        });

        Allure.step("Verify Products page", () -> {
            Assert.assertEquals(
                loginPage.getPageTitle(),
                "Products",
                "Login was unsuccessful"
            );
        });
    }

    // TEST CASE 2: INVALID LOGIN

    @Test(description = "Verify invalid credentials display a clear login error")
    @Story("Invalid User Login")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that invalid login credentials display the expected error message.")
    public void invalidUserCannotLogIn() {

        LoginPage loginPage = new LoginPage();

        loginPage.open(ConfigReader.get("baseUrl"));
        loginPage.loginAs("standard_user", "invalid_password");

        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Expected login error message was not displayed"
        );

        Assert.assertTrue(
            loginPage.getErrorMessage().contains("Username and password do not match"),
            "Unexpected login error message"
        );
    }

    // TEST CASE 3: LOGOUT

    @Test(description = "Verify user can logout successfully")
    @Story("User Logout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that a logged-in user can logout and return to the login page.")
    public void validUserCanLogout() {

        LoginPage loginPage = new LoginPage();

        loginPage.open(ConfigReader.get("baseUrl"));
        loginPage.loginAs("standard_user", "secret_sauce");

        Assert.assertEquals(
            loginPage.getPageTitle(),
            "Products"
        );

        InventoryPage inventoryPage = new InventoryPage();

        inventoryPage.openMenu();
        LoginPage loggedOutPage = inventoryPage.clickLogout();

        Assert.assertTrue(
            loggedOutPage.isLoginButtonDisplayed(),
            "Login button not displayed after logout"
        );
    }

    // TEST CASE 4: COMPLETE ORDER

    @Test(description = "Verify complete end-to-end order")
    @Story("Complete Order Checkout")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify complete shopping flow from login to successful order confirmation.")
    public void verifyCompleteOrder() {

        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = new InventoryPage();

        loginPage.open(ConfigReader.get("baseUrl"));
        loginPage.loginAs("standard_user", "secret_sauce");

        inventoryPage.addBackpackToCart();

        CartPage cartPage = inventoryPage.openCart();

        Assert.assertEquals(
            cartPage.getProductName(),
            "Sauce Labs Backpack"
        );

        CheckoutPage checkoutPage = cartPage.clickCheckout();

        checkoutPage.enterFirstName("Prakash");
        checkoutPage.enterLastName("Vishwakarma");
        checkoutPage.enterPostalCode("452001");
        checkoutPage.clickContinue();

        Assert.assertEquals(
            checkoutPage.getPageTitle(),
            "Checkout: Overview"
        );

        CheckoutOverviewPage overviewPage =
            new CheckoutOverviewPage();

        OrderConfirmationPage confirmationPage =
            overviewPage.clickFinish();

        Assert.assertEquals(
            confirmationPage.getConfirmationMessage(),
            "Thank you for your order!"
        );
    }

    // TEST CASE 5: VERIFY PRODUCT IN CART

    @Test(description = "Verify product appears in shopping cart")
    @Story("Shopping Cart Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the selected Sauce Labs Backpack is correctly displayed in the shopping cart.")
    public void verifyProductInCart() {

        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = new InventoryPage();

        loginPage.open(ConfigReader.get("baseUrl"));
        loginPage.loginAs("standard_user", "secret_sauce");

        inventoryPage.addBackpackToCart();

        CartPage cartPage = inventoryPage.openCart();

        Assert.assertEquals(
            cartPage.getProductName(),
            "Sauce Labs Backpack",
            "Product not found in shopping cart"
        );
        System.out.println("Current URL before checkout: "
                + DriverFactory.getDriver().getCurrentUrl());

        CheckoutPage checkoutPage = cartPage.clickCheckout();

        System.out.println("Current URL after checkout: "
                + DriverFactory.getDriver().getCurrentUrl());

        System.out.println("Checkout page title: "
                + checkoutPage.getPageTitle());
    }

    // TEST CASE 6: VERIFY CHECKOUT INFORMATION

    @Test(description = "Verify checkout information")
    @Story("Checkout Information Validation")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that checkout information can be entered and the user can proceed to the Checkout Overview page.")

public void verifyCheckoutInformation() {

    LoginPage loginPage = new LoginPage();
    loginPage.open(ConfigReader.get("baseUrl"));
    loginPage.loginAs("standard_user", "secret_sauce");

    InventoryPage inventoryPage = new InventoryPage();
    inventoryPage.addBackpackToCart();

    CartPage cartPage = inventoryPage.openCart();

    Assert.assertEquals(
        cartPage.getProductName(),
        "Sauce Labs Backpack",
        "Product not found in cart"
    );

    CheckoutPage checkoutPage = cartPage.clickCheckout();

    // Enter checkout information
    checkoutPage.enterFirstName("Prakash");
    checkoutPage.enterLastName("Vishwakarma");
    checkoutPage.enterPostalCode("452001");

    // Verify entered values BEFORE Continue
    System.out.println("First Name: " +
        DriverFactory.getDriver()
            .findElement(By.id("first-name"))
            .getAttribute("value"));

    System.out.println("Last Name: " +
        DriverFactory.getDriver()
            .findElement(By.id("last-name"))
            .getAttribute("value"));

    System.out.println("Postal Code: " +
        DriverFactory.getDriver()
            .findElement(By.id("postal-code"))
            .getAttribute("value"));

    // Click Continue only ONCE
    checkoutPage.clickContinue();

    // Verify Checkout Overview
    Assert.assertEquals(
        checkoutPage.getPageTitle(),
        "Checkout: Overview",
        "Checkout overview page was not displayed"
    );

    System.out.println("Checkout page title: " +
        checkoutPage.getPageTitle());
}


    // AFTER EACH TEST: CLOSE BROWSER

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
