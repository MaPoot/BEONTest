@parallel
Feature: This is just a test

  Scenario: This a is a test for the interview
    Given User post to API "/auth" with body
    """
    {
    "username" : "admin",
    "password" : "password123"
    }
    """
    Then validate the response code is 200
    And from response save the token
    When User post to API "/booking" with body
    """
    {
    "firstname" : "Jim",
    "lastname" : "Brown",
    "totalprice" : 111,
    "depositpaid" : true,
    "bookingdates" : {
        "checkin" : "2018-01-01",
        "checkout" : "2019-01-01"
    },
    "additionalneeds" : "Breakfast"
    }
    """
    Then validate the response code is 200
    And from response save the bookingId
    When User send a GET request to "/booking" with saved BookingId
    Then validate the response code is 200
    And validate the jsonPath "firstname" is equal to the string "Jim"
    And validate the jsonPath "lastname" is equal to the string "Brown"
    And validate the jsonPath "totalprice" is equal to the int 111
    And validate the jsonPath "bookingdates.checkin" is equal to the string "2018-01-01"
    And validate the jsonPath "additionalneeds" is equal to the string "Breakfast"
    When User send a PUT request to "/booking" with the saved BookingId and saved Token
    """
    {
    "firstname" : "Manuel",
    "lastname" : "Poot",
    "totalprice" : 112,
    "depositpaid" : true,
    "bookingdates" : {
        "checkin" : "2018-01-01",
        "checkout" : "2019-01-01"
    },
    "additionalneeds" : "Dinner"
    }
    """
    Then validate the response code is 200
    And validate the jsonPath "firstname" is equal to the string "Manuel"
    And validate the jsonPath "lastname" is equal to the string "Poot"
    And validate the jsonPath "totalprice" is equal to the int 112
    And validate the jsonPath "bookingdates.checkin" is equal to the string "2018-01-01"
    And validate the jsonPath "additionalneeds" is equal to the string "Dinner"
    Then User send a DELETE request to "/booking" with bookingId
    Then validate the response code is 201
    When User send a GET request to "/booking" with saved BookingId
    Then validate the response code is 404






