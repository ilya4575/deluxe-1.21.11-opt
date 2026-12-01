package client.utils;

import client.modules.render.Interface;
import client.settings.Setting;
import java.util.ArrayList;

public final class RecoveredType76 {

    private static final RecoveredType220 field3643 = new RecoveredType220(RecoveredType76.field3687);

    private static final RecoveredType22 field3644 = new RecoveredType22();

    private static String field3645;

    private static boolean field3646;

    private static float field3647;

    private static float field3648;

    private static float field3649 = RecoveredType76.field3688;

    private static boolean field3650;

    private static float field3651;

    private static float field3652;

    private static String field3653;

    private static float field3654;

    private static float field3655;

    private static final double field3656 = 0.05;

    private static final float field3657 = 5.0F;

    private static final float field3658 = 5.0F;

    private static final float field3659 = 103.3F;

    private static final float field3660 = 5.0F;

    private static final float field3661 = 5.0F;

    private static final float field3662 = 5.0F;

    private static final float field3663 = 5.0F;

    private static final double field3664 = 0.01;

    private static final float field3665 = 103.3F;

    private static final String TEXT_WATERMARK = "watermark";

    private static final String TEXT_POTIONS = "potions";

    private static final String TEXT_TARGET = "target";

    private static final float field3666 = 0.01F;

    private static final float field3667 = 5.0F;

    private static final float field3668 = 5.0F;

    private static final float field3669 = 103.3F;

    private static final float field3670 = 5.0F;

    private static final float field3671 = 5.0F;

    private static final float field3672 = 5.0F;

    private static final float field3673 = 5.0F;

    private static final float field3674 = 90.8F;

    private static final float field3675 = 3.5F;

    private static final float field3676 = 5.1F;

    private static final float field3677 = 5.1F;

    private static final float field3678 = 51.65F;

    private static final float field3679 = 0.96F;

    private static final float field3680 = 0.04F;

    private static final float field3681 = 103.3F;

    private static final float field3682 = 4.5F;

    private static final float field3683 = 5.1F;

    private static final float field3684 = 6.3F;

    private static final float field3685 = 90.8F;

    private static final float field3686 = 3.5F;

    private static final long field3687 = 180L;

    private static final float field3688 = 60.0F;

    public static void operation1482() {
        field3646 = false;
        field3650 = false;
        field3653 = null;
        field3644.field1170 = null;
    }

    public static void operation1483() {
        field3650 = false;
    }

    private static void operation1484(String text0, float floatValue1, float floatValue2) {
        field3653 = null;
        field3645 = text0;
        field3646 = true;
        field3644.field1170 = null;
        field3647 = Math.max(field3657, Math.min(Math.max(field3658, RecoveredType57.getField3111() - field3659 - field3660), floatValue1 + 2.0F));
        field3648 = Math.max(field3661, Math.min(Math.max(field3662, RecoveredType57.getField3112() - field3649 - field3663), floatValue2 + 2.0F));
    }

    static void operation1485(float floatValue0, float floatValue1_2, boolean flag2) {
        field3643.operation4384(field3646 && flag2 && field3645 != null ? 1.0 : 0.0);
        float floatValue3 = (float) field3643.operation4387();
        if (field3645 != null && !(floatValue3 < field3666)) {
            if (field3650) {
                field3647 = Math.max(field3667, Math.min(Math.max(field3668, RecoveredType57.getField3111() - field3669 - field3670), floatValue0 - field3651));
                field3648 = Math.max(field3671, Math.min(Math.max(field3672, RecoveredType57.getField3112() - field3649 - field3673), floatValue1_2 - field3652));
            }
            ArrayList list4 = operation1486(field3645);
            float floatValue5 = 0.0F;
            for (int index6 = 0; index6 < list4.size(); index6++) {
                floatValue5 += RecoveredType147.operation3814(field3644, (Setting<?>) list4.get(index6), field3674) + (index6 < list4.size() - 1 ? field3675 : 0.0F);
            }
            float floatValue10 = field3676 + floatValue5 + field3677;
            field3649 = floatValue10;
            field3644.operation841(RecoveredType44.getField2083(), 1.0F, floatValue0, floatValue1_2);
            RecoveredType44.operation1129(field3647 + field3678, field3648 + floatValue10 / 2.0F, field3679 + field3680 * floatValue3);
            RecoveredType243.operation2437(field3647, field3648, field3681, floatValue10, floatValue3, field3682, RecoveredType292.NestedType603.LOW);
            RecoveredType94.operation3339(floatValue3);
            float floatValue7 = field3648 + field3683;
            for (Setting set9 : (Iterable<Setting>) (Iterable<?>) (list4)) {
                floatValue7 += RecoveredType147.operation3816(field3644, set9, 1.0F, field3647 + field3684, floatValue7, field3685, null) + field3686;
            }
            field3644.operation830();
            RecoveredType94.operation3415();
            RecoveredType44.operation1134();
        } else {
            if (!field3646) {
                field3645 = null;
                if (field3653 != null && flag2) {
                    operation1484(field3653, field3654, field3655);
                }
            }
        }
    }

    private static ArrayList<Setting<?>> operation1486(String text0_2) {
        ArrayList list1 = new ArrayList();
        if (TEXT_WATERMARK.equals(text0_2)) {
            list1.add(Interface.getInstance().field11096);
            list1.add(Interface.getInstance().field11097);
        }
        if (TEXT_POTIONS.equals(text0_2)) {
            list1.add(Interface.getInstance().field11099);
        }
        if (TEXT_TARGET.equals(text0_2)) {
            list1.add(Interface.getInstance().field11100);
        }
        return list1;
    }

    private RecoveredType76() {
    }

    public static void operation1487(String text0_3, float floatValue1_3, float floatValue2_2) {
        if (field3645 != null && field3646 && field3643.operation4387() > field3656) {
            field3653 = text0_3;
            field3654 = floatValue1_3;
            field3655 = floatValue2_2;
            field3646 = false;
        } else {
            operation1484(text0_3, floatValue1_3, floatValue2_2);
        }
    }

    public static boolean operation1488(double doubleValue0, double doubleValue2, int intValue4) {
        float[] floatValue5_2 = RecoveredType57.operation1279(doubleValue0, doubleValue2);
        float floatValue6 = floatValue5_2[0];
        float floatValue7_2 = floatValue5_2[1];
        boolean flag8 = field3645 != null && field3646 && floatValue6 >= field3647 && floatValue6 <= field3647 + field3665 && floatValue7_2 >= field3648 && floatValue7_2 <= field3648 + field3649;
        if (intValue4 == 1) {
            if (flag8) {
                for (int index13 = field3644.field1160.size() - 1; index13 >= 0; index13--) {
                    RecoveredType22.NestedType459 value15 = field3644.field1160.get(index13);
                    if (value15.rightAction() != null && RecoveredType293.operation4920(floatValue6, floatValue7_2, value15.field1239(), value15.field1240(), value15.field1241(), value15.field1242())) {
                        value15.rightAction().run();
                        return true;
                    }
                }
                operation1482();
                return true;
            } else {
                String text12 = RecoveredType57.operation1301(floatValue6, floatValue7_2);
                if (text12 != null && !operation1486(text12).isEmpty()) {
                    operation1487(text12, floatValue6, floatValue7_2);
                    return true;
                } else if (field3645 != null && field3646) {
                    operation1482();
                    return true;
                } else {
                    return false;
                }
            }
        } else if (intValue4 == 0 && field3645 != null && field3646) {
            if (field3644.field1170 != null) {
                for (int index11 = field3644.field1160.size() - 1; index11 >= 0; index11--) {
                    RecoveredType22.NestedType459 value14 = field3644.field1160.get(index11);
                    if (RecoveredType293.operation4920(floatValue6, floatValue7_2, value14.field1239(), value14.field1240(), value14.field1241(), value14.field1242())) {
                        value14.action().run();
                        return true;
                    }
                }
                return true;
            } else if (!flag8) {
                operation1482();
                return false;
            } else {
                for (int index9 = field3644.field1160.size() - 1; index9 >= 0; index9--) {
                    RecoveredType22.NestedType459 value10 = field3644.field1160.get(index9);
                    if (RecoveredType293.operation4920(floatValue6, floatValue7_2, value10.field1239(), value10.field1240(), value10.field1241(), value10.field1242())) {
                        value10.action().run();
                        return true;
                    }
                }
                field3650 = true;
                field3651 = floatValue6 - field3647;
                field3652 = floatValue7_2 - field3648;
                return true;
            }
        } else {
            return false;
        }
    }

    public static boolean operation1489() {
        return field3645 != null && field3643.operation4387() > field3664;
    }
}
