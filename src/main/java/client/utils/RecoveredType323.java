package client.utils;

public final class RecoveredType323 {

    public static final int field8538 = -1;

    public static final int field8539 = -16777216;

    public static final int field8540 = -65536;

    public static final int field8541 = -16711936;

    public static final int field8542 = -16776961;

    private static final int field8543 = 16777215;

    private static final int field8544 = -16777216;

    private static final int field8545 = 16777215;

    private static final int field8546 = -16777216;

    public static int operation2922(int intValue0, float floatValue1) {
        if (!Float.isFinite(floatValue1)) {
            floatValue1 = 1.0F;
        }
        return operation2930(intValue0, Math.clamp((long) Math.round(operation2925(operation2923(intValue0)) * floatValue1), 0, 255));
    }

    private RecoveredType323() {
    }

    private static int operation2923(int intValue0_2) {
        return (intValue0_2 & field8544) == 0 && (intValue0_2 & field8545) != 0 ? intValue0_2 | field8546 : intValue0_2;
    }

    public static int operation2924(int intValue0_3, int intValue1, float floatValue2) {
        float floatValue3 = Float.isFinite(floatValue2) ? Math.clamp(floatValue2, 0.0F, 1.0F) : 0.0F;
        int intValue4 = Math.round(operation2925(operation2923(intValue0_3)) + (operation2925(operation2923(intValue1)) - operation2925(operation2923(intValue0_3))) * floatValue3);
        int intValue5 = Math.round(operation2931(intValue0_3) + (operation2931(intValue1) - operation2931(intValue0_3)) * floatValue3);
        int intValue6 = Math.round(operation2927(intValue0_3) + (operation2927(intValue1) - operation2927(intValue0_3)) * floatValue3);
        int intValue7 = Math.round(operation2926(intValue0_3) + (operation2926(intValue1) - operation2926(intValue0_3)) * floatValue3);
        return operation2929(intValue5, intValue6, intValue7, intValue4);
    }

    public static int operation2925(int intValue0_4) {
        return intValue0_4 >>> 24 & 0xFF;
    }

    private static int operation2926(int intValue0_5) {
        return intValue0_5 & 0xFF;
    }

    private static int operation2927(int intValue0_6) {
        return intValue0_6 >>> 8 & 0xFF;
    }

    public static int operation2928(int intValue0_7, int intValue1_2, int intValue2) {
        return operation2929(intValue0_7, intValue1_2, intValue2, 255);
    }

    public static int operation2929(int intValue0_8, int intValue1_3, int intValue2_2, int intValue3) {
        return (intValue3 & 0xFF) << 24 | (intValue0_8 & 0xFF) << 16 | (intValue1_3 & 0xFF) << 8 | intValue2_2 & 0xFF;
    }

    public static int operation2930(int intValue0_9, int intValue1_4) {
        return intValue0_9 & field8543 | (intValue1_4 & 0xFF) << 24;
    }

    private static int operation2931(int intValue0_10) {
        return intValue0_10 >>> 16 & 0xFF;
    }
}
