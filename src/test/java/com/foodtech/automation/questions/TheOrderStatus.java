package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.OrderStatusResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;

public final class TheOrderStatus {

    private TheOrderStatus() {
    }

    public static Question<String> value() {
        return actor -> latestStatus(actor).status();
    }

    public static Question<String> orderId() {
        return actor -> latestStatus(actor).orderId();
    }

    private static OrderStatusResponse latestStatus(net.serenitybdd.screenplay.Actor actor) {
        return actor.recall(ScenarioMemoryKeys.ORDER_STATUS);
    }
}
