package com.rwcombat.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class CombatConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("rwcombat.properties");

    private CombatConfig() {}

    public static boolean targetHud = true;
    public static boolean showName = true;
    public static boolean showHealth = true;
    public static boolean showDistance = true;
    public static boolean criticalIndicator = true;
    public static double targetRange = 6.0;
    public static int hudX = 12;
    public static int hudY = 42;

    static {
        loadHudPosition();
    }

    public static void changeRange(double amount) {
        targetRange = Math.max(1.0, Math.min(6.0, targetRange + amount));
    }

    public static void saveHudPosition() {
        Properties properties = new Properties();
        try {
            if (Files.exists(FILE)) {
                try (InputStream input = Files.newInputStream(FILE)) {
                    properties.load(input);
                }
            }
            properties.setProperty("targetHud.x", Integer.toString(hudX));
            properties.setProperty("targetHud.y", Integer.toString(hudY));
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "RW Combat client settings");
            }
        } catch (IOException ignored) {
            // Keep the current position for this session if the config cannot be written.
        }
    }

    private static void loadHudPosition() {
        if (!Files.exists(FILE)) return;
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            hudX = Math.max(0, Integer.parseInt(properties.getProperty("targetHud.x", "12")));
            hudY = Math.max(0, Integer.parseInt(properties.getProperty("targetHud.y", "42")));
        } catch (IOException | NumberFormatException ignored) {
            hudX = 12;
            hudY = 42;
        }
    }
}
