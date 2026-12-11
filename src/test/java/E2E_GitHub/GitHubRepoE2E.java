package E2E_GitHub;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.json.JSONObject;

/**
 * GitHub E2E (plain main): Get user -> Create repo -> Get repo -> Delete repo -> Verify 404
 */
public class GitHubRepoE2E {

    private static final String BASE_URI = "https://api.github.com";
    private static final String API_VERSION = "2026-03-10";

    private static RequestSpecification spec;
    private static String owner;
    private static String repoName;
    private static boolean repoCreated = false;
    private static boolean repoDeleted = false;

    public static void main(String[] args) {
        String token = System.getenv("GITHUB_TOKEN");
     

        repoName = "ra-e2e-" + System.currentTimeMillis();   // unique every run

        spec = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .addHeader("Authorization", "Bearer " + token)
                .addHeader("Accept", "application/vnd.github+json")
                .addHeader("X-GitHub-Api-Version", API_VERSION)
                .setContentType(ContentType.JSON)
                .build();

        try {
            getAuthenticatedUser();
            createRepo();
            getRepo();
            deleteRepo();
            verifyRepoDeleted();
            System.out.println("\nE2E PASSED");
        } catch (AssertionError e) {
            System.out.println("\nE2E FAILED: " + e.getMessage());
        } 
    }

    // Step 1: GET /user -> get owner login
    private static void getAuthenticatedUser() {
        owner = given()
                    .spec(spec)
                .when()
                    .get("/user")
                .then()
                    .statusCode(200)
                    .body("login", notNullValue())
                    .extract().path("login");

        System.out.println("Step 1 PASS - Owner: " + owner);
    }

    // Step 2: POST /user/repos -> 201
    private static void createRepo() {
        JSONObject obj = new JSONObject();
        obj.put("name", repoName);

        String url = given()
                    .spec(spec)
                    .body(obj)
                .when()
                    .post("/user/repos")
                .then()
                    .statusCode(201)
                    .body("name", equalTo(repoName))
                    .body("owner.login", equalTo(owner))
                    .body("private", equalTo(true))
                    .extract().path("html_url");

        repoCreated = true;
        System.out.println("Step 2 PASS - Created: " + url);
    }

    // Step 3: GET /repos/{owner}/{repo} -> 200
    private static void getRepo() {
        given()
            .spec(spec)
            .pathParam("owner", owner)
            .pathParam("repo", repoName)
        .when()
            .get("/repos/{owner}/{repo}")
        .then()
            .statusCode(200)
            .body("full_name", equalTo(owner + "/" + repoName));

        System.out.println("Step 3 PASS - Repo exists");
    }

    // Step 4: DELETE /repos/{owner}/{repo} -> 204
    private static void deleteRepo() {
        int status = given()
                    .spec(spec)
                    .pathParam("owner", owner)
                    .pathParam("repo", repoName)
                .when()
                    .delete("/repos/{owner}/{repo}")
                .then()
                    .extract().statusCode();

        if (status == 403) {
            throw new AssertionError("Delete got 403 - token missing 'delete_repo' scope / Administration write");
        }
        if (status != 204) {
            throw new AssertionError("Delete expected 204 but got " + status);
        }

        repoDeleted = true;
        System.out.println("Step 4 PASS - Deleted (204)");
    }

    // Step 5: GET again -> 404
    private static void verifyRepoDeleted() {
        given()
            .spec(spec)
            .pathParam("owner", owner)
            .pathParam("repo", repoName)
        .when()
            .get("/repos/{owner}/{repo}")
        .then()
            .statusCode(404);

        System.out.println("Step 5 PASS - Repo not found (404)");
    }

    
    
}
