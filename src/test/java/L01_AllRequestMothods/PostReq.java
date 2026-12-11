package L01_AllRequestMothods;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given().contentType("application/json")
				.body("{\"id\":\"7\",\"name\":\"Apple MacBook Pro 16\",\"data\":{\"year\":2019,\"price\":1849.99,\"CPU model\":\"Intel Core i9\",\"Hard disk size\":\"1 TB\"}}")
		.when().post("/objects")
		.then().log().all()
				.statusCode(200)
				.body("name", equalTo("Acer Predator"))
				.body("data.price", equalTo(50000));
	}

}
