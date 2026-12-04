package com.frugaltesting.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class RestfulBookerTest {

    @Test
    public void bookingCrudTest() {

        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // 1. Generate authentication token
        String token = given()
            .contentType("application/json")
            .body("{\"username\":\"admin\",\"password\":\"password123\"}")
        .when()
            .post("/auth")
        .then()
            .statusCode(200)
            .extract()
            .path("token");

        System.out.println("Token generated: " + token);

        // 2. Create a booking
        String bookingBody = "{"
            + "\"firstname\":\"Saniya\","
            + "\"lastname\":\"Shaik\","
            + "\"totalprice\":120,"
            + "\"depositpaid\":true,"
            + "\"bookingdates\":{\"checkin\":\"2026-12-10\","
            + "\"checkout\":\"2026-12-12\"},"
            + "\"additionalneeds\":\"Breakfast\""
            + "}";

        Response createResponse = given()
            .contentType("application/json")
            .body(bookingBody)
        .when()
            .post("/booking");

        createResponse.then().statusCode(200);

        int bookingId = createResponse.jsonPath().getInt("bookingid");
        System.out.println("Created Booking ID: " + bookingId);

        // 3. Get booking details
        given()
        .when()
            .get("/booking/" + bookingId)
        .then()
            .statusCode(200)
            .body("firstname",
                org.hamcrest.Matchers.equalTo("Saniya"));

        // 4. Negative test: update without token
        given()
            .contentType("application/json")
            .body(bookingBody)
        .when()
            .put("/booking/" + bookingId)
        .then()
            .statusCode(403);

        // 5. Update booking with token
        String updatedBody = "{"
            + "\"firstname\":\"Saniya Updated\","
            + "\"lastname\":\"Shaik\","
            + "\"totalprice\":150,"
            + "\"depositpaid\":true,"
            + "\"bookingdates\":{\"checkin\":\"2026-12-10\","
            + "\"checkout\":\"2026-12-12\"},"
            + "\"additionalneeds\":\"Lunch\""
            + "}";

        given()
            .contentType("application/json")
            .cookie("token", token)
            .body(updatedBody)
        .when()
            .put("/booking/" + bookingId)
        .then()
            .statusCode(200)
            .body("firstname",
                org.hamcrest.Matchers.equalTo("Saniya Updated"));

        // 6. Negative test: nonexistent booking
        given()
        .when()
            .get("/booking/99999999")
        .then()
            .statusCode(404);

        // 7. Delete booking
        given()
            .cookie("token", token)
        .when()
            .delete("/booking/" + bookingId)
        .then()
            .statusCode(201);

        // 8. Verify deleted booking
        given()
        .when()
            .get("/booking/" + bookingId)
        .then()
            .statusCode(404);

        System.out.println("Q2 API automation completed!");
    }
}
