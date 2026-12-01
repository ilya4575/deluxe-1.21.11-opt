package client.utils;

import client.settings.MultiSelectSetting;
import client.settings.Setting;
import java.util.IdentityHashMap;
import java.util.Map;

public final class RecoveredType99 implements RecoveredType159 {

    private final Map<MultiSelectSetting, String> field9919 = new IdentityHashMap<>();

    private static final float field9920 = 13.5F;

    private static final float field9921 = 6.0F;

    private static final float field9922 = 8.0F;

    private static final float field9923 = 0.6F;

    private static final float field9924 = 8.0F;

    private static final float field9925 = 7.5F;

    private static final float field9926 = 5.5F;

    private static final float field9927 = 2.2F;

    private static final float field9928 = 6.0F;

    private static final String field9929 = "assets/deluxe/textures/gui/clickgui/chevright.png";

    private static final float field9930 = 2.75F;

    private static final float field9931 = 2.75F;

    private static final float field9932 = 5.5F;

    private static final float field9933 = 180.0F;

    private static final float field9934 = 180.0F;

    private static final float field9935 = 1.5F;

    private static final float field9936 = 15.0F;

    private static final float field9937 = 0.01F;

    private static final float field9938 = 13.5F;

    @Override
    public float operation1061(RecoveredType22 value1, Setting<?> set2, float floatValue3) {
        return field9920 * value1.field1149;
    }

    @Override
    public float operation1062(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        MultiSelectSetting value8 = (MultiSelectSetting) set2_2;
        float floatValue9 = value1_2.field1149;
        value1_2.operation827(value8.name, floatValue4, floatValue5, field9921 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_2), floatValue6 - field9922 * floatValue9);
        value1_2.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 * field9923, field9924 * floatValue9);
        RecoveredType267.operation4839(RecoveredType95.field9917, "Выбрано: " + value8.operation3992(), floatValue4, floatValue5 + field9925 * floatValue9, field9926 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue3_2));
        float floatValue10 = value1_2.operation849(this.field9919.computeIfAbsent(value8, value0 -> "mspop:" + System.identityHashCode(value0)), value1_2.field1170 == value8 ? 1.0F : 0.0F);
        float floatValue11 = floatValue4 + floatValue6 - field9927 * floatValue9;
        float floatValue12 = floatValue5 + field9928 * floatValue9;
        RecoveredType94.operation3395(field9929, floatValue11 - field9930 * floatValue9, floatValue12 - field9931 * floatValue9, field9932 * floatValue9, 0.0F, field9933 - floatValue10 * field9934, floatValue11, floatValue12, RecoveredType293.operation4911(RecoveredType24.field1250, RecoveredType24.field1251, floatValue3_2));
        value1_2.operation838(floatValue4, floatValue5 - field9935 * floatValue9, floatValue6, field9936 * floatValue9, floatValue7, () -> value1_2.field1170 = value1_2.field1170 == value8 ? null : value8);
        if (floatValue10 > field9937) {
            RecoveredType3.operation546(value1_2, floatValue4 + floatValue6, floatValue5, value8.getField11919(), value8::operation3991, value8::operation3988, false, floatValue10, value1_2.field1170 == value8);
        }
        return field9938 * floatValue9;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof MultiSelectSetting;
    }
}
