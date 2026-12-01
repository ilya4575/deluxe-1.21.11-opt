package client.utils;

public record RecoveredType63(float alpha, int color, RecoveredType72 glintMode, boolean showCount, boolean showDurability, float glintStrength) {

    private static final RecoveredType63 DEFAULTS = new RecoveredType63(1.0F, -1, RecoveredType72.AUTO, true, true, 0.62F);

    private static float clamp(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    public static RecoveredType63 defaults() {
        return DEFAULTS;
    }

    public static RecoveredType63 decorated(float floatValue0_2) {
        return DEFAULTS.alpha(floatValue0_2).count(true).durability(true);
    }

    private static int normalizeColor(int intValue0) {
        return (intValue0 & 0xFF000000) == 0 && (intValue0 & 16777215) != 0 ? intValue0 | 0xFF000000 : intValue0;
    }

    public RecoveredType63 color(int intValue1) {
        return new RecoveredType63(this.alpha, intValue1, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
    }

    public RecoveredType63 count(boolean flag1) {
        return new RecoveredType63(this.alpha, this.color, this.glintMode, flag1, this.showDurability, this.glintStrength);
    }

    public RecoveredType63(float alpha, int color, RecoveredType72 glintMode, boolean showCount, boolean showDurability, float glintStrength) {
        alpha = clamp(alpha, 0.0F, 1.0F);
        color = normalizeColor(color);
        glintMode = glintMode == null ? RecoveredType72.AUTO : glintMode;
        glintStrength = clamp(glintStrength, 0.0F, 1.0F);
        this.alpha = alpha;
        this.color = color;
        this.glintMode = glintMode;
        this.showCount = showCount;
        this.showDurability = showDurability;
        this.glintStrength = glintStrength;
    }

    public RecoveredType63 durability(boolean flag1_2) {
        return new RecoveredType63(this.alpha, this.color, this.glintMode, this.showCount, flag1_2, this.glintStrength);
    }

    public RecoveredType63 glintStrength(float floatValue1_2) {
        return new RecoveredType63(this.alpha, this.color, this.glintMode, this.showCount, this.showDurability, floatValue1_2);
    }

    public RecoveredType63 glint(RecoveredType72 value1) {
        return new RecoveredType63(this.alpha, this.color, value1, this.showCount, this.showDurability, this.glintStrength);
    }

    public RecoveredType63 alpha(float floatValue1_3) {
        return new RecoveredType63(floatValue1_3, this.color, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
    }

    public static RecoveredType63 noDecorations(float floatValue0_3) {
        return DEFAULTS.alpha(floatValue0_3).count(false).durability(false);
    }
}
