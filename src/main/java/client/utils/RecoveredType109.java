package client.utils;

import client.settings.ButtonSetting;
import client.settings.Setting;

public final class RecoveredType109 implements RecoveredType159 {

    private static final float field4048 = 9.6F;

    private static final float field4049 = 18.0F;

    private static final float field4050 = 6.0F;

    private static final float field4051 = 9.5F;

    private static final float field4052 = 1.3F;

    private static final float field4053 = 6.0F;

    private static final float field4054 = 4.0F;

    private static final float field4055 = 0.5F;

    private static final float field4056 = 9.6F;

    private static final float field4057 = 9.57F;

    private static final float field4058 = 9.57F;

    private static final float field4059 = 2.5F;

    private static final float field4060 = 0.55F;

    private static final float field4061 = 0.45F;

    private static final float field4062 = 0.12F;

    private static final float field4063 = 9.57F;

    private static final float field4064 = 2.5F;

    private static final float field4065 = 0.5F;

    private static final float field4066 = 6.0F;

    private static final float field4067 = 6.0F;

    private static final float field4068 = 9.57F;

    private static final float field4069 = 9.6F;

    @Override
    public float operation1061(RecoveredType22 value1, Setting<?> set2, float floatValue3) {
        return field4048 * value1.field1149;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof ButtonSetting;
    }

    @Override
    public float operation1062(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        ButtonSetting value8 = (ButtonSetting) set2_2;
        float floatValue9 = value1_2.field1149;
        float floatValue10 = Math.max(field4049 * floatValue9, RecoveredType267.operation4834(RecoveredType95.field9917, value8.operation1477(), field4050 * floatValue9) + field4051 * floatValue9);
        value1_2.operation827(value8.name, floatValue4, floatValue5 + field4052 * floatValue9, field4053 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_2), floatValue6 - floatValue10 - field4054 * floatValue9);
        value1_2.operation852(value8.description, floatValue4, floatValue5, floatValue6 * field4055, field4056 * floatValue9);
        float floatValue11 = floatValue4 + floatValue6 - floatValue10;
        float floatValue12 = value1_2.operation860("btn:" + System.identityHashCode(value8), RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue11, floatValue5, floatValue10, field4057 * floatValue9));
        RecoveredType94.operation3371(floatValue11, floatValue5, floatValue10, field4058 * floatValue9, field4059 * floatValue9, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType24.field1243, field4060 + field4061 * floatValue3_2), RecoveredType293.operation4911(RecoveredType24.field1243, RecoveredType293.field16518, field4062), floatValue12));
        RecoveredType94.operation3397(floatValue11, floatValue5, floatValue10, field4063 * floatValue9, field4064 * floatValue9, field4065, RecoveredType24.field1280);
        RecoveredType267.operation4839(RecoveredType95.field9917, value8.operation1477(), floatValue11 + (floatValue10 - RecoveredType267.operation4834(RecoveredType95.field9917, value8.operation1477(), field4066 * floatValue9)) / 2.0F, floatValue5 + 1.0F * floatValue9, field4067 * floatValue9, RecoveredType293.field16518);
        value1_2.operation838(floatValue11, floatValue5, floatValue10, field4068 * floatValue9, floatValue7, value8::operation1479);
        return field4069 * floatValue9;
    }
}
