package client.utils;

import java.util.List;
import net.minecraft.client.gui.DrawContext;

public record RecoveredType278(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, float smoothness, float blendDegrees, float angleOffsetDegrees, List<RecoveredType180> ranges) {

    public static final float DEFAULT_SMOOTHNESS = 0.5F;

    public static final float DEFAULT_BLEND_DEGREES = 14.0F;

    public static final int DEFAULT_COLOR = -13619152;

    public RecoveredType278 withSmoothness(float floatValue1) {
        return new RecoveredType278(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, floatValue1, this.blendDegrees, this.angleOffsetDegrees, this.ranges);
    }

    public RecoveredType278(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int defaultColor, float smoothness, float blendDegrees, float angleOffsetDegrees, List<RecoveredType180> ranges) {
        ranges = ranges == null ? List.of() : List.copyOf(ranges);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.radiusTopLeft = radiusTopLeft;
        this.radiusTopRight = radiusTopRight;
        this.radiusBottomRight = radiusBottomRight;
        this.radiusBottomLeft = radiusBottomLeft;
        this.thickness = thickness;
        this.defaultColor = defaultColor;
        this.smoothness = smoothness;
        this.blendDegrees = blendDegrees;
        this.angleOffsetDegrees = angleOffsetDegrees;
        this.ranges = ranges;
    }

    public RecoveredType278 withBlendDegrees(float floatValue1_2) {
        return new RecoveredType278(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, this.smoothness, floatValue1_2, this.angleOffsetDegrees, this.ranges);
    }

    public float field16408() {
        return this.x;
    }

    public float field16409() {
        return this.y;
    }

    public RecoveredType278 withAngleOffset(float floatValue1_3) {
        return new RecoveredType278(this.x, this.y, this.width, this.height, this.radiusTopLeft, this.radiusTopRight, this.radiusBottomRight, this.radiusBottomLeft, this.thickness, this.defaultColor, this.smoothness, this.blendDegrees, floatValue1_3, this.ranges);
    }

    public void render(DrawContext drawContext1) {
        RecoveredType287.operation2678().operation2673(drawContext1, this);
    }

    public RecoveredType278(float floatValue1_4, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, int intValue10, List<RecoveredType180> list11) {
        this(floatValue1_4, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, intValue10, 0.5F, 14.0F, 0.0F, list11);
    }

    public RecoveredType278(float floatValue1_5, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, int intValue7, List<RecoveredType180> list8) {
        this(floatValue1_5, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue6_2, intValue7, 0.5F, 14.0F, 0.0F, list8);
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F && this.thickness > 0.0F && this.defaultColor >>> 24 != 0;
    }
}
