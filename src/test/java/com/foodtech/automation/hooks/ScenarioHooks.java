package com.foodtech.automation.hooks;

import com.foodtech.automation.abilities.CallAnApi;
import com.foodtech.automation.abilities.UseAuthenticationToken;
import com.foodtech.automation.utils.EnvironmentConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class ScenarioHooks {

    @Before
    public void prepareScenarioActor() {
        OnStage.setTheStage(new OnlineCast());
        Actor actor = OnStage.theActorCalled("Workshop operator");
        actor.can(CallAnApi.at(EnvironmentConfig.apiBaseUrl()));
        actor.can(UseAuthenticationToken.empty());
    }

    @After
    public void cleanScenarioActor() {
        OnStage.drawTheCurtain();
    }
}
