package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType276(float x, float y, float field16373, float field16374, int mode, float radius, float smoothness, float alpha, int solidColor, float checkerPx) {

    public static RecoveredType276 hue(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        return new RecoveredType276(floatValue0, floatValue1, floatValue2, floatValue3, 0, floatValue3 * 0.25F, 0.75F, floatValue4, 0, floatValue3);
    }

    public float field16371() {
        return this.x;
    }

    public boolean visible() {
        return this.field16373 > 0.0F && this.field16374 > 0.0F && this.alpha > 0.0F;
    }

    public float field16372() {
        return this.y;
    }

    public static RecoveredType276 alpha(float floatValue0_2, float floatValue1_2, float floatValue2_2, float floatValue3_2, int intValue4, float floatValue5) {
        return new RecoveredType276(floatValue0_2, floatValue1_2, floatValue2_2, floatValue3_2, 1, floatValue3_2 * 0.25F, 0.75F, floatValue5, intValue4, floatValue3_2 * 0.5F);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType198.operation2072().operation2068(drawContext1, this);
    }
}
