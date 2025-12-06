package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import lombok.AllArgsConstructor;
import step.LandingStep;

@AllArgsConstructor
public class LandingStepDefinition {
    private LandingStep landingStep;

    @Given("User open browser")
    public void userOpenBrowser(){
        landingStep.setupDriver();
    }

    @When("user open {string} url")
    public void userOpenUrl(String url){
        landingStep.userOpenUrl(url);
    }
}
