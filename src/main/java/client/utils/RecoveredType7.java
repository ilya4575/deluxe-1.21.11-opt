package client.utils;

import java.awt.Color;

public final class RecoveredType7 {

    public static int field394 = new Color(15, 14, 17, 184).getRGB();

    public static int field395 = new Color(255, 255, 255, 3).getRGB();

    public static int field396 = new Color(255, 255, 255, 5).getRGB();

    public static int field397 = new Color(255, 255, 255, 10).getRGB();

    public static int field398 = new Color(255, 255, 255, 20).getRGB();

    public static int field399 = -1;

    public static int field400 = new Color(255, 255, 255, 184).getRGB();

    public static int field401 = new Color(255, 255, 255, 122).getRGB();

    public static int field402 = new Color(255, 255, 255, 61).getRGB();

    public static int field403 = RecoveredType7.field425;

    public static int field404 = RecoveredType7.field426;

    private static final float field405 = 0.5F;

    private static final float field406 = 9.0F;

    private static final float field407 = 9.0F;

    private static final float field408 = 5.0F;

    private static final float field409 = 2.5F;

    private static final float field410 = 0.6F;

    private static final float field411 = 0.5F;

    private static final float field412 = 0.5F;

    private static final float field413 = 0.25F;

    private static final float field414 = 0.004F;

    private static final float field415 = 90.0F;

    private static final float field416 = 360.0F;

    private static final float field417 = 90.0F;

    private static final float field418 = 0.996F;

    private static final float field419 = 0.5F;

    private static final double field420 = 360.0;

    private static final float field421 = 0.5F;

    private static final float field422 = 0.25F;

    private static final float field423 = 0.5F;

    private static final float field424 = 0.25F;

    private static final int field425 = -12092417;

    private static final int field426 = 285212671;

    public static void operation607(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        RecoveredType94.operation3354(floatValue0, floatValue1, floatValue2, floatValue3, floatValue4);
        RecoveredType94.operation3397(floatValue0, floatValue1, floatValue2, floatValue3, floatValue4, field405, field396);
    }

    public static float operation608(float floatValue0_2) {
        return Math.max(0.0F, Math.min(1.0F, floatValue0_2));
    }

    private RecoveredType7() {
    }

    public static void operation609(String text0, float floatValue1_2, float floatValue2_2, float floatValue3_2, int intValue4) {
        RecoveredType293.operation4915(text0, floatValue1_2, floatValue2_2 - field411, floatValue3_2, intValue4);
    }

    public static void operation610(float floatValue0_3, float floatValue1_3, float floatValue2_3, float floatValue3_3) {
        RecoveredType94.operation3333(floatValue0_3 + floatValue2_3 - field406, floatValue1_3 + floatValue3_3 - field407, field408, field409, field410, 2, field404);
    }

    public static void operation611(float floatValue0_4, float floatValue1_4, float floatValue2_4, float floatValue3_4, int intValue4_2) {
        float floatValue5 = floatValue0_4 - floatValue2_4 / 2.0F;
        float floatValue6 = floatValue1_4 - floatValue2_4 / 2.0F;
        float floatValue7 = operation608(floatValue3_4);
        if (floatValue7 < field414) {
            RecoveredType94.operation3362(floatValue5, floatValue6, floatValue2_4, floatValue2_4, floatValue2_4 / 2.0F, 1.0F, field396);
        } else {
            RecoveredType94.operation3362(floatValue5, floatValue6, floatValue2_4, floatValue2_4, floatValue2_4 / 2.0F, 1.0F, field396, RecoveredType180.operation2006(field415 - floatValue7 * field416, field417, intValue4_2));
            if (floatValue7 < field418) {
                float floatValue8 = floatValue2_4 / 2.0F - field419;
                double doubleValue9 = Math.toRadians(floatValue7 * field420);
                RecoveredType94.operation3386(floatValue0_4, floatValue1_4 - floatValue8, field421, field422, intValue4_2);
                RecoveredType94.operation3386(floatValue0_4 + floatValue8 * (float) Math.sin(doubleValue9), floatValue1_4 - floatValue8 * (float) Math.cos(doubleValue9), field423, field424, intValue4_2);
            }
        }
    }

    public static void operation612(float floatValue0_5, float floatValue1_5, float floatValue2_5) {
        RecoveredType94.operation3371(floatValue0_5, floatValue1_5 - floatValue2_5 / 2.0F, field412, floatValue2_5, field413, field397);
    }
}
