package pages.desktop;

import io.appium.java_client.windows.WindowsDriver;
import locators.desktop.HomePageLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import javax.swing.*;

public class HomePage {

    // WindowsDriver instance to interact with the desktop application
    private final WindowsDriver driver;

    // Constructor to initialize the driver
    public HomePage(WindowsDriver driver) {
        this.driver = driver;
    }

    /**
     * Selects a project from the project selection dropdown or search box.
     *
     * @param projectName The name of the project to select
     * @throws InterruptedException Used here to pause for UI updates (can be improved)
     */
    public void selectProject(String projectName) throws InterruptedException {
        // Click on the "Select Project" button to open the project selection UI
        WaitUtils.waitForClickable(driver, HomePageLocators.SELECT_PROJECT_BUTTON).click();

        // Wait until the project textbox becomes visible
        WebElement projectTextbox = WaitUtils.waitForVisible(driver, HomePageLocators.PROJECT_TEXTBOX);

        // Click on the project textbox to focus on it
        projectTextbox.click();

        // Pause briefly to ensure the textbox is ready for input (replace with explicit wait if possible)
        Thread.sleep(2000);

        // Type the project name and press Enter to select it
        projectTextbox.sendKeys(projectName + Keys.RETURN);
    }

    /**
     * Navigates to a specific module inside the desktop app by clicking
     * on an element identified by its name.
     *
     * @param moduleName The visible name of the module to navigate to
     */
    public void navigateToModule(String moduleName) {
        // Wait for the module button/link to be visible and click it
        WaitUtils.waitForVisible(driver, By.name(moduleName)).click();
    }
}
