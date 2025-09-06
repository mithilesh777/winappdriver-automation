package pages.desktop;

import io.appium.java_client.windows.WindowsDriver;
import locators.desktop.LoginPageLocators;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class LoginPage {

    // WindowsDriver instance to interact with desktop app UI elements
    private final WindowsDriver driver;

    // Constructor initializes the driver
    public LoginPage(WindowsDriver driver) {
        this.driver = driver;
    }

    /**
     * Logs into the desktop application using the provided email and password.
     *
     * @param email    The user's email address
     * @param password The user's password
     */
    public void login(String email, String password) {
        // Wait for the email input field to be visible, then clear and enter the email
        WebElement emailField = WaitUtils.waitForVisible(driver, LoginPageLocators.EMAIL_INPUT);
        emailField.clear();
        emailField.sendKeys(email);

        // Click the "Continue" button after entering the email
        WaitUtils.waitForClickable(driver, LoginPageLocators.CONTINUE_BUTTON).click();

        // Wait for the password input field to appear, then enter the password
        WaitUtils.waitForVisible(driver, LoginPageLocators.PASSWORD_INPUT).sendKeys(password);

        // Click the "Continue" button to submit the login form
        WaitUtils.waitForClickable(driver, LoginPageLocators.CONTINUE_BUTTON).click();
    }

    /**
     * Logs out from the desktop application.
     */
    public void logout() {
        // Click on the user avatar/profile icon to open the user menu
        WaitUtils.waitForClickable(driver, LoginPageLocators.USER_AVATAR).click();

        // Click the logout button to sign out
        WaitUtils.waitForClickable(driver, LoginPageLocators.LOGOUT_BUTTON).click();
    }
}
