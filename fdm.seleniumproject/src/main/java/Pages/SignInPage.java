package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import extraUtilities.BrowserUtilities;

public class SignInPage extends BrowserUtilities {

    @FindBy(id = "oid")
    private WebElement usernameInput;

    @FindBy(id = "pass")
    private WebElement passwordInput;

    @FindBy(id = "secure-signin-submit")
    private WebElement loginButton;

    @FindBy(css = "p.spartaMessage-title")
    private WebElement errorMessage;

    public void openHomePage() {
        driver.get("https://www.bankofamerica.com/");
        driver.manage().window().maximize();
    }

    public void enterCredentials(String username, String password) {
        waitForElementToBeClickable(usernameInput).clear();
        waitForElementToBeClickable(passwordInput).clear();

        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        waitForElementToBeClickable(loginButton).click();
    }

    public void verifySignInPageIsDisplayed() {
        waitForUrlToBe("https://secure.bankofamerica.com/auth/signon/#/login");
    }

    public String getErrorMessage() {
        waitForVisibilityOf(errorMessage);
        return errorMessage.getText().trim();
    }
}
