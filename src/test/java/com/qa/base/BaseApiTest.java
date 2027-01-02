package com.qa.base;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

// Common steps used by all API tests
public class BaseApiTest {

    // Every request starts with the same URL and JSON headers
    protected RequestSpecification request() {
        return given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType(ContentType.JSON)
                .accept("application/json");
    }

    // Test data: the JSON body for one booking
    protected String bookingBody(String firstName, int price) {
        return """
                {
                  "firstname": "%s",
                  "lastname": "Kumar",
                  "totalprice": %d,
                  "depositpaid": true,
                  "bookingdates": { "checkin": "2027-02-01", "checkout": "2027-02-05" },
                  "additionalneeds": "Breakfast"
                }
                """.formatted(firstName, price);
    }

    // Creates a booking and returns its id
    protected int createBooking() {
        return request()
                .body(bookingBody("Ravi", 1500))
                .when().post("/booking")
                .then().statusCode(200)
                .extract().path("bookingid");
    }

    // Logs in and returns the token needed for update and delete.
    // This is the public demo login given in the Restful Booker documentation.
    protected String getToken() {
        return request()
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
                .when().post("/auth")
                .then().statusCode(200)
                .extract().path("token");
    }
}
