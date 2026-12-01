package client.settings;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class ButtonSetting extends Setting<ButtonSetting> {

    private String field3623 = "";

    private Runnable field3624;

    public String operation1477() {
        return this.field3623.isEmpty() ? this.name : this.field3623;
    }

    public ButtonSetting operation1478(String text1) {
        this.field3623 = text1 == null ? "" : text1;
        return this;
    }

    public void operation1479() {
        if (this.field3624 != null) {
            this.field3624.run();
        }
        this.operation3282();
    }

    public ButtonSetting(String text1_2, String text2) {
        super(text1_2, text2);
        this.field3623 = text1_2;
    }

    public ButtonSetting withField3624(Runnable value1) {
        this.field3624 = value1;
        return this;
    }
}
