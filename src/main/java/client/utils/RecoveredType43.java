package client.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;

public final class RecoveredType43 {

    private static final RecoveredType53 field1787 = new RecoveredType53();

    private static final double field1788 = 0.4;

    private static final float field1789 = 0.001F;

    private static final float field1790 = 16.0F;

    private static final String TEXT_INVENTORY = "Inventory";

    private static final float field1791 = 6.0F;

    private static final float field1792 = 4.0F;

    private static final float field1793 = 111.0F;

    private static final float field1794 = 51.0F;

    private static final String TEXT_INVENTORY_2 = "inventory";

    private static final String TEXT_INVENTORY_3 = "inventory";

    private static final String TEXT_INVENTORY_4 = "Inventory";

    private static final float field1795 = 111.0F;

    private static final float field1796 = 13.0F;

    private static final float field1797 = 12.5F;

    private static final float field1798 = 111.0F;

    private static final float field1799 = 11.0F;

    private static final float field1800 = 5.5F;

    private static final float field1801 = 12.5F;

    private static final float field1802 = 11.0F;

    private static final float field1803 = 0.75F;

    private static final float field1804 = 0.25F;

    private static final float field1805 = 1.5F;

    private static final float field1806 = 12.5F;

    private static final float field1807 = 1.5F;

    private static final float field1808 = 1.5F;

    private static final float field1809 = 8.0F;

    public static void operation1047(MinecraftClient client0, float floatValue1, float floatValue2) {
        if (client0.player != null) {
            boolean flag3 = false;
            for (int index4 = 9; index4 < 36 && !flag3; index4++) {
                flag3 = !client0.player.getInventory().getStack(index4).isEmpty();
            }
            field1787.operation1171();
            field1787.operation1173(!flag3 && !RecoveredType44.operation1132() ? 0.0 : 1.0, field1788, RecoveredType189.field12307);
            float floatValue17 = field1787.operation1174();
            if (!(floatValue17 <= field1789)) {
                float floatValue5 = Math.max(field1790 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, TEXT_INVENTORY, field1791) + field1792, field1793);
                float floatValue6 = field1794;
                float[] floatValue7 = RecoveredType57.operation1303(TEXT_INVENTORY_2, floatValue1, floatValue2);
                RecoveredType57.operation1281(TEXT_INVENTORY_3, floatValue7[0], floatValue7[1], floatValue5, floatValue6);
                RecoveredType44.operation1128(floatValue7[0] + floatValue5 / 2.0F, floatValue7[1] + floatValue6 / 2.0F, floatValue17);
                RecoveredType243.operation2438(floatValue7[0], floatValue7[1], floatValue5, floatValue17, RecoveredType286.INVENTORY, TEXT_INVENTORY_4);
                float floatValue8 = floatValue7[0] + (floatValue5 - field1795) / 2.0F;
                float floatValue9 = floatValue7[1] + field1796 + 2.0F;
                for (int index10 = 0; index10 < 3; index10++) {
                    float floatValue11 = floatValue9 + index10 * field1797;
                    RecoveredType243.operation2436(floatValue8, floatValue11, field1798, field1799, floatValue17);
                    float floatValue12 = floatValue11 + field1800;
                    for (int index13 = 0; index13 < 8; index13++) {
                        RecoveredType243.operation2435(floatValue8 + index13 * field1801 + field1802 + field1803 - field1804, floatValue12, floatValue17, field1805);
                    }
                    for (int index18 = 0; index18 < 9; index18++) {
                        ItemStack itemStack14 = client0.player.getInventory().getStack(9 + index10 * 9 + index18);
                        if (!itemStack14.isEmpty()) {
                            float floatValue15 = Math.round((floatValue8 + index18 * field1806 + field1807) * 2.0F) / 2.0F;
                            float floatValue16 = Math.round((floatValue11 + field1808) * 2.0F) / 2.0F;
                            RecoveredType86.operation1554(itemStack14, floatValue15, floatValue16, field1809, RecoveredType63.decorated(floatValue17));
                        }
                    }
                }
                RecoveredType44.operation1134();
            }
        }
    }
}
