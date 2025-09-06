package core.web;  // Declares the package for organizing web-related automation classes

// Importing required Selenium classes
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverFactory {

    /**
     * Creates and returns a ChromeDriver instance with basic configuration.
     * This factory method sets the path to the ChromeDriver executable and maximizes the browser window.
     *
     * @return A WebDriver instance for Chrome.
     */
    public static WebDriver createChromeDriver() {
        // Construct the full path to chromedriver.exe dynamically
        // Assumes the driver is located at: <project-root>/driver/chromedriver.exe
        String driverPath = System.getProperty("user.dir") + "/driver/chromedriver.exe";

        // Set the system property so Selenium knows where to find the ChromeDriver binary
        System.setProperty("webdriver.chrome.driver", driverPath);

        // Instantiate the Chrome browser
        WebDriver driver = new ChromeDriver();

        // Maximize the browser window to ensure consistent layout visibility
        driver.manage().window().maximize();

        // Return the driver so the caller can interact with the browser
        return driver;
    }
}
