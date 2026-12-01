package client.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map.Entry;

final class RecoveredType346 {

    final int field17752;

    final String field17753;

    final int field17754;

    final float field17755;

    final float field17756;

    final float field17757;

    final float field17758;

    final float field17759;

    final float field17760;

    final float field17761;

    final RecoveredType281 field17762;

    final Map<String, RecoveredType346.NestedType630> field17763;

    final Map<String, float[]> field17764 = new HashMap<>();

    private final Map<String, RecoveredType38> field17765 = new HashMap<>();

    private final String[] field17766 = new String[16];

    private final boolean[] field17767 = new boolean[16];

    int field17768;

    private static final String TEXT_ELYTRA = "elytra";

    private static final String TEXT_FLYING = "flying";

    private static final String TEXT_FLY = "fly";

    private static final String TEXT_MOVING = "moving";

    private static final String TEXT_WATER = "water";

    private static final String TEXT_SWIMMING = "swimming";

    private static final String TEXT_SWIM = "swim";

    private static final String TEXT_IDLE = "idle";

    private static final String TEXT_WATER_2 = "water";

    private static final String TEXT_MAIN = "main";

    private static final String TEXT_WATER_3 = "water";

    private static final String TEXT_MOVING_2 = "moving";

    private static final String TEXT_SNEAK = "sneak";

    private static final String TEXT_IDLE_2 = "idle";

    private static final String TEXT_SNEAK_2 = "sneak";

    private static final String TEXT_MAIN_2 = "main";

    private static final String TEXT_SNEAK_3 = "sneak";

    private static final String TEXT_SNEAK_4 = "sneak";

    private static final String TEXT_CROUCH = "crouch";

    private static final String TEXT_WALKING = "walking";

    private static final String TEXT_WALK = "walk";

    private static final String TEXT_MOVING_3 = "moving";

    private static final String TEXT_MOVE = "move";

    private static final String TEXT_RUN = "run";

    private static final String TEXT_WATER_4 = "water";

    private static final String TEXT_SNEAK_5 = "sneak";

    private static final String TEXT_IDLE_3 = "idle";

    private static final String TEXT_WATER_5 = "water";

    private static final String TEXT_SNEAK_6 = "sneak";

    private static final String TEXT_MAIN_3 = "main";

    private static final String TEXT_WATER_6 = "water";

    private static final String TEXT_SNEAK_7 = "sneak";

    private static final String TEXT_GUI = "gui";

    private static final String TEXT_PREVIEW = "preview";

    private static String operation5104(String text0) {
        return text0.toLowerCase(Locale.ROOT);
    }

    String operation5105(boolean flag1, boolean flag2, boolean flag3, boolean flag4) {
        if (this.field17763.isEmpty()) {
            return null;
        } else {
            if (flag1) {
                String text5 = this.operation5107(TEXT_ELYTRA, TEXT_FLYING, TEXT_FLY);
                if (text5 != null) {
                    return text5;
                }
            }
            if (flag2) {
                if (flag4) {
                    String text10 = this.operation5108(TEXT_MOVING, TEXT_WATER);
                    if (text10 != null) {
                        return text10;
                    }
                }
                String text11 = this.operation5107(TEXT_SWIMMING, TEXT_SWIM);
                if (text11 != null) {
                    return text11;
                }
                text11 = this.operation5108(TEXT_IDLE, TEXT_WATER_2);
                if (text11 != null) {
                    return text11;
                }
                text11 = this.operation5108(TEXT_MAIN, TEXT_WATER_3);
                if (text11 != null) {
                    return text11;
                }
            }
            if (flag3) {
                if (flag4) {
                    String text14 = this.operation5108(TEXT_MOVING_2, TEXT_SNEAK);
                    if (text14 != null) {
                        return text14;
                    }
                }
                String text15 = this.operation5108(TEXT_IDLE_2, TEXT_SNEAK_2);
                if (text15 != null) {
                    return text15;
                }
                text15 = this.operation5108(TEXT_MAIN_2, TEXT_SNEAK_3);
                if (text15 != null) {
                    return text15;
                }
                text15 = this.operation5107(TEXT_SNEAK_4, TEXT_CROUCH);
                if (text15 != null) {
                    return text15;
                }
            }
            if (flag4) {
                String text18 = this.operation5107(TEXT_WALKING, TEXT_WALK, TEXT_MOVING_3, TEXT_MOVE, TEXT_RUN);
                if (text18 != null && !operation5104(text18).contains(TEXT_WATER_4) && !operation5104(text18).contains(TEXT_SNEAK_5)) {
                    return text18;
                }
            }
            String text19 = this.operation5111(TEXT_IDLE_3);
            if (text19 != null && !operation5104(text19).contains(TEXT_WATER_5) && !operation5104(text19).contains(TEXT_SNEAK_6)) {
                return text19;
            } else {
                String text6 = this.operation5111(TEXT_MAIN_3);
                if (text6 != null && !operation5104(text6).contains(TEXT_WATER_6) && !operation5104(text6).contains(TEXT_SNEAK_7)) {
                    return text6;
                } else {
                    for (String text8 : this.field17763.keySet()) {
                        String text9 = operation5104(text8);
                        if (!text9.contains(TEXT_GUI) && !text9.contains(TEXT_PREVIEW)) {
                            return text8;
                        }
                    }
                    return this.field17763.keySet().iterator().next();
                }
            }
        }
    }

    String operation5106(boolean flag1_2, boolean flag2_2, boolean flag3_2, boolean flag4_2) {
        int intValue5 = (flag1_2 ? 1 : 0) | (flag2_2 ? 2 : 0) | (flag3_2 ? 4 : 0) | (flag4_2 ? 8 : 0);
        if (!this.field17767[intValue5]) {
            this.field17766[intValue5] = this.operation5105(flag1_2, flag2_2, flag3_2, flag4_2);
            this.field17767[intValue5] = true;
        }
        return this.field17766[intValue5];
    }

    private String operation5107(String... text1) {
        for (String text3 : this.field17763.keySet()) {
            String text4 = operation5104(text3);
            for (String text8_2 : text1) {
                if (text4.contains(text8_2)) {
                    return text3;
                }
            }
        }
        return null;
    }

    private String operation5108(String... text1_2) {
        for (String text3_2 : this.field17763.keySet()) {
            String text4_2 = operation5104(text3_2);
            boolean flag5 = true;
            for (String text9_2 : text1_2) {
                flag5 &= text4_2.contains(text9_2);
            }
            if (flag5) {
                return text3_2;
            }
        }
        return null;
    }

    private void operation5109(RecoveredType38 value1) {
        this.field17764.put(value1.field1559, new float[] { value1.getField1564(), value1.getField1565(), value1.getField1566(), value1.getField1567(), value1.getField1568(), value1.getField1569(), value1.getField1570(), value1.getField1571(), value1.getField1572() });
        this.field17765.putIfAbsent(value1.field1559, value1);
        this.field17768 = this.field17768 + value1.field1558.size();
        for (RecoveredType38 value3_2 : value1.field1557) {
            this.operation5109(value3_2);
        }
    }

    RecoveredType38 operation5110(String text1_3) {
        return this.field17765.get(text1_3);
    }

    private String operation5111(String text1_4) {
        for (String text3_3 : this.field17763.keySet()) {
            if (operation5104(text3_3).equals(text1_4)) {
                return text3_3;
            }
        }
        return this.operation5107(text1_4);
    }

    void operation5112() {
        for (RecoveredType38 value2_2 : this.field17762.field7591) {
            this.operation5113(value2_2);
        }
    }

    RecoveredType346(int intValue1, String text2, int intValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, RecoveredType281 value11, Map<String, RecoveredType346.NestedType630> map12) {
        this.field17752 = intValue1;
        this.field17753 = text2;
        this.field17754 = intValue3;
        this.field17755 = floatValue4;
        this.field17756 = floatValue5;
        this.field17757 = floatValue6;
        this.field17758 = floatValue7;
        this.field17759 = floatValue8;
        this.field17760 = floatValue9;
        this.field17761 = floatValue10;
        this.field17762 = value11;
        this.field17763 = map12;
        for (RecoveredType38 value14 : value11.field7591) {
            this.operation5109(value14);
        }
    }

    private void operation5113(RecoveredType38 value1_2) {
        float[] floatValue2_3 = this.field17764.get(value1_2.field1559);
        if (floatValue2_3 != null) {
            value1_2.setField1564(floatValue2_3[0]);
            value1_2.setField1565(floatValue2_3[1]);
            value1_2.setField1566(floatValue2_3[2]);
            value1_2.setField1567(floatValue2_3[3]);
            value1_2.setField1568(floatValue2_3[4]);
            value1_2.setField1569(floatValue2_3[5]);
            value1_2.setField1570(floatValue2_3[6]);
            value1_2.setField1571(floatValue2_3[7]);
            value1_2.setField1572(floatValue2_3[8]);
        }
        for (RecoveredType38 value4 : value1_2.field1557) {
            this.operation5113(value4);
        }
    }

    static final class NestedType629 {

        final RecoveredType346.NestedType631 field17774;

        final RecoveredType346.NestedType631 field17775;

        final RecoveredType346.NestedType631 field17776;

        NestedType629(RecoveredType346.NestedType631 value1_3, RecoveredType346.NestedType631 value2, RecoveredType346.NestedType631 value3) {
            this.field17774 = value1_3;
            this.field17775 = value2;
            this.field17776 = value3;
        }
    }

    static final class NestedType630 {

        final String field17769;

        final boolean field17770;

        final float field17771;

        final Map<String, RecoveredType346.NestedType629> field17772;

        private static final float field17773 = 0.001F;

        NestedType630(String text1_5, boolean flag2_3, float floatValue3, Map<String, RecoveredType346.NestedType629> map4) {
            this.field17769 = text1_5;
            this.field17770 = flag2_3;
            this.field17771 = Math.max(field17773, floatValue3);
            this.field17772 = map4;
        }
    }

    static final class NestedType631 {

        final NavigableMap<Float, float[]> field17777 = new TreeMap<>();

        float[] field17778;

        private float[] field17779;

        private float[][] field17780;

        boolean operation5114() {
            return this.field17778 == null && this.field17777.isEmpty();
        }

        float[] operation5115(float floatValue1, float[] floatValue2) {
            return this.operation5116(floatValue1, floatValue2, new float[3]);
        }

        float[] operation5116(float floatValue1_2, float[] floatValue2_2, float[] floatValue3_2) {
            if (this.field17778 != null) {
                return this.field17778;
            } else if (this.field17777.isEmpty()) {
                return floatValue2_2;
            } else if (this.field17777.size() == 1) {
                return this.field17777.firstEntry().getValue();
            } else {
                if (this.field17779 == null || this.field17779.length != this.field17777.size()) {
                    float[] floatValue4_2 = new float[this.field17777.size()];
                    float[][] floatValue5_2 = new float[this.field17777.size()][];
                    int intValue6 = 0;
                    for (Entry entry8 : this.field17777.entrySet()) {
                        floatValue4_2[intValue6] = (Float) entry8.getKey();
                        floatValue5_2[intValue6++] = (float[]) entry8.getValue();
                    }
                    this.field17780 = floatValue5_2;
                    this.field17779 = floatValue4_2;
                }
                float[] floatValue11 = this.field17779;
                int intValue12 = floatValue11.length;
                if (floatValue1_2 <= floatValue11[0]) {
                    return this.field17780[0];
                } else if (floatValue1_2 >= floatValue11[intValue12 - 1]) {
                    return this.field17780[intValue12 - 1];
                } else {
                    int intValue13 = 0;
                    int intValue14 = intValue12 - 1;
                    while (intValue14 - intValue13 > 1) {
                        int intValue15 = intValue13 + intValue14 >>> 1;
                        if (floatValue11[intValue15] <= floatValue1_2) {
                            intValue13 = intValue15;
                        } else {
                            intValue14 = intValue15;
                        }
                    }
                    if (floatValue11[intValue13] == floatValue1_2) {
                        return this.field17780[intValue13];
                    } else {
                        float floatValue16 = (floatValue1_2 - floatValue11[intValue13]) / (floatValue11[intValue14] - floatValue11[intValue13]);
                        floatValue16 = Math.max(0.0F, Math.min(1.0F, floatValue16));
                        float[] floatValue9_2 = this.field17780[intValue13];
                        float[] floatValue10_2 = this.field17780[intValue14];
                        floatValue3_2[0] = floatValue9_2[0] + floatValue16 * (floatValue10_2[0] - floatValue9_2[0]);
                        floatValue3_2[1] = floatValue9_2[1] + floatValue16 * (floatValue10_2[1] - floatValue9_2[1]);
                        floatValue3_2[2] = floatValue9_2[2] + floatValue16 * (floatValue10_2[2] - floatValue9_2[2]);
                        return floatValue3_2;
                    }
                }
            }
        }
    }
}
