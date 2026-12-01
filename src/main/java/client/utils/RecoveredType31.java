package client.utils;

public record RecoveredType31(float x, float y, float size, float radius, float stroke, float smoothness, int quadrant, int color) {

    public static final float DEFAULT_SMOOTHNESS = 0.25F;

    public static final int field1484 = 0;

    public static final int field1485 = 1;

    public static final int field1486 = 2;

    public static final int field1487 = 3;

    public float field1483() {
        return this.y;
    }

    public boolean visible() {
        return this.size > 0.0F && this.stroke > 0.0F && this.color >>> 24 != 0;
    }

    public RecoveredType31(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, 0.25F, intValue6, intValue7);
    }

    public float field1482() {
        return this.x;
    }
}
