package locators.web;

import org.openqa.selenium.By;

public class HomePageLocators {
    public static final By COMPANY_SEARCH_INPUT = By.xpath("//input[@data-testid='company-picker-search']");
    public static final By COMPANY_DROPDOWN = By.xpath("//div[@class='CaretContainer-gHpujP jcJxAQ']");
    public static final By TOOL_DROPDOWN_INPUT = By.xpath("//input[@data-qa='core-typeahead-input']");
    public static final By PROJECT_HEADER = By.xpath("//h1[text()='PT11']");
    public static final By TOOL_PICKER = By.cssSelector("#tool-picker-target");
    public static final By DOCUMENTS_LINK = By.xpath("//a[text()='Documents']");
}
