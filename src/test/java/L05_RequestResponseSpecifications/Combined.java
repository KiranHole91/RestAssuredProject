package L05_RequestResponseSpecifications;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Combined {

	public static void main(String[] args) {
		// REQ Spec
		RequestSpecBuilder reqBuild = new RequestSpecBuilder();
		reqBuild
			.setBaseUri("https://api.restful-api.dev")
			.setBasePath("/objects/7");
		
		RequestSpecification reqSpec = reqBuild.build();
		
		//RESP Spec
		ResponseSpecBuilder respBuild = new ResponseSpecBuilder();
		respBuild
			.expectStatusCode(200)
			.expectStatusLine("HTTP/1.1 200 OK")
			.expectContentType("application/json");
		
		ResponseSpecification respSpec = respBuild.build();
		
	RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
			.spec(reqSpec)
		.when()
			.get()
		.then()
			.spec(respSpec)
			.body("name", equalTo("Apple MacBook Pro 16"));
		

	}
}
