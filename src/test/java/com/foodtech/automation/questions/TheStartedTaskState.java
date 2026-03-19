package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.TaskResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;

public final class TheStartedTaskState {

    private TheStartedTaskState() {
    }

    public static Question<String> status() {
        return actor -> startedTask(actor).status();
    }

    public static Question<Boolean> hasStartedTimestamp() {
        return actor -> startedTask(actor).startedAt() != null && !startedTask(actor).startedAt().isBlank();
    }

    private static TaskResponse startedTask(net.serenitybdd.screenplay.Actor actor) {
        return actor.recall(ScenarioMemoryKeys.STARTED_TASK);
    }
}
