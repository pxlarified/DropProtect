package com.pxlarified.dropprotect;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public final class DropProtectClient implements ClientModInitializer {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("dropprotect.txt");
    private static final Set<String> protectedItems = new HashSet<>();

    @Override
    public void onInitializeClient() {
        try {
            Path legacy = FILE.resolveSibling("mizius-protected-items.txt");
            if (Files.notExists(FILE) && Files.exists(legacy)) Files.copy(legacy, FILE);
            if (Files.exists(FILE)) protectedItems.addAll(Files.readAllLines(FILE));
        } catch (IOException e) {
            LogUtils.getLogger().error("Could not load protected items", e);
        }

        ProtectionKey.register();
    }

    public static boolean isProtected(Item item) {
        return protectedItems.contains(BuiltInRegistries.ITEM.getKey(item).toString());
    }

    static void toggle(Item item) {
        String id = BuiltInRegistries.ITEM.getKey(item).toString();
        if (!protectedItems.remove(id)) protectedItems.add(id);
        try {
            Files.write(FILE, protectedItems.stream().sorted().toList());
        } catch (IOException e) {
            LogUtils.getLogger().error("Could not save protected items", e);
        }
    }
}
