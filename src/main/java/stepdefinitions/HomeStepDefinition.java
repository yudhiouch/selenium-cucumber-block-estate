package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.AllArgsConstructor;
import step.HomeStep;

@AllArgsConstructor
public class HomeStepDefinition {
    private HomeStep homeStep;

    @When("user click {string} button on homepage")
    public void userClickButton(String button){
        homeStep.clickButton(button);
    }

    @Then("user should be redirect to {string} page")
    public void validatePage(String page){
        homeStep.validatePage(page);
    }
}
