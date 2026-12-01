package client.utils;

public final class RecoveredType246 {

    private static final long field16008 = 700L;

    private static long field16009 = RecoveredType246.field16012;

    private static final float field16010 = 700.0F;

    private static final float field16011 = -1.0F;

    private static final long field16012 = -4611686018427387904L;

    public static float operation4694() {
        float floatValue0 = (float) (System.currentTimeMillis() - field16009) / field16010;
        return !(floatValue0 < 0.0F) && !(floatValue0 > 1.0F) ? floatValue0 : field16011;
    }

    public static void operation4695() {
        field16009 = System.currentTimeMillis();
    }

    private RecoveredType246() {
    }
}
