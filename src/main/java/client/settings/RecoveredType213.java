package client.settings;

public final class RecoveredType213 extends TextSetting {

    private boolean field13570;

    private static final String field13571 = "\\D";

    public RecoveredType213 operation4382() {
        this.field13570 = true;
        return this;
    }

    @Override
    public void operation3184(String text1) {
        super.operation3184(text1 != null && this.field13570 ? text1.replaceAll(field13571, "") : text1);
    }

    public RecoveredType213(String text1_2, String text2, String text3, int intValue4) {
        super(text1_2, text2, text3, intValue4);
    }
}
