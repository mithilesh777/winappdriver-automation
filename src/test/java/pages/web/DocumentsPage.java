package pages.web;

import locators.web.DocumentsPageLocators;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DocumentsPage {

    // WebDriver instance to interact with web application UI elements
    private WebDriver driver;

    // Constructor initializes the WebDriver
    public DocumentsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Retrieves the folder name text from the web app's Documents page.
     *
     * @return The folder name as displayed on the UI
     */
    public String getFolderName() {
        // Wait for the folder name label to be visible and return its text content
        return WaitUtils.waitForVisible(driver, DocumentsPageLocators.FOLDER_NAME_LABEL).getText();
    }
}
