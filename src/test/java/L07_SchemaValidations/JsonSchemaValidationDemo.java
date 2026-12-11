package L07_SchemaValidations;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import java.io.File;

public class JsonSchemaValidationDemo {

	public static void main(String[] args) {
		
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.when().get("/objects/7")
		.then()
			.body(matchesJsonSchema(new File("src/test/java/SchemaValidation/ProductSchema.json")));
		//IF not in src/test/resources	
		//.body(matchesJsonSchemaInClasspath("ProductSchema.json"));

	}

}
