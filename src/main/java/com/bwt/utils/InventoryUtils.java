package com.bwt.utils;

import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.function.Predicate;

/**
 * Slot-based item transfer helpers used as a replacement for the Fabric Transfer API.
 * Operations work directly on lists of ItemStacks so callers can operate on a
 * shadow copy of an inventory and only commit the results when an operation succeeds.
 */
public class InventoryUtils {

    /**
     * Copy the contents of a container into a new list of independent stack copies.
     */
    public static NonNullList<ItemStack> copyItems(Container container) {
        NonNullList<ItemStack> copy = NonNullList.withSize(container.getContainerSize(), ItemStack.EMPTY);
        for (int i = 0; i < container.getContainerSize(); i++) {
            copy.set(i, container.getItem(i).copy());
        }
        return copy;
    }

    /**
     * Write a list of stacks back into a container, slot by slot, and mark it dirty.
     */
    public static void applyItems(List<ItemStack> items, Container container) {
        int size = Math.min(items.size(), container.getContainerSize());
        for (int i = 0; i < size; i++) {
            ItemStack stack = items.get(i);
            container.setItem(i, stack.isEmpty() ? ItemStack.EMPTY : stack);
        }
        container.setChanged();
    }

    /**
     * Count how many items in the inventory list match the predicate.
     */
    public static int countMatching(List<ItemStack> items, Predicate<ItemStack> predicate) {
        int count = 0;
        for (ItemStack stack : items) {
            if (!stack.isEmpty() && predicate.test(stack)) {
                count += stack.getCount();
            }
        }
        return count;
    }

    /**
     * Extract up to {@code count} items matching the predicate from the inventory list.
     * Mutates the list. Returns the number of items actually extracted.
     */
    public static int extractItems(List<ItemStack> items, Predicate<ItemStack> predicate, int count) {
        int remaining = count;
        for (int i = 0; i < items.size() && remaining > 0; i++) {
            ItemStack stack = items.get(i);
            if (stack.isEmpty() || !predicate.test(stack)) {
                continue;
            }
            int taken = Math.min(stack.getCount(), remaining);
            stack.shrink(taken);
            if (stack.isEmpty()) {
                items.set(i, ItemStack.EMPTY);
            }
            remaining -= taken;
        }
        return count - remaining;
    }

    /**
     * Insert up to {@code stack.getCount()} items into the inventory list, first merging
     * into existing matching stacks, then filling empty slots. Mutates the list.
     * Returns the number of items inserted.
     */
    public static int insertStacking(List<ItemStack> items, ItemStack stack) {
        int remaining = stack.getCount();
        int maxStack = stack.getMaxStackSize();
        // Merge into existing stacks
        for (int i = 0; i < items.size() && remaining > 0; i++) {
            ItemStack existing = items.get(i);
            if (existing.isEmpty() || !ItemStack.isSameItemSameComponents(existing, stack)) {
                continue;
            }
            int space = maxStack - existing.getCount();
            if (space <= 0) {
                continue;
            }
            int inserted = Math.min(space, remaining);
            existing.grow(inserted);
            remaining -= inserted;
        }
        // Fill empty slots
        for (int i = 0; i < items.size() && remaining > 0; i++) {
            if (!items.get(i).isEmpty()) {
                continue;
            }
            int inserted = Math.min(maxStack, remaining);
            items.set(i, stack.copyWithCount(inserted));
            remaining -= inserted;
        }
        return stack.getCount() - remaining;
    }

    /**
     * Check whether the full stack could be inserted, without mutating anything.
     */
    public static boolean canInsertFully(List<ItemStack> items, ItemStack stack) {
        int remaining = stack.getCount();
        int maxStack = stack.getMaxStackSize();
        for (ItemStack existing : items) {
            if (remaining <= 0) {
                return true;
            }
            if (existing.isEmpty()) {
                remaining -= maxStack;
            }
            else if (ItemStack.isSameItemSameComponents(existing, stack)) {
                remaining -= Math.max(0, maxStack - existing.getCount());
            }
        }
        return remaining <= 0;
    }
}
