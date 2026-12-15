package E2E_GitHub;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

/**
 * GitHub E2E: Get user -> Create repo -> Get repo -> Delete repo -> Verify 404
 *
 * Token: set env variable GITHUB_TOKEN (or pass -Dgithub.token=xxx)
 *   Classic PAT      : scopes "repo" + "delete_repo"
 *   Fine-grained PAT : Repository permissions -> Administration: Read and write
 */
public class GitHubRepoE2E {

    private static final String BASE_URI = "https://api.github.com";
    private static final String API_VERSION = "2026-03-10";

    private RequestSpecification spec;
    private String owner;
    private String repoName;
    private boolean repoDeleted = false;

    @BeforeClass
    public void setup() {
        String token = System.getProperty("github.token", System.getenv("GITHUB_TOKEN"));
        if (token == null || token.isBlank()) {
            throw new SkipException("GITHUB_TOKEN not set - skipping GitHub E2E");
        }

        // Unique name every run -> no 422 "name already exists" on reruns
        repoName = "ra-e2e-" + System.currentTimeMillis();

        spec = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .addHeader("Authorization", "Bearer " + token)
                .addHeader("Accept", "application/vnd.github+json")
                .addHeader("X-GitHub-Api-Version", API_VERSION)
                .setContentType(ContentType.JSON)
                .log(LogDetail.METHOD)
                .log(LogDetail.URI)
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test(priority = 1)
    public void getAuthenticatedUser() {
        owner = given()
                    .spec(spec)
                .when()
                    .get("/user")
                .then()
                    .statusCode(200)
                    .body("login", notNullValue())
                    .extract().path("login");

        System.out.println("Owner: " + owner);
    }

    @Test(priority = 2, dependsOnMethods = "getAuthenticatedUser")
    public void createRepo() {
        Map<String, Object> body = new HashMap<>();
        body.put("name", repoName);
        body.put("description", "Created by Rest Assured E2E test");
        body.put("private", true);
        body.put("auto_init", true);

        Response res = given()
                    .spec(spec)
                    .body(body)
                .when()
                    .post("/user/repos")
                .then()
                    .statusCode(201)
                    .body("name", equalTo(repoName))
                    .body("owner.login", equalTo(owner))
                    .body("private", equalTo(true))
                    .extract().response();

        System.out.println("Created: " + res.path("html_url"));
    }

    @Test(priority = 3, dependsOnMethods = "createRepo")
    public void getRepo() {
        given()
            .spec(spec)
            .pathParam("owner", owner)
            .pathParam("repo", repoName)
        .when()
            .get("/repos/{owner}/{repo}")
        .then()
            .statusCode(200)
            .body("full_name", equalTo(owner + "/" + repoName))
            .body("description", equalTo("Created by Rest Assured E2E test"));
    }

    @Test(priority = 4, dependsOnMethods = "getRepo")
    public void deleteRepo() {
        int status = given()
                    .spec(spec)
                    .pathParam("owner", owner)
                    .pathParam("repo", repoName)
                .when()
                    .delete("/repos/{owner}/{repo}")
                .then()
                    .extract().statusCode();

        if (status == 403) {
            Assert.fail("403 on delete - token is missing 'delete_repo' scope / Administration write permission");
        }
        Assert.assertEquals(status, 204, "Delete should return 204 No Content");
        repoDeleted = true;
    }

    @Test(priority = 5, dependsOnMethods = "deleteRepo")
    public void verifyRepoDeleted() {
        given()
            .spec(spec)
            .pathParam("owner", owner)
            .pathParam("repo", repoName)
        .when()
            .get("/repos/{owner}/{repo}")
        .then()
            .statusCode(404);
    }

    /** Safety net: if a middle step failed, don't leave junk repos in your account. */
    @AfterClass(alwaysRun = true)
    public void cleanup() {
        if (spec == null || owner == null || repoDeleted) return;

        int status = given()
                    .spec(spec)
                    .pathParam("owner", owner)
                    .pathParam("repo", repoName)
                .when()
                    .delete("/repos/{owner}/{repo}")
                .then()
                    .extract().statusCode();

        System.out.println("Cleanup delete of " + repoName + " -> " + status);
    }
}