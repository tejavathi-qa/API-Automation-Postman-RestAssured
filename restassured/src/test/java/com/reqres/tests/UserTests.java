package com.reqres.tests;

import com.reqres.models.User;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserTests extends BaseTest {

    @Test(description = "Verify that the list of users is returned for Page 2")
    public void testGetUsersList() {
        given()
            .spec(spec)
            .queryParam("page", 2)
        .when()
            .get("/api/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(emptyArray()))
            .log().all();
    }

    @Test(description = "Verify user creation with valid data")
    public void testCreateUser() {
        User user = User.builder()
                .name("John Doe")
                .job("Software Engineer")
                .build();

        Response response = given()
            .spec(spec)
            .body(user)
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .body("name", equalTo(user.getName()))
            .body("job", equalTo(user.getJob()))
            .body("id", notNullValue())
            .extract().response();

        System.out.println("Created User ID: " + response.path("id"));
    }

    @Test(description = "Verify user update")
    public void testUpdateUser() {
        User user = User.builder()
                .name("John Doe")
                .job("Lead Engineer")
                .build();

        given()
            .spec(spec)
            .body(user)
        .when()
            .put("/api/users/2")
        .then()
            .statusCode(200)
            .body("job", equalTo("Lead Engineer"))
            .body("updatedAt", notNullValue());
    }

    @Test(description = "Verify user deletion")
    public void testDeleteUser() {
        given()
            .spec(spec)
        .when()
            .delete("/api/users/2")
        .then()
            .statusCode(204);
    }
}
