package com.mygame.desktop;

import com.mygame.Main;
import com.jme3.system.AppSettings;
import java.util.Locale;

public final class DesktopLauncher {
    private DesktopLauncher() {
    }

    public static void main(String[] args) {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String platform = "unsupported OS";
        if (os.contains("mac")) {
            platform = "macos";
        } else if (os.contains("win")) {
            platform = "windows";
        } else if (os.contains("linux")) {
            platform = "linux";
        }
        if (!java.util.List.of("windows", "linux", "macos").contains(platform)) {
            throw new IllegalStateException("This project was not configured for " + platform);
        }
        Main game = new Main();
        AppSettings settings = new AppSettings(true);
        settings.setTitle("My Game");
        settings.setRenderer(AppSettings.ANGLE_GLES3);

        settings.setWidth(640);
        settings.setHeight(640);

        game.setSettings(settings);
        game.setShowSettings(false);
        game.start();
    }
}
