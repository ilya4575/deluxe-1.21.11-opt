package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType342(float x, float y, float width, float height, float[] spans, int spanCount, float innerRadius, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float field17751, float blurRadius, int secondColor, float colorOffset, float leftAligned, float bottomAnchored, int splitIndex) {

    private static final float DEFAULT_BLUR_RADIUS = 30.0F;

    private static final float[] NO_SPANS = new float[0];

    public RecoveredType342(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, float floatValue7, float floatValue8, int intValue9, float floatValue10, boolean flag11, float floatValue12, float floatValue13, float floatValue14, float floatValue15) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, NO_SPANS, 0, 0.0F, floatValue5, floatValue5, floatValue5, floatValue5, intValue6, floatValue7, floatValue8, intValue9, floatValue10, flag11, floatValue12, floatValue13, floatValue14, floatValue15, 30.0F, intValue6, 0.0F, 1.0F, 0.0F, 0);
    }

    public RecoveredType342 withSplitIndex(int intValue1) {
        return new RecoveredType342(this.x, this.y, this.width, this.height, this.spans, this.spanCount, this.innerRadius, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field17751, this.blurRadius, this.secondColor, this.colorOffset, this.leftAligned, this.bottomAnchored, intValue1);
    }

    public RecoveredType342 withRainbow(float floatValue1_2, float floatValue2_2) {
        int intValue3 = Math.max(0, Math.min(255, Math.round(floatValue1_2 * 255.0F)));
        int intValue4 = Math.max(0, Math.min(255, Math.round(floatValue2_2 * 255.0F)));
        int intValue5 = 0xFF000000 | intValue3 << 16 | intValue4 << 8;
        return new RecoveredType342(this.x, this.y, this.width, this.height, this.spans, this.spanCount, this.innerRadius, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, 1.0F, this.blurRadius, intValue5, this.colorOffset, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }

    public RecoveredType342 withSecondColor(int intValue1_2, float floatValue2_3) {
        return new RecoveredType342(this.x, this.y, this.width, this.height, this.spans, this.spanCount, this.innerRadius, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field17751, this.blurRadius, intValue1_2, floatValue2_3, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }

    public float field17750() {
        return this.y;
    }

    public float field17749() {
        return this.x;
    }

    public RecoveredType342 withAlignment(boolean flag1, boolean flag2) {
        return new RecoveredType342(this.x, this.y, this.width, this.height, this.spans, this.spanCount, this.innerRadius, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field17751, this.blurRadius, this.secondColor, this.colorOffset, flag1 ? 1.0F : 0.0F, flag2 ? 1.0F : 0.0F, this.splitIndex);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType136.operation3723().operation3730(drawContext1, this);
    }

    public RecoveredType342 withSpans(float[] floatValue1_3, int intValue2, float floatValue3_2) {
        return new RecoveredType342(this.x, this.y, this.width, this.height, floatValue1_3, intValue2, floatValue3_2, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field17751, this.blurRadius, this.secondColor, this.colorOffset, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F && this.globalAlpha > 0.0F && (this.baseAlpha > 0.0F || this.fresnelColor >>> 24 != 0 || this.color >>> 24 != 0);
    }

    public RecoveredType342 withBlurRadius(float floatValue1_4) {
        return new RecoveredType342(this.x, this.y, this.width, this.height, this.spans, this.spanCount, this.innerRadius, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field17751, floatValue1_4, this.secondColor, this.colorOffset, this.leftAligned, this.bottomAnchored, this.splitIndex);
    }
}
