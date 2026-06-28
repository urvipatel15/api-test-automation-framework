Feature: Booking API Tests
  As a QA Engineer
  I want to validate the Booking API
  So that I can ensure the system works correctly

  Scenario: Get all bookings
    Given the API is available
    When I send a GET request to "/booking"
    Then the response status code should be 200
    And the response should contain a list of bookings

  Scenario: Create a new booking
    Given the API is available
    When I create a booking with the following details:
      | firstname | lastname | totalprice | depositpaid | checkin    | checkout   |
      | John      | Doe      | 150        | true        | 2024-01-01 | 2024-01-05 |
    Then the response status code should be 200
    And the response should contain a booking id

  Scenario: Get booking by id
    Given the API is available
    When I create a booking with the following details:
      | firstname | lastname | totalprice | depositpaid | checkin    | checkout   |
      | Jane      | Smith    | 200        | true        | 2024-02-01 | 2024-02-05 |
    Then the response status code should be 200
    And the response should contain a booking id
    And I retrieve the created booking
    Then the response status code should be 200

  Scenario: Authenticate and get token
    Given the API is available
    And I have a valid auth token
    Then the token should not be empty
