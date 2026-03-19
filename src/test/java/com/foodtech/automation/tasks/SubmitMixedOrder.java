package com.foodtech.automation.tasks;

import com.foodtech.automation.interactions.SubmitOrderRequest;
import com.foodtech.automation.models.fixtures.MixedOrderFixture;
import com.foodtech.automation.models.fixtures.ProductFixture;
import com.foodtech.automation.models.requests.CreateOrderRequest;
import com.foodtech.automation.models.requests.ProductRequest;
import com.foodtech.automation.models.responses.CreateOrderResponse;
import com.foodtech.automation.utils.ApiResponseSupport;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import com.foodtech.automation.utils.TestDataFactory;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import java.time.LocalDateTime;
import java.util.List;

public class SubmitMixedOrder implements Task {

    public static SubmitMixedOrder fromStableFixture() {
        return Tasks.instrumented(SubmitMixedOrder.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        MixedOrderFixture fixture = TestDataFactory.mixedOrderFixture();
        CreateOrderRequest request = new CreateOrderRequest(
                fixture.tableNumber(),
                fixture.products().stream()
                        .map(SubmitMixedOrder::toProductRequest)
                        .toList()
        );

        actor.remember(ScenarioMemoryKeys.ORDER_FIXTURE, fixture);
        actor.remember(ScenarioMemoryKeys.ORDER_SUBMITTED_AT, LocalDateTime.now().minusSeconds(1));
        actor.attemptsTo(SubmitOrderRequest.withPayload(request));

        Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
        ApiResponseSupport.assertStatus(response, 201, "Create order request");

        CreateOrderResponse acknowledgement = JsonSupport.readBody(response, CreateOrderResponse.class);
        actor.remember(ScenarioMemoryKeys.ORDER_ACKNOWLEDGEMENT, acknowledgement);
    }

    private static ProductRequest toProductRequest(ProductFixture product) {
        return new ProductRequest(product.name(), product.type());
    }
}
