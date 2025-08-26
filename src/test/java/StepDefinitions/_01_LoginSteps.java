package StepDefinitions;

import Pages.DialogContent;
import Utilities.GWD;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class _01_LoginSteps {

    DialogContent dc=new DialogContent();



    @Given("Navigate to Kamaci Butik")
    public void navigateToKamaciButik() {
        GWD.getDriver().get("https://www.kamacibutik.com/");
    }

    @When("Enter username and password and click login button")
    public void enterUsernameAndPasswordAndClickLoginButton() {
    }

    @Then("User should login successfully")
    public void userShouldLoginSuccessfully() {
    }
}
