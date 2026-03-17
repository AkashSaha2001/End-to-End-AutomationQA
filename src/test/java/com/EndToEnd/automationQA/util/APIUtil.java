package com.EndToEnd.automationQA.util;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class APIUtil {
    private static final String BASE_URL = ConfigUtil.getBaseUrl();

    public static Response get(String endpoint, Map<String, String> headers) {
        return RestAssured.given()
                .headers(headers)
                .when()
                .get(BASE_URL + endpoint)
                .then().extract().response();
    }

    public static Response post(String endpoint, String body, Map<String, String> headers) {
        return RestAssured.given()
                .headers(headers)
                .body(body)
                .when()
                .post(BASE_URL + endpoint)
                .then().extract().response();
    }

    public static int getStatusCode(Response response) {
        return response.getStatusCode();
    }

    public static String extractField(Response response, String jsonPath) {
        return response.jsonPath().getString(jsonPath);
    }
}
