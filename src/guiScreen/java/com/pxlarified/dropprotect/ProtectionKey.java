package com.pxlarified.dropprotect;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

final class ProtectionKey {
    static void register() {
        KeyMapping open = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.dropprotect.protection", InputConstants.KEY_K, KeyMapping.Category.INVENTORY));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) {
                if (client.gui.screen() == null && client.player != null) client.gui.setScreen(new ProtectionScreen());
            }
        });
    }
}
