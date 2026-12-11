package L05_RequestResponseSpecifications;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ResponseSpecBuilder respBuild = new ResponseSpecBuilder();
		respBuild
			.expectStatusCode(200)
			.expectStatusLine("HTTP/1.1 200 OK")
			.expectContentType("application/json");
		
		ResponseSpecification respSpec = respBuild.build();
		
	RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.when().get("/objects/7")
		.then()
			.spec(respSpec)
			
			.body("name", equalTo("Apple MacBook Pro 16"));
		

	}

}
