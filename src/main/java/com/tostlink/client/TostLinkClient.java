
package com.tostlink.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class TostLinkClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("tostlink", "main")
        );

    private static final KeyMapping OPEN_MENU =
        KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.tostlink.open_menu",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_B,
                CATEGORY
            )
        );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_MENU.consumeClick()) {
                if (client.player != null) {
                    client.setScreen(new TostLinkScreen());
                }
            }
        });
    }
}
