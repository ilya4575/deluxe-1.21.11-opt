package client.utils;

import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

public final class RecoveredType3 {

    private static final float field239 = 6.0F;

    private static final float field240 = 8.93F;

    private static final float field241 = 10.74F;

    private static final float field242 = 5.3F;

    private static final float field243 = 4.0F;

    private static final float field244 = 5.3F;

    private static final float field245 = 52.4F;

    private static final float field246 = 110.0F;

    private static final float field247 = 6.6F;

    private static final float field248 = 2.2F;

    private static final float field249 = 4.0F;

    private static final float field250 = 5.0F;

    private static final float field251 = 3.3F;

    private static final float field252 = -100000.0F;

    private static final float field253 = -100000.0F;

    private static final float field254 = 200000.0F;

    private static final float field255 = 200000.0F;

    private static final float field256 = 0.4F;

    private static final float field257 = 0.4F;

    private static final float field258 = 0.8F;

    private static final float field259 = 0.8F;

    private static final float field260 = 4.1F;

    private static final float field261 = 15.0F;

    private static final float field262 = 4.5F;

    private static final float field263 = 4.5F;

    private static final float field264 = 0.5F;

    private static final float field265 = 4.3F;

    private static final float field266 = 5.3F;

    private static final float field267 = 6.0F;

    private static final float field268 = 5.3F;

    private static final float field269 = 4.0F;

    private static final float field270 = 5.3F;

    private static final float field271 = 5.3F;

    private static final float field272 = 0.2F;

    private static final float field273 = 1.2F;

    private static final float field274 = 6.0F;

    private static final float field275 = 2.4F;

    private static final float field276 = 1.1F;

    private static final float field277 = 0.55F;

    private static final float field278 = 0.32F;

    public static void operation546(RecoveredType22 value0, float floatValue1, float floatValue2, List<String> list3, IntPredicate value4, IntConsumer value5, boolean flag6, float floatValue7, boolean flag8) {
        value0.field1173.add(() -> {
            float floatValue9 = value0.field1149;
            float floatValue10 = 0.0F;
            for (String text12 : list3) {
                floatValue10 = Math.max(floatValue10, RecoveredType267.operation4834(RecoveredType95.field9917, text12, field239 * floatValue9));
            }
            float floatValue27 = field240 * floatValue9;
            float floatValue28 = field241 * floatValue9;
            float floatValue13 = RecoveredType22.operation855(floatValue10 + field242 * floatValue9 + field243 * floatValue9 + floatValue28 + field244 * floatValue9, field245 * floatValue9, field246 * floatValue9);
            float floatValue14 = Math.min(list3.size(), 10) * floatValue27;
            float floatValue15 = field247 * floatValue9 + floatValue14;
            float floatValue16 = floatValue1 - floatValue13 - field248 * floatValue9;
            float floatValue17 = Math.max(field249 * floatValue9, floatValue2 - floatValue15 - 1.0F * floatValue9) + (1.0F - floatValue7) * field250 * floatValue9;
            float floatValue18 = floatValue17 + field251 * floatValue9;
            float floatValue19 = Math.max(0.0F, list3.size() * floatValue27 - floatValue14);
            float floatValue20 = RecoveredType22.operation855(value0.field1175.getOrDefault(list3, 0.0F), 0.0F, floatValue19);
            value0.field1175.put(list3, floatValue20);
            float floatValue21 = value0.operation849("popupScroll:" + System.identityHashCode(list3), floatValue20);
            if (flag8) {
                value0.operation838(field252, field253, field254, field255, null, () -> value0.field1170 = null);
                value0.field1176 = list3;
                value0.field1177 = new float[] { floatValue16, floatValue17, floatValue13, floatValue15 };
                value0.field1178 = floatValue19;
            }
            RecoveredType94.operation3339(floatValue7);
            RecoveredType94.operation3405(floatValue16 + field256 * floatValue9, floatValue17 + field257 * floatValue9, floatValue13 - field258 * floatValue9, floatValue15 - field259 * floatValue9, field260 * floatValue9, field261, 1.0F, -1);
            RecoveredType94.operation3371(floatValue16, floatValue17, floatValue13, floatValue15, field262 * floatValue9, RecoveredType24.field1274);
            RecoveredType94.operation3397(floatValue16, floatValue17, floatValue13, floatValue15, field263 * floatValue9, field264, RecoveredType24.field1275);
            float[] floatValue22 = new float[] { floatValue16, floatValue18, floatValue13, floatValue14 };
            RecoveredType94.operation3414(value0.field1148, floatValue22[0], floatValue22[1], floatValue22[2], floatValue22[3]);
            for (int index23 = 0; index23 < list3.size(); index23++) {
                float floatValue24 = floatValue17 + field265 * floatValue9 + index23 * floatValue27 - floatValue21;
                if (!(floatValue24 + floatValue27 < floatValue18) && !(floatValue24 - floatValue27 > floatValue18 + floatValue14)) {
                    float floatValue25 = value0.operation860("popupOpt:" + System.identityHashCode(list3) + ":" + index23, value4.test(index23));
                    value0.operation827((String) list3.get(index23), floatValue16 + field266 * floatValue9, floatValue24, field267 * floatValue9, RecoveredType293.operation4911(RecoveredType24.field1270, RecoveredType24.field1269, floatValue25), floatValue13 - field268 * floatValue9 - field269 * floatValue9 - floatValue28 - field270 * floatValue9);
                    value0.operation848(floatValue16 + floatValue13 - field271 * floatValue9 - floatValue28, floatValue24 - field272 * floatValue9, floatValue25);
                    int index26 = index23;
                    if (flag8) {
                        value0.operation838(floatValue16, floatValue24 - field273 * floatValue9, floatValue13, floatValue27, floatValue22, () -> {
                            value5.accept(index26);
                            if (flag6) {
                                value0.field1170 = null;
                            }
                        });
                    }
                }
            }
            RecoveredType94.operation3311(value0.field1148);
            if (floatValue19 > 0.0F) {
                float floatValue29 = floatValue14 - 2.0F * floatValue9;
                float floatValue30 = Math.max(field274 * floatValue9, floatValue29 * floatValue14 / (list3.size() * floatValue27));
                RecoveredType94.operation3371(floatValue16 + floatValue13 - field275 * floatValue9, floatValue18 + 1.0F * floatValue9 + (floatValue29 - floatValue30) * (floatValue21 / floatValue19), field276 * floatValue9, floatValue30, field277 * floatValue9, RecoveredType293.operation4922(RecoveredType293.field16518, field278));
            }
            RecoveredType94.operation3415();
        });
    }

    private RecoveredType3() {
    }
}
