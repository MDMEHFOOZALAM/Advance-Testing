package com.ecommerce.api;

import com.ecommerce.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * ApiClient is a wrapper class around Rest Assured.
 * It provides reusable methods to perform HTTP requests (GET, POST, etc.)
 * so we don't have to rewrite the setup code for every API test.
 */
public class ApiClient {

    /**
     * Prepares a basic Rest Assured request with common headers.
     *
     * @return RequestSpecification object
     */
    private static RequestSpecification getRequest() {
        // Fetch the base API URL from config
        String baseUrl = ConfigReader.getProperty("apiUrl");
        RestAssured.baseURI = baseUrl;

        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    /**
     * Performs a GET request to the specified endpoint.
     *
     * @param endpoint The API endpoint (e.g., "/products")
     * @return The Response object
     */
    public static Response get(String endpoint) {
        return getRequest()
                .when()
                .get(endpoint)
                .then()
                .extract().response();
    }

    /**
     * Performs a POST request with a JSON body to the specified endpoint.
     *
     * @param endpoint The API endpoint (e.g., "/auth/login")
     * @param payload  The JSON payload as a String
     * @return The Response object
     */
    public static Response post(String endpoint, String payload) {
        return getRequest()
                .body(payload)
                .when()
                .post(endpoint)
                .then()
                .extract().response();
    }
}
