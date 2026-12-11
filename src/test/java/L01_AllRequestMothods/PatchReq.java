package L01_AllRequestMothods;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PatchReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given().contentType("application/json")
				.body("{\r\n"
						+ "    \"name\": \"Acer Predator Helio 300\",\r\n"
						+ "}")
		.when().patch("/objects/ff808181a2289a8e01a25a34a3d817a8")
		.then().log().all()
				.statusCode(200)
				.body("name", equalTo("Acer Predator Helio"))
				.body("data.price", equalTo(60000));
	}

}
