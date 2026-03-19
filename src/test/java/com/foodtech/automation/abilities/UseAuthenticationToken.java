package com.foodtech.automation.abilities;

import net.serenitybdd.screenplay.Ability;

public final class UseAuthenticationToken implements Ability {

    private String token;

    private UseAuthenticationToken() {
        this.token = "";
    }

    public static UseAuthenticationToken empty() {
        return new UseAuthenticationToken();
    }

    public void store(String token) {
        this.token = token;
    }

    public void clear() {
        this.token = "";
    }

    public String token() {
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Authentication token is not available for the current actor");
        }
        return token;
    }

    public String currentToken() {
        return token;
    }
}
