package pageObject;


import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.util.HashMap;
import java.util.Map;


import static net.serenitybdd.rest.SerenityRest.given;
import static org.hamcrest.Matchers.equalTo;

public class TestAPIRest {
    private static final EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
    Response response;
    Map<String, Object> params = new HashMap<>();
    String token;
    String bookingId;

    public void deleteToAPI(String url) {
        String webserviceEndpoint =  EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("api.base.url");

        response = given()
                .log()
                .all()
                .baseUri(webserviceEndpoint)
                .header("Cookie", "token=" + token)
                .queryParams(params)
                .delete(url + "/" + bookingId);

        response.prettyPrint();
    }

    public void postAPI(String url, String body) {
        String webserviceEndpoint =  EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("api.base.url");

        response = given()
                .log()
                .all()
                .baseUri(webserviceEndpoint)
                .contentType(ContentType.JSON)
                .body(body)
                .post(url);

        response.prettyPrint();
    }

    public void postAPIWithBookingId(String url) {
        String webserviceEndpoint =  EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("api.base.url");

        response = given()
                .log()
                .all()
                .baseUri(webserviceEndpoint)
                .get(url + "/" + bookingId);

        response.prettyPrint();
    }

    public void putAPIWithBookingId(String url, String body) {
        String webserviceEndpoint =  EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty("api.base.url");

        response = given()
                .log()
                .all()
                .baseUri(webserviceEndpoint)
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token)
                .body(body)
                .put(url + "/" + bookingId);

        response.prettyPrint();
    }

    public void getTokenFromResponse() {
        token = response.body().jsonPath().getString("token");
        System.out.println(token);
    }

    public void addParams(String key, int value) {
        params.put(key, value);
    }

    public void validateStatusCode(int statusCode) {
        response.then().statusCode(statusCode);
    }

    public void validateJSONPathContainsString(String jsonPath, String value) {
        response
                .then()
                .body(jsonPath, equalTo(value));
    }

    public void validateJSONPathContainsInt(String jsonPath, int value) {
        response
                .then()
                .body(jsonPath, equalTo(value));
    }

    public void saveBookingId() {
        bookingId = response.body().jsonPath().getString("bookingid");
        System.out.println(bookingId);
    }

    /*public void setPostRequestWithToken(String token) {
        response = given()
                .log()
                .all()
                .contentType(ContentType.JSON)
                .param("")
                .body()
    }*/
}
