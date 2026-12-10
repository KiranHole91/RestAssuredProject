package L04_POJO_ArrayPayload;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class ArrayPayloadwithMap {

	public static void main(String[] args) {
		
	
	Map bookingOne = new HashMap();
		bookingOne.put("firstname", "Amod");
		bookingOne.put("lastname", "Mahajan");
		bookingOne.put("totalprice", 222);
		bookingOne.put("depositpaid", true); 
		//Nested JSON
		Map bookingDatesMapForAmod = new HashMap();
			bookingDatesMapForAmod.put("checkin", "2021-08-01");
			bookingDatesMapForAmod.put("checkout", "2021-08-02"); 
		bookingOne.put("bookingdates", bookingDatesMapForAmod);
		bookingOne.put("additionalneeds", "Breakfast"); // JSON Object for second guest
	Map bookingTwo = new HashMap();
		bookingTwo.put("firstname", "Animesh");
		bookingTwo.put("lastname", "Prashant");
		bookingTwo.put("totalprice", 111);
		bookingTwo.put("depositpaid", true); 
		//Nested JSON
		Map bookingDatesMapForAnimesh = new HashMap();
			bookingDatesMapForAnimesh.put("checkin", "2021-07-01");
			bookingDatesMapForAnimesh.put("checkout", "2021-07-01"); 
		bookingTwo.put("bookingdates", bookingDatesMapForAnimesh);
		bookingTwo.put("additionalneeds", "Breakfast"); // Creating JSON array to add both JSON objects
	List jsonArrayPayload = Arrays.asList(bookingOne, bookingTwo);
	
	RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
	given()
		.contentType("application/json")
		.body(jsonArrayPayload)
	.when()
		.post("/booking")
	.then()
		.statusCode(200)
		.log().all();	
	
	
	}
}
