package L01_AllRequestMothods;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class GetReq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI = "https://reqres.in/";
		
		given().when().get("/api/users")
		.then().log().all().statusCode(200);
		
		
		
		
		
		
	}

}
