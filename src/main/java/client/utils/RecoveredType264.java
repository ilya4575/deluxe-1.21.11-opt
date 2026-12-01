package client.utils;

public record RecoveredType264(String texture, float x, float y, float size, float radiusTL, float radiusTR, float radiusBR, float radiusBL, float smoothness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float field7367, float field7368, float field7369, float field7370, float rotationDegrees, float rotationOriginX, float rotationOriginY, float explicitWidth, float explicitHeight, boolean nearest, boolean glow) {

    public static final int DEFAULT_COLOR = -1;

    public static final float DEFAULT_SMOOTHNESS = 0.0F;

    public RecoveredType264(String text1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7, int intValue8, int intValue9) {
        this(text1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, 0.0F, intValue6, intValue7, intValue8, intValue9, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false, false);
    }

    public float field7365() {
        return this.x;
    }

    public RecoveredType264(String text1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, int intValue6_2) {
        this(text1_2, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5_2, floatValue5_2, floatValue5_2, floatValue5_2, 0.0F, intValue6_2, intValue6_2, intValue6_2, intValue6_2, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false, false);
    }

    public RecoveredType264 withRotation(float floatValue1, float floatValue2_3, float floatValue3_3) {
        return new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, this.smoothness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.field7367, this.field7368, this.field7369, this.field7370, floatValue1, floatValue2_3, floatValue3_3, this.explicitWidth, this.explicitHeight, this.nearest, this.glow);
    }

    public float radius() {
        return this.radiusTL;
    }

    public RecoveredType264 withColors(int... intValue1) {
        if (intValue1 != null && intValue1.length != 0) {
            if (intValue1.length == 1) {
                return this.withColors(intValue1[0], intValue1[0], intValue1[0], intValue1[0]);
            } else if (intValue1.length == 2) {
                return this.withColors(intValue1[0], intValue1[1], intValue1[1], intValue1[0]);
            } else {
                return intValue1.length == 3 ? this.withColors(intValue1[0], intValue1[1], intValue1[2], intValue1[0]) : this.withColors(intValue1[0], intValue1[1], intValue1[2], intValue1[3]);
            }
        } else {
            return this;
        }
    }

    public RecoveredType264(String text1_3, float floatValue2_4, float floatValue3_4, float floatValue4_3, float floatValue5_3, float floatValue6, int intValue7_2) {
        this(text1_3, floatValue2_4, floatValue3_4, 0.0F, floatValue6, floatValue6, floatValue6, floatValue6, 0.0F, intValue7_2, intValue7_2, intValue7_2, intValue7_2, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, Math.max(0.0F, floatValue4_3), Math.max(0.0F, floatValue5_3), false, false);
    }

    public RecoveredType264 withNearest() {
        return this.nearest ? this : new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, this.smoothness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.field7367, this.field7368, this.field7369, this.field7370, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.explicitWidth, this.explicitHeight, true, this.glow);
    }

    private static int effectiveAlpha(int intValue0) {
        return intValue0 >>> 24 & 0xFF;
    }

    public float field7366() {
        return this.y;
    }

    public RecoveredType264 withUv(float floatValue1_2, float floatValue2_5, float floatValue3_5, float floatValue4_4) {
        return new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, this.smoothness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, floatValue1_2, floatValue2_5, floatValue3_5, floatValue4_4, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.explicitWidth, this.explicitHeight, this.nearest, this.glow);
    }

    public RecoveredType264(String text1_4, float floatValue2_6, float floatValue3_6, float floatValue4_5, float floatValue5_4, float floatValue6_2, float floatValue7, float floatValue8, int intValue9_2, int intValue10, int intValue11, int intValue12) {
        this(text1_4, floatValue2_6, floatValue3_6, floatValue4_5, floatValue5_4, floatValue6_2, floatValue7, floatValue8, 0.0F, intValue9_2, intValue10, intValue11, intValue12, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false, false);
    }

    public RecoveredType264(String text1_5, float floatValue2_7, float floatValue3_7, float floatValue4_6, float floatValue5_5) {
        this(text1_5, floatValue2_7, floatValue3_7, floatValue4_6, floatValue5_5, floatValue5_5, floatValue5_5, floatValue5_5, 0.0F, -1, -1, -1, -1, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false, false);
    }

    private RecoveredType264 withColors(int intValue1_2, int intValue2, int intValue3, int intValue4) {
        return new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, this.smoothness, intValue1_2, intValue2, intValue3, intValue4, this.field7367, this.field7368, this.field7369, this.field7370, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.explicitWidth, this.explicitHeight, this.nearest, this.glow);
    }

    public boolean visible() {
        return this.texture != null && !this.texture.isBlank() && (this.size > 0.0F || this.explicitWidth > 0.0F && this.explicitHeight > 0.0F) && (effectiveAlpha(this.colorTopLeft) > 0 || effectiveAlpha(this.colorTopRight) > 0 || effectiveAlpha(this.colorBottomRight) > 0 || effectiveAlpha(this.colorBottomLeft) > 0);
    }

    public RecoveredType264 withGlow() {
        return this.glow ? this : new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, this.smoothness, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.field7367, this.field7368, this.field7369, this.field7370, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.explicitWidth, this.explicitHeight, this.nearest, true);
    }

    public RecoveredType264 withSmoothness(float floatValue1_3) {
        return new RecoveredType264(this.texture, this.x, this.y, this.size, this.radiusTL, this.radiusTR, this.radiusBR, this.radiusBL, floatValue1_3, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.field7367, this.field7368, this.field7369, this.field7370, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.explicitWidth, this.explicitHeight, this.nearest, this.glow);
    }
}
