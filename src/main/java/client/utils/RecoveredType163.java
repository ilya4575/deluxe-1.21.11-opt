package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType163(float x, float y, float radius, float thickness, float smoothness, int color) {

    public static final float DEFAULT_SMOOTHNESS = 0.5F;

    public RecoveredType163(float floatValue1, float floatValue2, float floatValue3, int intValue4) {
        this(floatValue1, floatValue2, floatValue3, 0.0F, 0.5F, intValue4);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType93.operation1591().operation1593(drawContext1, this);
    }

    public RecoveredType163 withSmoothness(float floatValue1_2) {
        return new RecoveredType163(this.x, this.y, this.radius, this.thickness, floatValue1_2, this.color);
    }

    public float field11865() {
        return this.x;
    }

    public RecoveredType163 withThickness(float floatValue1_3) {
        return new RecoveredType163(this.x, this.y, this.radius, floatValue1_3, this.smoothness, this.color);
    }

    public float field11866() {
        return this.y;
    }

    public boolean visible() {
        return this.radius > 0.0F && this.color >>> 24 != 0;
    }
}
