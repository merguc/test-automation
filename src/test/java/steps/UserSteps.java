package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class UserSteps {

    private String baseUrl;
    private Response response;

    @Given("the base URL is {string}")
    public void setBaseUrl(String url) {
        this.baseUrl = url;
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String path) {
        response = given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get(baseUrl + path);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        assertEquals(expectedCode, response.getStatusCode(),
                "Expected status " + expectedCode + " but got " + response.getStatusCode());
    }

    @And("the response should contain {string} with value {string}")
    public void verifyFieldValue(String field, String expectedValue) {
        String actual = response.jsonPath().getString("data." + field);
        assertEquals(expectedValue, actual,
                "Field 'data." + field + "' expected '" + expectedValue + "' but was '" + actual + "'");
    }

    @And("the response {string} field should equal {int}")
    public void verifyIntField(String field, int expectedValue) {
        int actual = response.jsonPath().getInt(field);
        assertEquals(expectedValue, actual,
                "Field '" + field + "' expected " + expectedValue + " but was " + actual);
    }

    @And("the response {string} array should not be empty")
    public void verifyArrayNotEmpty(String field) {
        int size = response.jsonPath().getList(field).size();
        assertTrue(size > 0, "Expected '" + field + "' to be non-empty but it had " + size + " elements");
    }
}
