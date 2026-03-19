package com.foodtech.automation.questions;

import com.foodtech.automation.models.responses.TaskResponse;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import net.serenitybdd.screenplay.Question;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TheStationTasksForOrder {

    private TheStationTasksForOrder() {
    }

    public static Question<List<String>> visibleStations() {
        return actor -> new ArrayList<>(tasksByStation(actor).keySet());
    }

    public static Question<Long> orderId() {
        return actor -> actor.recall(ScenarioMemoryKeys.DISCOVERED_ORDER_ID);
    }

    public static Question<Integer> stationCount() {
        return actor -> tasksByStation(actor).size();
    }

    private static Map<String, TaskResponse> tasksByStation(net.serenitybdd.screenplay.Actor actor) {
        Map<String, TaskResponse> tasksByStation = actor.recall(ScenarioMemoryKeys.DISCOVERED_TASKS_BY_STATION);
        return tasksByStation == null ? new LinkedHashMap<>() : tasksByStation;
    }
}
