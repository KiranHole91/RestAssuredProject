package L05_RequestResponseSpecifications;

import static io.restassured.RestAssured.given;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RequestSpecBuilder reqBuild = new RequestSpecBuilder();
		reqBuild
			.setContentType("application/json")
			.setBaseUri("https://reqres.in/")
			.setBasePath("/api/users");
		
		RequestSpecification reqSpec = reqBuild.build();
		
		given()
			.spec(reqSpec)
			.queryParam("page", "1")
			.queryParam("first_name", "Emma")
		.when()
			.get()
		.then().log().all().statusCode(200);

	}

}
