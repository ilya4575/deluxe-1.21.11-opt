package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType212(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float softness, float intensity, float mode, float dirX, float dirY, float dirStrength, float falloff) {

    public static final float MODE_FILL = 0.0F;

    public static final float MODE_RING = 1.0F;

    public static final float DEFAULT_FALLOFF = 2.0F;

    private static final float PAD_SIGMAS = 4.0F;

    private static final float MIN_PAD = 2.0F;

    public RecoveredType212 withFalloff(float floatValue1) {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.softness, this.intensity, this.mode, this.dirX, this.dirY, this.dirStrength, floatValue1);
    }

    public RecoveredType212 asRing() {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.softness, this.intensity, 1.0F, this.dirX, this.dirY, this.dirStrength, this.falloff);
    }

    public float centerX() {
        return this.x + this.width / 2.0F;
    }

    public float extentX() {
        return this.width / 2.0F + this.pad();
    }

    public boolean visible() {
        return this.width >= 0.0F && this.height >= 0.0F && this.softness > 0.0F && this.intensity > 0.0F && this.color >>> 24 != 0;
    }

    public float extentY() {
        return this.height / 2.0F + this.pad();
    }

    public RecoveredType212 asFill() {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.softness, this.intensity, 0.0F, this.dirX, this.dirY, this.dirStrength, this.falloff);
    }

    public float field5298() {
        return this.y;
    }

    public RecoveredType212 withRadii(float floatValue1_2, float floatValue2, float floatValue3, float floatValue4) {
        return new RecoveredType212(this.x, this.y, this.width, this.height, floatValue1_2, floatValue2, floatValue3, floatValue4, this.color, this.softness, this.intensity, this.mode, this.dirX, this.dirY, this.dirStrength, this.falloff);
    }

    public float field5297() {
        return this.x;
    }

    public float pad() {
        return Math.max(this.softness * 4.0F, 2.0F);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType150.operation3846().operation3861(drawContext1, this);
    }

    public RecoveredType212(float floatValue1_3, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5, int intValue6, float floatValue7) {
        this(floatValue1_3, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5, floatValue5, floatValue5, floatValue5, intValue6, floatValue7, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0F);
    }

    public float centerY() {
        return this.y + this.height / 2.0F;
    }

    public RecoveredType212 withSoftness(float floatValue1_4) {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, floatValue1_4, this.intensity, this.mode, this.dirX, this.dirY, this.dirStrength, this.falloff);
    }

    public RecoveredType212 withDirection(float floatValue1_5, float floatValue2_3, float floatValue3_3) {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.softness, this.intensity, this.mode, floatValue1_5, floatValue2_3, floatValue3_3, this.falloff);
    }

    public RecoveredType212 withIntensity(float floatValue1_6) {
        return new RecoveredType212(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.color, this.softness, floatValue1_6, this.mode, this.dirX, this.dirY, this.dirStrength, this.falloff);
    }
}
