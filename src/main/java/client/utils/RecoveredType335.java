package client.utils;

import client.managers.ModuleManager;
import client.modules.Category;
import client.modules.Module;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class RecoveredType335 {

    private static final Map<Module, RecoveredType335.NestedType624> field8910 = new IdentityHashMap<>();

    private static final Map<Category, List<Module>> field8911 = new EnumMap<>(Category.class);

    private static final Map<Category, long[]> field8912 = new EnumMap<>(Category.class);

    private static final long field8913 = 1000L;

    private static final float field8914 = 21.0F;

    private static final float field8915 = 0.5F;

    private static final float field8916 = 0.5F;

    private static final float field8917 = 8.0F;

    private static final float field8918 = 30.0F;

    private static final float field8919 = 8.5F;

    private static final float field8920 = 8.5F;

    private static final float field8921 = 0.5F;

    private static final float field8922 = 11.0F;

    private static final float field8923 = 9.0F;

    private static final float field8924 = 6.3F;

    private static final float field8925 = 17.3F;

    private static final float field8926 = 9.4F;

    private static final float field8927 = 6.4F;

    private static final float field8928 = 6.4F;

    private static final float field8929 = 26.5F;

    private static final float field8930 = 21.0F;

    private static final float field8931 = 21.0F;

    private static final float field8932 = 8.5F;

    private static final float field8933 = 8.5F;

    private static final float field8934 = 0.01F;

    private static final float field8935 = 0.999F;

    private static final float field8936 = 9.2F;

    private static final float field8937 = 21.0F;

    private static final float field8938 = 21.0F;

    private static final float field8939 = 4.6F;

    private static final float field8940 = 9.2F;

    private static final float field8941 = 0.999F;

    private static final float field8942 = 1.5F;

    private static final float field8943 = 4.5F;

    private RecoveredType335() {
    }

    private static List<Module> operation3035(Category value0) {
        long timestamp1 = System.currentTimeMillis();
        long[] longValue3 = field8912.get(value0);
        int intValue4 = ModuleManager.getModules().size();
        List list5 = field8911.get(value0);
        if (list5 == null || longValue3[0] != intValue4 || timestamp1 - longValue3[1] >= field8913) {
            list5 = ModuleManager.getByCategory(value0);
            field8911.put(value0, list5);
            field8912.put(value0, new long[] { intValue4, timestamp1 });
        }
        return list5;
    }

    public static void operation3036(RecoveredType22 value0_2, Category value1, RecoveredType14 value2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7) {
        float floatValue8 = value0_2.field1149;
        float floatValue9 = floatValue4 + field8914 * floatValue8;
        RecoveredType94.operation3405(floatValue3 + field8915 * floatValue8, floatValue4 + field8916 * floatValue8, floatValue5 - 1.0F * floatValue8, floatValue6 - 1.0F * floatValue8, field8917 * floatValue8, field8918, 1.0F, -1);
        RecoveredType94.operation3371(floatValue3, floatValue4, floatValue5, floatValue6, field8919 * floatValue8, RecoveredType24.field1244);
        RecoveredType94.operation3397(floatValue3, floatValue4, floatValue5, floatValue6, field8920 * floatValue8, field8921, RecoveredType24.field1245);
        RecoveredType267.operation4839(RecoveredType95.field9917, value1.getDisplayName().toUpperCase(Locale.ROOT), floatValue3 + field8922 * floatValue8, floatValue4 + field8923 * floatValue8, field8924 * floatValue8, RecoveredType24.field1246);
        RecoveredType94.operation3324(RecoveredType24.operation866(value1), floatValue3 + floatValue5 - field8925 * floatValue8, floatValue4 + field8926 * floatValue8, field8927 * floatValue8, field8928 * floatValue8, 0.0F, RecoveredType24.field1246);
        value2.operation688(floatValue7);
        float floatValue10 = floatValue4 + field8929 * floatValue8 - value2.operation689();
        RecoveredType94.operation3414(value0_2.field1148, floatValue3, floatValue9, floatValue5, floatValue6 - field8930 * floatValue8);
        RecoveredType195.operation4257(floatValue3, floatValue9, floatValue5, floatValue6 - field8931 * floatValue8, 0.0F, 0.0F, field8932 * floatValue8, field8933 * floatValue8);
        float[] floatValue11 = null;
        for (Module module13 : operation3035(value1)) {
            RecoveredType335.NestedType624 value14 = operation3037(module13);
            float floatValue15 = value0_2.operation849(value14.searchKey, !value0_2.field1169.isEmpty() && !value14.lowerName.contains(value0_2.field1169) && !value14.lowerDescription.contains(value0_2.field1169) ? 0.0F : 1.0F);
            if (!(floatValue15 < field8934)) {
                if (floatValue15 < field8935) {
                    RecoveredType94.operation3339(floatValue15 * floatValue15);
                }
                float floatValue16 = RecoveredType194.operation4245(value0_2, module13, floatValue5 - field8936 * floatValue8);
                if (floatValue10 + floatValue16 >= floatValue9 - 2.0F && floatValue10 <= floatValue9 + (floatValue6 - field8937 * floatValue8) + 2.0F) {
                    if (floatValue11 == null) {
                        floatValue11 = new float[] { floatValue3, floatValue9, floatValue5, floatValue6 - field8938 * floatValue8 };
                    }
                    RecoveredType194.operation4242(value0_2, module13, floatValue3 + field8939 * floatValue8, floatValue10, floatValue5 - field8940 * floatValue8, floatValue11, floatValue16);
                }
                if (floatValue15 < field8941) {
                    RecoveredType94.operation3415();
                }
                floatValue10 += (floatValue16 + field8942 * floatValue8) * floatValue15;
            }
        }
        RecoveredType195.operation4250();
        RecoveredType94.operation3311(value0_2.field1148);
        value2.field711 = Math.max(0.0F, floatValue10 - floatValue4 + value2.operation689() - floatValue6 + field8943 * floatValue8);
    }

    private static RecoveredType335.NestedType624 operation3037(Module module0) {
        RecoveredType335.NestedType624 value1_2 = field8910.get(module0);
        if (value1_2 == null || value1_2.name != module0.name || value1_2.description != module0.description) {
            String text2 = module0.description == null ? "" : module0.description;
            value1_2 = new RecoveredType335.NestedType624(module0.name, module0.description, module0.name.toLowerCase(), text2.toLowerCase(), "search." + module0.name);
            field8910.put(module0, value1_2);
        }
        return value1_2;
    }

    private record NestedType624(String name, String description, String lowerName, String lowerDescription, String searchKey) {
    }
}
