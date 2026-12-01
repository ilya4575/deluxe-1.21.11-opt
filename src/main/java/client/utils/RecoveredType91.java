package client.utils;

import net.minecraft.client.gui.DrawContext;

public record RecoveredType91(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float smoothness, String fontName, String icon, float iconSize, int iconColor, float spacingX, float spacingY, float paddingX, float paddingY, float jitterX, float jitterY, float rotationMaxDegrees, long seed) {

    public static final float DEFAULT_SMOOTHNESS = 0.0F;

    public static final float DEFAULT_ICON_SIZE = 8.0F;

    public static final float DEFAULT_SPACING = 14.0F;

    public static final float DEFAULT_PADDING = 2.0F;

    public boolean iconsVisible() {
        return this.width > 0.0F && this.height > 0.0F && this.fontName != null && this.icon != null && !this.icon.isEmpty() && this.iconSize > 0.0F && this.iconColor >>> 24 != 0;
    }

    public RecoveredType91(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, String text7, String text8, float floatValue9, int intValue10, float floatValue11, float floatValue12, float floatValue13) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, intValue6, intValue6, intValue6, intValue6, 0.0F, text7, text8, floatValue9, intValue10, floatValue11, floatValue12, 2.0F, 2.0F, 0.0F, 0.0F, floatValue13, 0L);
    }

    public float field9858() {
        return this.y;
    }

    public RecoveredType91 withRandomization(float floatValue1_2, float floatValue2_2, float floatValue3_2, long longValue4) {
        return new RecoveredType91(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.smoothness, this.fontName, this.icon, this.iconSize, this.iconColor, this.spacingX, this.spacingY, this.paddingX, this.paddingY, floatValue2_2, floatValue3_2, floatValue1_2, longValue4);
    }

    public RecoveredType91 withPadding(float floatValue1_3, float floatValue2_3) {
        return new RecoveredType91(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.smoothness, this.fontName, this.icon, this.iconSize, this.iconColor, this.spacingX, this.spacingY, floatValue1_3, floatValue2_3, this.jitterX, this.jitterY, this.rotationMaxDegrees, this.seed);
    }

    public RecoveredType91 withIcon(int intValue1, float floatValue2_4, float floatValue3_3, float floatValue4_2) {
        return new RecoveredType91(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.smoothness, this.fontName, this.icon, floatValue2_4, intValue1, floatValue3_3, floatValue4_2, this.paddingX, this.paddingY, this.jitterX, this.jitterY, this.rotationMaxDegrees, this.seed);
    }

    public boolean backgroundVisible() {
        return this.width > 0.0F && this.height > 0.0F && ((this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft) >>> 24 & 0xFF) > 0;
    }

    public void render(DrawContext drawContext1) {
        RecoveredType84.operation1537().operation1533(drawContext1, this);
    }

    public RecoveredType91 withBackground(int intValue1_2) {
        return new RecoveredType91(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, intValue1_2, intValue1_2, intValue1_2, intValue1_2, this.smoothness, this.fontName, this.icon, this.iconSize, this.iconColor, this.spacingX, this.spacingY, this.paddingX, this.paddingY, this.jitterX, this.jitterY, this.rotationMaxDegrees, this.seed);
    }

    public float field9857() {
        return this.x;
    }

    public boolean visible() {
        return this.backgroundVisible() || this.iconsVisible();
    }
}
