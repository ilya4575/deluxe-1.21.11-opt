package client.utils;

public record RecoveredType254(String fontName, String text, float x, float y, float size, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float rotationDegrees, float rotationOriginX, float rotationOriginY, boolean fadeLeft, boolean fadeRight, float fadeLeftX, float fadeRightX, float fadeWidth, float fadeLeftStrength, float fadeRightStrength, boolean snapOrigin) {

    public RecoveredType254 withoutPixelSnap() {
        return new RecoveredType254(this.fontName, this.text, this.x, this.y, this.size, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.fadeLeft, this.fadeRight, this.fadeLeftX, this.fadeRightX, this.fadeWidth, this.fadeLeftStrength, this.fadeRightStrength, false);
    }

    public float field16042() {
        return this.x;
    }

    public float field16043() {
        return this.y;
    }

    public RecoveredType254 withHorizontalFade(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
        return new RecoveredType254(this.fontName, this.text, this.x, this.y, this.size, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, floatValue4 > 0.001F, floatValue5 > 0.001F, floatValue1, floatValue2, floatValue3, clamp01(floatValue4), clamp01(floatValue5), this.snapOrigin);
    }

    public boolean hasHorizontalFade() {
        return (this.fadeLeftStrength > 0.001F || this.fadeRightStrength > 0.001F) && this.fadeWidth > 0.0F && this.fadeRightX > this.fadeLeftX;
    }

    public RecoveredType254 withHorizontalFade(float floatValue1_2, float floatValue2_2, float floatValue3_2, boolean flag4, boolean flag5) {
        return this.withHorizontalFade(floatValue1_2, floatValue2_2, floatValue3_2, flag4 ? 1.0F : 0.0F, flag5 ? 1.0F : 0.0F);
    }

    private static float clamp01(float floatValue0) {
        return Math.max(0.0F, Math.min(1.0F, floatValue0));
    }

    public RecoveredType254(String text1, String text2, float floatValue3_3, float floatValue4_2, float floatValue5_2, int intValue6, int intValue7, int intValue8, int intValue9) {
        this(text1, text2, floatValue3_3, floatValue4_2, floatValue5_2, intValue6, intValue7, intValue8, intValue9, 0.0F, floatValue3_3, floatValue4_2, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, true);
    }

    public RecoveredType254(String text1_2, String text2_2, float floatValue3_4, float floatValue4_3, float floatValue5_3, int intValue6_2) {
        this(text1_2, text2_2, floatValue3_4, floatValue4_3, floatValue5_3, intValue6_2, intValue6_2, intValue6_2, intValue6_2);
    }

    public boolean visible() {
        return this.text != null && !this.text.isEmpty() && this.size > 0.0F && ((this.colorTopLeft | this.colorTopRight | this.colorBottomRight | this.colorBottomLeft) >>> 24 & 0xFF) > 0;
    }
}
