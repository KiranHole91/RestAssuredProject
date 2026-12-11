package L01_AllRequestMothods;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class JsonPathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI = "https://api.restful-api.dev";
		
		String response = given()
						.when().get("/objects")
						.then().extract().response().asString();
		
		JsonPath jpath = new JsonPath(response);
		System.out.println(jpath.getString("name[0]"));
		System.out.println(jpath.getInt("data.year[5]"));
		System.out.println(jpath.getList("name"));
		
	}

}
