package client.utils;

import java.util.ArrayDeque;

public final class RecoveredType195 {

    private static float field12852;

    private static float field12853;

    private static float field12854;

    private static float field12855;

    private static float field12856;

    private static float field12857;

    private static float field12858;

    private static float field12859;

    private static boolean field12860;

    private static final ArrayDeque<float[]> field12861 = new ArrayDeque<>();

    private static final float field12862 = 0.5F;

    private static final float field12863 = 0.5F;

    private static final float field12864 = 0.5F;

    private static final float field12865 = 0.5F;

    private static final float field12866 = 0.999F;

    private static final float field12867 = 0.001F;

    private static final int field12868 = 16777215;

    private static final int field12869 = 16777215;

    public static float getField12855() {
        return field12855;
    }

    private RecoveredType195() {
    }

    public static void operation4250() {
        float[] floatValue0_3 = field12861.poll();
        if (floatValue0_3 != null) {
            field12852 = floatValue0_3[0];
            field12853 = floatValue0_3[1];
            field12854 = floatValue0_3[2];
            field12855 = floatValue0_3[3];
            field12856 = floatValue0_3[4];
            field12857 = floatValue0_3[5];
            field12858 = floatValue0_3[6];
            field12859 = floatValue0_3[7];
        } else {
            field12860 = false;
        }
    }

    public static float getField12857() {
        return field12857;
    }

    public static float getField12853() {
        return field12853;
    }

    public static boolean isField12860() {
        return field12860;
    }

    public static float getField12859() {
        return field12859;
    }

    public static float getField12852() {
        return field12852;
    }

    public static int operation4256(int intValue0, float floatValue1, float floatValue2) {
        float floatValue3_2 = operation4261(floatValue1, floatValue2);
        if (floatValue3_2 >= field12866) {
            return intValue0;
        } else if (floatValue3_2 <= field12867) {
            return intValue0 & field12868;
        } else {
            int intValue4 = Math.round((intValue0 >>> 24 & 0xFF) * floatValue3_2);
            return intValue4 << 24 | intValue0 & field12869;
        }
    }

    public static void operation4257(float floatValue0, float floatValue1_2, float floatValue2_2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7) {
        if (field12860) {
            field12861.push(new float[] { field12852, field12853, field12854, field12855, field12856, field12857, field12858, field12859 });
        }
        field12852 = floatValue0;
        field12853 = floatValue1_2;
        field12854 = floatValue2_2;
        field12855 = floatValue3;
        field12856 = floatValue4;
        field12857 = floatValue5;
        field12858 = floatValue6;
        field12859 = floatValue7;
        field12860 = true;
    }

    public static float getField12858() {
        return field12858;
    }

    public static float getField12856() {
        return field12856;
    }

    public static void operation4260() {
        field12861.clear();
        field12860 = false;
    }

    public static float operation4261(float floatValue0_2, float floatValue1_3) {
        if (!field12860) {
            return 1.0F;
        } else {
            float floatValue2_3 = field12852 + field12854 * field12862;
            float floatValue3_3 = field12853 + field12855 * field12863;
            boolean flag4 = floatValue0_2 < floatValue2_3;
            boolean flag5 = floatValue1_3 < floatValue3_3;
            float floatValue6_2 = flag5 ? (flag4 ? field12856 : field12857) : (flag4 ? field12859 : field12858);
            float floatValue7_2 = Math.abs(floatValue0_2 - floatValue2_3) - (field12854 * field12864 - floatValue6_2);
            float floatValue8 = Math.abs(floatValue1_3 - floatValue3_3) - (field12855 * field12865 - floatValue6_2);
            float floatValue9 = Math.max(floatValue7_2, 0.0F);
            float floatValue10 = Math.max(floatValue8, 0.0F);
            float floatValue11 = Math.min(Math.max(floatValue7_2, floatValue8), 0.0F) + (float) Math.sqrt(floatValue9 * floatValue9 + floatValue10 * floatValue10) - floatValue6_2;
            return Math.max(0.0F, Math.min(1.0F, -floatValue11));
        }
    }

    public static float getField12854() {
        return field12854;
    }
}
