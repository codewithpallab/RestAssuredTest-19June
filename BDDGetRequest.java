package com.RestAssuredDemo;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class BDDGetRequest {

	public static void main(String[] args) {
		
		Response response =
				given()
				.when()
				     .get("https://dummy.restapiexample.com/api/v1/employees")
			    .then()
			         .extract()
			         .response();
		//status code
				System.out.println("Status Code:" +response.getStatusCode());
				
				//complete response
				System.out.println("Complete Response:");
				System.out.println(response.asPrettyString());
				
				//Response Body
				System.out.println("Response Body :");
				System.out.println(response.getBody().asPrettyString());

				// status line
				System.out.println("Status Line : " + response.getStatusLine());
				
				//content type
				System.out.println("Content Type : " + response.getContentType());
				
				//Response Type
				System.out.println("Response Time : " + response.getTime() + "ms");
				
				
				

	}

}