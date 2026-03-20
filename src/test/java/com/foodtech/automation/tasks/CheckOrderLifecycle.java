package com.foodtech.automation.tasks;

import com.foodtech.automation.interactions.GetOrderStatus;
import com.foodtech.automation.models.responses.OrderStatusResponse;
import com.foodtech.automation.utils.ApiResponseSupport;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CheckOrderLifecycle implements Task {

    public static CheckOrderLifecycle currentStatus() {
        return Tasks.instrumented(CheckOrderLifecycle.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Long orderId = actor.recall(ScenarioMemoryKeys.DISCOVERED_ORDER_ID);
        if (orderId == null) {
            throw new AssertionError("Order id has not been discovered yet");
        }

        actor.attemptsTo(GetOrderStatus.forOrder(orderId));
        Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
        ApiResponseSupport.assertStatus(response, 200, "Get order status");

        OrderStatusResponse orderStatus = JsonSupport.readBody(response, OrderStatusResponse.class);
        actor.remember(ScenarioMemoryKeys.ORDER_STATUS, orderStatus);
    }
}
