package client.settings;

import java.awt.Color;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class ColorSetting extends Setting<ColorSetting> {

    private int argb;

    private static final int field17437 = 16777215;

    private static final float field17438 = 255.0F;

    private static final int field17439 = 16777215;

    private static final int field17440 = -16777216;

    private static final int field17441 = 16777215;

    public int operation5019() {
        return this.argb >> 24 & 0xFF;
    }

    private float[] operation5020() {
        Color color1 = new Color(this.argb, true);
        return Color.RGBtoHSB(color1.getRed(), color1.getGreen(), color1.getBlue(), null);
    }

    public int getArgb() {
        return this.argb;
    }

    public ColorSetting operation5022(int intValue1) {
        return this.operation5030(intValue1);
    }

    public ColorSetting operation5023(float floatValue1, float floatValue2, float floatValue3) {
        int intValue4 = this.operation5019();
        int intValue5 = Color.HSBtoRGB(floatValue1, floatValue2, floatValue3) & field17437;
        return this.operation5030(intValue4 << 24 | intValue5);
    }

    public float operation5024() {
        return this.operation5020()[2];
    }

    public float operation5025() {
        return this.operation5020()[1];
    }

    public ColorSetting(String text1, String text2) {
        this(text1, text2, new Color(255, 255, 255, 255));
    }

    public float operation5026() {
        return this.operation5020()[0];
    }

    public ColorSetting(String text1_2, String text2_2, Color color3) {
        super(text1_2, text2_2);
        this.argb = color3.getRGB();
    }

    public int getArgbRestored5027() {
        return this.argb;
    }

    public int operation5028() {
        return field17440 | this.argb & field17441;
    }

    public ColorSetting operation5029(float floatValue1_2) {
        int intValue2 = Math.round(Math.max(0.0F, Math.min(1.0F, floatValue1_2)) * field17438);
        return this.operation5030(intValue2 << 24 | this.argb & field17439);
    }

    public ColorSetting operation5030(int intValue1_2) {
        if (intValue1_2 != this.argb) {
            this.argb = intValue1_2;
            this.operation3282();
        }
        return this;
    }
}
