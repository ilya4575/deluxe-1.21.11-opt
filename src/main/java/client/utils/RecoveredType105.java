package client.utils;

public record RecoveredType105(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float centerX, float centerY, float rippleRadius, float rippleSmoothness, int sourceColor, int targetColor, boolean isTextured) {

    public RecoveredType105(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, int intValue11, int intValue12) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, floatValue6, floatValue7, floatValue8, floatValue9, floatValue10, intValue11, intValue12, false);
    }

    public boolean visible() {
        return this.width > 0.0F && this.height > 0.0F;
    }

    public float field10701() {
        return this.y;
    }

    public float field10700() {
        return this.x;
    }
}
