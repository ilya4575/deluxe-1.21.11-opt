package client.utils;

import client.modules.Module;
import client.settings.Setting;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class RecoveredType194 {

    public static final float field12764 = 19.6F;

    private static final Map<Module, String[]> field12765 = new IdentityHashMap<>();

    private static final float field12766 = 19.6F;

    private static final float field12767 = 0.001F;

    private static final float field12768 = 12.5F;

    private static final float field12769 = 5.1F;

    private static final float field12770 = 3.5F;

    private static final float field12771 = 0.001F;

    private static final float field12772 = 3.5F;

    private static final float field12773 = 6.0F;

    private static final float field12774 = 0.001F;

    private static final float field12775 = 3.5F;

    private static final float field12776 = 0.35F;

    private static final float field12777 = 19.6F;

    private static final float field12778 = 0.005F;

    private static final float field12779 = 4.5F;

    private static final float field12780 = 4.5F;

    private static final float field12781 = 0.5F;

    private static final float field12782 = 19.6F;

    private static final float field12783 = 16.1F;

    private static final float field12784 = 9.8F;

    private static final float field12785 = 3.0F;

    private static final float field12786 = 0.6F;

    private static final float field12787 = 15.6F;

    private static final float field12788 = 10.5F;

    private static final float field12789 = 6.3F;

    private static final float field12790 = 9.6F;

    private static final String field12791 = "Нажми клавишу";

    private static final float field12792 = 6.3F;

    private static final float field12793 = 5.8F;

    private static final float field12794 = 7.0F;

    private static final String field12795 = "assets/deluxe/textures/gui/clickgui/crown.png";

    private static final float field12796 = 6.3F;

    private static final float field12797 = 7.0F;

    private static final float field12798 = 2.8F;

    private static final float field12799 = 5.4F;

    private static final float field12800 = 7.2F;

    private static final float field12801 = 7.2F;

    private static final float field12802 = 6.7F;

    private static final String field12803 = "assets/deluxe/textures/gui/clickgui/chev.png";

    private static final float field12804 = 2.25F;

    private static final float field12805 = 2.25F;

    private static final float field12806 = 4.5F;

    private static final float field12807 = 180.0F;

    private static final float field12808 = 3.5F;

    private static final float field12809 = 3.5F;

    private static final float field12810 = 7.0F;

    private static final float field12811 = 7.0F;

    private static final float field12812 = 3.32F;

    private static final float field12813 = 0.001F;

    private static final float field12814 = 19.0F;

    private static final float field12815 = 19.0F;

    private static final float field12816 = 6.3F;

    private static final float field12817 = 12.5F;

    private static final float field12818 = 3.5F;

    private static final float field12819 = 10.74F;

    private static final float field12820 = 6.64F;

    private static final float field12821 = 0.5F;

    private static final float field12822 = 4.88F;

    private static final float field12823 = 0.93F;

    private static final float field12824 = 1.86F;

    private static final float field12825 = 0.5F;

    private static final float field12826 = 1.5F;

    private static final float field12827 = 3.0F;

    private static final float field12828 = 5.5F;

    private static final float field12829 = 6.0F;

    private static final String field12830 = "assets/deluxe/textures/gui/clickgui/chev.png";

    private static final float field12831 = 4.0F;

    private static final float field12832 = 0.6F;

    private static final float field12833 = 4.0F;

    private static final float field12834 = 180.0F;

    private static final float field12835 = 2.6F;

    private static final float field12836 = 1.5F;

    private static final float field12837 = 8.0F;

    private static final float field12838 = 6.0F;

    private static final float field12839 = 0.001F;

    private static final float field12840 = 6.0F;

    private static final float field12841 = 3.5F;

    private static final float field12842 = 6.0F;

    private static final float field12843 = 3.5F;

    private static final float field12844 = 6.0F;

    private static final float field12845 = 3.5F;

    private static final float field12846 = 0.001F;

    private static final float field12847 = 3.5F;

    private static final float field12848 = 0.999F;

    private static final float field12849 = 3.0F;

    private static final float field12850 = 6.0F;

    private static final float field12851 = 4.0F;

    public static void operation4236(RecoveredType22 value0, Module module1, float floatValue2, float floatValue3, float floatValue4, float[] floatValue5) {
        operation4242(value0, module1, floatValue2, floatValue3, floatValue4, floatValue5, operation4245(value0, module1, floatValue4));
    }

    private static float operation4237(RecoveredType22 value0_2, RecoveredType108 value1, float floatValue2_2) {
        float floatValue3_6 = value0_2.field1149;
        if (!value1.operation1703()) {
            return operation4244(value0_2, value1, floatValue2_2);
        } else {
            float floatValue4_6 = field12773 * floatValue3_6;
            if (value1.field4186.isEmpty()) {
                return floatValue4_6;
            } else {
                float floatValue5_5 = value0_2.operation825(value1.field4185, value0_2.operation833(value1.field4185, false));
                return floatValue5_5 < field12774 ? floatValue4_6 : floatValue4_6 + floatValue5_5 * (field12775 * floatValue3_6 + operation4244(value0_2, value1, floatValue2_2));
            }
        }
    }

    private RecoveredType194() {
    }

    private static void operation4239(RecoveredType22 value0_3, Module module1_2, float floatValue2_3, float floatValue3_2, float[] floatValue4_2) {
        float floatValue5_6 = value0_3.field1149;
        float floatValue6_4 = value0_3.operation860(operation4248(module1_2)[1], module1_2.isEnabled());
        float floatValue7 = field12819 * floatValue5_6;
        float floatValue8 = field12820 * floatValue5_6;
        RecoveredType94.operation3286(new RecoveredType245(floatValue2_3, floatValue3_2, floatValue7, floatValue8, floatValue8 / 2.0F, floatValue8 / 2.0F, floatValue8 / 2.0F, floatValue8 / 2.0F, RecoveredType94.operation3396(RecoveredType293.operation4911(RecoveredType24.field1257, RecoveredType24.field1259, floatValue6_4))).withSmoothness(field12821));
        float floatValue9 = field12822 * floatValue5_6;
        float floatValue10 = floatValue2_3 + field12823 * floatValue5_6 + floatValue6_4 * (floatValue7 - floatValue9 - field12824 * floatValue5_6);
        RecoveredType94.operation3386(floatValue10 + floatValue9 / 2.0F, floatValue3_2 + floatValue8 / 2.0F, floatValue9 / 2.0F, field12825, RecoveredType94.operation3396(RecoveredType293.operation4911(RecoveredType24.field1258, RecoveredType24.field1243, floatValue6_4)));
        value0_3.operation838(floatValue2_3 - 1.0F * floatValue5_6, floatValue3_2 - field12826 * floatValue5_6, floatValue7 + 2.0F * floatValue5_6, floatValue8 + field12827 * floatValue5_6, floatValue4_2, module1_2::toggle);
    }

    private static float operation4240(RecoveredType22 value0_4, RecoveredType108 value1_2, float floatValue2_4, float floatValue3_3, float floatValue4_3, float floatValue5_2, float[] floatValue6) {
        float floatValue7_2 = value0_4.field1149;
        if (!value1_2.operation1703()) {
            return operation4247(value0_4, value1_2.field4186, floatValue2_4, floatValue3_3, floatValue4_3, floatValue5_2, floatValue6);
        } else {
            float floatValue8_2 = !value1_2.field4186.isEmpty() ? value0_4.operation825(value1_2.field4185, value0_4.operation833(value1_2.field4185, false)) : 0.0F;
            value0_4.operation827(value1_2.field4184, floatValue3_3, floatValue4_3, field12828 * floatValue7_2, RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue2_4), floatValue5_2 - field12829 * floatValue7_2);
            RecoveredType94.operation3395(field12830, floatValue3_3 + floatValue5_2 - field12831 * floatValue7_2, floatValue4_3 + field12832 * floatValue7_2, field12833 * floatValue7_2, 0.0F, floatValue8_2 * field12834, floatValue3_3 + floatValue5_2 - 2.0F * floatValue7_2, floatValue4_3 + field12835 * floatValue7_2, RecoveredType293.operation4911(RecoveredType24.field1250, RecoveredType24.field1251, floatValue2_4));
            value0_4.operation838(floatValue3_3, floatValue4_3 - field12836 * floatValue7_2, floatValue5_2, field12837 * floatValue7_2, floatValue6, () -> value0_4.operation851(value1_2.field4185, false));
            float floatValue9_2 = field12838 * floatValue7_2;
            if (floatValue8_2 > field12839) {
                float floatValue10_2 = operation4244(value0_4, value1_2, floatValue5_2);
                float[] floatValue11 = RecoveredType22.operation835(floatValue6, floatValue3_3, floatValue4_3 + field12840 * floatValue7_2, floatValue5_2, floatValue8_2 * (field12841 * floatValue7_2 + floatValue10_2));
                RecoveredType94.operation3414(value0_4.field1148, floatValue11[0], floatValue11[1], floatValue11[2], floatValue11[3]);
                RecoveredType94.operation3339(floatValue8_2);
                operation4247(value0_4, value1_2.field4186, floatValue2_4, floatValue3_3, floatValue4_3 + field12842 * floatValue7_2 + field12843 * floatValue7_2, floatValue5_2, floatValue11);
                RecoveredType94.operation3415();
                RecoveredType94.operation3311(value0_4.field1148);
                floatValue9_2 = field12844 * floatValue7_2 + floatValue8_2 * (field12845 * floatValue7_2 + floatValue10_2);
            }
            return floatValue9_2;
        }
    }

    public static void operation4242(RecoveredType22 value0_5, Module module1_3, float floatValue2_5, float floatValue3_4, float floatValue4_4, float[] floatValue5_3, float floatValue6_2) {
        float floatValue7_3 = value0_5.field1149;
        String[] text8 = operation4248(module1_3);
        float floatValue9_3 = value0_5.operation860(text8[1], module1_3.isEnabled());
        List list10 = RecoveredType108.operation1704(module1_3);
        boolean flag11 = RecoveredType108.operation1705(list10);
        float floatValue12 = flag11 ? value0_5.operation825(module1_3, module1_3.expanded) : 0.0F;
        for (RecoveredType108 value14 : (Iterable<RecoveredType108>) (Iterable<?>) (list10)) {
            for (Setting set16 : value14.field4186) {
                if (value0_5.field1170 == set16 && (!module1_3.expanded || !set16.operation3280() || value14.operation1703() && !value0_5.operation833(value14.field4185, false))) {
                    value0_5.field1170 = null;
                }
            }
        }
        float floatValue21 = Math.max(floatValue9_3, floatValue12);
        floatValue21 = Math.max(floatValue21, field12776 * value0_5.operation860(text8[2], RecoveredType293.operation4920(value0_5.field1150, value0_5.field1151, floatValue2_5, floatValue3_4, floatValue4_4, field12777 * floatValue7_3) && RecoveredType293.operation4920(value0_5.field1150, value0_5.field1151, floatValue5_3[0], floatValue5_3[1], floatValue5_3[2], floatValue5_3[3])));
        if (floatValue21 > field12778) {
            RecoveredType94.operation3371(floatValue2_5, floatValue3_4, floatValue4_4, floatValue6_2, field12779 * floatValue7_3, RecoveredType293.operation4922(RecoveredType293.operation4911(RecoveredType24.field1248, RecoveredType24.field1247, floatValue9_3), floatValue21));
            RecoveredType94.operation3397(floatValue2_5, floatValue3_4, floatValue4_4, floatValue6_2, field12780 * floatValue7_3, field12781, RecoveredType293.operation4922(RecoveredType24.field1245, floatValue21));
        }
        value0_5.operation831(floatValue2_5, floatValue3_4, floatValue4_4, field12782 * floatValue7_3, floatValue5_3, module1_3::toggle, flag11 ? () -> module1_3.expanded = !module1_3.expanded : null, () -> value0_5.field1167 = value0_5.field1167 == module1_3 ? null : module1_3);
        float floatValue23 = floatValue2_5 + floatValue4_4 - field12783 * floatValue7_3;
        float floatValue24 = floatValue3_4 + field12784 * floatValue7_3;
        if (module1_3.description != null && !module1_3.description.isEmpty() && RecoveredType293.operation4920(value0_5.field1150, value0_5.field1151, floatValue5_3[0], floatValue5_3[1], floatValue5_3[2], floatValue5_3[3])) {
            value0_5.operation852(module1_3.description, floatValue2_5 + field12785 * floatValue7_3, floatValue3_4 + 2.0F * floatValue7_3, floatValue4_4 * field12786, field12787 * floatValue7_3);
        }
        float floatValue25 = (flag11 ? floatValue23 - field12788 * floatValue7_3 : floatValue23 - 2.0F * floatValue7_3) - (floatValue2_5 + field12789 * floatValue7_3) - (module1_3.requiresBeta ? field12790 * floatValue7_3 : 0.0F);
        value0_5.operation827(value0_5.field1167 == module1_3 ? field12791 : module1_3.name, floatValue2_5 + field12792 * floatValue7_3, floatValue3_4 + field12793 * floatValue7_3, field12794 * floatValue7_3, value0_5.field1167 == module1_3 ? RecoveredType24.field1243 : RecoveredType293.operation4911(RecoveredType24.field1249, RecoveredType24.field1243, floatValue9_3), floatValue25);
        if (module1_3.requiresBeta && value0_5.field1167 != module1_3) {
            RecoveredType94.operation3324(field12795, floatValue2_5 + field12796 * floatValue7_3 + Math.min(RecoveredType267.operation4834(RecoveredType95.field9917, module1_3.name, field12797 * floatValue7_3), floatValue25) + field12798 * floatValue7_3, floatValue3_4 + field12799 * floatValue7_3, field12800 * floatValue7_3, field12801 * floatValue7_3, 0.0F, -14006);
        }
        if (flag11) {
            float floatValue17 = floatValue23 - field12802 * floatValue7_3;
            RecoveredType94.operation3395(field12803, floatValue17 - field12804 * floatValue7_3, floatValue24 - field12805 * floatValue7_3, field12806 * floatValue7_3, 0.0F, floatValue12 * field12807, floatValue17, floatValue24, RecoveredType293.operation4911(RecoveredType24.field1250, RecoveredType24.field1251, Math.max(floatValue9_3, floatValue12)));
            value0_5.operation838(floatValue17 - field12808 * floatValue7_3, floatValue24 - field12809 * floatValue7_3, field12810 * floatValue7_3, field12811 * floatValue7_3, floatValue5_3, () -> module1_3.expanded = !module1_3.expanded);
        }
        operation4239(value0_5, module1_3, floatValue23, floatValue24 - field12812 * floatValue7_3, floatValue5_3);
        if (floatValue12 > field12813) {
            float floatValue26 = floatValue3_4 + field12814 * floatValue7_3;
            float[] floatValue18 = RecoveredType22.operation835(floatValue5_3, floatValue2_5, floatValue26, floatValue4_4, floatValue6_2 - field12815 * floatValue7_3);
            RecoveredType94.operation3414(value0_5.field1148, floatValue18[0], floatValue18[1], floatValue18[2], floatValue18[3]);
            RecoveredType94.operation3339(floatValue12);
            float floatValue19 = floatValue26;
            for (int index20 = 0; index20 < list10.size(); index20++) {
                floatValue19 += operation4240(value0_5, (RecoveredType108) list10.get(index20), floatValue9_3, floatValue2_5 + field12816 * floatValue7_3, floatValue19, floatValue4_4 - field12817 * floatValue7_3, floatValue18);
                if (index20 < list10.size() - 1) {
                    floatValue19 += field12818 * floatValue7_3;
                }
            }
            RecoveredType94.operation3415();
            RecoveredType94.operation3311(value0_5.field1148);
        }
    }

    private static float operation4243(RecoveredType22 value0_6, List<RecoveredType108> list1, float floatValue2_6) {
        float floatValue3_7 = value0_6.field1149;
        float floatValue4_7 = 0.0F;
        for (int index5 = 0; index5 < list1.size(); index5++) {
            floatValue4_7 += operation4237(value0_6, (RecoveredType108) list1.get(index5), floatValue2_6);
            if (index5 < list1.size() - 1) {
                floatValue4_7 += field12770 * floatValue3_7;
            }
        }
        return floatValue4_7;
    }

    private static float operation4244(RecoveredType22 value0_7, RecoveredType108 value1_3, float floatValue2_7) {
        float floatValue3_8 = value0_7.field1149;
        float floatValue4_8 = 0.0F;
        boolean flag5 = true;
        for (Setting set7 : value1_3.field4186) {
            float floatValue8_3 = value0_7.operation825(set7, set7.operation3280());
            if (!(floatValue8_3 < field12771)) {
                if (!flag5) {
                    floatValue4_8 += field12772 * floatValue3_8 * floatValue8_3;
                }
                floatValue4_8 += RecoveredType147.operation3814(value0_7, set7, floatValue2_7) * floatValue8_3;
                flag5 = false;
            }
        }
        return floatValue4_8;
    }

    public static float operation4245(RecoveredType22 value0_8, Module module1_4, float floatValue2_8) {
        float floatValue3_9 = value0_8.field1149;
        float floatValue4_9 = field12766 * floatValue3_9;
        if (!RecoveredType108.operation1705(RecoveredType108.operation1704(module1_4))) {
            return floatValue4_9;
        } else {
            float floatValue5_7 = value0_8.operation825(module1_4, module1_4.expanded);
            return floatValue5_7 < field12767 ? floatValue4_9 : floatValue4_9 + floatValue5_7 * (operation4243(value0_8, RecoveredType108.operation1704(module1_4), floatValue2_8 - field12768 * floatValue3_9) + field12769 * floatValue3_9);
        }
    }

    private static float operation4247(RecoveredType22 value0_9, List<Setting<?>> list1_2, float floatValue2_9, float floatValue3_5, float floatValue4_5, float floatValue5_4, float[] floatValue6_3) {
        float floatValue7_4 = value0_9.field1149;
        float floatValue8_4 = floatValue4_5;
        boolean flag9 = true;
        for (Setting set11 : list1_2) {
            float floatValue12_2 = value0_9.operation825(set11, set11.operation3280());
            if (!(floatValue12_2 < field12846)) {
                if (!flag9) {
                    floatValue8_4 += field12847 * floatValue7_4 * floatValue12_2;
                }
                flag9 = false;
                if (floatValue12_2 > field12848) {
                    floatValue8_4 += RecoveredType147.operation3816(value0_9, set11, floatValue2_9, floatValue3_5, floatValue8_4, floatValue5_4, floatValue6_3);
                } else {
                    float floatValue13 = RecoveredType147.operation3814(value0_9, set11, floatValue5_4);
                    float[] floatValue14 = RecoveredType22.operation835(floatValue6_3, floatValue3_5 - field12849 * floatValue7_4, floatValue8_4, floatValue5_4 + field12850 * floatValue7_4, floatValue13 * floatValue12_2);
                    RecoveredType94.operation3414(value0_9.field1148, floatValue14[0], floatValue14[1], floatValue14[2], floatValue14[3]);
                    RecoveredType94.operation3339(floatValue12_2);
                    RecoveredType147.operation3816(value0_9, set11, floatValue2_9, floatValue3_5, floatValue8_4 - (1.0F - floatValue12_2) * field12851 * floatValue7_4, floatValue5_4, floatValue14);
                    RecoveredType94.operation3415();
                    RecoveredType94.operation3311(value0_9.field1148);
                    floatValue8_4 += floatValue13 * floatValue12_2;
                }
            }
        }
        return floatValue8_4 - floatValue4_5;
    }

    private static String[] operation4248(Module module0) {
        String[] text1 = field12765.get(module0);
        if (text1 == null || text1[0] != module0.name) {
            text1 = new String[] { module0.name, "tgl:" + module0.name, "row:" + module0.name };
            field12765.put(module0, text1);
        }
        return text1;
    }
}
