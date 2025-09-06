package utils;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;

public class CommonUtils {
    public static String getUploadFilePath(String fileName) {
        // This works if the file is placed in src/test/resources/uploads/
        URL resource = CommonUtils.class.getClassLoader().getResource("uploads/" + fileName);
        if (resource == null) {
            throw new RuntimeException("File not found in resources: " + fileName);
        }
        return new File(resource.getFile()).getAbsolutePath();
    }

    public static void uploadFileWithRobot(String filePath) {
        try {
            // Copy the file path to clipboard
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Use Robot to paste and press Enter
            Robot robot = new Robot();
            robot.delay(2000);  // wait for dialog to appear

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            robot.delay(500);

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

        } catch (Exception e) {
            throw new RuntimeException("File upload failed using Robot class: " + e.getMessage(), e);
        }
    }
}
