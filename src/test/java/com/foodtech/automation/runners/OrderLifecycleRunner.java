package com.foodtech.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/orders/order-lifecycle.feature",
        glue = "com.foodtech.automation",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class OrderLifecycleRunner {
}
