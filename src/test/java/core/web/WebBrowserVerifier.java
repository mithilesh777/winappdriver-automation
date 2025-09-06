package core.web;  // Package declaration for organizing web automation classes

// Importing necessary classes
import org.openqa.selenium.WebDriver;
import org.testng.Assert;  // Used for assertion during test validation

// Page Object imports (these are likely your custom POM classes)
import pages.web.DocumentsPage;
import pages.web.HomePage;
import pages.web.LoginPage;

// Utility class to read config values like URL, username, password
import utils.ConfigReader;

public class WebBrowserVerifier {

    private WebDriver driver;  // WebDriver instance for browser interaction

    // Constructor — initializes Chrome WebDriver when object is created
    public WebBrowserVerifier() {
        this.driver = WebDriverFactory.createChromeDriver();  // Uses factory pattern to get driver
    }

    /**
     * This method launches the browser, logs into the web application,
     * navigates to the documents section, and verifies that a folder created in the
     * desktop app is also visible in the web app.
     *
     * @param expectedFolderName The name of the folder expected to be found in the web app
     */
    public void verifyFolderInWebApp(String expectedFolderName) {
        try {
            // Step 1: Launch web app using base URL from config
            driver.get(ConfigReader.get("baseUrl"));

            // Step 2: Perform login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername(ConfigReader.get("username"));
            loginPage.enterPassword(ConfigReader.get("password"));

            // Step 3: Navigate to correct company/project/tool
            HomePage homePage = new HomePage(driver);
            homePage.searchCompany(ConfigReader.get("companyName"));
            homePage.selectCompanyFromDropdown();
            homePage.selectTool(ConfigReader.get("projectName"));
            homePage.openToolPicker();     // Possibly selects tool options
            homePage.openDocuments();      // Navigates to the Documents section

            // Step 4: Wait for page to load (Consider using explicit wait instead of Thread.sleep)
            Thread.sleep(3000);

            // Step 5: Locate the folder and verify name matches the expected one
            DocumentsPage documentsPage = new DocumentsPage(driver);
            String actualFolderName = documentsPage.getFolderName();
            // Assert that actual folder name matches the one created in desktop app
            Assert.assertEquals(actualFolderName, expectedFolderName,
                    "Desktop created folder is not matched with web app folder");

        } catch (InterruptedException e) {
            // Handle any unexpected thread interruption
            throw new RuntimeException(e);
        } finally {
            // Cleanup: Close the browser whether test passes or fails
            driver.quit();
        }
    }
}
