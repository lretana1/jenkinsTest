package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.junit.Assert;

import Pages.LocatorPage;

public class SearchNearestBranchStepDef {

    private LocatorPage locatorPage = new LocatorPage();

    @Given("User is on the home page")
    public void user_is_on_the_home_page() {
        locatorPage.openHomePage();
    }

    @And("User scrolls to the bottom and clicks Find a Location")
    public void user_scrolls_and_clicks_find_location() {
        locatorPage.scrollToBottom();//USES JAVASCRIPT EXECUTOR TO SCROLL
        locatorPage.clickFindALocation();
    }

    @When("User enters a valid {string} and clicks search")
    public void user_enters_valid_zip_and_clicks_search(String zipCode) {
        locatorPage.searchByZipCode(zipCode);
    }

    @Then("User sees a list of nearby branches and ATMs")
    public void user_sees_list_of_nearby_branches_and_atms() {
        Assert.assertTrue(locatorPage.isResultsHeaderDisplayed());
    }

    @When("the user clicks the first result")
    public void the_user_clicks_the_first_result() {
        locatorPage.clickFirstResult();
    }

    @Then("the financial center details display")
    public void the_financial_center_details_display() {
        Assert.assertTrue(locatorPage.isCenterDetailsDisplayed());
    }

    @When("the user clicks the Financial Center Services dropdown")
    public void the_user_clicks_services_dropdown() {
        locatorPage.openServicesDropdown();
    }

    @And("Selects {string} under Center")
    public void selects_under_center(String option) {
        locatorPage.selectService(option);
    }

    @Then("the user sees an empty list of branches")
    public void the_user_sees_an_empty_list_of_branches() {
        Assert.assertTrue(locatorPage.isEmptyResultsDisplayed());
    }
}
