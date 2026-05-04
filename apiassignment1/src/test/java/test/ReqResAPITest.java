package test;

import base.BaseAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ReqResAPITest extends BaseAPI {

    private String userId;

    // ✅ 1. Create User (POST)
    @Test(priority = 1)
    public void createUser() {

        String body = "{ \"name\": \"Prabhat\", \"job\": \"QA\" }";

        Response response = given()
                .spec(request)
                .body(body)
                .log().all()
                .when()
                .post("/users")
                .then()
                .log().all()
                .extract()
                .response();

        // ✅ Validate status manually (avoid spec failure)
        Assert.assertEquals(response.getStatusCode(), 201);

        userId = response.jsonPath().getString("id");

        Assert.assertNotNull(userId, "❌ User ID is null");

        System.out.println("✅ Created User ID: " + userId);
    }

    // ✅ 2. Get User (Use static user instead of dynamic)
    @Test(priority = 2)
    public void getUser() {

        Response response = given()
                .spec(request)
                .log().all()
                .when()
                .get("/users/2") // ✅ Static user (works always)
                .then()
                .log().all()
                .extract()
                .response();

        Assert.assertEquals(response.getStatusCode(), 200);

        String firstName = response.jsonPath().getString("data.first_name");

        Assert.assertNotNull(firstName);

        System.out.println("📥 User Name: " + firstName);
    }

    // ✅ 3. Update User
    @Test(priority = 3)
    public void updateUser() {

        String updatedBody = "{ \"name\": \"Prabhat Updated\", \"job\": \"Senior QA\" }";

        Response response = given()
                .spec(request)
                .body(updatedBody)
                .log().all()
                .when()
                .put("/users/2") // ✅ Use static ID
                .then()
                .log().all()
                .extract()
                .response();

        Assert.assertEquals(response.getStatusCode(), 200);

        String updatedName = response.jsonPath().getString("name");

        Assert.assertEquals(updatedName, "Prabhat Updated");

        System.out.println("🔄 Updated Name: " + updatedName);
    }
}