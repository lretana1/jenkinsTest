package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import extraUtilities.BrowserUtilities;

public class CreditCardsPage extends BrowserUtilities {

    /* ============ LOCATORS ============ */

    @FindBy(css = "ul.spa-tab__tab-wrapper > li")
    private List<WebElement> toolbarItems;

    @FindBy(css = "div.spa-tab__list-item-dropdown--active")
    private WebElement activeMenuPanel;

    @FindBy(id = "filter-cards")
    private WebElement filterCardsButton;

    @FindBy(id = "searchCards")
    private WebElement viewCardsButton;

    /* ============ PAGE ACTIONS ============ */

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void hoverOverEachToolbarItem() {
        Actions actions = new Actions(driver);

        for (WebElement item : toolbarItems) {
            actions.moveToElement(item)
                   .pause(Duration.ofMillis(300))
                   .perform();

            System.out.println("Hovered over: " + item.getText().trim());
        }
    }

    public void selectToolbarOption(String option) {
        WebElement toolbarOption =
            driver.findElement(By.xpath("//span[normalize-space()='" + option + "']"));

        waitForElementToBeClickable(toolbarOption).click();
    }

    public void verifyMenuAppears() {
        waitForVisibilityOf(activeMenuPanel);
    }

    public void clickButtonByText(String buttonText) {
        WebElement button =
            driver.findElement(By.xpath("//a[.//span[normalize-space()='" + buttonText + "']]"));

        waitForElementToBeClickable(button).click();
    }

    public void verifyRedirectedTo(String expectedUrl) {
        waitForUrlToBe(expectedUrl);
    }

    public void clickFilterCardsButton() {
        waitForElementToBeClickable(filterCardsButton).click();
    }

    public void selectCardType(String cardType) {
        WebElement label =
            driver.findElement(By.xpath("//label[contains(normalize-space(), '" + cardType + "')]"));

        waitForElementToBeClickable(label).click();
    }

    public void clickViewCardsButton() {
        waitForElementToBeClickable(viewCardsButton).click();
    }

    public boolean isFilterUpdated(String expectedFilter) {
        waitForVisibilityOf(filterCardsButton);
        return filterCardsButton.getText().contains(expectedFilter);
    }
}
