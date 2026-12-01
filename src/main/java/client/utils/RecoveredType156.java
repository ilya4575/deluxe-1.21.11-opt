package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType156(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float smoothness, float field11367) {

    public static final float DEFAULT_SMOOTHNESS = 0.5F;

    public RecoveredType156(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float[] floatValue5, float floatValue6, int intValue7, float floatValue8, float floatValue9, int intValue10, float floatValue11, boolean flag12, float floatValue13, float floatValue14, float floatValue15, float floatValue16) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, radiusValue(floatValue5, 0), radiusValue(floatValue5, 1), radiusValue(floatValue5, 2), radiusValue(floatValue5, 3), floatValue6, intValue7, floatValue8, floatValue9, intValue10, floatValue11, flag12, floatValue13, floatValue14, floatValue15, 0.5F, floatValue16);
    }

    public float field11366() {
        return this.y;
    }

    public void render(DrawContext drawContext1) {
        RecoveredType259.operation4764().operation4769(drawContext1, this);
    }

    private static float radiusValue(float[] floatValue0, int intValue1) {
        return floatValue0 != null && intValue1 >= 0 && intValue1 < floatValue0.length ? floatValue0[intValue1] : 0.0F;
    }

    public float field11365() {
        return this.x;
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F && this.thickness > 0.0F && this.globalAlpha > 0.0F && (this.color >>> 24 != 0 || this.baseAlpha > 0.0F || this.fresnelColor >>> 24 != 0);
    }
}
