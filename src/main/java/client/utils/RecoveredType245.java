package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType245(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float smoothness, float scissorX, float scissorY, float scissorWidth, float scissorHeight, float scissorRadiusTopLeft, float scissorRadiusTopRight, float scissorRadiusBottomRight, float scissorRadiusBottomLeft, int paletteMode, float paletteTint, float paletteAlpha) {

    public static final float DEFAULT_SMOOTHNESS = 0.5F;

    public static final int DEFAULT_COLOR = -1;

    public static final int PALETTE_NONE = 0;

    public static final int PALETTE_VERTICAL = 1;

    public static final int PALETTE_HORIZONTAL = 2;

    public RecoveredType245 withSmoothness(float floatValue1) {
        return new RecoveredType245(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, floatValue1, this.scissorX, this.scissorY, this.scissorWidth, this.scissorHeight, this.scissorRadiusTopLeft, this.scissorRadiusTopRight, this.scissorRadiusBottomRight, this.scissorRadiusBottomLeft, this.paletteMode, this.paletteTint, this.paletteAlpha);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType248.operation4706().operation4704(drawContext1, this);
    }

    public float field6825() {
        return this.y;
    }

    public float field6824() {
        return this.x;
    }

    public RecoveredType245 withColor(int intValue1) {
        return new RecoveredType245(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, intValue1, intValue1, intValue1, intValue1, this.smoothness, this.scissorX, this.scissorY, this.scissorWidth, this.scissorHeight, this.scissorRadiusTopLeft, this.scissorRadiusTopRight, this.scissorRadiusBottomRight, this.scissorRadiusBottomLeft, this.paletteMode, this.paletteTint, this.paletteAlpha);
    }

    public RecoveredType245(float floatValue1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, int intValue9, int intValue10, int intValue11, int intValue12, float floatValue13) {
        this(floatValue1_2, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, intValue9, intValue10, intValue11, intValue12, floatValue13, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0, 1.0F, 1.0F);
    }

    public RecoveredType245 withPaletteGradient(int intValue1_2, float floatValue2_2, float floatValue3_2) {
        return new RecoveredType245(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.smoothness, this.scissorX, this.scissorY, this.scissorWidth, this.scissorHeight, this.scissorRadiusTopLeft, this.scissorRadiusTopRight, this.scissorRadiusBottomRight, this.scissorRadiusBottomLeft, intValue1_2, floatValue2_2, floatValue3_2);
    }

    public RecoveredType245(float floatValue1_3, float floatValue2_3, float floatValue3_3, float floatValue4_2, float floatValue5_2, int intValue6) {
        this(floatValue1_3, floatValue2_3, floatValue3_3, floatValue4_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue5_2, intValue6, intValue6, intValue6, intValue6, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0, 1.0F, 1.0F);
    }

    public boolean visible() {
        if (this.width <= 0.0F || this.height <= 0.0F) {
            return false;
        } else {
            return this.paletteMode != 0 ? this.paletteAlpha > 0.0F : (this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft) >>> 24 != 0;
        }
    }

    public RecoveredType245(float floatValue1_4, float floatValue2_4, float floatValue3_4, float floatValue4_3, float floatValue5_3, float floatValue6_2, float floatValue7_2, float floatValue8_2, int intValue9_2) {
        this(floatValue1_4, floatValue2_4, floatValue3_4, floatValue4_3, floatValue5_3, floatValue6_2, floatValue7_2, floatValue8_2, intValue9_2, intValue9_2, intValue9_2, intValue9_2, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0, 1.0F, 1.0F);
    }
}
