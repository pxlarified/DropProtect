package com.pxlarified.dropprotect;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.world.item.ItemStack;

final class ProtectionScreen extends ProtectionScreenBase {
    @Override
    void setVisible(Button slot, boolean visible) {
        slot.visible = visible;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        int center = width / 2;
        graphics.centeredText(font, title, center, height / 2 - 110, 0xFFFFFFFF);
        graphics.centeredText(font, "Click to toggle. Green means protected.", center, height / 2 - 98, 0xFFAAAAAA);
        graphics.centeredText(font, pageLabel(), center - 53, height / 2 + 64, 0xFFFFFFFF);
        if (visibleSlots() == 0) graphics.centeredText(font, "No items", center, height / 2, 0xFFFFFFFF);
        for (int i = 0; i < visibleSlots(); i++) {
            Button slot = slots[i];
            ItemStack stack = stackAt(i);
            int x = slot.getX();
            int y = slot.getY();
            if (DropProtectClient.isProtected(stack.getItem())) {
                graphics.fill(x + 1, y + 1, x + 19, y + 19, 0xAA208830);
            }
            graphics.item(stack, x + 2, y + 2);
            if (slot.isHovered()) graphics.setTooltipForNextFrame(font, stack, mouseX, mouseY);
        }
    }
}
