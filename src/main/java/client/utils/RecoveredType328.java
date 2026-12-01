package client.utils;

public final class RecoveredType328 {

    private float field8840;

    private float field8841;

    private float field8842;

    private float field8843;

    private float field8844;

    private float field8845;

    private float field8846;

    private float field8847;

    private float field8848 = 1.0F;

    private float field8849;

    private int field8850;

    private static final float field8851 = 16.0F;

    public RecoveredType328() {
        this.field8849 = field8851;
        this.field8850 = -1;
    }

    public RecoveredType328 withField8850(int intValue1) {
        this.field8850 = intValue1;
        return this;
    }

    public RecoveredType328 operation3006(float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        this.field8840 = floatValue1;
        this.field8841 = floatValue2;
        this.field8842 = floatValue3;
        this.field8843 = floatValue4;
        return this;
    }

    public RecoveredType328 withField8848(float floatValue1_2) {
        this.field8848 = floatValue1_2;
        return this;
    }

    public RecoveredType210 operation3008() {
        return new RecoveredType210(this.field8840, this.field8841, this.field8842, this.field8843, this.field8844, this.field8845, this.field8846, this.field8847, this.field8848, this.field8849, this.field8850);
    }

    public RecoveredType328 operation3009(float floatValue1_3) {
        this.field8844 = floatValue1_3;
        this.field8845 = floatValue1_3;
        this.field8846 = floatValue1_3;
        this.field8847 = floatValue1_3;
        return this;
    }

    public RecoveredType328 operation3010(float floatValue1_4, float floatValue2_2, float floatValue3_2, float floatValue4_2) {
        this.field8844 = floatValue1_4;
        this.field8845 = floatValue2_2;
        this.field8846 = floatValue3_2;
        this.field8847 = floatValue4_2;
        return this;
    }

    public RecoveredType328 withField8849(float floatValue1_5) {
        this.field8849 = floatValue1_5;
        return this;
    }

    public RecoveredType328 operation3012(float floatValue1_6, float floatValue2_3, float floatValue3_3, float floatValue4_3, float floatValue5) {
        return this.operation3006(floatValue1_6, floatValue2_3, floatValue3_3, floatValue4_3).operation3009(floatValue5);
    }
}
