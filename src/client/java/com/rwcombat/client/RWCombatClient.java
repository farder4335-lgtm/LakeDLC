package com.rwcombat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public final class RWCombatClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("rwcombat", "main"));
    private static KeyMapping openMenu;
    private static KeyMapping toggleTargetHud;

    @Override
    public void onInitializeClient() {
        openMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.rwcombat.open_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                CATEGORY
        ));
        toggleTargetHud = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.rwcombat.toggle_target_hud",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                if (client.player != null) {
                    client.gui.setScreen(new CombatMenuScreen());
                }
            }
            while (toggleTargetHud.consumeClick()) {
                CombatConfig.targetHud = !CombatConfig.targetHud;
                if (client.player != null) {
                    client.player.displayClientMessage(Component.translatable(
                            CombatConfig.targetHud
                                    ? "message.rwcombat.target_hud_on"
                                    : "message.rwcombat.target_hud_off"), true);
                }
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("rwcombat", "target_hud"),
                RWCombatClient::renderTargetHud);
    }

    private static void renderTargetHud(net.minecraft.client.gui.GuiGraphicsExtractor graphics,
                                        net.minecraft.client.DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        if (!CombatConfig.targetHud || client.player == null || client.gui.screen() != null) return;
        if (!(client.hitResult instanceof EntityHitResult hit) || !(hit.getEntity() instanceof LivingEntity target)) return;
        if (!target.isAlive() || client.player.distanceTo(target) > CombatConfig.targetRange) return;

        int x = CombatConfig.hudX;
        int y = CombatConfig.hudY;
        int width = 148;
        graphics.fill(x, y, x + width, y + 48, 0xE8171422);
        graphics.fill(x, y, x + width, y + 2, 0xFF9B5CFF);
        int lineY = y + 9;
        if (CombatConfig.showName) {
            graphics.text(client.font, target.getName(), x + 8, lineY, 0xFFE9D8FF);
            lineY += 13;
        }
        if (CombatConfig.showHealth) {
            float max = Math.max(1.0F, target.getMaxHealth());
            float health = Math.max(0.0F, target.getHealth());
            graphics.text(client.font, Component.literal(String.format(java.util.Locale.ROOT,
                    "HP: %.1f / %.1f", health, max)), x + 8, lineY, 0xFFFFFFFF);
            int barX = x + 8;
            int barY = y + 35;
            int barWidth = width - 16;
            graphics.fill(barX, barY, barX + barWidth, barY + 5, 0xFF45394F);
            graphics.fill(barX, barY, barX + Math.round(barWidth * Math.min(1.0F, health / max)),
                    barY + 5, 0xFFB36BFF);
        }
        if (CombatConfig.showDistance) {
            graphics.text(client.font, Component.literal(String.format(java.util.Locale.ROOT,
                    "%.1f blocks", client.player.distanceTo(target))), x + 91, y + 9, 0xFFBCA8D5);
        }
    }
}
