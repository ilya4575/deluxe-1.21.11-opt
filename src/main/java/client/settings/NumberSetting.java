package client.settings;

import java.util.function.Supplier;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class NumberSetting extends Setting<NumberSetting> {

    private float value;

    private float minimum = 0.0F;

    private float maximum = 1.0F;

    private float step;

    private boolean integerMode;

    private String suffix;

    private Supplier<Boolean> field5305;

    private Supplier<Boolean> field5306;

    private static final float field5307 = 0.01F;

    private static final float field5308 = 0.01F;

    private static final float field5309 = 0.01F;

    public float operation2106() {
        return this.maximum <= this.minimum ? 0.0F : (this.value - this.minimum) / (this.maximum - this.minimum);
    }

    public double getValue() {
        return this.value;
    }

    public float getStep() {
        return this.step;
    }

    public float getMinimum() {
        return this.minimum;
    }

    public float getMaximum() {
        return this.maximum;
    }

    public NumberSetting operation2111(Supplier<Boolean> value1) {
        if (value1 != null) {
            this.field5306 = value1;
        }
        return this;
    }

    protected NumberSetting(String text1, String text2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, boolean flag7) {
        super(text1, text2);
        this.step = field5308;
        this.suffix = "";
        this.field5305 = () -> Boolean.FALSE;
        this.field5306 = () -> Boolean.FALSE;
        this.minimum = floatValue4;
        this.maximum = floatValue5;
        this.step = floatValue6 <= 0.0F ? (flag7 ? 1.0F : field5309) : floatValue6;
        this.integerMode = flag7;
        this.value = this.operation2125(floatValue3);
    }

    public String getSuffix() {
        return this.suffix;
    }

    public NumberSetting operation2113(int intValue1) {
        return this.operation2121(intValue1);
    }

    public NumberSetting operation2114(float floatValue1) {
        float floatValue2_2 = this.operation2125(floatValue1);
        if (floatValue2_2 != this.value) {
            this.value = floatValue2_2;
            this.operation3282();
        }
        return this;
    }

    public boolean isIntegerMode() {
        return this.integerMode;
    }

    public NumberSetting operation2116(Supplier<Boolean> value1_2) {
        if (value1_2 != null) {
            this.field5305 = value1_2;
        }
        return this;
    }

    public NumberSetting operation2118(String text1_2) {
        this.suffix = text1_2 == null ? "" : text1_2;
        return this;
    }

    public int operation2119() {
        return Math.round(this.value);
    }

    private int operation2120() {
        return !this.integerMode && !(this.step >= 1.0F) ? Math.max(1, (int) Math.ceil(-Math.log10(this.step))) : 0;
    }

    public NumberSetting operation2121(float floatValue1_2) {
        if (floatValue1_2 > 0.0F) {
            this.step = floatValue1_2;
            this.value = this.operation2125(this.value);
        }
        return this;
    }

    public NumberSetting operation2122(float floatValue1_3, float floatValue2) {
        this.minimum = floatValue1_3;
        this.maximum = floatValue2;
        this.integerMode = false;
        this.value = this.operation2125(this.value);
        return this;
    }

    public String operation2123() {
        int intValue1_3 = this.operation2120();
        String text2_3 = intValue1_3 <= 0 ? Integer.toString(Math.round(this.value)) : String.format("%." + intValue1_3 + "f", this.value);
        return this.suffix.isEmpty() ? text2_3 : text2_3 + this.suffix;
    }

    public NumberSetting operation2124(int intValue1_2, int intValue2) {
        this.minimum = intValue1_2;
        this.maximum = intValue2;
        this.integerMode = true;
        this.step = 1.0F;
        this.value = this.operation2125(this.value);
        return this;
    }

    private float operation2125(float floatValue1_4) {
        float floatValue2_3 = Math.max(this.minimum, Math.min(this.maximum, floatValue1_4));
        if (this.step > 0.0F) {
            floatValue2_3 = this.minimum + Math.round((floatValue2_3 - this.minimum) / this.step) * this.step;
            floatValue2_3 = Math.max(this.minimum, Math.min(this.maximum, floatValue2_3));
        }
        return this.integerMode ? Math.round(floatValue2_3) : floatValue2_3;
    }

    public void operation2126(float floatValue1_5) {
        float floatValue2_4 = Math.max(0.0F, Math.min(1.0F, floatValue1_5));
        this.operation2114(this.minimum + (this.maximum - this.minimum) * floatValue2_4);
    }

    public boolean operation2127() {
        return Boolean.TRUE.equals(this.field5306.get());
    }

    public NumberSetting(String text1_3, String text2_2) {
        super(text1_3, text2_2);
        this.step = field5307;
        this.suffix = "";
        this.field5305 = () -> Boolean.FALSE;
        this.field5306 = () -> Boolean.FALSE;
        this.value = 0.0F;
    }

    public float getValueRestored2128() {
        return this.value;
    }

    public boolean operation2129() {
        return Boolean.TRUE.equals(this.field5305.get());
    }

    public float getValueRestored2131() {
        return this.value;
    }
}
