package com.shopsphere.cucumber.steps;

import com.shopsphere.config.ConfigReader;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;
    @Before public void start() { DriverFactory.startDriver(); loginPage = new LoginPage(); }
    @Given("the user opens the ShopSphere demo login page")
    public void openLogin() { loginPage.open(ConfigReader.get("baseUrl")); }
    @When("the user signs in with the demo account")
    public void signIn() { loginPage.enterUsername("standard_user"); loginPage.enterPassword("secret_sauce"); loginPage.clickLogin(); }
    @Then("the products page should be displayed")
    public void verifyProducts() { Assert.assertEquals(loginPage.getPageTitle(), "Products"); }
    @After public void stop() { DriverFactory.quitDriver(); }
}
