package com.foodtech.automation.interactions;

import com.foodtech.automation.utils.ApiRequestExecutor;
import com.foodtech.automation.utils.ScenarioMemoryKeys;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

public class GetTasksByStation implements Interaction {

    private final String station;

    public GetTasksByStation(String station) {
        this.station = station;
    }

    public static GetTasksByStation named(String station) {
        return Tasks.instrumented(GetTasksByStation.class, station);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Response response = ApiRequestExecutor.get(
                actor,
                "/api/tasks/station/" + station,
                true,
                "Get tasks for station " + station
        );
        actor.remember(ScenarioMemoryKeys.LAST_RESPONSE, response);
    }
}
