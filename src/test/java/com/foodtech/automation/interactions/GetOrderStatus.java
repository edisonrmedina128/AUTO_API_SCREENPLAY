package com.foodtech.automation.interactions;

import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class GetOrderStatus implements Interaction {

    private final Long orderId;

    public GetOrderStatus(Long orderId) {
        this.orderId = orderId;
    }

    public static GetOrderStatus forOrder(Long orderId) {
        return Tasks.instrumented(GetOrderStatus.class, orderId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.get(
                actor,
                "/api/orders/" + orderId + "/status",
                true,
                "Get order status for order " + orderId
        );
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
