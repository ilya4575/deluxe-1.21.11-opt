package client.utils;

import client.settings.KeybindSetting;
import client.settings.Setting;

public final class RecoveredType151 implements RecoveredType159 {

    private static final float field4719 = 7.0F;

    private static final String field4720 = "Нажми клавишу";

    private static final String field4721 = "—";

    private static final float field4722 = 6.0F;

    private static final float field4723 = 6.6F;

    private static final float field4724 = 6.0F;

    private static final float field4725 = 4.0F;

    private static final float field4726 = 0.5F;

    private static final float field4727 = 8.0F;

    private static final String field4728 = "Нажми клавишу";

    private static final float field4729 = 6.0F;

    private static final float field4730 = 6.0F;

    private static final String field4731 = "assets/deluxe/textures/gui/clickgui/bindkey.png";

    private static final float field4732 = 6.6F;

    private static final float field4733 = 0.4F;

    private static final float field4734 = 5.1F;

    private static final float field4735 = 5.1F;

    private static final float field4736 = 6.0F;

    private static final float field4737 = 6.0F;

    private static final String field4738 = "—";

    private static final float field4739 = 6.0F;

    private static final String field4740 = "—";

    private static final float field4741 = 6.0F;

    private static final float field4742 = 1.5F;

    private static final float field4743 = 9.0F;

    private static final float field4744 = 7.0F;

    @Override
    public float operation1062(RecoveredType22 value1, Setting<?> set2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float[] floatValue7) {
        KeybindSetting value8 = (KeybindSetting) set2;
        float floatValue9 = value1.field1149;
        String text10 = value1.field1166 == value8 ? field4720 : (value8.operation1984() ? value8.operation1981() : field4721);
        float floatValue11 = RecoveredType267.operation4834(RecoveredType95.field9917, text10, field4722 * floatValue9) + (value1.field1166 == value8 ? field4723 * floatValue9 : 0.0F);
        value1.operation827(value8.name, floatValue4, floatValue5, field4724 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1252, RecoveredType24.field1253, floatValue3), floatValue6 - floatValue11 - field4725 * floatValue9);
        value1.operation852(value8.description, floatValue4, floatValue5 - 1.0F * floatValue9, floatValue6 * field4726, field4727 * floatValue9);
        if (value1.field1166 == value8) {
            String text13 = field4728;
            float floatValue12 = RecoveredType267.operation4834(RecoveredType95.field9917, text13, field4729 * floatValue9);
            RecoveredType267.operation4839(RecoveredType95.field9917, text13, floatValue4 + floatValue6 - floatValue12, floatValue5, field4730 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue3));
            RecoveredType94.operation3324(field4731, floatValue4 + floatValue6 - floatValue12 - field4732 * floatValue9, floatValue5 + field4733 * floatValue9, field4734 * floatValue9, field4735 * floatValue9, 0.0F, RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue3));
        } else if (value8.operation1984()) {
            float floatValue14 = RecoveredType267.operation4834(RecoveredType95.field9917, value8.operation1981(), field4736 * floatValue9);
            RecoveredType267.operation4839(RecoveredType95.field9917, value8.operation1981(), floatValue4 + floatValue6 - floatValue14, floatValue5, field4737 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1254, RecoveredType24.field1243, floatValue3));
        } else {
            float floatValue15 = RecoveredType267.operation4834(RecoveredType95.field9917, field4738, field4739 * floatValue9);
            RecoveredType267.operation4839(RecoveredType95.field9917, field4740, floatValue4 + floatValue6 - floatValue15, floatValue5, field4741 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1255, RecoveredType24.field1256, floatValue3));
        }
        value1.operation859(floatValue4 + floatValue6 / 2.0F, floatValue5 - field4742 * floatValue9, floatValue6 / 2.0F, field4743 * floatValue9, floatValue7, () -> value1.field1166 = value8, () -> value8.operation1980(-1));
        return field4744 * floatValue9;
    }

    @Override
    public boolean operation1063(Setting<?> set1) {
        return set1 instanceof KeybindSetting;
    }

    @Override
    public float operation1061(RecoveredType22 value1_2, Setting<?> set2_2, float floatValue3_2) {
        return field4719 * value1_2.field1149;
    }
}
