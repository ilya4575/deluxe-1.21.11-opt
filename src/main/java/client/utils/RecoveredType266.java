package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType266(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float intensity, float blurRadius, float alpha, int secondColor, float colorOffset, float[] spans, int spanCount, float leftAligned, float bottomAnchored, int splitIndex) {

    private static final float DEFAULT_BLUR_RADIUS = 16.0F;

    private static final float DEFAULT_INTENSITY = 1.0F;

    private static final float MIN_PAD = 6.0F;

    public RecoveredType266 withBoxesMode() {
        return new RecoveredType266(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.intensity, this.blurRadius, this.alpha, this.secondColor, this.colorOffset, this.spans, this.spanCount, -1.0F, this.bottomAnchored, this.splitIndex);
    }

    public RecoveredType266 withSplitIndex(int intValue1) {
        return new RecoveredType266(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.intensity, this.blurRadius, this.alpha, this.secondColor, this.colorOffset, this.spans, this.spanCount, this.leftAligned, this.bottomAnchored, intValue1);
    }

    public float effectivePad() {
        return Math.max(this.blurRadius, 6.0F);
    }

    public float field16351() {
        return this.x;
    }

    public float field16352() {
        return this.y;
    }

    public RecoveredType266 withSpans(float[] floatValue1, int intValue2) {
        return new RecoveredType266(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.intensity, this.blurRadius, this.alpha, this.secondColor, this.colorOffset, floatValue1, intValue2, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F && this.alpha > 0.0F && this.intensity > 0.0F && this.color >>> 24 != 0;
    }

    private static float radiusValue(float[] floatValue0, int intValue1_2) {
        return floatValue0 != null && intValue1_2 >= 0 && intValue1_2 < floatValue0.length ? floatValue0[intValue1_2] : 0.0F;
    }

    public RecoveredType266(float floatValue1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, float floatValue7) {
        this(floatValue1_2, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, intValue6, 1.0F, 16.0F, floatValue7, intValue6, 0.0F, null, 0, 1.0F, 0.0F, 0);
    }

    public RecoveredType266 withSecondColor(int intValue1_3, float floatValue2_2) {
        return new RecoveredType266(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.intensity, this.blurRadius, this.alpha, intValue1_3, floatValue2_2, this.spans, this.spanCount, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }

    public RecoveredType266 withAlignment(boolean flag1, boolean flag2) {
        return new RecoveredType266(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.intensity, this.blurRadius, this.alpha, this.secondColor, this.colorOffset, this.spans, this.spanCount, flag1 ? 1.0F : 0.0F, flag2 ? 1.0F : 0.0F, this.splitIndex);
    }

    public RecoveredType266(float floatValue1_3, float floatValue2_3, float floatValue3_2, float floatValue4_2, float[] floatValue5_2, int intValue6_2, float floatValue7_2, float floatValue8, float floatValue9) {
        this(floatValue1_3, floatValue2_3, floatValue3_2, floatValue4_2, radiusValue(floatValue5_2, 0), radiusValue(floatValue5_2, 1), radiusValue(floatValue5_2, 2), radiusValue(floatValue5_2, 3), intValue6_2, floatValue7_2, floatValue8, floatValue9, intValue6_2, 0.0F, null, 0, 1.0F, 0.0F, 0);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType115.operation1622().operation1629(drawContext1, this);
    }
}
