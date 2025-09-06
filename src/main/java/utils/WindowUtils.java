package utils;

import java.io.IOException;

public class WindowUtils {
    public static void bringChromeToFront() {
        try {
            Runtime.getRuntime().exec(new String[]{"osascript", "-e", "tell application \"Parallels Desktop\" to activate",
                    "-e", "tell application \"System Events\" to tell process \"Parallels Desktop\" to click menu item \"Your VM Name\" of menu 1 of menu bar item \"Window\" of menu bar 1"});

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


