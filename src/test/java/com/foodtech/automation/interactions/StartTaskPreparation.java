package com.foodtech.automation.interactions;

import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class StartTaskPreparation implements Interaction {

    private final Long taskId;

    public StartTaskPreparation(Long taskId) {
        this.taskId = taskId;
    }

    public static StartTaskPreparation forTask(Long taskId) {
        return Tasks.instrumented(StartTaskPreparation.class, taskId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.patch(
                actor,
                "/api/tasks/" + taskId + "/start",
                true,
                "Start task preparation for task " + taskId
        );
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
