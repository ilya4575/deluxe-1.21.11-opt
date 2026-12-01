package client.utils;

import net.minecraft.item.ItemStack;

public record RecoveredType247(ItemStack stack, float x, float y, float size, RecoveredType63 options, int seed) {

    public boolean visible() {
        return !this.stack.isEmpty() && this.size > 0.0F && this.options.alpha() > 0.0F && this.options.color() >>> 24 != 0;
    }

    public RecoveredType247(ItemStack stack, float x, float y, float size, RecoveredType63 options, int seed) {
        stack = stack == null ? ItemStack.EMPTY : stack;
        options = options == null ? RecoveredType63.defaults() : options;
        this.stack = stack;
        this.x = x;
        this.y = y;
        this.size = size;
        this.options = options;
        this.seed = seed;
    }

    public float field6759() {
        return this.y;
    }

    public RecoveredType247(ItemStack itemStack1, float floatValue2, float floatValue3, float floatValue4) {
        this(itemStack1, floatValue2, floatValue3, floatValue4, RecoveredType63.defaults(), 0);
    }

    public float field6758() {
        return this.x;
    }
}
