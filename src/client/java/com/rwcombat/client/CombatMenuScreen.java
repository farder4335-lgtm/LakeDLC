package com.rwcombat.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class CombatMenuScreen extends Screen {
    public CombatMenuScreen() { super(Component.literal("RW Combat")); }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int top = this.height / 2 - 78;
        int buttonWidth = 210;
        int gap = 25;

        addRenderableWidget(Button.builder(toggleText("Target HUD", CombatConfig.targetHud), b -> {
            CombatConfig.targetHud = !CombatConfig.targetHud;
            b.setMessage(toggleText("Target HUD", CombatConfig.targetHud));
        }).bounds(left, top, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleText("Show name", CombatConfig.showName), b -> {
            CombatConfig.showName = !CombatConfig.showName;
            b.setMessage(toggleText("Show name", CombatConfig.showName));
        }).bounds(left, top + gap, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleText("Show health", CombatConfig.showHealth), b -> {
            CombatConfig.showHealth = !CombatConfig.showHealth;
            b.setMessage(toggleText("Show health", CombatConfig.showHealth));
        }).bounds(left, top + gap * 2, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleText("Show distance", CombatConfig.showDistance), b -> {
            CombatConfig.showDistance = !CombatConfig.showDistance;
            b.setMessage(toggleText("Show distance", CombatConfig.showDistance));
        }).bounds(left, top + gap * 3, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleText("Critical timing indicator", CombatConfig.criticalIndicator), b -> {
            CombatConfig.criticalIndicator = !CombatConfig.criticalIndicator;
            b.setMessage(toggleText("Critical timing indicator", CombatConfig.criticalIndicator));
        }).bounds(left, top + gap * 4, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(rangeText(), b -> {
            CombatConfig.changeRange(0.5);
            b.setMessage(rangeText());
        }).bounds(left, top + gap * 5, 102, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Range −"), b -> {
            CombatConfig.changeRange(-0.5);
            b.setMessage(rangeText());
        }).bounds(left + 108, top + gap * 5, 102, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Move Target HUD"), b ->
                minecraft.gui.setScreen(new HudMoveScreen(this)))
                .bounds(left, top + gap * 6, buttonWidth, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
                .bounds(left, top + gap * 7, buttonWidth, 20).build());
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    private static Component rangeText() {
        return Component.literal(String.format(java.util.Locale.ROOT, "Range +: %.1f", CombatConfig.targetRange));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int left = this.width / 2 - 120;
        int top = this.height / 2 - 111;
        graphics.fill(left, top, left + 240, top + 292, 0xF0181424);
        graphics.fill(left, top, left + 240, top + 3, 0xFF9B5CFF);
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.text(this.font, Component.literal("RW COMBAT"), left + 12, top + 10, 0xFFDCC5FF);
        graphics.text(this.font, Component.literal("Fabric 26.2  •  Right Shift"), left + 12, top + 24, 0xFFAA9ABF);
        graphics.text(this.font, Component.literal("HUD / VISUAL SETTINGS"), left + 12, top + 45, 0xFFB98BFF);
        graphics.text(this.font, Component.literal("Range: 1.0–6.0 blocks"), left + 12, top + 218, 0xFFB9A9CA);
        graphics.text(this.font, Component.literal("H toggles HUD · Controls rebinds keys"), left + 12, top + 238, 0xFFB9A9CA);
        graphics.text(this.font, Component.literal("No automated attacks."), left + 12, top + 258, 0xFF8F849E);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
