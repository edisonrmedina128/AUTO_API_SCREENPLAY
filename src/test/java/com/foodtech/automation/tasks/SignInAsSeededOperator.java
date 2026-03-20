package com.foodtech.automation.tasks;

import com.foodtech.automation.abilities.UseAuthenticationToken;
import com.foodtech.automation.interactions.AuthenticateWithCredentials;
import com.foodtech.automation.models.fixtures.SeededOperatorCredentials;
import com.foodtech.automation.models.requests.LoginRequest;
import com.foodtech.automation.models.responses.LoginResponse;
import com.foodtech.automation.utils.ApiResponseSupport;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import com.foodtech.automation.utils.TestDataFactory;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class SignInAsSeededOperator implements Task {

    public static SignInAsSeededOperator usingWorkshopCredentials() {
        return Tasks.instrumented(SignInAsSeededOperator.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        SeededOperatorCredentials credentials = TestDataFactory.seededOperatorCredentials();
        actor.attemptsTo(AuthenticateWithCredentials.using(new LoginRequest(
                credentials.identifier(),
                credentials.password()
        )));

        Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
        ApiResponseSupport.assertStatus(response, 200, "Login request");

        LoginResponse loginResponse = JsonSupport.readBody(response, LoginResponse.class);
        actor.abilityTo(UseAuthenticationToken.class).store(loginResponse.token());
    }
}
