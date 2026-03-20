package com.foodtech.automation.interactions;

import com.foodtech.automation.models.requests.CreateOrderRequest;
import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class SubmitOrderRequest implements Interaction {

    private final CreateOrderRequest request;

    public SubmitOrderRequest(CreateOrderRequest request) {
        this.request = request;
    }

    public static SubmitOrderRequest withPayload(CreateOrderRequest request) {
        return Tasks.instrumented(SubmitOrderRequest.class, request);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.post(
                actor,
                "/api/orders",
                request,
                true,
                "Submit mixed order"
        );
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
