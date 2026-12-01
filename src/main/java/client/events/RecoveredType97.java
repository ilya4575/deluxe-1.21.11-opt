package client.events;

import lombok.Generated;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;

public final class RecoveredType97 extends RecoveredType333 {

    private final MatrixStack field3950;

    private final ItemStack field3951;

    private final Hand field3952;

    private final Arm field3953;

    private final float field3954;

    @Generated
    public RecoveredType97(MatrixStack matrices1, ItemStack itemStack2, Hand value3, Arm value4, float floatValue5) {
        this.field3950 = matrices1;
        this.field3951 = itemStack2;
        this.field3952 = value3;
        this.field3953 = value4;
        this.field3954 = floatValue5;
    }

    @Generated
    public float getField3954() {
        return this.field3954;
    }

    @Generated
    public Arm getField3953() {
        return this.field3953;
    }

    @Generated
    public ItemStack getField3951() {
        return this.field3951;
    }

    @Generated
    public Hand getField3952() {
        return this.field3952;
    }

    @Generated
    public MatrixStack getField3950() {
        return this.field3950;
    }
}
