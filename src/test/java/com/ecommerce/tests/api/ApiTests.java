package com.ecommerce.tests.api;

import com.ecommerce.api.ApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * ApiTests validates the backend services independently of the UI.
 * Since SauceDemo doesn't have a public API, we are using fakestoreapi.com
 * to demonstrate how to automate API testing in a real framework.
 */
public class ApiTests {

    @Test(description = "Verify GET Products API returns a list of items and status code 200")
    public void testGetProductsAPI() {
        // 1. Send the GET request
        Response response = ApiClient.get("/products");

        // 2. Log the response so we can see it in our test output
        System.out.println("Products Response: " + response.getBody().asString());

        // 3. Verify Status Code is 200 (OK)
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");

        // 4. Verify the response is an array of products (length > 0)
        int size = response.jsonPath().getList("$").size();
        Assert.assertTrue(size > 0, "Products list should not be empty");
    }

    @Test(description = "Verify POST Login API works with valid credentials")
    public void testLoginAPI() {
        // FakeStoreAPI requires these credentials for login
        String jsonBody = "{ \"username\": \"mor_2314\", \"password\": \"83r5^_\" }";

        // 1. Send the POST request
        Response response = ApiClient.post("/auth/login", jsonBody);

        // 2. Log response
        System.out.println("Login Response: " + response.getBody().asString());

        // 3. Verify Status Code is 200 (or 201)
        int statusCode = response.getStatusCode();
        Assert.assertTrue(statusCode == 200 || statusCode == 201, "Expected status code 200 or 201 for successful login, got " + statusCode);

        // 4. Verify a token is returned
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Authentication token should not be null");
        Assert.assertFalse(token.isEmpty(), "Authentication token should not be empty");
    }

    @Test(description = "Verify GET Cart API returns cart details")
    public void testGetCartAPI() {
        // Assuming we are fetching cart ID 1
        Response response = ApiClient.get("/carts/1");

        System.out.println("Cart Response: " + response.getBody().asString());

        // Verify status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200");

        // Verify the cart contains a specific user's ID
        int userId = response.jsonPath().getInt("userId");
        Assert.assertTrue(userId > 0, "Cart should belong to a valid user ID");
    }
}
