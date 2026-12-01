package client.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.text.Text;

public final class RecoveredType282 {

    private static final List<RecoveredType282.NestedType601> field16420 = new ArrayList<>();

    private static RecoveredType282.NestedType601 field16421;

    private static final long field16422 = 3220L;

    private static final String field16423 = "F";

    private static final String TEXT_EXAMPLE = "Example";

    private static final String field16424 = "Notification!";

    private static final long field16425 = 3000L;

    private static final long field16426 = 3000L;

    private static final long field16427 = 3000L;

    private static final long field16428 = 3000L;

    private static final long field16429 = 3000L;

    private static final long field16430 = 3220L;

    private static final String TEXT_TOASTS = "toasts";

    private static final float field16431 = 0.62F;

    private static final float field16432 = 220.0F;

    private static final long field16433 = 3220L;

    private static final float field16434 = 220.0F;

    private static final float field16435 = 0.01F;

    private static final float field16436 = 0.5F;

    private static final String TEXT_TOASTS_2 = "toasts";

    private static final float field16437 = 4.0F;

    private static final float field16438 = 7.5F;

    private static final float field16439 = 3000.0F;

    private static final float field16440 = 15.0F;

    private static final float field16441 = 5.5F;

    private static final float field16442 = 4.5F;

    private static final float field16443 = 3.5F;

    private static final float field16444 = 7.0F;

    private static final float field16445 = 4.5F;

    private static final float field16446 = 3.5F;

    private static final float field16447 = 7.0F;

    private static final int field16448 = 16777215;

    private static final int field16449 = 2046820352;

    private static final float field16450 = 4.5F;

    private static final float field16451 = 7.0F;

    private static final float field16452 = 0.5F;

    private static final float field16453 = 2.75F;

    private static final float field16454 = 5.5F;

    private static final float field16455 = 0.6F;

    private static final float field16456 = 5.5F;

    private static final float field16457 = 5.5F;

    private static final float field16458 = 5.5F;

    private static final float field16459 = 4.5F;

    private static final float field16460 = 2.625F;

    private static final float field16461 = 5.25F;

    private static final float field16462 = 18.5F;

    private static final float field16463 = 16.0F;

    private static final float field16464 = 5.5F;

    private static final float field16465 = 5.5F;

    private static final float field16466 = 4.5F;

    private static final float field16467 = 5.25F;

    private static final float field16468 = 4.5F;

    private static final long field16469 = 3220L;

    public static void operation4872(String text0, String text1, String text2, boolean flag3) {
        RecoveredType282.NestedType601 value4 = new RecoveredType282.NestedType601();
        value4.field16470 = text0;
        value4.field16472 = text1;
        value4.field16473 = text2;
        value4.field16475 = flag3;
        field16420.add(value4);
        operation4873();
    }

    private static void operation4873() {
        long timestamp0 = System.currentTimeMillis();
        field16420.removeIf(value2x -> timestamp0 - value2x.field16476 > field16469);
        int intValue2 = 0;
        for (RecoveredType282.NestedType601 value4_2 : field16420) {
            if (timestamp0 - value4_2.field16476 < field16427) {
                intValue2++;
            }
        }
        for (RecoveredType282.NestedType601 value6 : field16420) {
            if (intValue2 <= 6) {
                return;
            }
            if (timestamp0 - value6.field16476 < field16428) {
                value6.field16476 = timestamp0 - field16429;
                intValue2--;
            }
        }
    }

    public static void operation4874(String text0_2, String text1_2, Text value2, boolean flag3_2) {
        RecoveredType282.NestedType601 value4_3 = new RecoveredType282.NestedType601();
        value4_3.field16470 = text0_2;
        value4_3.field16472 = text1_2;
        value4_3.field16473 = value2.getString();
        value4_3.field16474 = value2;
        value4_3.field16475 = flag3_2;
        field16420.add(value4_3);
        operation4873();
    }

    private static float operation4875(RecoveredType282.NestedType601 value0) {
        return field16463 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0.field16472, field16464) + 1.0F + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0.field16473, field16465) + field16466 + field16467 + field16468;
    }

    public static void operation4876(boolean flag0) {
        long timestamp1 = System.currentTimeMillis();
        boolean flag3_4 = false;
        for (RecoveredType282.NestedType601 value5 : field16420) {
            if (value5 != field16421 && timestamp1 - value5.field16476 <= field16422) {
                flag3_4 = true;
                break;
            }
        }
        if (flag0 && !flag3_4) {
            if (field16421 == null || !field16420.contains(field16421)) {
                RecoveredType282.NestedType601 value6_2 = new RecoveredType282.NestedType601();
                value6_2.field16470 = field16423;
                value6_2.field16472 = TEXT_EXAMPLE;
                value6_2.field16473 = field16424;
                value6_2.field16475 = true;
                field16421 = value6_2;
                field16420.add(value6_2);
                operation4873();
            }
        } else if (field16421 != null) {
            if (timestamp1 - field16421.field16476 < field16425) {
                field16421.field16476 = timestamp1 - field16426;
            }
            field16421 = null;
        }
    }

    private static float operation4877(RecoveredType282.NestedType601 value0_2, float floatValue1, float floatValue2, float floatValue3, long longValue4, float floatValue6) {
        float floatValue7 = operation4875(value0_2);
        float floatValue8 = floatValue1 - floatValue7 / 2.0F;
        float floatValue9 = floatValue2 - field16437 * (1.0F - floatValue3);
        float floatValue10 = floatValue9 + field16438;
        float floatValue11 = RecoveredType7.operation608(1.0F - (float) longValue4 / field16439);
        RecoveredType94.operation3339(floatValue6);
        RecoveredType243.operation2434(floatValue8, floatValue9, floatValue7, field16440, floatValue6, field16441);
        if (value0_2.field16471 != null) {
            RecoveredType94.operation3302(value0_2.field16471.getEffectType(), floatValue8 + field16442, floatValue10 - field16443, field16444);
        } else {
            RecoveredType7.operation609(value0_2.field16470, floatValue8 + field16445 + field16446, floatValue10, field16447, value0_2.field16475 ? RecoveredType7.field403 : RecoveredType7.field403 & field16448 | field16449);
        }
        float floatValue12 = floatValue8 + field16450 + field16451 + 2.0F + field16452 + 2.0F;
        float floatValue13 = floatValue10 - field16453;
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value0_2.field16472, floatValue12, floatValue13, field16454, value0_2.field16475 ? RecoveredType243.operation2429(1.0F) : RecoveredType243.operation2429(field16455));
        float floatValue14 = floatValue12 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_2.field16472, field16456) + 1.0F;
        int intValue15 = value0_2.field16475 ? RecoveredType243.operation2427(1.0F) : RecoveredType243.operation2429(1.0F);
        if (value0_2.field16474 != null) {
            RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value0_2.field16474, floatValue14, floatValue13, field16457, intValue15);
        } else {
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value0_2.field16473, floatValue14, floatValue13, field16458, intValue15);
        }
        RecoveredType7.operation611(floatValue8 + floatValue7 - field16459 - field16460, floatValue10, field16461, floatValue11, RecoveredType293.operation4911(RecoveredType7.field398, value0_2.field16475 ? RecoveredType7.field403 : RecoveredType7.field401, floatValue11));
        RecoveredType94.operation3415();
        return floatValue2 + field16462 * floatValue6;
    }

    public static void operation4878(float floatValue0, float floatValue1_2) {
        long timestamp2 = System.currentTimeMillis();
        Iterator value4_4 = field16420.iterator();
        while (value4_4.hasNext()) {
            if (timestamp2 - ((RecoveredType282.NestedType601) value4_4.next()).field16476 > field16430) {
                value4_4.remove();
            }
        }
        if (!field16420.isEmpty()) {
            float[] floatValue5 = RecoveredType57.operation1303(TEXT_TOASTS, floatValue0 / 2.0F, floatValue1_2 * field16431);
            float floatValue6_2 = floatValue5[1];
            float floatValue7_2 = floatValue6_2;
            float floatValue8_2 = 0.0F;
            for (int index9 = field16420.size() - 1; index9 >= 0; index9--) {
                RecoveredType282.NestedType601 value10 = field16420.get(index9);
                long longValue11 = timestamp2 - value10.field16476;
                float floatValue13_2 = RecoveredType7.operation608((float) longValue11 / field16432);
                float floatValue14_2 = Math.min(floatValue13_2, RecoveredType7.operation608((float) (field16433 - longValue11) / field16434));
                if (!(floatValue14_2 < field16435)) {
                    floatValue8_2 = Math.max(floatValue8_2, operation4875(value10));
                    floatValue7_2 = operation4877(value10, floatValue5[0], floatValue7_2, floatValue13_2, longValue11, floatValue14_2);
                }
            }
            if (floatValue7_2 - floatValue6_2 > field16436) {
                RecoveredType57.operation1275(TEXT_TOASTS_2, floatValue5[0] - floatValue8_2 / 2.0F, floatValue6_2, floatValue8_2, floatValue7_2 - floatValue6_2, floatValue5[0], floatValue6_2);
            }
        }
    }

    public static void operation4879(StatusEffectInstance value0_3, String text1_3, String text2_2, boolean flag3_3) {
        RecoveredType282.NestedType601 value4_5 = new RecoveredType282.NestedType601();
        value4_5.field16471 = value0_3;
        value4_5.field16472 = text1_3;
        value4_5.field16473 = text2_2;
        value4_5.field16475 = flag3_3;
        field16420.add(value4_5);
        operation4873();
    }

    private static final class NestedType601 {

        String field16470;

        StatusEffectInstance field16471;

        String field16472;

        String field16473;

        Text field16474;

        boolean field16475;

        long field16476 = System.currentTimeMillis();
    }
}
