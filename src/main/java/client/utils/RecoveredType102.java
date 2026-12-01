package client.utils;

import client.settings.NumberSetting;
import client.settings.Setting;
import java.util.IdentityHashMap;
import java.util.Map;

public final class RecoveredType102 implements RecoveredType159 {

    private final Map<NumberSetting, String[]> field3955 = new IdentityHashMap<>();

    private static final float field3956 = 13.3F;

    private static final float field3957 = 6.0F;

    private static final float field3958 = 6.0F;

    private static final float field3959 = 4.0F;

    private static final float field3960 = 0.6F;

    private static final float field3961 = 8.0F;

    private static final float field3962 = 6.0F;

    private static final float field3963 = 6.0F;

    private static final int field3964 = -43691;

    private static final float field3965 = 9.65F;

    private static final float field3966 = 1.63F;

    private static final float field3967 = 3.0F;

    private static final float field3968 = 2.97F;

    private static final float field3969 = 0.5F;

    private static final float field3970 = 2.5F;

    private static final float field3971 = 5.0F;

    private static final float field3972 = 13.3F;

    @Override
    public float operation1061(RecoveredType22 value1, Setting<?> set2, float floatValue3) {
        return field3956 * value1.field1149;
    }

    @Override
    public float operation1062(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        NumberSetting value8 = (NumberSetting) set2_2;
        float floatValue9 = value1_2.field1149;
        String text10 = value8.operation2123();
        value1_2.operation827(value8.name, floatValue4, floatValue5, field3957 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_2), floatValue6 - RecoveredType267.operation4834(RecoveredType95.field9917, text10, field3958 * floatValue9) - field3959 * floatValue9);
        value1_2.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 * field3960, field3961 * floatValue9);
        String[] text11 = this.field3955.computeIfAbsent(value8, value0 -> new String[] { "sliderDanger:" + System.identityHashCode(value0), "slider:" + System.identityHashCode(value0), "sliderLock:" + System.identityHashCode(value0) });
        RecoveredType267.operation4839(RecoveredType95.field9917, text10, floatValue4 + floatValue6 - RecoveredType267.operation4834(RecoveredType95.field9917, text10, field3962 * floatValue9), floatValue5, field3963 * floatValue9, RecoveredType293.operation4911(RecoveredType293.operation4911(RecoveredType24.field1254, RecoveredType24.field1243, floatValue3_2 * (1.0F - value1_2.operation849(text11[2], value8.operation2127() ? 1.0F : 0.0F))), field3964, value1_2.operation849(text11[0], value8.operation2129() ? 1.0F : 0.0F)));
        float floatValue12 = floatValue5 + field3965 * floatValue9;
        float floatValue13 = field3966 * floatValue9;
        RecoveredType94.operation3371(floatValue4, floatValue12, floatValue6, floatValue13, floatValue13 / 2.0F, RecoveredType293.operation4911(RecoveredType24.field1271, RecoveredType24.field1273, floatValue3_2));
        float floatValue14 = value1_2.operation849(text11[1], value8.operation2106());
        float floatValue15 = Math.max(field3967 * floatValue9, floatValue14 * floatValue6);
        RecoveredType94.operation3371(floatValue4, floatValue12, floatValue15, floatValue13, floatValue13 / 2.0F, RecoveredType293.operation4911(RecoveredType24.field1272, RecoveredType24.field1243, floatValue3_2 * (1.0F - value1_2.operation849(text11[2], value8.operation2127() ? 1.0F : 0.0F))));
        float floatValue16 = field3968 * floatValue9;
        RecoveredType94.operation3371(floatValue4 + floatValue15 - floatValue16 / 2.0F - field3969 * floatValue9, floatValue12 + floatValue13 / 2.0F - floatValue16 / 2.0F, floatValue16, floatValue16, floatValue16 / 2.0F, RecoveredType293.operation4911(RecoveredType293.field16518, RecoveredType24.field1254, value1_2.operation849(text11[2], value8.operation2127() ? 1.0F : 0.0F)));
        value1_2.field1158.put(value8, new float[] { floatValue4, floatValue6 });
        value1_2.operation859(floatValue4, floatValue12 - field3970 * floatValue9, floatValue6, floatValue13 + field3971 * floatValue9, floatValue7, () -> {
            if (!value8.operation2127()) {
                value1_2.field1162 = value8;
            }
        }, () -> {
            if (!value8.operation2127()) {
                value8.operation2114(value1_2.operation828(value8, value8.getValueRestored2131()));
            }
        });
        return field3972 * floatValue9;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof NumberSetting;
    }
}
