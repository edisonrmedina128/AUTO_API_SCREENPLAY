package com.foodtech.automation.interactions;

import com.foodtech.automation.models.requests.LoginRequest;
import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class AuthenticateWithCredentials implements Interaction {

    private final LoginRequest request;

    public AuthenticateWithCredentials(LoginRequest request) {
        this.request = request;
    }

    public static AuthenticateWithCredentials using(LoginRequest request) {
        return Tasks.instrumented(AuthenticateWithCredentials.class, request);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.post(
                actor,
                "/api/auth/login",
                request,
                false,
                "Authenticate operator"
        );
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
