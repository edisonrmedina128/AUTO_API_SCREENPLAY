package com.foodtech.automation.utils;

import com.foodtech.automation.abilities.CallAnApi;
import com.foodtech.automation.abilities.UseAuthenticationToken;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;

public final class ApiRequestExecutor {

    private ApiRequestExecutor() {
    }

    public static Response post(Actor actor, String path, Object payload, boolean authenticated, String title) {
        Response response = specificationFor(actor, authenticated)
                .body(payload)
                .post(path)
                .andReturn();
        recordEvidence(title, path, payload, response);
        return response;
    }

    public static Response get(Actor actor, String path, boolean authenticated, String title) {
        Response response = specificationFor(actor, authenticated)
                .get(path)
                .andReturn();
        recordEvidence(title, path, null, response);
        return response;
    }

    public static Response patch(Actor actor, String path, boolean authenticated, String title) {
        Response response = specificationFor(actor, authenticated)
                .patch(path)
                .andReturn();
        recordEvidence(title, path, null, response);
        return response;
    }

    private static RequestSpecification specificationFor(Actor actor, boolean authenticated) {
        CallAnApi callAnApi = actor.abilityTo(CallAnApi.class);
        RequestSpecification specification = RestAssured.given()
                .baseUri(callAnApi.baseUrl())
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON);

        if (authenticated) {
            String token = actor.abilityTo(UseAuthenticationToken.class).token();
            specification.header("Authorization", "Bearer " + token);
        }

        return specification;
    }

    private static void recordEvidence(String title, String path, Object payload, Response response) {
        Serenity.recordReportData()
                .withTitle(title)
                .andContents(
                        "Endpoint: " + path + System.lineSeparator() + System.lineSeparator()
                                + "Request:" + System.lineSeparator()
                                + JsonSupport.toJson(payload) + System.lineSeparator() + System.lineSeparator()
                                + "Response status: " + response.statusCode() + System.lineSeparator()
                                + "Response body:" + System.lineSeparator()
                                + response.asPrettyString()
                );
    }
}
