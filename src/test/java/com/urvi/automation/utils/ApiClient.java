package com.urvi.automation.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    private static RequestSpecification getBaseSpec() {
        return RestAssured.given()
                .baseUri(ConfigReader.get("base.url"))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .log().all();
    }

    public static Response get(String endpoint) {
        return getBaseSpec()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response post(String endpoint, String body) {
        return getBaseSpec()
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response put(String endpoint, String body, String token) {
        return getBaseSpec()
                .header("Cookie", "token=" + token)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public static Response delete(String endpoint, String token) {
        return getBaseSpec()
                .header("Cookie", "token=" + token)
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }
}
