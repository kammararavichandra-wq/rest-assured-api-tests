package com.qa.tests;

import com.qa.base.BaseApiTest;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class BookingTest extends BaseApiTest {

    // POST: create a booking
    @Test
    public void createNewBooking() {
        request()
                .body(bookingBody("Ravi", 1500))
                .when().post("/booking")
                .then().statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Ravi"))
                .body("booking.totalprice", equalTo(1500));
    }

    // GET: read a booking
    @Test
    public void getBookingById() {
        int id = createBooking();

        request()
                .when().get("/booking/" + id)
                .then().statusCode(200)
                .body("firstname", equalTo("Ravi"))
                .body("bookingdates.checkin", equalTo("2027-02-01"));
    }

    // PUT: update a booking (needs a token)
    @Test
    public void updateBooking() {
        int id = createBooking();

        request()
                .cookie("token", getToken())
                .body(bookingBody("Kiran", 2000))
                .when().put("/booking/" + id)
                .then().statusCode(200)
                .body("firstname", equalTo("Kiran"))
                .body("totalprice", equalTo(2000));
    }

    // DELETE: remove a booking, then check that it is gone
    @Test
    public void deleteBooking() {
        int id = createBooking();

        // This API returns 201 for a successful delete (many APIs return 200 or 204)
        request()
                .cookie("token", getToken())
                .when().delete("/booking/" + id)
                .then().statusCode(201);

        request()
                .when().get("/booking/" + id)
                .then().statusCode(404);
    }

    // Negative test: delete without a token is not allowed
    @Test
    public void deleteWithoutTokenIsForbidden() {
        int id = createBooking();

        request()
                .when().delete("/booking/" + id)
                .then().statusCode(403);
    }

    // Negative test: wrong password gives no token
    @Test
    public void wrongPasswordIsRejected() {
        // This API returns 200 even for a wrong password, so we check the message
        request()
                .body("{\"username\": \"admin\", \"password\": \"wrong\"}")
                .when().post("/auth")
                .then().statusCode(200)
                .body("reason", equalTo("Bad credentials"));
    }
}
