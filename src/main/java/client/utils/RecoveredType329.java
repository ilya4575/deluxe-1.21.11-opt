package client.utils;

import client.settings.ModeSetting;
import client.settings.Setting;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class RecoveredType329 implements RecoveredType159 {

    private static final float field8944 = 9.77F;

    private static final float field8945 = 1.55F;

    private final Map<ModeSetting, RecoveredType329.NestedType622> field8946 = new IdentityHashMap<>();

    private static final float field8947 = 6.0F;

    private static final float field8948 = 8.6F;

    private static final float field8949 = 6.2F;

    private static final float field8950 = 0.01F;

    private static final float field8951 = 1.55F;

    private static final float field8952 = 9.77F;

    private static final float field8953 = 1.55F;

    private static final float field8954 = 7.0F;

    private static final float field8955 = 2.55F;

    private static final float field8956 = 6.0F;

    private static final float field8957 = 0.5F;

    private static final float field8958 = 6.0F;

    private static final float field8959 = 4.0F;

    private static final float field8960 = 4.0F;

    private static final float field8961 = 8.0F;

    private static final float field8962 = 9.55F;

    private static final float field8963 = 0.01F;

    private static final float field8964 = 11.320001F;

    private static final float field8965 = 9.77F;

    private static final float field8966 = 9.77F;

    private static final float field8967 = 0.5F;

    private static final float field8968 = 0.01F;

    private static final String field8969 = "assets/deluxe/textures/gui/clickgui/check.png";

    private static final float field8970 = 3.9F;

    private static final float field8971 = 9.77F;

    private static final float field8972 = 4.7F;

    private static final float field8973 = 4.7F;

    private static final float field8974 = 4.7F;

    private static final float field8975 = 4.3F;

    private static final float field8976 = 6.2F;

    private static final float field8977 = 1.4F;

    private static final float field8978 = 6.0F;

    private static final float field8979 = 8.6F;

    private static final float field8980 = 6.2F;

    private static final float field8981 = 9.77F;

    private static final float field8982 = 1.55F;

    private static final float field8983 = 7.0F;

    private static final float field8984 = 2.55F;

    private RecoveredType329.NestedType622 operation3038(ModeSetting value1, float floatValue2) {
        int intValue3_2 = value1.getField17491().size();
        RecoveredType329.NestedType622 value4 = this.field8946.get(value1);
        if (value4 == null) {
            value4 = new RecoveredType329.NestedType622();
            this.field8946.put(value1, value4);
        }
        if (value4.field8985.length != intValue3_2) {
            int intValue5 = System.identityHashCode(value1);
            value4.field8985 = new String[intValue3_2];
            for (int index6 = 0; index6 < intValue3_2; index6++) {
                value4.field8985[index6] = "seg:" + intValue5 + ":" + index6;
            }
            value4.field8986 = new String[intValue3_2];
            value4.field8987 = new float[intValue3_2];
        }
        if (value4.field8988 != floatValue2) {
            value4.field8988 = floatValue2;
            Arrays.fill(value4.field8986, null);
        }
        return value4;
    }

    private float operation3039(RecoveredType22 value1_2, ModeSetting value2, float floatValue3) {
        float floatValue4_3 = value1_2.field1149;
        float floatValue5_2 = 1.0F;
        float floatValue6_2 = 0.0F;
        for (int index7 = 0; index7 < value2.getField17491().size(); index7++) {
            float floatValue8 = this.operation3041(value1_2, value2, index7, floatValue3);
            if (floatValue6_2 + floatValue8 > floatValue3 + field8950 && floatValue6_2 > 0.0F) {
                floatValue5_2++;
                floatValue6_2 = 0.0F;
            }
            floatValue6_2 += floatValue8 + field8951 * floatValue4_3;
        }
        return floatValue5_2 * field8952 * floatValue4_3 + (floatValue5_2 - 1.0F) * field8953 * floatValue4_3;
    }

    @Override
    public float operation1061(RecoveredType22 value1_3, Setting<?> set2, float floatValue3_2) {
        return field8954 * value1_3.field1149 + field8955 * value1_3.field1149 + this.operation3039(value1_3, (ModeSetting) set2, floatValue3_2);
    }

    private float operation3041(RecoveredType22 value1_4, ModeSetting value2_2, int intValue3, float floatValue4) {
        RecoveredType329.NestedType622 value5 = this.operation3038(value2_2, value1_4.field1149);
        float floatValue6_3 = value1_4.operation860(value5.field8985[intValue3], value2_2.getField17492() == intValue3);
        String text7 = value2_2.getField17491().get(intValue3);
        if (value5.field8986[intValue3] != text7) {
            value5.field8986[intValue3] = text7;
            value5.field8987[intValue3] = RecoveredType267.operation4834(RecoveredType95.field9917, text7, field8947 * value1_4.field1149);
        }
        return Math.min(floatValue4, value5.field8987[intValue3] + field8948 * value1_4.field1149 + floatValue6_3 * field8949 * value1_4.field1149);
    }

    @Override
    public float operation1062(RecoveredType22 value1_5, Setting<?> set2_2, float floatValue3_3, float floatValue4_2, float floatValue5, float floatValue6, float[] floatValue7) {
        ModeSetting value8 = (ModeSetting) set2_2;
        float floatValue9 = value1_5.field1149;
        float floatValue10 = Math.min(RecoveredType267.operation4834(RecoveredType95.field9917, value8.operation5073(), field8956 * floatValue9), floatValue6 * field8957);
        value1_5.operation827(value8.name, floatValue4_2, floatValue5, field8958 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3_3), floatValue6 - floatValue10 - field8959 * floatValue9);
        value1_5.operation852(value8.description, floatValue4_2, floatValue5 - 1.0F * floatValue9, floatValue6 - floatValue10 - field8960 * floatValue9, field8961 * floatValue9);
        float floatValue11 = floatValue4_2;
        float floatValue12 = floatValue5 + field8962 * floatValue9;
        List list13 = value8.getField17491();
        for (int index14 = 0; index14 < list13.size(); index14++) {
            float floatValue15 = this.operation3041(value1_5, value8, index14, floatValue6);
            if (floatValue11 + floatValue15 > floatValue4_2 + floatValue6 + field8963 && floatValue11 > floatValue4_2) {
                floatValue11 = floatValue4_2;
                floatValue12 += field8964 * floatValue9;
            }
            float floatValue16 = value1_5.operation860(this.operation3038(value8, floatValue9).field8985[index14], value8.getField17492() == index14);
            RecoveredType94.operation3371(floatValue11, floatValue12, floatValue15, field8965 * floatValue9, 2.0F * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1267, RecoveredType24.field1265, floatValue16));
            RecoveredType94.operation3397(floatValue11, floatValue12, floatValue15, field8966 * floatValue9, 2.0F * floatValue9, field8967, RecoveredType293.operation4911(RecoveredType24.field1268, RecoveredType24.field1266, floatValue16));
            if (floatValue16 > field8968) {
                RecoveredType94.operation3324(field8969, floatValue11 + field8970 * floatValue9, floatValue12 + (field8971 * floatValue9 - field8972 * floatValue9) / 2.0F, field8973 * floatValue9, field8974 * floatValue9, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1269, floatValue16));
            }
            value1_5.operation827((String) list13.get(index14), floatValue11 + field8975 * floatValue9 + floatValue16 * field8976 * floatValue9, floatValue12 + field8977 * floatValue9, field8978 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1270, RecoveredType24.field1269, floatValue16), floatValue15 - field8979 * floatValue9 - floatValue16 * field8980 * floatValue9);
            int index17 = index14;
            value1_5.operation838(floatValue11, floatValue12, floatValue15, field8981 * floatValue9, floatValue7, () -> value8.operation5071(index17));
            floatValue11 += floatValue15 + field8982 * floatValue9;
        }
        return field8983 * floatValue9 + field8984 * floatValue9 + this.operation3039(value1_5, value8, floatValue6);
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof ModeSetting;
    }

    private static final class NestedType622 {

        String[] field8985 = new String[0];

        String[] field8986 = new String[0];

        float[] field8987 = new float[0];

        float field8988;

        private static final float field8989 = -1.0F;

        private NestedType622() {
            this.field8988 = field8989;
        }
    }
}
