package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.TestAPIRest;

public class APISteps {
    private final TestAPIRest testAPIRest = new TestAPIRest();

    @And("add query param {string} with value {int}")
    public void addQueryParam(String param, int value) {
        testAPIRest.addParams(param, value);
    }

    @Then("User post to API {string} with body")
    public void posToAPI(String api, String body) {
        testAPIRest.postAPI(api, body);
    }

    @Then("validate the response code is {int}")
    public void validateStatusCode(int statusCode) {
        testAPIRest.validateStatusCode(statusCode);
    }

    @Then("validate the jsonPath {string} is equal to the string {string}")
    public void validateJSONPathContainsString(String jsonPath, String value) {
        testAPIRest.validateJSONPathContainsString(jsonPath, value);
    }

    @Then("validate the jsonPath {string} is equal to the int {int}")
    public void validateJSONPathContainsInt(String jsonPath, int value) {
        testAPIRest.validateJSONPathContainsInt(jsonPath, value);
    }

    @And("from response save the token")
    public void fromResponseSaveTheToken() {
        // Write code here that turns the phrase above into concrete actions
        testAPIRest.getTokenFromResponse();
    }

    @And("from response save the bookingId")
    public void fromResponseSaveTheBookingId() {
        // Write code here that turns the phrase above into concrete actions
        testAPIRest.saveBookingId();
    }

    @Then("User send a GET request to {string} with saved BookingId")
    public void userSendAGETRequestToWithSavedBookingId(String url) {
        // Write code here that turns the phrase above into concrete actions
        testAPIRest.postAPIWithBookingId(url);
    }

    @When("User send a PUT request to {string} with the saved BookingId and saved Token")
    public void userSendAPUTRequestToWithTheSavedBookingId(String url, String body) {
        testAPIRest.putAPIWithBookingId(url, body);
    }

    @Then("User send a DELETE request to {string} with bookingId")
    public void userSendADELETERequestToWithBookingId(String url) {
        testAPIRest.deleteToAPI(url);
    }
}
