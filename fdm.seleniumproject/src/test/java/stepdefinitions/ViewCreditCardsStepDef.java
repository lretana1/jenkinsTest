package stepdefinitions;

import io.cucumber.java.en.*;
import Pages.CreditCardsPage;

public class ViewCreditCardsStepDef {

    CreditCardsPage creditCardsPage = new CreditCardsPage();

    @Given("User navigates to home page")
    public void user_navigates_to_home_page() {
        creditCardsPage.maximizeWindow();
    }

    @When("he hovers over each toolbar item")
    public void he_hovers_over_each_toolbar_item() {
        creditCardsPage.hoverOverEachToolbarItem();
    }

    @Given("User selects {string} from the toolbar")
    public void user_selects_from_the_toolbar(String option) {
        creditCardsPage.selectToolbarOption(option);
    }

    @When("a menu appears")
    public void a_menu_appears() {
        creditCardsPage.verifyMenuAppears();
    }

    @When("User clicks on {string} button")
    public void user_clicks_on_button(String buttonText) {
        creditCardsPage.clickButtonByText(buttonText);
    }

    @Then("User is redirected to the {string} page")
    public void user_is_redirected_to_the_page(String expectedUrl) {
        creditCardsPage.verifyRedirectedTo(expectedUrl);
    }

    @When("User selects Filter Cards button")
    public void user_selects_filter_cards_button() {
        creditCardsPage.clickFilterCardsButton();
    }

    @When("the user selects {string}")
    public void the_user_selects(String cardType) {
        creditCardsPage.selectCardType(cardType);
    }

    @When("the user clicks View Cards button")
    public void the_user_clicks_view_cards_button() {
        creditCardsPage.clickViewCardsButton();
    }

    @Then("User sees the updated {string}")
    public void user_sees_the_updated(String filter) {
        assert creditCardsPage.isFilterUpdated(filter);
    }
}
