package com.foodtech.automation.abilities;

import net.serenitybdd.screenplay.Ability;

public final class CallAnApi implements Ability {

    private final String baseUrl;

    private CallAnApi(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public static CallAnApi at(String baseUrl) {
        return new CallAnApi(baseUrl);
    }

    public String baseUrl() {
        return baseUrl;
    }
}
