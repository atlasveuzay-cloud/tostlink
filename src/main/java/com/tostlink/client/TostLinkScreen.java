

package com.tostlink.client;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.Button;

public class TostLinkScreen extends Screen {

    public TostLinkScreen() {
        super(Component.literal("TostLink"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addRenderableWidget(
            Button.builder(
                Component.literal("TostLink hazır!"),
                button -> {}
            ).bounds(centerX - 100, centerY - 10, 200, 20).build()
        );

        this.addRenderableWidget(
            Button.builder(
                Component.literal("Kapat"),
                button -> this.onClose()
            ).bounds(centerX - 100, centerY + 25, 200, 20).build()
        );
    }
}
