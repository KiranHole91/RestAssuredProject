package L06_DeSerializations;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;

public class DeSerializationTest {
	public static void main(String[] args) {
		
	
	RestAssured.baseURI = "https://api.restful-api.dev";
	
	Products p = given()
		    .when().get("/objects/7")
		    .then().statusCode(200)
		    .extract().as(Products.class);

		System.out.println(p.getName());               // Apple MacBook Pro 16
		System.out.println(p.getData().getCpuModel()); // Intel Core i9
		System.out.println(p.getData().getPrice());    // 1849.99
	
	}
}
