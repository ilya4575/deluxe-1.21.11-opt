package client.settings;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class BooleanSetting extends Setting<BooleanSetting> {

    private boolean value;

    private final boolean defaultValue;

    public BooleanSetting(String text1, String text2, boolean flag3) {
        super(text1, text2);
        this.value = flag3;
        this.defaultValue = flag3;
    }

    public BooleanSetting(String text1_2, String text2_2) {
        this(text1_2, text2_2, false);
    }

    public BooleanSetting operation1598() {
        return this.operation1602(!this.value);
    }

    public boolean isValue() {
        return this.value;
    }

    public boolean isDefaultValue() {
        return this.defaultValue;
    }

    public boolean isValueRestored1601() {
        return this.value;
    }

    public BooleanSetting operation1602(boolean flag1) {
        if (flag1 != this.value) {
            this.value = flag1;
            this.operation3282();
        }
        return this;
    }
}
