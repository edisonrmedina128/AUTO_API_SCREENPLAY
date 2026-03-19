package com.foodtech.automation.tasks;

import com.fasterxml.jackson.core.type.TypeReference;
import com.foodtech.automation.interactions.GetTasksByStation;
import com.foodtech.automation.models.fixtures.MixedOrderFixture;
import com.foodtech.automation.models.fixtures.ProductFixture;
import com.foodtech.automation.models.responses.TaskResponse;
import com.foodtech.automation.utils.ApiResponseSupport;
import com.foodtech.automation.utils.JsonSupport;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class DiscoverOrderTasks implements Task {

    public static DiscoverOrderTasks forSubmittedOrder() {
        return Tasks.instrumented(DiscoverOrderTasks.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        MixedOrderFixture fixture = actor.recall(ScenarioMemoryKeys.ORDER_FIXTURE);
        LocalDateTime submittedAt = actor.recall(ScenarioMemoryKeys.ORDER_SUBMITTED_AT);
        Map<String, TaskResponse> tasksByStation = new LinkedHashMap<>();
        Long discoveredOrderId = null;

        for (String station : fixture.expectedStations()) {
            actor.attemptsTo(GetTasksByStation.named(station));
            Response response = actor.recall(ScenarioMemoryKeys.LAST_RESPONSE);
            ApiResponseSupport.assertStatus(response, 200, "Get tasks by station for " + station);

            List<TaskResponse> tasks = JsonSupport.readBody(response, new TypeReference<List<TaskResponse>>() { });
            TaskResponse matchedTask = selectTaskForStation(tasks, fixture, station, submittedAt);
            tasksByStation.put(station, matchedTask);

            if (discoveredOrderId == null) {
                discoveredOrderId = matchedTask.orderId();
            } else if (!Objects.equals(discoveredOrderId, matchedTask.orderId())) {
                throw new AssertionError("Discovered tasks do not belong to the same order");
            }
        }

        actor.remember(ScenarioMemoryKeys.DISCOVERED_TASKS_BY_STATION, tasksByStation);
        actor.remember(ScenarioMemoryKeys.DISCOVERED_ORDER_ID, discoveredOrderId);
    }

    private TaskResponse selectTaskForStation(
            List<TaskResponse> tasks,
            MixedOrderFixture fixture,
            String station,
            LocalDateTime submittedAt
    ) {
        List<ProductFixture> expectedProducts = fixture.productsForStation(station);
        Set<String> expectedProductNames = expectedProducts.stream()
                .map(ProductFixture::name)
                .collect(java.util.stream.Collectors.toSet());

        Optional<TaskResponse> matchingTask = tasks.stream()
                .filter(task -> fixture.tableNumber().equals(task.tableNumber()))
                .filter(task -> station.equals(task.station()))
                .filter(task -> !task.createdAtValue().isBefore(submittedAt))
                .filter(task -> task.productNames().containsAll(expectedProductNames))
                .max(Comparator.comparing(TaskResponse::id));

        return matchingTask.orElseThrow(() -> new AssertionError(
                "No task found for station " + station + " and table " + fixture.tableNumber()
        ));
    }
}
