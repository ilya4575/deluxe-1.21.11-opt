package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType59(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float smoothness, float[] scissor) {

    public static final float DEFAULT_SMOOTHNESS = 0.5F;

    public static final int DEFAULT_COLOR = -1;

    public RecoveredType59(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int intValue7) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, floatValue6, intValue7, intValue7, intValue7, intValue7, 0.5F, null);
    }

    public RecoveredType59(float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7, float floatValue8, float floatValue9, int intValue10) {
        this(floatValue1_2, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7, floatValue8, floatValue9, intValue10, intValue10, intValue10, intValue10, 0.5F, null);
    }

    public RecoveredType59 withScissor(float[] floatValue1_3) {
        return new RecoveredType59(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.smoothness, floatValue1_3);
    }

    public float field3265() {
        return this.y;
    }

    public float field3264() {
        return this.x;
    }

    public void render(DrawContext drawContext1) {
        RecoveredType187.operation4226().operation4214(drawContext1, this);
    }

    public RecoveredType59 withSmoothness(float floatValue1_4) {
        return new RecoveredType59(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, floatValue1_4, this.scissor);
    }

    public RecoveredType59 withColor(int intValue1) {
        return new RecoveredType59(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, intValue1, intValue1, intValue1, intValue1, this.smoothness, this.scissor);
    }

    public boolean visible() {
        int intValue1_2 = this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft;
        return this.width > 0.0F && this.height > 0.0F && this.thickness > 0.0F && intValue1_2 >>> 24 != 0;
    }
}
