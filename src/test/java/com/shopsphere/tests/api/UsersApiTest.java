package com.shopsphere.tests.api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Optional external API example. Disabled by default because the provider is outside
 * this project's control and may change availability or authentication requirements.
 */
public class UsersApiTest {
    @Test(enabled = false, description = "Example GET request against ReqRes")
    public void getUsersReturnsData() {
        given()
            .baseUri("https://reqres.in")
        .when()
            .get("/api/users?page=2")
        .then()
            .statusCode(200)
            .body("data", notNullValue());
    }
}
