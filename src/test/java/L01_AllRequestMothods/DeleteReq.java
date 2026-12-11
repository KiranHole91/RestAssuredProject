package L01_AllRequestMothods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		//First we'll add resource
		String response = given().contentType("application/json")
				.body("{\r\n"
						+ "    \"name\": \"Acer Predator\",\r\n"
						+ "    \"data\": {\r\n"
						+ "        \"year\": 2015,\r\n"
						+ "        \"price\": 50000,\r\n"
						+ "        \"CPU model\": \"Intel Core i9\",\r\n"
						+ "        \"Hard disk size\": \"1 TB\"\r\n"
						+ "    }\r\n"
						+ "}")
		.when().post("/objects")
		.then().extract().response().asString();
		
		JsonPath jpath = new JsonPath(response);
		String idToDelete =  jpath.getString("id");
		System.out.println(idToDelete);
		String enDpoint = "/objects/"+idToDelete;
		//Now delete resource
		
		given()
		.when().delete(enDpoint)
		.then().log().all()
				.statusCode(204);
		
		
	}

}
