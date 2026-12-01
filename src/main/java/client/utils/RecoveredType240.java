package client.utils;

import client.modules.player.UseTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class RecoveredType240 {

    private static final RecoveredType53 field6745 = new RecoveredType53();

    private static ItemStack field6746 = Items.ARROW.getDefaultStack();

    private static int field6747;

    private static final double field6748 = 0.4;

    private static final float field6749 = 13.0F;

    private static final float field6750 = 7.0F;

    private static final float field6751 = 10.0F;

    private static final String TEXT_ARROWS = "arrows";

    private static final float field6752 = 18.0F;

    private static final String TEXT_ARROWS_2 = "arrows";

    private static final float field6753 = 0.001F;

    private static final float field6754 = 10.0F;

    private static final float field6755 = 13.0F;

    private static final float field6756 = 1.5F;

    private static final float field6757 = 7.0F;

    private RecoveredType240() {
    }

    public static void operation2426(float floatValue0, float floatValue1) {
        UseTracker value2 = UseTracker.getInstance();
        boolean flag3 = value2.getField11184() > 0;
        if (flag3) {
            field6746 = value2.getField11185();
            field6747 = value2.getField11184();
        } else if (RecoveredType44.operation1132()) {
            field6746 = Items.ARROW.getDefaultStack();
            field6747 = 3;
        }
        field6745.operation1171();
        field6745.operation1173(!flag3 && !RecoveredType44.operation1132() ? 0.0 : 1.0, field6748, RecoveredType189.field12307);
        float floatValue4 = field6745.operation1174();
        String text5 = String.valueOf(field6747);
        float floatValue6 = field6749 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text5, field6750);
        float floatValue7 = field6751;
        float[] floatValue8 = RecoveredType57.operation1303(TEXT_ARROWS, floatValue0 / 2.0F - floatValue6 / 2.0F, floatValue1 / 2.0F + field6752);
        RecoveredType57.operation1281(TEXT_ARROWS_2, floatValue8[0], floatValue8[1], floatValue6, floatValue7);
        if (!(floatValue4 <= field6753)) {
            RecoveredType44.operation1128(floatValue8[0] + floatValue6 / 2.0F, floatValue8[1] + floatValue7 / 2.0F, floatValue4);
            RecoveredType86.operation1554(field6746, Math.round(floatValue8[0] * 2.0F) / 2.0F, Math.round(floatValue8[1] * 2.0F) / 2.0F, field6754, RecoveredType63.noDecorations(floatValue4));
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text5, floatValue8[0] + field6755, floatValue8[1] + field6756, field6757, RecoveredType243.operation2427(floatValue4));
            RecoveredType44.operation1134();
        }
    }
}
