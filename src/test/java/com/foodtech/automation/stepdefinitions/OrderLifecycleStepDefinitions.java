package com.foodtech.automation.stepdefinitions;

import com.foodtech.automation.questions.TheAuthenticationResult;
import com.foodtech.automation.questions.TheCreatedOrderAcknowledgement;
import com.foodtech.automation.questions.TheOrderStatus;
import com.foodtech.automation.questions.TheStartedTaskState;
import com.foodtech.automation.questions.TheStationTasksForOrder;
import com.foodtech.automation.tasks.BeginPreparationForFirstTask;
import com.foodtech.automation.tasks.CheckOrderLifecycle;
import com.foodtech.automation.tasks.DiscoverOrderTasks;
import com.foodtech.automation.tasks.SignInAsSeededOperator;
import com.foodtech.automation.tasks.SubmitMixedOrder;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.blankOrNullString;

public class OrderLifecycleStepDefinitions {

    @Given("the operator signs in with workshop credentials")
    public void theOperatorSignsInWithWorkshopCredentials() {
        actor().attemptsTo(SignInAsSeededOperator.usingWorkshopCredentials());
        actor().should(seeThat(TheAuthenticationResult.currentToken(), not(blankOrNullString())));
    }

    @When("the operator submits the mixed order")
    public void theOperatorSubmitsTheMixedOrder() {
        actor().attemptsTo(SubmitMixedOrder.fromStableFixture());
    }

    @Then("the order request is accepted with preparation work")
    public void theOrderRequestIsAcceptedWithPreparationWork() {
        actor().should(
                seeThat(TheCreatedOrderAcknowledgement.tableNumber(), equalTo("T-API-01")),
                seeThat(TheCreatedOrderAcknowledgement.tasksCreated(), equalTo(2)),
                seeThat(TheCreatedOrderAcknowledgement.message(), equalTo("Order processed successfully"))
        );
    }

    @When("the operator discovers the created order in the station workload")
    public void theOperatorDiscoversTheCreatedOrderInTheStationWorkload() {
        actor().attemptsTo(DiscoverOrderTasks.forSubmittedOrder());
    }

    @Then("the created order is visible in the expected station queues")
    public void theCreatedOrderIsVisibleInTheExpectedStationQueues() {
        actor().should(
                seeThat(TheStationTasksForOrder.visibleStations(), hasItems("BAR", "HOT_KITCHEN")),
                seeThat(TheStationTasksForOrder.stationCount(), is(2))
        );
    }

    @Then("the created order status is {string}")
    public void theCreatedOrderStatusIs(String expectedStatus) {
        actor().attemptsTo(CheckOrderLifecycle.currentStatus());
        actor().should(seeThat(TheOrderStatus.value(), equalTo(expectedStatus)));
    }

    @When("the operator starts the first discovered task")
    public void theOperatorStartsTheFirstDiscoveredTask() {
        actor().attemptsTo(BeginPreparationForFirstTask.fromDiscoveredTasks());
    }

    @Then("the selected task is marked as {string}")
    public void theSelectedTaskIsMarkedAs(String expectedStatus) {
        actor().should(
                seeThat(TheStartedTaskState.status(), equalTo(expectedStatus)),
                seeThat(TheStartedTaskState.hasStartedTimestamp(), is(true))
        );
    }

    private Actor actor() {
        return OnStage.theActorInTheSpotlight();
    }
}
