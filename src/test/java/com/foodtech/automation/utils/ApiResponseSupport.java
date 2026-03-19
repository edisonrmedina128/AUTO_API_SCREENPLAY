package com.foodtech.automation.utils;

import io.restassured.response.Response;

public final class ApiResponseSupport {

    private ApiResponseSupport() {
    }

    public static void assertStatus(Response response, int expectedStatus, String actionDescription) {
        int actualStatus = response.statusCode();
        if (actualStatus != expectedStatus) {
            throw new AssertionError(
                    actionDescription + " returned HTTP " + actualStatus + " instead of " + expectedStatus
                            + " with body: " + response.asString()
            );
        }
    }
}
