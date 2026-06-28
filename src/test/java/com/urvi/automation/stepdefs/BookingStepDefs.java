package com.urvi.automation.stepdefs;

import com.urvi.automation.utils.ApiClient;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

public class BookingStepDefs {

    private Response response;
    private String authToken;
    private int createdBookingId;

    @Given("the API is available")
    public void theApiIsAvailable() {
        Response healthCheck = ApiClient.get("/booking");
        Assert.assertEquals("API is not available", 200, healthCheck.getStatusCode());
    }

    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(String endpoint) {
        response = ApiClient.get(endpoint);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int statusCode) {
        Assert.assertEquals("Unexpected status code", statusCode, response.getStatusCode());
    }

    @And("the response should contain a list of bookings")
    public void theResponseShouldContainAListOfBookings() {
        List<?> bookings = response.jsonPath().getList("$");
        Assert.assertNotNull("Booking list is null", bookings);
        Assert.assertTrue("Booking list is empty", bookings.size() > 0);
    }

    @When("I create a booking with the following details:")
    public void iCreateABookingWithTheFollowingDetails(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps();
        Map<String, String> booking = data.get(0);

        String body = String.format("""
                {
                    "firstname": "%s",
                    "lastname": "%s",
                    "totalprice": %s,
                    "depositpaid": %s,
                    "bookingdates": {
                        "checkin": "%s",
                        "checkout": "%s"
                    },
                    "additionalneeds": "Breakfast"
                }
                """,
                booking.get("firstname"),
                booking.get("lastname"),
                booking.get("totalprice"),
                booking.get("depositpaid"),
                booking.get("checkin"),
                booking.get("checkout")
        );

        response = ApiClient.post("/booking", body);
        if (response.getStatusCode() == 200) {
            createdBookingId = response.jsonPath().getInt("bookingid");
        }
    }

    @And("the response should contain a booking id")
    public void theResponseShouldContainABookingId() {
        Integer bookingId = response.jsonPath().getInt("bookingid");
        Assert.assertNotNull("Booking ID is null", bookingId);
        Assert.assertTrue("Booking ID is invalid", bookingId > 0);
    }

    @And("I retrieve the created booking")
    public void iRetrieveTheCreatedBooking() {
        response = ApiClient.get("/booking/" + createdBookingId);
    }

    @And("I have a valid auth token")
    public void iHaveAValidAuthToken() {
        String body = """
                {
                    "username": "admin",
                    "password": "password123"
                }
                """;
        Response authResponse = ApiClient.post("/auth", body);
        Assert.assertEquals("Auth failed", 200, authResponse.getStatusCode());
        authToken = authResponse.jsonPath().getString("token");
        Assert.assertNotNull("Token is null", authToken);
    }

    @Then("the token should not be empty")
    public void theTokenShouldNotBeEmpty() {
        Assert.assertNotNull("Token is null", authToken);
        Assert.assertFalse("Token is empty", authToken.isEmpty());
    }
}
