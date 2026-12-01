package client.utils;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public final class RecoveredType267 {

    private static final int field16353 = 16777215;

    private static final int field16354 = -16777216;

    private static final int field16355 = 16777215;

    private static final int field16356 = -16777216;

    private static final float field16357 = 0.5F;

    private static final float field16358 = 0.5F;

    private static final float field16359 = 16.0F;

    private static final float field16360 = 0.55F;

    public static void operation4831(RecoveredType95 value0, String text1, float floatValue2, float floatValue3, float floatValue4, int intValue5) {
        float floatValue6_4 = Math.max(field16358, floatValue4 / field16359);
        float floatValue7_5 = Math.round(floatValue6_4 * 2.0F) / 2.0F;
        int intValue8_2 = operation4835(intValue5);
        operation4838(value0, text1, floatValue2, floatValue3, floatValue4, intValue5, intValue8_2, floatValue7_5);
    }

    public static void operation4832(RecoveredType95 value0_2, String text1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, int intValue5_2, int intValue6, int intValue7, int intValue8) {
        RecoveredType94.operation3301(value0_2.getField9918(), text1_2, floatValue2_2, floatValue3_2, floatValue4_2, intValue5_2, intValue6, intValue7, intValue8);
    }

    public static void operation4833(RecoveredType95 value0_3, String text1_3, float floatValue2_3, float floatValue3_3, float floatValue4_3, int intValue5_3, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10) {
        RecoveredType94.operation3308(value0_3.getField9918(), text1_3, floatValue2_3, floatValue3_3, floatValue4_3, intValue5_3, floatValue6, floatValue7, floatValue8, floatValue9, floatValue10);
    }

    public static float operation4834(RecoveredType95 value0_4, String text1_4, float floatValue2_4) {
        return RecoveredType94.operation3344(value0_4.getField9918(), text1_4, floatValue2_4);
    }

    private static int operation4835(int intValue0) {
        int intValue1 = intValue0 >>> 24 & 0xFF;
        int intValue2 = Math.round(intValue1 * field16360);
        return intValue2 << 24;
    }

    public static void operation4836(RecoveredType95 value0_5, String text1_5, float floatValue2_5, float floatValue3_4, float floatValue4_4, int intValue5_4, float floatValue6_2, float floatValue7_2, float floatValue8_2) {
        RecoveredType94.operation3393(value0_5.getField9918(), text1_5, floatValue2_5, floatValue3_4, floatValue4_4, intValue5_4, floatValue6_2, floatValue7_2, floatValue8_2);
    }

    public static void operation4837(RecoveredType95 value0_6, Text value1, float floatValue2_6, float floatValue3_5, float floatValue4_5, int intValue5_5) {
        StringBuilder text6 = new StringBuilder();
        for (RecoveredType337.NestedType625 value8 : RecoveredType337.operation3054(value1, intValue5_5)) {
            if (value8.obfuscated()) {
                RecoveredType94.operation3298(value0_6.getField9918(), value8.text(), floatValue2_6 + operation4834(value0_6, text6.toString(), floatValue4_5), floatValue3_5, floatValue4_5, value8.color() & field16353 | intValue5_5 & field16354);
            } else {
                operation4839(value0_6, value8.text(), floatValue2_6 + operation4834(value0_6, text6.toString(), floatValue4_5), floatValue3_5, floatValue4_5, value8.color() & field16355 | intValue5_5 & field16356);
            }
            text6.append(value8.text());
        }
    }

    public static void operation4838(RecoveredType95 value0_7, String text1_6, float floatValue2_7, float floatValue3_6, float floatValue4_6, int intValue5_6, int intValue6_2, float floatValue7_3) {
        RecoveredType94.operation3380(value0_7.getField9918(), text1_6, floatValue2_7 + floatValue7_3, floatValue3_6 + floatValue7_3, floatValue4_6, intValue6_2);
        RecoveredType94.operation3380(value0_7.getField9918(), text1_6, floatValue2_7, floatValue3_6, floatValue4_6, intValue5_6);
    }

    public static void operation4839(RecoveredType95 value0_8, String text1_7, float floatValue2_8, float floatValue3_7, float floatValue4_7, int intValue5_7) {
        RecoveredType94.operation3380(value0_8.getField9918(), text1_7, floatValue2_8, floatValue3_7, floatValue4_7, intValue5_7);
    }

    public static void operation4840(RecoveredType95 value0_9, String text1_8, float floatValue2_9, float floatValue3_8, float floatValue4_8, int intValue5_8, float floatValue6_3, float floatValue7_4, float floatValue8_3, boolean flag9, boolean flag10) {
        RecoveredType94.operation3355(value0_9.getField9918(), text1_8, floatValue2_9, floatValue3_8, floatValue4_8, intValue5_8, floatValue6_3, floatValue7_4, floatValue8_3, flag9, flag10);
    }

    public static void operation4841(RecoveredType95 value0_10, String text1_9, float floatValue2_10, float floatValue3_9, float floatValue4_9, int intValue5_9) {
        float floatValue6_5 = operation4834(value0_10, text1_9, floatValue4_9);
        operation4839(value0_10, text1_9, floatValue2_10 - floatValue6_5 * field16357, floatValue3_9, floatValue4_9, intValue5_9);
    }

    public static void operation4842(DrawContext drawContext0, RecoveredType95 value1_2, String text2, float floatValue3_10, float floatValue4_10, float floatValue5, int intValue6_3) {
        RecoveredType94.operation3352(drawContext0);
        operation4839(value1_2, text2, floatValue3_10, floatValue4_10, floatValue5, intValue6_3);
        RecoveredType94.operation3413();
    }

    private RecoveredType267() {
    }
}
