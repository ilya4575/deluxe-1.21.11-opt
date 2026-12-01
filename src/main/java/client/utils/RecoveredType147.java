package client.utils;

import client.settings.Setting;

public final class RecoveredType147 {

    private static final RecoveredType159[] field11291 = new RecoveredType159[] { new RecoveredType46(), new RecoveredType102(), new RecoveredType99(), new RecoveredType329(), new RecoveredType322(), new RecoveredType151(), new RecoveredType73(), new RecoveredType109() };

    private static final float field11292 = 14.0F;

    private static final float field11293 = 14.0F;

    private RecoveredType147() {
    }

    public static float operation3814(RecoveredType22 value0, Setting<?> set1, float floatValue2) {
        RecoveredType159 value3 = operation3815(set1);
        return value3 != null ? value3.operation1061(value0, set1, floatValue2) : Math.max(value0.operation850(set1.description, floatValue2), field11292 * value0.field1149);
    }

    private static RecoveredType159 operation3815(Setting<?> set0) {
        for (RecoveredType159 value4 : field11291) {
            if (value4.operation1063(set0)) {
                return value4;
            }
        }
        return null;
    }

    public static float operation3816(RecoveredType22 value0_2, Setting<?> set1_2, float floatValue2_2, float floatValue3, float floatValue4, float floatValue5, float[] floatValue6) {
        RecoveredType159 value7 = operation3815(set1_2);
        return value7 != null ? value7.operation1062(value0_2, set1_2, floatValue2_2, floatValue3, floatValue4, floatValue5, floatValue6) : Math.max(value0_2.operation850(set1_2.description, floatValue5), field11293 * value0_2.field1149);
    }
}
