package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType181(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float field5038, float blurRadius, int secondColor, float colorOffset, int splitIndex) {

    private static final float DEFAULT_BLUR_RADIUS = 30.0F;

    public RecoveredType181 withRainbow(float floatValue1, float floatValue2) {
        int intValue3 = Math.max(0, Math.min(255, Math.round(floatValue1 * 255.0F)));
        int intValue4 = Math.max(0, Math.min(255, Math.round(floatValue2 * 255.0F)));
        int intValue5 = 0xFF000000 | intValue3 << 16 | intValue4 << 8;
        return new RecoveredType181(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, 1.0F, this.blurRadius, intValue5, this.colorOffset);
    }

    private static float radiusValue(float[] floatValue0, int intValue1) {
        return floatValue0 != null && intValue1 >= 0 && intValue1 < floatValue0.length ? floatValue0[intValue1] : 0.0F;
    }

    public RecoveredType181 withSplitIndex(int intValue1_2) {
        return new RecoveredType181(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field5038, this.blurRadius, this.secondColor, this.colorOffset, intValue1_2);
    }

    public RecoveredType181(float floatValue1_2, float floatValue2_2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, int intValue9, float floatValue10, float floatValue11, int intValue12, float floatValue13, boolean flag14, float floatValue15, float floatValue16, float floatValue17, float floatValue18, float floatValue19, int intValue20, float floatValue21) {
        this(floatValue1_2, floatValue2_2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, intValue9, floatValue10, floatValue11, intValue12, floatValue13, flag14, floatValue15, floatValue16, floatValue17, floatValue18, floatValue19, intValue20, floatValue21, 0);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType20.operation728().operation734(drawContext1, this);
    }

    public RecoveredType181(float floatValue1_3, float floatValue2_3, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7_2, float floatValue8_2, int intValue9_2, float floatValue10_2, float floatValue11_2, int intValue12_2, float floatValue13_2, boolean flag14_2, float floatValue15_2, float floatValue16_2, float floatValue17_2, float floatValue18_2) {
        this(floatValue1_3, floatValue2_3, floatValue3_2, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7_2, floatValue8_2, intValue9_2, floatValue10_2, floatValue11_2, intValue12_2, floatValue13_2, flag14_2, floatValue15_2, floatValue16_2, floatValue17_2, floatValue18_2, 30.0F, intValue9_2, 0.0F);
    }

    public RecoveredType181 withSecondColor(int intValue1_3, float floatValue2_4) {
        return new RecoveredType181(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field5038, this.blurRadius, intValue1_3, floatValue2_4);
    }

    public float field5036() {
        return this.x;
    }

    public RecoveredType181(float floatValue1_4, float floatValue2_5, float floatValue3_3, float floatValue4_3, float[] floatValue5_3, int intValue6, float floatValue7_3, float floatValue8_3, int intValue9_3, float floatValue10_3, boolean flag11, float floatValue12, float floatValue13_3, float floatValue14, float floatValue15_3) {
        this(floatValue1_4, floatValue2_5, floatValue3_3, floatValue4_3, radiusValue(floatValue5_3, 0), radiusValue(floatValue5_3, 1), radiusValue(floatValue5_3, 2), radiusValue(floatValue5_3, 3), intValue6, floatValue7_3, floatValue8_3, intValue9_3, floatValue10_3, flag11, floatValue12, floatValue13_3, floatValue14, floatValue15_3);
    }

    public RecoveredType181 withBlurRadius(float floatValue1_5) {
        return new RecoveredType181(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.globalAlpha, this.fresnelPower, this.fresnelColor, this.baseAlpha, this.fresnelInvert, this.fresnelMix, this.distortStrength, this.squirt, this.field5038, floatValue1_5, this.secondColor, this.colorOffset);
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F && this.globalAlpha > 0.0F && (this.baseAlpha > 0.0F || this.fresnelColor >>> 24 != 0 || this.color >>> 24 != 0);
    }

    public float field5037() {
        return this.y;
    }
}
