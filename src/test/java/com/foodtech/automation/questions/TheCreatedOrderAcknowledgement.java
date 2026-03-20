package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.CreateOrderResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;

public final class TheCreatedOrderAcknowledgement {

    private TheCreatedOrderAcknowledgement() {
    }

    public static Question<String> tableNumber() {
        return actor -> acknowledgement(actor).tableNumber();
    }

    public static Question<Integer> tasksCreated() {
        return actor -> acknowledgement(actor).tasksCreated();
    }

    public static Question<String> message() {
        return actor -> acknowledgement(actor).message();
    }

    private static CreateOrderResponse acknowledgement(net.serenitybdd.screenplay.Actor actor) {
        return actor.recall(ScenarioMemoryKeys.ORDER_ACKNOWLEDGEMENT);
    }
}
