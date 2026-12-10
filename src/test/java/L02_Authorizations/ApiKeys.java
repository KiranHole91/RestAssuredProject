package L02_Authorizations;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class ApiKeys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI = "https://api.openweathermap.org";
		
		// with query parameter
		given()
				.queryParam("q", "Pune")
				.queryParam("appKey", "jhghgad6tgyh3aujyhbasd")
		.when().get("/data/2.5/weather")
		.then().statusCode(200);
		
		//with header
		given()
			.header("x-api-key", "your_api_key_here")
	    .when()
	    	.get("/endpoint")
	    .then()
	    	.statusCode(200);
	}

}
