package L08_JSONObjectPayloads;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import io.restassured.RestAssured;

public class JsonObjectPayload {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://api.restful-api.dev";

        // ---------- 1. Build nested payload for POST ----------
        JSONObject data = new JSONObject();          // inner object
	        data.put("year", 2019);
	        data.put("price", 1849.99);
	        data.put("CPU model", "Intel Core i9");
	        data.put("Hard disk size", "1 TB");

        JSONObject payload = new JSONObject();       // outer object
	        payload.put("name", "Apple MacBook Pro 16");
	        payload.put("data", data);                   // nesting happens here

        // ---------- 2. POST and capture id ----------
        String id = given()
                .contentType("application/json")
                .body(payload.toString())            // .toString() is mandatory
            .when()
                .post("/objects")
            .then()
                .statusCode(200)
                .log().all()
                .extract().path("id");

        System.out.println("Created id: " + id);

    }
}
