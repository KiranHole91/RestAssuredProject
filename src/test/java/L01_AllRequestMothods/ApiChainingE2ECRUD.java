package L01_AllRequestMothods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import static org.hamcrest.Matchers.*;
public class ApiChainingE2ECRUD {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		//  C ==== Create Resource 
		String response = given()	
			.contentType("application/json")
			.body("{\"name\":\"Ace predator\",\"data\":{\"year\":2015,\"price\":20000,\"CPU model\":\"Intel Core i5\",\"Hard disk size\":\"1 TB\"}}")
		.when().post("/objects")
		.then().statusCode(200).log().all()
				.extract().response().asString();
		
		JsonPath jpath = new JsonPath(response);
		String newResourceID = jpath.getString("id");
		String newEndpointwithID = "/objects/" + newResourceID;
		
		//  R ===== Read Resource
		given()
		.when().get(newEndpointwithID)
		.then().statusCode(200)
				.body("id", equalTo(newResourceID))
				.log().all();
		
		// U ==== Update
		given()
				.contentType("application/json")
				.body("{\"name\":\"Ace predator Helio\"}")
		.when().patch(newEndpointwithID)
		.then().statusCode(200)
				.body("name", containsString("Ace predator Helio"))
				.log().all();
		
		//  D ==== Delete
		given()
		.when().delete(newEndpointwithID)
		.then().statusCode(200)
				.log().all();
		
		// Confirm Product Not Found 404
		given()
		.when().get(newEndpointwithID)
		.then().statusCode(404)
				.log().all();
		
		
				
		
		
		
		

	}

}
