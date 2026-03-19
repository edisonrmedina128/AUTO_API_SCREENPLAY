package com.foodtech.automation.questions;

import com.foodtech.automation.abilities.UseAuthenticationToken;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public final class TheAuthenticationResult {

    private TheAuthenticationResult() {
    }

    public static Question<String> token() {
        return actor -> actor.abilityTo(UseAuthenticationToken.class).token();
    }

    public static Question<String> currentToken() {
        return actor -> actor.abilityTo(UseAuthenticationToken.class).currentToken();
    }
}
