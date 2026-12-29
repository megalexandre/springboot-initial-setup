package com.exemplo.springinitialsetup.cucumber.steps;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.EntityExchangeResult;
import org.springframework.test.json.JsonAssert;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.client.RestTestClient;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Person steps. Cucumber creates a new instance of this class for each scenario,
 * so the fields below hold the state of a single scenario.
 */
public class PersonSteps {

    @Autowired
    private RestTestClient client;

    private String requestBody;
    private EntityExchangeResult<String> response;

    @Given("the following person payload:")
    public void theFollowingPersonPayload(String json) {
        requestBody = json;
    }

    @When("I save the person")
    public void iSaveThePerson() {
        response = client.post().uri("/api/person")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .exchange()
                .expectBody(String.class)
                .returnResult();
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int status) {
        assertThat(response.getStatus()).isEqualTo(HttpStatus.valueOf(status));
    }

    /**
     * Compares the response body with the expected JSON in LENIENT mode:
     * field order does not matter and extra fields in the response are ignored.
     */
    @Then("the response body should match:")
    public void theResponseBodyShouldMatch(String expectedJson) throws Exception {
        JsonAssert.comparator(JsonCompareMode.LENIENT)
                .assertIsMatch(expectedJson, response.getResponseBody());
    }

    @Then("the saved person should be found at the returned location")
    public void theSavedPersonShouldBeFoundAtTheReturnedLocation() {
        URI location = response.getResponseHeaders().getLocation();
        assertThat(location).as("Location header").isNotNull();

        client.get().uri(location)
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .json(requestBody, JsonCompareMode.LENIENT);
    }

    @Then("the location header should be present")
    public void the_location_header_should_be_present() {
        URI location = response.getResponseHeaders().getLocation();
        assertThat(location).isNotNull();
    }
}
