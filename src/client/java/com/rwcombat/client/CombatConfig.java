package com.rwcombat.client;

public final class CombatConfig {
    private CombatConfig() {}

    public static boolean targetHud = true;
    public static boolean showName = true;
    public static boolean showHealth = true;
    public static boolean showDistance = true;
    public static boolean criticalIndicator = true;
    public static double targetRange = 6.0;

    public static void changeRange(double amount) {
        targetRange = Math.max(1.0, Math.min(6.0, targetRange + amount));
    }
}
