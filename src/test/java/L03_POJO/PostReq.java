package L03_POJO;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostReq {

	public static void main(String[] args) {
		//Create new resource/data in server
		
		Products product = new Products();
		product.setName("Acer Predator");
		
		Data data = new Data();
		data.setYear(2015);
		data.setPrice(54000);
		data.setCpuModel("i5");
		data.setHardDiskSize("1 TB");
		
		product.setData(data);
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		
		given().contentType("application/json")
				.body(product)
		.when().post("/objects")
		.then().log().all()
				.statusCode(200)
				.body("name", equalTo("Acer Predator"))
				.body("data.price", equalTo(54000));
	}

}
