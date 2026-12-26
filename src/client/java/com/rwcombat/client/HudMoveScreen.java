package com.rwcombat.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class HudMoveScreen extends Screen {
    private final Screen parent;
    private boolean dragging;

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
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int x = CombatConfig.hudX;
        int y = CombatConfig.hudY;
        if (event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT
                && event.x() >= x && event.x() <= x + 148
                && event.y() >= y && event.y() <= y + 48) {
            dragging = true;
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (dragging && event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            CombatConfig.hudX = Math.max(0, Math.min(width - 148, CombatConfig.hudX + (int) Math.round(deltaX)));
            CombatConfig.hudY = Math.max(0, Math.min(height - 48, CombatConfig.hudY + (int) Math.round(deltaY)));
            return true;
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT && dragging) {
            dragging = false;
            CombatConfig.saveHudPosition();
            return true;
        }
        return super.mouseReleased(event);
    }

    @Override
    public void onClose() {
        CombatConfig.saveHudPosition();
        minecraft.gui.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
