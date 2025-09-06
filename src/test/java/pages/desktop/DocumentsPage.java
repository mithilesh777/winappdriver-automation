package pages.desktop;

// Importing Windows Appium driver and required utilities
import io.appium.java_client.windows.WindowsDriver;
import locators.desktop.DocumentsPageLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import utils.ConfigReader;
import utils.WaitUtils;
import core.web.WebBrowserVerifier;  // For validating folder existence in web app

import java.awt.*;  // Not used in this class but may be reserved for future use

public class DocumentsPage {

    // The WindowsDriver instance used to automate the desktop app
    private final WindowsDriver driver;

    // Constructor to initialize the driver
    public DocumentsPage(WindowsDriver driver) {
        this.driver = driver;
    }

    /**
     * Creates a folder in the desktop app's Documents section,
     * validates its appearance on the web app, and then deletes it.
     */
    public void createAndDeleteFolder(String folderName) {

        // Click "Create Subfolder" button in desktop UI
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.CREATE_SUBFOLDER_BUTTON).click();

        // Toggle to Photos tab
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.PHOTOS_TAB).click();

        // Return to Documents tab (likely required due to UI behavior)
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.DOCUMENTS_TAB).click();

        // Prepare Actions class to simulate mouse/keyboard actions
        Actions action = new Actions(driver);

        // Right-click (context click) on the folder name input field
        WebElement folder = WaitUtils.waitForClickable(driver, DocumentsPageLocators.FOLDER_NAME_TEXT);
        action.contextClick(folder).perform();

        // Click "Rename" or similar to create a new folder
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.FOLDER_RENAME_TAB).click();

        // Type the folder name and press Enter to create it
        action.sendKeys(ConfigReader.get("folderName")).sendKeys(Keys.ENTER).perform();

        // Locate the newly created folder by name and double-click to open it
        WebElement newFolder = WaitUtils.waitForClickable(driver, By.name(folderName));
        action.moveToElement(newFolder).doubleClick().perform();

        // Assert that the folder is empty (zero subfiles)
        Assert.assertTrue(WaitUtils.waitForVisible(driver, DocumentsPageLocators.ZERO_SUBFILES_LABEL).isDisplayed());

        // Go back to project view (assumed)
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.PROJECT_NAME).click();

        // Validate that there is now one folder (the one we just created)
        Assert.assertTrue(WaitUtils.waitForVisible(driver, DocumentsPageLocators.ONE_SUBFILE_LABEL).isDisplayed());

        //Validate created folder is also present on the **web application**
        new WebBrowserVerifier().verifyFolderInWebApp(ConfigReader.get("folderName"));

        //Folder validation is complete, now delete it

        // Select the created folder
        WaitUtils.waitForClickable(driver, By.name(folderName)).click();

        // Click the delete button
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.DELETE_BUTTON).click();

        // Confirm deletion
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.DELETE_SELECTED_ITEMS).click();
        WaitUtils.waitForClickable(driver, DocumentsPageLocators.CONFIRM_DELETE).click();

        // Assert that no subfolders/files remain
        Assert.assertTrue(WaitUtils.waitForVisible(driver, DocumentsPageLocators.ZERO_SUBFILES_LABEL).isDisplayed());
    }
}
