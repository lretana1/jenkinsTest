package utilities;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import extraUtilities.BrowserUtilities;
import extraUtilities.DriverUtilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

public class Hooks extends BrowserUtilities {

    private int STEP_NUMBER = 0;

    @Before
    public void setup() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        maximizeWindow();
        driver.get("https://www.bankofamerica.com/"); 
        
    }

    @After
    public void tearDown() {
        DriverUtilities.quitDriver();
        STEP_NUMBER = 0;
    }

    @AfterStep
    public void embedScreenshot(Scenario scenario) {
        STEP_NUMBER++;
        if (driver == null) {
            System.err.println("[Screenshot] WebDriver is null. Screenshot not taken.");
            return;
        }
        if (!(driver instanceof TakesScreenshot)) {
            System.err.println("[Screenshot] WebDriver does not support screenshots. Screenshot not taken.");
            return;
        }
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            byte[] screenshotBytes = Files.readAllBytes(screenshot.toPath());
            String name = "Step #%d for Scenario: %s".formatted(STEP_NUMBER, scenario.getName());

            scenario.attach(screenshotBytes, "image/png", name);
        } catch (WebDriverException | IOException e) {
            System.err.println("[Screenshot] Error: " + e.getMessage());
        }

    }

    @Then("Take a screenshot and save it in {string} as {string}")
    public void take_a_screenshot_and_saving_it_in_as(String fileLocation, String fileName) throws IOException {
        screenShot(fileLocation, fileName);
    }
}