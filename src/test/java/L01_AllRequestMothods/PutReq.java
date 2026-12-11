package L01_AllRequestMothods;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PutReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given().contentType("application/json")
				.body("{\r\n"
						+ "    \"name\": \"Acer Predator Helio\",\r\n"
						+ "    \"data\": {\r\n"
						+ "        \"year\": 2015,\r\n"
						+ "        \"price\": 60000,\r\n"
						+ "        \"CPU model\": \"Intel Core i5\",\r\n"
						+ "        \"Hard disk size\": \"1 TB\"\r\n"
						+ "    }\r\n"
						+ "}")
		.when().put("/objects/ff808181a2289a8e01a25a2c8392178c")
		.then().log().all()
				.statusCode(200)
				.body("name", equalTo("Acer Predator"))
				.body("data.price", equalTo(60000));
	}

}
