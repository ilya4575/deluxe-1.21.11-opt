package client.utils;

public final class RecoveredType249 {

    private static final RecoveredType249 field6826 = new RecoveredType249(0.0F, 0.0F, 0.0F, 0.0F, false);

    private final float field6827;

    private final float field6828;

    private final float field6829;

    private final float field6830;

    private final boolean field6831;

    public float getField6829() {
        return this.field6829;
    }

    public static RecoveredType249 operation2456(float floatValue0, float floatValue1, float floatValue2, float floatValue3, boolean flag4) {
        return new RecoveredType249(floatValue0, floatValue1, floatValue2, floatValue3, flag4);
    }

    public float operation2457() {
        return Math.max(Math.max(this.field6827, this.field6828), Math.max(this.field6829, this.field6830));
    }

    public static RecoveredType249 getField6826() {
        return field6826;
    }

    public float getField6828() {
        return this.field6828;
    }

    public float getField6827() {
        return this.field6827;
    }

    public static RecoveredType249 operation2461(float floatValue0_2, float floatValue1_2, float floatValue2_2, float floatValue3_2) {
        return operation2456(floatValue0_2, floatValue1_2, floatValue2_2, floatValue3_2, false);
    }

    public static RecoveredType249 operation2462(float floatValue0_3) {
        return operation2456(floatValue0_3, floatValue0_3, floatValue0_3, floatValue0_3, true);
    }

    public static RecoveredType249 operation2463(float floatValue0_4) {
        return operation2456(floatValue0_4, floatValue0_4, floatValue0_4, floatValue0_4, false);
    }

    public boolean isField6831() {
        return this.field6831;
    }

    public RecoveredType249 operation2465(float floatValue1_3) {
        return operation2456(this.field6827 + floatValue1_3, this.field6828 + floatValue1_3, this.field6829 + floatValue1_3, this.field6830 + floatValue1_3, this.field6831);
    }

    private RecoveredType249(float floatValue1_4, float floatValue2_3, float floatValue3_3, float floatValue4, boolean flag5) {
        this.field6827 = floatValue1_4;
        this.field6828 = floatValue2_3;
        this.field6829 = floatValue3_3;
        this.field6830 = floatValue4;
        this.field6831 = flag5;
    }

    public float getField6830() {
        return this.field6830;
    }
}
