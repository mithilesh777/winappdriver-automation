package pages.web;

import locators.web.LoginPageLocators;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    // Constructor to initialize the WebDriver instance
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Enters the username/email into the email input field and clicks the login button.
     * Waits for the email input to be clickable before sending keys.
     *
     * @param username The username or email to enter
     */
    public void enterUsername(String username) {
        WaitUtils.waitForClickable(driver, LoginPageLocators.EMAIL_INPUT).sendKeys(username);
        // Click the login button after entering the username
        driver.findElement(LoginPageLocators.LOGIN_BUTTON).click();
    }

    /**
     * Enters the password into the password input field and clicks the login button.
     * Waits for the password input to be clickable before sending keys.
     *
     * @param password The password to enter
     */
    public void enterPassword(String password) {
        WaitUtils.waitForClickable(driver, LoginPageLocators.PASSWORD_INPUT).sendKeys(password);
        // Click the login button after entering the password
        driver.findElement(LoginPageLocators.LOGIN_BUTTON).click();
    }
}
