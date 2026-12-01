package client.settings;

import client.utils.Keybind;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class KeybindSetting extends Setting<KeybindSetting> {

    private Keybind field4981;

    private KeybindSetting.NestedType531 field4982 = KeybindSetting.NestedType531.HOLD;

    public KeybindSetting operation1979(Keybind value1) {
        this.field4981 = value1 == null ? Keybind.field11927 : value1;
        this.operation3282();
        return this;
    }

    public KeybindSetting operation1980(int intValue1) {
        return this.operation1979(intValue1 == -1 ? Keybind.field11927 : Keybind.operation4001(intValue1));
    }

    public String operation1981() {
        return this.field4981.operation4008();
    }

    public KeybindSetting.NestedType531 getField4982() {
        return this.field4982;
    }

    public Keybind getField4981() {
        return this.field4981;
    }

    public boolean operation1984() {
        return this.field4981.operation4007();
    }

    public KeybindSetting(String text1, String text2, Keybind value3) {
        super(text1, text2);
        this.field4981 = value3 == null ? Keybind.field11927 : value3;
    }

    public KeybindSetting(String text1_2, String text2_2) {
        this(text1_2, text2_2, Keybind.field11927);
    }

    public int operation1985() {
        return this.field4981.getField11929();
    }

    public KeybindSetting withField4982(KeybindSetting.NestedType531 value1_2) {
        this.field4982 = value1_2;
        return this;
    }

    public static enum NestedType531 {

        HOLD, TOGGLE
    }
}
