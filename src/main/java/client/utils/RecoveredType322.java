package client.utils;

import client.settings.ColorSetting;
import client.settings.Setting;
import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.Map;

public final class RecoveredType322 implements RecoveredType159 {

    private final Map<ColorSetting, String> field8476 = new IdentityHashMap<>();

    private static final float field8477 = 8.0F;

    private static final float field8478 = 0.5F;

    private static final float field8479 = 6.0F;

    private static final float field8480 = 22.0F;

    private static final float field8481 = 0.5F;

    private static final float field8482 = 8.0F;

    private static final float field8483 = 4.0F;

    private static final float field8484 = 4.0F;

    private static final String field8485 = "assets/deluxe/textures/gui/clickgui/picker.png";

    private static final float field8486 = 13.31F;

    private static final float field8487 = 3.05F;

    private static final float field8488 = 6.1F;

    private static final float field8489 = 6.1F;

    private static final float field8490 = 0.35F;

    private static final float field8491 = 2.81F;

    private static final float field8492 = 3.72F;

    private static final float field8493 = 0.5F;

    private static final float field8494 = 0.4F;

    private static final float field8495 = 1.5F;

    private static final float field8496 = 9.0F;

    private static final float field8497 = 0.01F;

    private static final float field8498 = 8.0F;

    private static final float field8499 = 31.6F;

    private static final float field8500 = 8.0F;

    private static final int field8501 = -16777216;

    private static final int field8502 = 16777215;

    private static final float field8503 = 4.0F;

    private static final float field8504 = 58.0F;

    private static final float field8505 = 40.0F;

    private static final float field8506 = 3.5F;

    private static final float field8507 = 4.0F;

    private static final float field8508 = 5.0F;

    private static final float field8509 = -100000.0F;

    private static final float field8510 = -100000.0F;

    private static final float field8511 = 200000.0F;

    private static final float field8512 = 200000.0F;

    private static final float field8513 = 0.4F;

    private static final float field8514 = 0.4F;

    private static final float field8515 = 0.8F;

    private static final float field8516 = 0.8F;

    private static final float field8517 = 4.1F;

    private static final float field8518 = 15.0F;

    private static final float field8519 = 4.5F;

    private static final float field8520 = 4.5F;

    private static final float field8521 = 0.5F;

    private static final float field8522 = 2.5F;

    private static final float field8523 = 2.5F;

    private static final int field8524 = -16777216;

    private static final int field8525 = -16777216;

    private static final float field8526 = 2.5F;

    private static final float field8527 = 0.5F;

    private static final int field8528 = 1023410176;

    private static final float field8529 = 2.2F;

    private static final float field8530 = 2.6F;

    private static final float field8531 = 0.8F;

    private static final float field8532 = 2.2F;

    private static final float field8533 = 2.6F;

    private static final float field8534 = 0.8F;

    private static final float field8535 = 4.0F;

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof ColorSetting;
    }

    @Override
    public float operation1062(RecoveredType22 value1, Setting<?> set2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        ColorSetting value8 = (ColorSetting) set2;
        float floatValue9 = value1.field1149;
        value1.operation827(value8.name, floatValue4, floatValue5 + field8478 * floatValue9, field8479 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3), floatValue6 - field8480 * floatValue9);
        value1.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 * field8481, field8482 * floatValue9);
        float[] floatValue10 = value1.operation839(value8);
        int intValue11 = operation2914(Color.HSBtoRGB(floatValue10[0], floatValue10[1], floatValue10[2]));
        float floatValue12 = floatValue4 + floatValue6 - field8483 * floatValue9;
        float floatValue13 = floatValue5 + field8484 * floatValue9;
        RecoveredType94.operation3324(field8485, floatValue12 - field8486 * floatValue9, floatValue13 - field8487 * floatValue9, field8488 * floatValue9, field8489 * floatValue9, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1243, field8490));
        RecoveredType94.operation3422(floatValue12, floatValue13, field8491 * floatValue9, intValue11);
        RecoveredType94.operation3316(floatValue12, floatValue13, field8492 * floatValue9, field8493 * floatValue9, RecoveredType293.operation4922(intValue11, field8494));
        value1.operation838(floatValue4 + floatValue6 / 2.0F, floatValue5 - field8495 * floatValue9, floatValue6 / 2.0F, field8496 * floatValue9, floatValue7, () -> value1.field1170 = value1.field1170 == value8 ? null : value8);
        int intValue14 = System.identityHashCode(value8);
        boolean flag15 = value1.field1170 == value8;
        float floatValue16 = value1.operation849(this.field8476.computeIfAbsent(value8, value0 -> "colorpop:" + System.identityHashCode(value0)), flag15 ? 1.0F : 0.0F);
        if (floatValue16 < field8497) {
            return field8498 * floatValue9;
        } else {
            float floatValue17 = floatValue12 + field8499 * floatValue9;
            float floatValue18 = floatValue5 - 2.0F * floatValue9;
            value1.field1173.add(() -> {
                float[] floatValue8x = value1.operation839(value8);
                float floatValue9x = value1.operation849("colorS:" + intValue14, floatValue8x[1]);
                float floatValue10x = value1.operation849("colorB:" + intValue14, floatValue8x[2]);
                float floatValue11x = value1.operation849("colorH:" + intValue14, floatValue8x[0]);
                float floatValue12x = field8503 * floatValue9;
                float floatValue13x = field8504 * floatValue9;
                float floatValue14x = field8505 * floatValue9;
                float floatValue15x = field8506 * floatValue9;
                float floatValue16x = floatValue13x + floatValue12x * 2.0F;
                float floatValue17x = floatValue12x + floatValue14x + floatValue12x + floatValue15x + floatValue12x;
                float floatValue18x = floatValue17 - floatValue16x;
                float floatValue19 = Math.max(field8507 * floatValue9, floatValue18 - floatValue17x) + (1.0F - floatValue16) * field8508 * floatValue9;
                if (flag15) {
                    value1.operation838(field8509, field8510, field8511, field8512, null, () -> value1.field1170 = null);
                }
                RecoveredType94.operation3339(floatValue16);
                RecoveredType94.operation3405(floatValue18x + field8513 * floatValue9, floatValue19 + field8514 * floatValue9, floatValue16x - field8515 * floatValue9, floatValue17x - field8516 * floatValue9, field8517 * floatValue9, field8518, 1.0F, -1);
                RecoveredType94.operation3371(floatValue18x, floatValue19, floatValue16x, floatValue17x, field8519 * floatValue9, RecoveredType24.field1274);
                RecoveredType94.operation3397(floatValue18x, floatValue19, floatValue16x, floatValue17x, field8520 * floatValue9, field8521, RecoveredType24.field1275);
                float floatValue20 = floatValue18x + floatValue12x;
                float floatValue21 = floatValue19 + floatValue12x;
                int intValue22 = operation2914(Color.HSBtoRGB(floatValue11x, 1.0F, 1.0F));
                RecoveredType94.operation3312(floatValue20, floatValue21, floatValue13x, floatValue14x, field8522 * floatValue9, RecoveredType293.field16518, intValue22, intValue22, RecoveredType293.field16518);
                RecoveredType94.operation3312(floatValue20, floatValue21, floatValue13x, floatValue14x, field8523 * floatValue9, 0, 0, field8524, field8525);
                RecoveredType94.operation3397(floatValue20, floatValue21, floatValue13x, floatValue14x, field8526 * floatValue9, field8527, field8528);
                float floatValue23 = floatValue20 + floatValue9x * floatValue13x;
                float floatValue24 = floatValue21 + (1.0F - floatValue10x) * floatValue14x;
                RecoveredType94.operation3422(floatValue23, floatValue24, field8529 * floatValue9, operation2914(Color.HSBtoRGB(floatValue11x, floatValue9x, floatValue10x)));
                RecoveredType94.operation3316(floatValue23, floatValue24, field8530 * floatValue9, field8531 * floatValue9, RecoveredType293.field16518);
                float floatValue25 = floatValue21 + floatValue14x + floatValue12x;
                RecoveredType94.operation3425(floatValue20, floatValue25, floatValue13x, floatValue15x, 1.0F);
                float floatValue26 = floatValue20 + floatValue11x * floatValue13x;
                RecoveredType94.operation3422(floatValue26, floatValue25 + floatValue15x / 2.0F, field8532 * floatValue9, intValue22);
                RecoveredType94.operation3316(floatValue26, floatValue25 + floatValue15x / 2.0F, field8533 * floatValue9, field8534 * floatValue9, RecoveredType293.field16518);
                RecoveredType94.operation3415();
                if (flag15) {
                    value1.operation838(floatValue20, floatValue21, floatValue13x, floatValue14x, null, () -> {
                        value1.field1163 = value8;
                        value1.field1164 = 0;
                    });
                    value1.operation838(floatValue20, floatValue25 - 2.0F * floatValue9, floatValue13x, floatValue15x + field8535 * floatValue9, null, () -> {
                        value1.field1163 = value8;
                        value1.field1164 = 1;
                    });
                    value1.field1159.put(value8, new float[] { floatValue20, floatValue21, floatValue13x, floatValue14x, floatValue20, floatValue25, floatValue13x, floatValue15x });
                }
            });
            return field8500 * floatValue9;
        }
    }

    @Override
    public float operation1061(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2) {
        return field8477 * value1_2.field1149;
    }

    private static int operation2914(int intValue0) {
        return field8501 | intValue0 & field8502;
    }
}
