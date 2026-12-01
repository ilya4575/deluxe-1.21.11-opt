package client.utils;

import client.modules.misc.YTMODE;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.item.ItemStack;

public enum RecoveredType72 {

    AUTO, OFF, field9662;

    boolean operation3216(ItemStack itemStack1, Glint value2) {
        return this.operation3217(itemStack1, value2 != Glint.NONE);
    }

    boolean operation3217(ItemStack itemStack1_2, boolean flag2) {
        if (YTMODE.getInstance().isEnabled()) {
            return false;
        } else {
            return switch(this) {
                case AUTO ->
                    itemStack1_2 != null && (itemStack1_2.hasGlint() || flag2);
                case OFF ->
                    false;
                case field9662 ->
                    true;
            };
        }
    }
}
