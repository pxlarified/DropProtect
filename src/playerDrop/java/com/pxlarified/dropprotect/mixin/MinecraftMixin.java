package com.pxlarified.dropprotect.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.pxlarified.dropprotect.DropProtectClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
abstract class MinecraftMixin {
    @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;drop(Z)Z"))
    private boolean dropprotect$allowDrop(LocalPlayer player, boolean entireStack, Operation<Boolean> original) {
        return !DropProtectClient.isProtected(player.getMainHandItem().getItem())
                && original.call(player, entireStack);
    }
}
