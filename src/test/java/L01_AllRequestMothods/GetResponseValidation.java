package L01_AllRequestMothods;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetResponseValidation {

	public static void main(String[] args) {
		
		// hamcrest - assertion matcher library >>import static pkg first

		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given()
		.when().get("/objects/7")
		.then().log().all()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.body("name", equalTo("Apple MacBook Pro 16"))
		.body("data.year", equalTo(2019))
		.header("Content-Type", containsString("application/json"))
		.contentType("application/json");
		
		
	
	
	}

}
