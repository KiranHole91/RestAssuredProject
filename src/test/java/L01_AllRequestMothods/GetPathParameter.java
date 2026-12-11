package L01_AllRequestMothods;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;

public class GetPathParameter {

	public static void main(String[] args) {
		// part of uri path to find specific resources
		
		RestAssured.baseURI = "https://reqres.in/";
		
		given().pathParam("id", "2")
		.when().get("/api/users/{id}")
		.then().log().all().statusCode(200);
	}

}
