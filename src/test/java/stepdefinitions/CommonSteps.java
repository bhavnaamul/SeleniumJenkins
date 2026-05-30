package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.CommonPage;

public class CommonSteps {

    CommonPage commonPage =
            new CommonPage();

    @Given("user launches application")

    public void userNavigateToApplication() {

        System.out.println(
                "Thread ID : "
                        + Thread.currentThread().getId());

        commonPage.launchApplication();
    }

    @Then("page should load")

    public void pageShouldLoad() {

        System.out.println(
                commonPage.getTitle());
    }
}