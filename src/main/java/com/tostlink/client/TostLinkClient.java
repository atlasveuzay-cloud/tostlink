
package com.tostlink.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class TostLinkClient implements ClientModInitializer {

    private boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            long window = client.getWindow().getHandle();
            boolean pressed = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_B) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed) {
                if (client.currentScreen == null ||
                    client.currentScreen instanceof TitleScreen) {
                    client.setScreen(new TostLinkScreen());
                }
            }

            wasPressed = pressed;
        });
    }
}
