package client.utils;

import client.modules.Module;
import client.settings.SeparatorSetting;
import client.settings.Setting;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class RecoveredType108 {

    public final String field4184;

    public final Object field4185;

    public final List<Setting<?>> field4186;

    private static final Map<Module, RecoveredType108.NestedType500> field4187 = new IdentityHashMap<>();

    private RecoveredType108(String text1, Object value2, List<Setting<?>> list3) {
        this.field4184 = text1;
        this.field4185 = value2;
        this.field4186 = list3;
    }

    public static List<RecoveredType108> operation1702(Module module0) {
        ArrayList list1 = new ArrayList();
        String text2 = null;
        Object value3 = module0;
        ArrayList list4 = new ArrayList();
        for (Setting set6 : module0.getSettings()) {
            if (set6 instanceof SeparatorSetting value7) {
                if (!list4.isEmpty() || text2 != null) {
                    list1.add(new RecoveredType108(text2, value3, list4));
                }
                text2 = value7.name;
                value3 = value7;
                list4 = new ArrayList();
            } else {
                list4.add(set6);
            }
        }
        if (!list4.isEmpty() || text2 != null) {
            list1.add(new RecoveredType108(text2, value3, list4));
        }
        return list1;
    }

    public boolean operation1703() {
        return this.field4184 != null;
    }

    public static List<RecoveredType108> operation1704(Module module0_2) {
        ArrayList list1_2 = module0_2.getSettings();
        RecoveredType108.NestedType500 value2_2 = field4187.get(module0_2);
        int intValue3 = list1_2.size();
        Setting set4 = intValue3 == 0 ? null : (Setting) list1_2.get(intValue3 - 1);
        if (value2_2 == null || value2_2.size != intValue3 || value2_2.last != set4) {
            value2_2 = new RecoveredType108.NestedType500(List.copyOf(operation1702(module0_2)), intValue3, set4);
            field4187.put(module0_2, value2_2);
        }
        return value2_2.sections;
    }

    public static boolean operation1705(List<RecoveredType108> list0) {
        for (RecoveredType108 value2_3 : list0) {
            for (Setting set4_2 : value2_3.field4186) {
                if (set4_2.operation3280()) {
                    return true;
                }
            }
        }
        return false;
    }

    private record NestedType500(List<RecoveredType108> sections, int size, Setting<?> last) {
    }
}
