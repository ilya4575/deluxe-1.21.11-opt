package client.utils;

public record RecoveredType27(float field1461, float field1462, float field1463, float field1464, float thickness, int color, float fadeStart, float fadeEnd) {

    public float length() {
        float floatValue1_2 = this.field1463 - this.field1461;
        float floatValue2_2 = this.field1464 - this.field1462;
        return (float) Math.sqrt(floatValue1_2 * floatValue1_2 + floatValue2_2 * floatValue2_2);
    }

    public float[] corners() {
        float floatValue1_3 = this.field1463 - this.field1461;
        float floatValue2_3 = this.field1464 - this.field1462;
        float floatValue3_2 = (float) Math.sqrt(floatValue1_3 * floatValue1_3 + floatValue2_3 * floatValue2_3);
        if (floatValue3_2 < 1.0E-4F) {
            floatValue3_2 = 1.0E-4F;
        }
        float floatValue4_2 = -floatValue2_3 / floatValue3_2 * this.thickness * 0.5F;
        float floatValue5_2 = floatValue1_3 / floatValue3_2 * this.thickness * 0.5F;
        return new float[] { this.field1461 + floatValue4_2, this.field1462 + floatValue5_2, this.field1461 - floatValue4_2, this.field1462 - floatValue5_2, this.field1463 - floatValue4_2, this.field1464 - floatValue5_2, this.field1463 + floatValue4_2, this.field1464 + floatValue5_2 };
    }

    public boolean visible() {
        if (!(this.thickness <= 0.0F) && (this.color >>> 24 & 0xFF) != 0) {
            float floatValue1_4 = this.field1463 - this.field1461;
            float floatValue2_4 = this.field1464 - this.field1462;
            return floatValue1_4 * floatValue1_4 + floatValue2_4 * floatValue2_4 > 1.0E-4F;
        } else {
            return false;
        }
    }

    public RecoveredType27(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, intValue6, 1.0F, 1.0F);
    }
}
