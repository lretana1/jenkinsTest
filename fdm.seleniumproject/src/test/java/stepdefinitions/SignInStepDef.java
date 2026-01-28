package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import Pages.SignInPage;

public class SignInStepDef {
	private SignInPage signInPage = new SignInPage();

@Given("the user is on the home page")
public void the_user_is_on_the_home_page() {
	signInPage.openHomePage();
}

@When("the user enters invalid credentials {string} and {string}")
public void the_user_enters_invalid_credentials_and(String username, String password) {
	 signInPage.enterCredentials(username, password);
}

@When("the user clicks the Log In button")
public void the_user_clicks_the_log_in_button() {
	 signInPage.clickLogin();
}

@Then("the SignInPage is displayed")
public void the_sign_in_page_is_displayed() {
	signInPage.verifySignInPageIsDisplayed();

}

@Then("the error message contains {string}")
public void the_error_message_contains(String expectedMessage) {
    Assert.assertTrue(
        signInPage.getErrorMessage().contains(expectedMessage)
    );
}

@When("the user enters empty credentials {string} and {string}")
public void the_user_enters_empty_credentials_and(String username, String password) {
	 signInPage.enterCredentials(username, password);
}

@Then("the {string} is displayed")
public void the_is_displayed(String expectedErrorMessage) {
	 Assert.assertEquals(expectedErrorMessage, signInPage.getErrorMessage()
);
}
}