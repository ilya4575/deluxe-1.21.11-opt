package client.utils;

import client.settings.BooleanSetting;
import client.settings.Setting;

public final class RecoveredType46 implements RecoveredType159 {

    private static final float field1837 = 7.0F;

    private static final float field1838 = 6.0F;

    private static final float field1839 = 15.0F;

    private static final float field1840 = 15.0F;

    private static final float field1841 = 8.0F;

    private static final float field1842 = 10.74F;

    private static final float field1843 = 6.64F;

    private static final float field1844 = 0.5F;

    private static final float field1845 = 4.88F;

    private static final float field1846 = 0.93F;

    private static final float field1847 = 1.86F;

    private static final float field1848 = 0.5F;

    private static final float field1849 = 4.0F;

    private static final float field1850 = 4.0F;

    private static final float field1851 = 7.0F;

    @Override
    public float operation1061(RecoveredType22 value1, Setting<?> set2, float floatValue3) {
        return field1837 * value1.field1149;
    }

    @Override
    public float operation1062(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        BooleanSetting value8 = (BooleanSetting) set2_2;
        float floatValue9 = value1_2.field1149;
        float floatValue10 = value1_2.operation860("cb:" + System.identityHashCode(value8), value8.isValueRestored1601());
        value1_2.operation827(value8.name, floatValue4, floatValue5, field1838 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_2), floatValue6 - field1839 * floatValue9);
        value1_2.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 - field1840 * floatValue9, field1841 * floatValue9);
        float floatValue11 = field1842 * floatValue9;
        float floatValue12 = field1843 * floatValue9;
        float floatValue13 = floatValue4 + floatValue6 - floatValue11;
        int intValue15 = RecoveredType293.operation4911(RecoveredType24.field1260, RecoveredType24.field1262, floatValue3_2);
        int intValue16 = RecoveredType293.operation4911(RecoveredType24.field1264, RecoveredType24.field1243, floatValue3_2);
        RecoveredType94.operation3286(new RecoveredType245(floatValue13, floatValue5, floatValue11, floatValue12, floatValue12 / 2.0F, floatValue12 / 2.0F, floatValue12 / 2.0F, floatValue12 / 2.0F, RecoveredType94.operation3396(RecoveredType293.operation4911(intValue15, intValue16, floatValue10))).withSmoothness(field1844));
        float floatValue17 = field1845 * floatValue9;
        float floatValue18 = floatValue13 + field1846 * floatValue9 + floatValue10 * (floatValue11 - floatValue17 - field1847 * floatValue9);
        RecoveredType94.operation3386(floatValue18 + floatValue17 / 2.0F, floatValue5 + floatValue12 / 2.0F, floatValue17 / 2.0F, field1848, RecoveredType94.operation3396(RecoveredType293.operation4911(RecoveredType293.operation4911(RecoveredType24.field1261, RecoveredType24.field1263, floatValue3_2), RecoveredType293.field16518, floatValue10)));
        value1_2.operation838(floatValue13 - 2.0F * floatValue9, floatValue5 - 2.0F * floatValue9, floatValue11 + field1849 * floatValue9, floatValue12 + field1850 * floatValue9, floatValue7, value8::operation1598);
        return field1851 * floatValue9;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof BooleanSetting;
    }
}
