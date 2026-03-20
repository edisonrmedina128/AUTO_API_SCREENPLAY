package com.foodtech.automation.tasks;

import com.foodtech.automation.interactions.StartTaskPreparation;
import com.foodtech.automation.models.responses.TaskResponse;
import com.foodtech.automation.utils.ApiResponseSupport;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import java.util.Map;

public class BeginPreparationForFirstTask implements Task {

    public static BeginPreparationForFirstTask fromDiscoveredTasks() {
        return Tasks.instrumented(BeginPreparationForFirstTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, TaskResponse> tasksByStation = actor.recall(ScenarioMemoryKeys.DISCOVERED_TASKS_BY_STATION);
        TaskResponse selectedTask = tasksByStation.values().stream()
                .findFirst()
                .orElseThrow(() -> new AssertionError("No discovered task is available to start"));

        actor.attemptsTo(StartTaskPreparation.forTask(selectedTask.id()));
        Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
        ApiResponseSupport.assertStatus(response, 200, "Start task preparation");

        TaskResponse startedTask = JsonSupport.readBody(response, TaskResponse.class);
        actor.remember(ScenarioMemoryKeys.STARTED_TASK, startedTask);
    }
}
