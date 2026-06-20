package com.CaseStudy;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class ReqbinExample {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqbin.com";
    }

    @Test
    public void testPostRequestBDD() {

        JSONObject requestBody = new JSONObject();
        requestBody.put("title", "HELLO WORLD");
        requestBody.put("body", "Test Body using BDD");
        requestBody.put("userId", 2);

        System.out.println("Request Body: " + requestBody.toString());

        given()
            .log().all()
            .header("Content-Type", "application/json")
            .body(requestBody.toString())
        .when()
            .post("/echo/post/json")
        .then()
            .log().all()
            .statusCode(200)
            .statusLine(containsString("200"))
            .contentType("application/json")
            .body("title", equalTo("HELLO WORLD"))
            .body("body", equalTo("Test Body using BDD"))
            .body("userId", equalTo(2))
            .time(lessThan(6000L));

        System.out.println("\n==== BDD APPROACH COMPLETED ===");
    }
}