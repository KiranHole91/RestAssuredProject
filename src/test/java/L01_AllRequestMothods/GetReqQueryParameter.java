package L01_AllRequestMothods;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GetReqQueryParameter {

	public static void main(String[] args) {

		//Query parameters - to filter response

		RestAssured.baseURI = "https://reqres.in/";
		
		given().queryParam("page", "1").queryParam("first_name", "Emma")
		.when().get("/api/users")
		.then().log().all().statusCode(200);
	}

}
