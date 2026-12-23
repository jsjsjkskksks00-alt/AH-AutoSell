package com.ahautosell;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class AHAutoSellClient implements ClientModInitializer {
    public static final String MOD_ID = "ahautosell";
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

    private static KeyMapping sellKey;
    private static KeyMapping menuKey;

    @Override
    public void onInitializeClient() {
        sellKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.ahautosell.sell",
                InputConstants.Type.MOUSE,
                GLFW.GLFW_MOUSE_BUTTON_MIDDLE,
                CATEGORY
        ));

        menuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.ahautosell.menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_F6,
                CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.consumeClick()) {
                client.gui.setScreen(new AutoSellConfigScreen());
            }

            while (sellKey.consumeClick()) {
                if (client.player == null || client.level == null) {
                    continue;
                }
                AutoSellConfig config = AutoSellConfig.load();
                if (!config.enabled) {
                    client.player.displayClientMessage(
                            Component.literal("[AH AutoSell] Deaktiviert – F6 zum Einstellen."), true);
                    continue;
                }
                if (config.price <= 0) {
                    client.player.displayClientMessage(
                            Component.literal("[AH AutoSell] Bitte zuerst einen gültigen Preis einstellen (F6)."), true);
                    continue;
                }

                // Sends the server command directly; the server must support /ah sell <Preis>.
                client.player.connection.sendCommand("ah sell " + config.price);
                client.player.displayClientMessage(
                        Component.literal("[AH AutoSell] Verkaufsbefehl gesendet: /ah sell " + config.price), true);
            }
        });
    }
}
