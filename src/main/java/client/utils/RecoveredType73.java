package client.utils;

import client.settings.TextSetting;
import client.settings.Setting;

public final class RecoveredType73 implements RecoveredType159 {

    private static final float field3625 = 7.0F;

    private static final String field3626 = "Введите текст";

    private static final float field3627 = 0.55F;

    private static final float field3628 = 6.0F;

    private static final float field3629 = 6.0F;

    private static final float field3630 = 5.0F;

    private static final float field3631 = 0.4F;

    private static final float field3632 = 8.0F;

    private static final float field3633 = 0.01F;

    private static final float field3634 = 6.0F;

    private static final float field3635 = 6.0F;

    private static final float field3636 = 0.55F;

    private static final float field3637 = 6.0F;

    private static final float field3638 = 6.0F;

    private static final float field3639 = 6.0F;

    private static final float field3640 = 1.5F;

    private static final float field3641 = 9.0F;

    private static final float field3642 = 7.0F;

    @Override
    public float operation1061(RecoveredType22 value1, Setting<?> set2, float floatValue3) {
        return field3625 * value1.field1149;
    }

    @Override
    public float operation1062(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        TextSetting value8 = (TextSetting) set2_2;
        float floatValue9 = value1_2.field1149;
        boolean flag10 = value1_2.field1165 == value8;
        boolean flag11 = value8.getValueRestored5059().isEmpty();
        String text12 = value8.getPlaceholder().isEmpty() ? field3626 : value8.getPlaceholder();
        float floatValue13 = floatValue6 * field3627;
        float floatValue14 = Math.min(RecoveredType267.operation4834(RecoveredType95.field9917, flag11 ? text12 : value8.getValueRestored5059(), field3628 * floatValue9) + (flag10 ? 2.0F * floatValue9 : 0.0F), floatValue13);
        value1_2.operation827(value8.name, floatValue4, floatValue5, field3629 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_2), floatValue6 - floatValue14 - field3630 * floatValue9);
        value1_2.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 * field3631, field3632 * floatValue9);
        float floatValue15 = value1_2.operation849("inputHint:" + System.identityHashCode(value8), flag11 ? 1.0F : 0.0F);
        if (floatValue15 > field3633) {
            float floatValue16 = Math.min(RecoveredType267.operation4834(RecoveredType95.field9917, text12, field3634 * floatValue9), floatValue13);
            value1_2.operation827(text12, floatValue4 + floatValue6 - floatValue16 - (flag10 ? 2.0F * floatValue9 : 0.0F), floatValue5, field3635 * floatValue9, RecoveredType293.operation4922(RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue3_2), (flag10 ? field3636 : 1.0F) * floatValue15), floatValue13);
        }
        if (flag10) {
            float floatValue17 = Math.min(RecoveredType267.operation4834(RecoveredType95.field9917, value8.getValueRestored5059(), field3637 * floatValue9), floatValue13);
            value1_2.operation844(value8, floatValue4 + floatValue6 - floatValue17 - 2.0F * floatValue9, floatValue5, field3638 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1254, RecoveredType24.field1243, floatValue3_2));
        } else if (!flag11) {
            value1_2.operation827(value8.getValueRestored5059(), floatValue4 + floatValue6 - floatValue14, floatValue5, field3639 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1254, RecoveredType24.field1243, floatValue3_2), floatValue13);
        }
        value1_2.operation838(floatValue4 + floatValue6 / 2.0F, floatValue5 - field3640 * floatValue9, floatValue6 / 2.0F, field3641 * floatValue9, floatValue7, () -> {
            value1_2.field1165 = value8;
            value8.operation5053(false);
        });
        return field3642 * floatValue9;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof TextSetting;
    }
}
