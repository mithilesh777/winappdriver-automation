package core.web;  // Defines the package this class belongs to (helps with organization)

// Importing necessary classes for WebDriver operations
import io.github.bonigarcia.wdm.WebDriverManager;  // Manages driver binaries automatically
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// ⚠️ NOTE:
// This class is currently *not used* due to compatibility issues between
// Selenium/Appium and WinAppDriver in higher versions.
// Kept here for **future use** if those issues are resolved.

public class DriverManager {

    // Static WebDriver instance to ensure a single shared instance (singleton-like behavior)
    private static WebDriver driver;

    // Public method to get the WebDriver instance
    public static WebDriver getDriver() {
        // If the driver hasn't been initialized yet
        if (driver == null) {
            // Use WebDriverManager to automatically download and set up the ChromeDriver
            WebDriverManager.chromedriver().setup();

            // Create a new ChromeDriver instance
            driver = new ChromeDriver();

            // Maximize the browser window for better visibility during tests
            driver.manage().window().maximize();
        }

        // Return the driver (either new or already existing)
        return driver;
    }

    // Public method to quit the driver and clean up
    public static void quitDriver() {
        // If the driver is currently active
        if (driver != null) {
            // Close the browser and end the session
            driver.quit();

            // Set the driver to null to allow for garbage collection
            driver = null;
        }
    }
}
