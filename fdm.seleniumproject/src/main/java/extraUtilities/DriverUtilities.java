package extraUtilities;
import org.openqa.selenium.chrome.ChromeDriver;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverUtilities {
    protected static WebDriver driver;

    public DriverUtilities() {
        driver = getDriver();
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() {
        if (driver == null) {
            createDriver();
        }
        return driver;
    }

    private void createDriver() {
        String driverName = ConfigurationReader.getProperty("config", "browser");
        System.out.println(driverName);

        switch (driverName) {
            case "google chrome":
            case "chrome":
            case "google":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "msedge":
            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                System.out.println("Browser name is invalid!!");
                break;

        }

    }
}
