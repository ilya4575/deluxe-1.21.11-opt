package client.utils;

public record RecoveredType90(String fontName, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength) {

    public RecoveredType90(String text1, String text2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7, int intValue8, int intValue9, float floatValue10, float floatValue11, float floatValue12) {
        this(text1, text2, floatValue3, floatValue4, floatValue5, intValue6, intValue7, intValue8, intValue9, floatValue10, floatValue11, floatValue12, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    public RecoveredType90(String text1_2, String text2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, int intValue6_2) {
        this(text1_2, text2_2, floatValue3_2, floatValue4_2, floatValue5_2, intValue6_2, intValue6_2, intValue6_2, intValue6_2);
    }

    public boolean hasHorizontalFade() {
        return (this.fadeLeftStrength > 0.001F || this.fadeRightStrength > 0.001F) && this.fadeWidth > 0.0F && this.fadeRightX > this.fadeLeftX;
    }

    private static float clamp01(float floatValue0) {
        return Math.max(0.0F, Math.min(1.0F, floatValue0));
    }

    public float field9855() {
        return this.x;
    }

    public boolean visible() {
        return this.text != null && !this.text.isEmpty() && !(this.size <= 0.0F) ? alpha(this.colorTopLeft) > 0 || alpha(this.colorTopRight) > 0 || alpha(this.colorBottomRight) > 0 || alpha(this.colorBottomLeft) > 0 : false;
    }

    public float field9856() {
        return this.y;
    }

    public RecoveredType90(String text1_3, String text2_3, float floatValue3_3, float floatValue4_3, float floatValue5_3, int intValue6_3, float floatValue7, float floatValue8, float floatValue9) {
        this(text1_3, text2_3, floatValue3_3, floatValue4_3, floatValue5_3, intValue6_3, intValue6_3, intValue6_3, intValue6_3, floatValue7, floatValue8, floatValue9, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    public RecoveredType90 withHorizontalFade(float floatValue1, float floatValue2, float floatValue3_4, float floatValue4_4, float floatValue5_4) {
        return new RecoveredType90(this.fontName, this.text, this.x, this.y, this.size, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, floatValue1, floatValue2, floatValue3_4, clamp01(floatValue4_4), clamp01(floatValue5_4));
    }

    public RecoveredType90(String text1_4, String text2_4, float floatValue3_5, float floatValue4_5, float floatValue5_5, int intValue6_4, int intValue7_2, int intValue8_2, int intValue9_2) {
        this(text1_4, text2_4, floatValue3_5, floatValue4_5, floatValue5_5, intValue6_4, intValue7_2, intValue8_2, intValue9_2, 0.0F, floatValue3_5, floatValue4_5, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    private static int alpha(int intValue0) {
        return intValue0 >>> 24 & 0xFF;
    }
}
