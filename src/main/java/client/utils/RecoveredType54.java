package client.utils;

public class RecoveredType54 {

    public static final RecoveredType54 field2419 = new RecoveredType54(0.0F, 0.0F, 0.0F);

    public float field2420;

    public float field2421;

    public float field2422;

    public RecoveredType54(float floatValue1, float floatValue2, float floatValue3) {
        this.field2420 = floatValue1;
        this.field2421 = floatValue2;
        this.field2422 = floatValue3;
    }

    public void setField2421(float floatValue1_2) {
        this.field2421 = floatValue1_2;
    }

    public void setField2420(float floatValue1_3) {
        this.field2420 = floatValue1_3;
    }

    public void operation1179(float floatValue1_4, float floatValue2_2, float floatValue3_2) {
        this.field2420 = floatValue1_4;
        this.field2421 = floatValue2_2;
        this.field2422 = floatValue3_2;
    }

    @Override
    public String toString() {
        return this.field2420 + "," + this.field2421 + "," + this.field2422;
    }

    public float getField2420() {
        return this.field2420;
    }

    public float getField2422() {
        return this.field2422;
    }

    public float getField2421() {
        return this.field2421;
    }

    public void setField2422(float floatValue1_5) {
        this.field2422 = floatValue1_5;
    }

    public RecoveredType54 operation1184(RecoveredType54 value1) {
        return new RecoveredType54(this.field2421 * value1.field2422 - this.field2422 * value1.field2421, this.field2422 * value1.field2420 - this.field2420 * value1.field2422, this.field2420 * value1.field2421 - this.field2421 * value1.field2420);
    }
}
