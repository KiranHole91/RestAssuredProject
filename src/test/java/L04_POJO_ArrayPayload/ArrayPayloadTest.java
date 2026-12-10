package L04_POJO_ArrayPayload;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.ArrayList;
import java.util.List;

public class ArrayPayloadTest {
    public static void main(String[] args) {
        // 1. Create individual POJO objects
        Employee emp1 = new Employee("Alice", "Test Lead");
        Employee emp2 = new Employee("Bob", "SDET");

        // 2. Add them to a List
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);

        // 3. Pass the List directly to .body()
        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(employeeList)
        .when()
            .post("https://example.com/endpoint")
        .then()
            .statusCode(201);
    }
}

