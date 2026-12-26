package com.rwcombat.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class HudMoveScreen extends Screen {
    private final Screen parent;
    private boolean dragging;
    private int dragOffsetX;
    private int dragOffsetY;

    public HudMoveScreen(Screen parent) {
        super(Component.literal("Move Target HUD"));
        this.parent = parent;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xA0000000);

        int x = CombatConfig.hudX;
        int y = CombatConfig.hudY;
        int w = 148;
        int h = 48;
        graphics.fill(x, y, x + w, y + h, 0xE8171422);
        graphics.fill(x, y, x + w, y + 2, 0xFF9B5CFF);
        graphics.text(font, Component.literal("Target HUD preview"), x + 8, y + 8, 0xFFE9D8FF);
        graphics.text(font, Component.literal("Player   ·   16 / 20 HP"), x + 8, y + 22, 0xFFFFFFFF);
        graphics.fill(x + 8, y + 36, x + w - 8, y + 41, 0xFF45394F);
        graphics.fill(x + 8, y + 36, x + w - 37, y + 41, 0xFFB36BFF);

        graphics.text(font, Component.literal("Hold left mouse and drag the HUD. Esc saves position."),
                12, height - 20, 0xFFFFFFFF);
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = CombatConfig.hudX;
        int y = CombatConfig.hudY;
        if (button == 0 && mouseX >= x && mouseX <= x + 148 && mouseY >= y && mouseY <= y + 48) {
            dragging = true;
            dragOffsetX = (int) mouseX - x;
            dragOffsetY = (int) mouseY - y;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging && button == 0) {
            CombatConfig.hudX = Math.max(0, Math.min(width - 148, (int) mouseX - dragOffsetX));
            CombatConfig.hudY = Math.max(0, Math.min(height - 48, (int) mouseY - dragOffsetY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && dragging) {
            dragging = false;
            CombatConfig.saveHudPosition();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void onClose() {
        CombatConfig.saveHudPosition();
        minecraft.gui.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
