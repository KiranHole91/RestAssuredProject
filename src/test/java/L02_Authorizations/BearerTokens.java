package L02_Authorizations;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class BearerTokens {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI = "https://www.gorest.co.in";
		
		given()
			.contentType("application/json")
			.header("Authorization", "Bearer nnjnjnkn213898jnjj1h32bmj23j2j3")
			.body(" {\r\n"
					+ "      \"name\": \"Aarav Sharma\",\r\n"
					+ "      \"email\": \"aarav.sharma@example.com\",\r\n"
					+ "      \"status\": \"active\",\r\n"
					+ "      \"read_only\": true\r\n"
					+ "    }")
		.when().post("/public/v2/users")
		.then().statusCode(201);
		

	}

}
