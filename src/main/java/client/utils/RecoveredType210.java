package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType210(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float blurRadius, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {

    private static final int DEFAULT_COLOR = -1;

    public int color() {
        return this.colorTopLeft;
    }

    public void render(DrawContext drawContext1) {
        RecoveredType256.operation2552().operation2547(drawContext1, this);
    }

    public float field13520() {
        return this.x;
    }

    public RecoveredType210 withColor(int intValue1) {
        return this.withColors(intValue1, intValue1, intValue1, intValue1);
    }

    public float field13521() {
        return this.y;
    }

    public boolean visible() {
        int intValue1_3 = this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft;
        return this.width > 0.0F && this.height > 0.0F && intValue1_3 >>> 24 != 0 && this.blurRadius > 0.0F;
    }

    public RecoveredType210(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, int intValue11) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, floatValue10, intValue11, intValue11, intValue11, intValue11);
    }

    public RecoveredType210 withColors(int intValue1_2, int intValue2, int intValue3, int intValue4) {
        return new RecoveredType210(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.smoothness, this.blurRadius, intValue1_2, intValue2, intValue3, intValue4);
    }

    public RecoveredType210(float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7_2) {
        this(floatValue1_2, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue6_2, floatValue7_2, -1);
    }
}
