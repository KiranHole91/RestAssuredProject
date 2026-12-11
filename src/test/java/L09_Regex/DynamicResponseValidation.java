package L09_Regex;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.hamcrest.core.Every;
import org.hamcrest.text.MatchesPattern;

import io.restassured.RestAssured;

public class DynamicResponseValidation {

	public static void main(String[] args) {
		
	
	RestAssured.baseURI = "https://api.restful-api.dev";
	
	given()
	.when().get("/objects")
	.then()
		.log().all()
	 	.body("id", matchesPattern("[a-f0-9]{32}"))	 //for single Resp
	 	.body("id", everyItem(matchesPattern("[a-f0-9-_]{32}"))); // For Array of Resp
		
		
	}
}
