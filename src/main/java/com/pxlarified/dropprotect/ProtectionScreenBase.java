package com.pxlarified.dropprotect;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

abstract class ProtectionScreenBase extends Screen {
    private static final int COLUMNS = 10;
    private static final int PAGE_SIZE = COLUMNS * 5;
    final Button[] slots = new Button[PAGE_SIZE];
    private final List<ItemStack> items = BuiltInRegistries.ITEM.stream()
            .map(item -> item.getDefaultInstance())
            .filter(stack -> !stack.isEmpty())
            .sorted(Comparator.comparing(stack -> stack.getHoverName().getString(), String.CASE_INSENSITIVE_ORDER))
            .toList();
    private List<ItemStack> matches = items;
    private String query = "";
    private boolean protectedOnly;
    private int page;
    private Button previous;
    private Button next;

    ProtectionScreenBase() {
        super(Component.literal("Item protection"));
    }

    @Override
    protected void init() {
        int left = width / 2 - 110;
        int top = height / 2 - 84;
        EditBox search = addRenderableWidget(new EditBox(font, left, top, 132, 20, Component.literal("Search")));
        search.setHint(Component.literal("Search items..."));
        search.setValue(query);
        search.setResponder(value -> {
            query = value;
            filter();
        });
        addRenderableWidget(Button.builder(filterLabel(), button -> {
            protectedOnly = !protectedOnly;
            button.setMessage(filterLabel());
            filter();
        }).bounds(left + 136, top, 84, 20).build());

        for (int i = 0; i < slots.length; i++) {
            int index = i;
            slots[i] = addRenderableWidget(Button.builder(Component.empty(), button -> {
                DropProtectClient.toggle(stackAt(index).getItem());
                if (protectedOnly) {
                    matches = matches.stream().filter(stack -> DropProtectClient.isProtected(stack.getItem())).toList();
                }
                refresh();
            }).bounds(left + i % COLUMNS * 22, top + 26 + i / COLUMNS * 22, 20, 20).build());
        }
        previous = addRenderableWidget(Button.builder(Component.literal("<"), button -> {
            page--;
            refresh();
        }).bounds(left, top + 142, 24, 20).build());
        next = addRenderableWidget(Button.builder(Component.literal(">"), button -> {
            page++;
            refresh();
        }).bounds(left + 90, top + 142, 24, 20).build());
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .bounds(left + 120, top + 142, 100, 20).build());
        refresh();
    }

    private Component filterLabel() {
        return Component.literal(protectedOnly ? "Protected" : "All items");
    }

    private void filter() {
        String term = query.strip().toLowerCase(Locale.ROOT);
        matches = items.stream()
                .filter(stack -> !protectedOnly || DropProtectClient.isProtected(stack.getItem()))
                .filter(stack -> stack.getHoverName().getString().toLowerCase(Locale.ROOT).contains(term)
                        || BuiltInRegistries.ITEM.getKey(stack.getItem()).toString().contains(term))
                .toList();
        page = 0;
        refresh();
    }

    final ItemStack stackAt(int index) {
        return matches.get(page * PAGE_SIZE + index);
    }

    private int lastPage() {
        return (matches.size() - 1) / PAGE_SIZE;
    }

    private void refresh() {
        page = Math.min(page, lastPage());
        previous.active = page > 0;
        next.active = page < lastPage();
        for (int i = 0; i < slots.length; i++) {
            setVisible(slots[i], page * PAGE_SIZE + i < matches.size());
        }
    }

    abstract void setVisible(Button slot, boolean visible);

    final String pageLabel() {
        return (page + 1) + " / " + (lastPage() + 1);
    }

    final int visibleSlots() {
        return Math.min(PAGE_SIZE, matches.size() - page * PAGE_SIZE);
    }
}
