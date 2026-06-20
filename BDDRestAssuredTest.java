package com.example.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.json.JSONObject;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BDDRestAssuredTest {

    @BeforeClass
    public void setUp() {
        // Base URI setup
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testPostRequestBDD() {

        // Create JSON Body
        System.out.println("BDD Approach is started");

        JSONObject requestBody = new JSONObject();
        requestBody.put("title", "Test Post BDD");
        requestBody.put("body", "Test body");
        requestBody.put("userId", 1);

        System.out.println("Request Body: " + requestBody.toString());

        // BDD Style API Testing
        given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())

        .when()
                .post("/posts")

        .then()
                .log().all()
                .statusCode(201)
                .statusLine(containsString("201"))
                .contentType("application/json")
                .body("title", equalTo("Test Post BDD"))
                .body("body", equalTo("Test body"))
                .body("userId", equalTo(1))
                .body("id", notNullValue())
                .time(lessThan(5000L));

        System.out.println("BDD Approach is completed");
    }
}