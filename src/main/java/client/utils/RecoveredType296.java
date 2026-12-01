package client.utils;

final class RecoveredType296 {

    static final int field7674 = 512;

    static final int field7675 = 2;

    static final int field7676 = 1024;

    private static final float field7677 = 1.0E-4F;

    static int operation2725(float floatValue0) {
        return Math.max(1, Math.round(RecoveredType70.operation3203()));
    }

    static float operation2726(float floatValue0_2) {
        float floatValue1_2 = RecoveredType70.operation3203();
        return Math.round(floatValue0_2 * floatValue1_2) / floatValue1_2;
    }

    static int operation2727(int intValue0) {
        return Math.max(4, intValue0 + 2);
    }

    private RecoveredType296() {
    }

    static float operation2728(float floatValue0_3, float floatValue1) {
        return floatValue1 > field7677 ? Math.round(floatValue0_3 * floatValue1) / floatValue1 : operation2726(floatValue0_3);
    }
}
