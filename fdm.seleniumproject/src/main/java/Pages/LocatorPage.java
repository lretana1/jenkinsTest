package Pages;

import extraUtilities.BrowserUtilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LocatorPage extends BrowserUtilities {

	// Locators
	@FindBy(id = "q")
	private WebElement zipCodeInput;

	@FindBy(xpath = "//button[@id='search-button']")
	private WebElement searchButton;

	@FindBy(xpath = "//ul[@class='map-list ']")
	private List<WebElement> resultsList;

	@FindBy(xpath = "//ul[contains(@class,'map-list')]//li[1]")
	private WebElement firstResult;

	@FindBy(xpath = "//div[@id='map-modal-container' and contains(@class,'active')]")
	private WebElement centerDetails;

	@FindBy(xpath = "//button[contains(text(),'Financial Center Services')]")
	private WebElement servicesDropdown;

	@FindBy(xpath = "//label[contains(text(),'Open Sundays')]")
	private WebElement openSundaysOption;

	@FindBy(xpath = "//span[contains(@class,'js-number-of-results') and normalize-space(text())='0']")
	private WebElement emptyResultsMessage;

	@FindBy(xpath = "//a[@id='findLocation']")
	private WebElement findALocationLink;

	@FindBy(id = "aria-map-list-header")
	private WebElement resultsHeader;

	// ================= ACTIONS =================

	public void openHomePage() {
		driver.get("https://www.bankofamerica.com/");
		driver.manage().window().maximize();
	}

	public void clickFindALocation() {
		waitForElementToBeClickable(findALocationLink).click();
	}

	public void searchByZipCode(String zipCode) {
		waitForElementToBeClickable(zipCodeInput).clear();
		zipCodeInput.sendKeys(zipCode);
		waitForElementToBeClickable(searchButton).click();
	}

	public boolean isResultsHeaderDisplayed() {
		waitForVisibilityOf(resultsHeader);
		return resultsHeader.isDisplayed();
	}

	public void clickFirstResult() {
		waitForElementToBeClickable(firstResult).click();
	}

	public boolean isCenterDetailsDisplayed() {
		waitForVisibilityOf(centerDetails);
		return centerDetails.isDisplayed();
	}

	public void openServicesDropdown() {
		waitForElementToBeClickable(servicesDropdown).click();
	}

	public void selectService(String option) {
		if (option.equalsIgnoreCase("Open Sundays")) {
			waitForElementToBeClickable(openSundaysOption).click();
		}
	}

	public boolean isEmptyResultsDisplayed() {
		waitForVisibilityOf(emptyResultsMessage);
		return emptyResultsMessage.isDisplayed();
	}
}
