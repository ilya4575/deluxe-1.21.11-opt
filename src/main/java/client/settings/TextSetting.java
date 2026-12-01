package client.settings;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class TextSetting extends Setting<TextSetting> {

    private String value = "";

    private String placeholder = "";

    private int field17485;

    private int maxLength = 256;

    private int field17487;

    private int field17488;

    public boolean field17489;

    private static final String field17490 = "[\\r\\n\\t]";

    public String operation5043() {
        return this.value.substring(this.operation5062(), this.operation5044());
    }

    public int operation5044() {
        return Math.max(this.field17487, this.field17488);
    }

    public boolean operation5045() {
        return this.field17487 != this.field17488;
    }

    public int getField17485() {
        return this.field17485;
    }

    public String getValue() {
        return this.value;
    }

    public void operation5048(char character1) {
        if (this.value.length() < this.maxLength) {
            this.operation5055(this.value + character1);
        }
    }

    public void operation5049() {
        if (this.operation5045()) {
            this.operation5063(this.operation5062(), this.operation5044(), "");
        } else if (this.field17487 > 0) {
            this.operation5063(this.field17487 - 1, this.field17487, "");
        }
    }

    public void operation5050(int intValue1, boolean flag2) {
        this.field17487 = Math.max(0, Math.min(this.value.length(), this.field17487 + intValue1));
        if (!flag2) {
            this.field17488 = this.field17487;
        }
    }

    protected TextSetting(String text1, String text2, String text3, int intValue4) {
        super(text1, text2);
        this.maxLength = Math.max(0, intValue4);
        this.operation5055(text3);
    }

    public TextSetting(String text1_2, String text2_2) {
        super(text1_2, text2_2);
    }

    public TextSetting operation5051(String text1_3) {
        this.placeholder = text1_3 == null ? "" : text1_3;
        return this;
    }

    public TextSetting operation5052(int intValue1_2, int intValue2) {
        this.field17485 = Math.max(0, intValue1_2);
        this.maxLength = Math.max(this.field17485, intValue2);
        if (this.value.length() > this.maxLength) {
            this.operation5055(this.value.substring(0, this.maxLength));
        }
        return this;
    }

    public void operation5053(boolean flag1) {
        this.field17487 = this.value.length();
        if (!flag1) {
            this.field17488 = this.field17487;
        }
    }

    public void operation5054(boolean flag1_2) {
        this.field17487 = 0;
        if (!flag1_2) {
            this.field17488 = 0;
        }
    }

    public TextSetting operation5055(String text1_4) {
        String text2_3 = text1_4 == null ? "" : text1_4;
        if (text2_3.length() > this.maxLength) {
            text2_3 = text2_3.substring(0, this.maxLength);
        }
        if (!text2_3.equals(this.value)) {
            this.value = text2_3;
            this.operation3282();
        }
        this.field17487 = Math.min(this.field17487, this.value.length());
        this.field17488 = Math.min(this.field17488, this.value.length());
        return this;
    }

    public int getField17487() {
        return this.field17487;
    }

    public void operation3184(String text1_5) {
        this.operation5063(this.operation5062(), this.operation5044(), text1_5 == null ? "" : text1_5.replaceAll(field17490, ""));
    }

    public void operation5057() {
        if (!this.value.isEmpty()) {
            this.operation5055(this.value.substring(0, this.value.length() - 1));
        }
    }

    public String getPlaceholder() {
        return this.placeholder;
    }

    public String getValueRestored5059() {
        return this.value;
    }

    public void operation5060() {
        this.field17488 = 0;
        this.field17487 = this.value.length();
    }

    public void operation5061() {
        if (this.operation5045()) {
            this.operation5063(this.operation5062(), this.operation5044(), "");
        } else if (this.field17487 < this.value.length()) {
            this.operation5063(this.field17487, this.field17487 + 1, "");
        }
    }

    public int operation5062() {
        return Math.min(this.field17487, this.field17488);
    }

    private void operation5063(int intValue1_3, int intValue2_2, String text3_2) {
        this.field17487 = this.field17488 = intValue1_3 + text3_2.length();
        this.operation5055(this.value.substring(0, intValue1_3) + text3_2 + this.value.substring(intValue2_2));
    }

    public int getMaxLength() {
        return this.maxLength;
    }
}
