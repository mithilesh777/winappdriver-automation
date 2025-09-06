package pages.web;

import locators.web.HomePageLocators;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import utils.WaitUtils;

public class HomePage {

    private WebDriver driver;

    // Constructor to initialize WebDriver instance
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Searches for a company using the search input on the Home Page.
     * Waits for the search input to be visible and clickable, then enters the company name and presses Enter.
     *
     * @param companyName The name of the company to search for
     */
    public void searchCompany(String companyName) {
        WaitUtils.waitForVisible(driver, HomePageLocators.COMPANY_SEARCH_INPUT);
        WaitUtils.waitForClickable(driver, HomePageLocators.COMPANY_SEARCH_INPUT)
                .sendKeys(companyName, Keys.ENTER);
    }

    /**
     * Selects a company from the dropdown that appears after searching.
     * Uses JavaScript click to handle any tricky UI elements or overlays.
     */
    public void selectCompanyFromDropdown() {
        WebElement companyDropdown = WaitUtils.waitForVisible(driver, HomePageLocators.COMPANY_DROPDOWN);
        // Using JS click to avoid Selenium click issues with dropdowns/overlays
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", companyDropdown);
    }

    /**
     * Selects a tool/project by typing its name and pressing Return key.
     * Waits for the tool dropdown input to be visible before interacting.
     * Waits for the project header to appear confirming navigation success.
     *
     * @param toolName The tool/project name to select (currently using config value)
     */
    public void selectTool(String toolName) {
        WebElement toolDropdown = WaitUtils.waitForVisible(driver, HomePageLocators.TOOL_DROPDOWN_INPUT);
        toolDropdown.sendKeys(ConfigReader.get("projectName"), Keys.RETURN);
        WaitUtils.waitForVisible(driver, HomePageLocators.PROJECT_HEADER);
    }

    /**
     * Opens the tool picker UI element by clicking on it.
     */
    public void openToolPicker() {
        WaitUtils.waitForClickable(driver, HomePageLocators.TOOL_PICKER).click();
    }

    /**
     * Opens the Documents section by clicking on its link.
     */
    public void openDocuments() {
        WaitUtils.waitForVisible(driver, HomePageLocators.DOCUMENTS_LINK).click();
    }
}
