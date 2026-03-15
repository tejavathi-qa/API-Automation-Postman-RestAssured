package com.reqres.tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static RequestSpecification spec;

    @BeforeSuite
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
        
        spec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri("https://reqres.in")
                .addHeader("Accept", "application/json")
                .build();
    }
}
