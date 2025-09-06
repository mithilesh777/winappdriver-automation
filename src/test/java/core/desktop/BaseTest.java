package core.desktop;

import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    // Driver for interacting with Windows desktop applications
    protected WindowsDriver driver;

    // Process to manage the WinAppDriver server instance
    private static Process process;

    // This method runs before any test in the class
    @BeforeClass
    public void setUp() throws IOException, InterruptedException {
        // Build the full path to WinAppDriver.exe located in: project-root/driver/win/Windows Application Driver
        String driverDir = System.getProperty("user.dir") + File.separator + "driver" + File.separator + "win" + File.separator + "Windows Application Driver";
        String winAppDriverPath = driverDir + File.separator + "WinAppDriver.exe";

        // Prepare to start the WinAppDriver as a separate process
        ProcessBuilder builder = new ProcessBuilder(winAppDriverPath);
        builder.directory(new File(driverDir));              // Set working directory for the process
        builder.redirectErrorStream(true);                   // Redirect error stream to output stream
        builder.inheritIO();                                 // Inherit console output (shows logs in terminal)

        // Start the WinAppDriver process
        process = builder.start();

        // Wait for the server to be fully up (you can tweak the sleep duration if needed)
        Thread.sleep(5000);

        // Define desired capabilities for connecting to the desktop app
        DesiredCapabilities capabilities = new DesiredCapabilities();

        // Replace with actual path of the desktop application you want to test
        capabilities.setCapability("app", "<path of your desktop application .exe file>");

        capabilities.setCapability("platformName", "Windows");         // Platform is Windows (case-sensitive)
        capabilities.setCapability("deviceName", "WindowsPC");         // Logical device name
        capabilities.setCapability("automationName", "Windows");       // Explicitly set automation name
        capabilities.setCapability("ms:waitForAppLaunch", "7");        // Wait for app to launch (optional)

        // Create WindowsDriver instance pointing to the local WinAppDriver server
        driver = new WindowsDriver(new URL("http://127.0.0.1:4723"), capabilities);

        // Set implicit wait timeout for locating UI elements
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    // This method runs after all tests in the class have finished
    @AfterClass(alwaysRun = true)
    public void tearDown() {
        // Quit the WindowsDriver session if it's active
        if (driver != null) {
            driver.quit();
        }

        // Stop the WinAppDriver server process if it's running
        if (process != null) {
            process.destroy();
        }
    }
}