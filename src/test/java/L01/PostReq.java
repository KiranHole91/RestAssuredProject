package L01;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given().contentType("application/json")
				.body("{\r\n"
						+ "    \"id\": \"7\",\r\n"
						+ "    \"name\": \"Acer Predator\",\r\n"
						+ "    \"data\": {\r\n"
						+ "        \"year\": 2015,\r\n"
						+ "        \"price\": 50000,\r\n"
						+ "        \"CPU model\": \"Intel Core i9\",\r\n"
						+ "        \"Hard disk size\": \"1 TB\"\r\n"
						+ "    }\r\n"
						+ "}")
		.when().post("/objects")
		.then().log().all()
				.statusCode(200)
				.body("name", equalTo("Acer Predator"))
				.body("data.price", equalTo(50000));
	}

}
