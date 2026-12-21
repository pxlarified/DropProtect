package com.pxlarified.dropprotect.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.pxlarified.dropprotect.DropProtectClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
abstract class MinecraftMixin {
    @WrapWithCondition(method = "handleKeybinds", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;dropItem(Lnet/minecraft/client/player/LocalPlayer;Z)V"))
    private boolean dropprotect$allowDrop(MultiPlayerGameMode gameMode, LocalPlayer player, boolean entireStack) {
        return !DropProtectClient.isProtected(player.getMainHandItem().getItem());
    }
}
