package client.utils;

import client.mixins.ContainerComponentAccessor;
import client.modules.misc.PotionCombiner;
import client.modules.player.ServerHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class RecoveredType302 {

    private static final Map<String, RecoveredType302.NestedType608> field7689 = new HashMap<>();

    private static final List<RecoveredType302.NestedType608> field7690 = new ArrayList<>();

    private static final RecoveredType53 field7691 = new RecoveredType53();

    private static float field7692;

    private static float field7693;

    private static Object field7694;

    private static int field7695 = -1;

    private static boolean field7696;

    private static final float field7697 = 150.0F;

    private static final float field7698 = 11.0F;

    private static final double field7699 = 0.4;

    private static final float field7700 = 0.001F;

    private static final String TEXT_SERVERBINDS = "serverbinds";

    private static final String TEXT_SERVERBINDS_2 = "serverbinds";

    private static final float field7701 = 0.001F;

    private static final float field7702 = 13.0F;

    private static final double field7703 = 0.001;

    private static final double field7704 = 0.6;

    private static final double field7705 = 0.35;

    private static final float field7706 = 6.0F;

    private static final String field7707 = "R";

    private static final String field7708 = "F";

    private static final String field7709 = "V";

    private static final String field7710 = "X";

    private static final float field7711 = 0.001F;

    private static final float field7712 = 6.0F;

    private static final float field7713 = 8.0F;

    private static final float field7714 = 9.5F;

    private static final float field7715 = 11.0F;

    private static final float field7716 = 8.0F;

    private static final float field7717 = 9.5F;

    private static final float field7718 = 0.25F;

    private static final float field7719 = 5.5F;

    private static final float field7720 = 3.0F;

    private static final float field7721 = 8.0F;

    private static final float field7722 = 9.5F;

    private static final float field7723 = 9.5F;

    private static final float field7724 = 5.5F;

    private static final float field7725 = 4.0F;

    private static final float field7726 = 8.0F;

    private static final float field7727 = 5.5F;

    private static final float field7728 = 4.0F;

    private static final float field7729 = 8.0F;

    private static final float field7730 = 5.0F;

    private static final float field7731 = 8.0F;

    private static final float field7732 = 5.5F;

    private static final float field7733 = 4.0F;

    private static final int field7734 = -16777216;

    private static final float field7735 = 0.1F;

    private static final float field7736 = 0.999F;

    private static final float field7737 = 6.0F;

    private static final float field7738 = 0.001F;

    private static final int field7739 = -16711936;

    private static final int field7740 = -65536;

    private static final float field7741 = 6.0F;

    private static final float field7742 = 8.0F;

    private static final double field7743 = 0.001;

    private static void operation2735(MinecraftClient client0) {
        field7689.values().forEach(value0x -> value0x.field9479 = false);
        if (client0.player != null) {
            for (ServerHelper.NestedType539 value2_3 : ServerHelper.getInstance().getField12059()) {
                if (value2_3.getField12195().operation1984() && value2_3.getField12195().operation3280()) {
                    RecoveredType302.NestedType608 value3_2 = field7689.computeIfAbsent(value2_3.getField12195().operation1981(), RecoveredType302.NestedType608::new);
                    operation2746(client0, value3_2, value2_3);
                }
            }
            for (RecoveredType104.NestedType497 value10 : RecoveredType104.getInstance().field10676) {
                if (value10.field10692 && value10.field10693.operation1984() && PotionCombiner.getInstance().isEnabled()) {
                    operation2739(client0, field7689.computeIfAbsent("combo:" + value10.field10691 + ":" + value10.field10693.operation1981(), value1 -> new RecoveredType302.NestedType608(value10.field10693.operation1981())), value10);
                }
            }
        }
        boolean flag9 = field7689.values().stream().anyMatch(value0x_2 -> value0x_2.field9479);
        if (!flag9 && RecoveredType44.operation1132()) {
            Object[][] value11 = new Object[][] { { field7707, Items.NETHERITE_SCRAP, 4 }, { field7708, Items.ENDER_EYE, 16 }, { field7709, Items.PHANTOM_MEMBRANE, 8 }, { field7710, Items.FIRE_CHARGE, 12 } };
            for (Object[] value6 : value11) {
                RecoveredType302.NestedType608 value7 = field7689.computeIfAbsent("preview:" + value6[0], value1_2 -> new RecoveredType302.NestedType608((String) value6[0]));
                value7.field7745 = new ItemStack((Item) value6[1]);
                value7.field7747 = (Integer) value6[2];
                value7.field7748 = false;
                value7.field9479 = true;
            }
        }
    }

    private static void operation2736(float floatValue0, float floatValue1, float floatValue2, RecoveredType302.NestedType608 value3) {
        float floatValue4 = operation2740(value3);
        float floatValue5 = operation2744(value3);
        RecoveredType243.operation2436(floatValue0, floatValue1, floatValue4, field7715, floatValue2);
        float floatValue6 = floatValue0 + 2.0F + field7716 + (value3.field7746 == null ? 0.0F : (value3.field7746.size() - 1) * field7717) + 1.0F;
        float floatValue7 = floatValue6 + field7718;
        RecoveredType243.operation2435(floatValue6, floatValue1 + field7719, floatValue2, field7720);
        float floatValue8 = floatValue0 + (floatValue7 - floatValue0 - field7721 - (value3.field7746 == null ? 0.0F : (value3.field7746.size() - 1) * field7722)) / 2.0F;
        if (value3.field7746 != null) {
            for (int index9 = 0; index9 < value3.field7746.size(); index9++) {
                RecoveredType86.operation1554(value3.field7746.get(index9), Math.round((floatValue8 + index9 * field7723) * 2.0F) / 2.0F, Math.round((floatValue1 + field7724 - field7725) * 2.0F) / 2.0F, field7726, RecoveredType63.noDecorations(floatValue2));
            }
        } else if (value3.field7745 != null && !value3.field7745.isEmpty()) {
            float floatValue15 = Math.round(floatValue8 * 2.0F) / 2.0F;
            float floatValue10 = Math.round((floatValue1 + field7727 - field7728) * 2.0F) / 2.0F;
            RecoveredType86.operation1554(value3.field7745, floatValue15, floatValue10, field7729, RecoveredType63.noDecorations(floatValue2));
        }
        if (value3.field7747 > 0) {
            String text16 = Integer.toString(value3.field7747);
            float floatValue18 = field7730;
            float floatValue11 = RecoveredType267.operation4834(RecoveredType95.SEMI, text16, floatValue18);
            float floatValue12 = floatValue8 + field7731 - floatValue11;
            float floatValue13 = floatValue1 + field7732 + field7733 - floatValue18;
            int intValue14 = RecoveredType323.operation2924(RecoveredType243.operation2427(1.0F), field7734, field7735);
            RecoveredType267.operation4839(RecoveredType95.SEMI, text16, floatValue12, floatValue13, floatValue18, RecoveredType293.operation4922(intValue14, floatValue2));
        }
        float floatValue17 = floatValue7 + (floatValue0 + floatValue4 - floatValue7 - floatValue5) / 2.0F;
        float floatValue19 = RecoveredType243.operation2440(floatValue1);
        float floatValue20 = value3.field7752.operation1174();
        if (floatValue20 < field7736) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, value3.field7744, floatValue17, floatValue19, field7737, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue2 * (1.0F - floatValue20)));
        }
        if (floatValue20 > field7738 && !value3.field7750.isEmpty()) {
            int intValue21 = RecoveredType323.operation2924(field7739, field7740, value3.field7749);
            RecoveredType267.operation4839(RecoveredType95.SEMI, value3.field7750, floatValue17, floatValue19, field7741, RecoveredType293.operation4922(intValue21, floatValue2 * floatValue20));
        }
    }

    private static void operation2739(MinecraftClient client0_2, RecoveredType302.NestedType608 value1_3, RecoveredType104.NestedType497 value2) {
        int intValue3 = 0;
        for (int index4 = 0; index4 < client0_2.player.getInventory().size(); index4++) {
            ItemStack itemStack5 = client0_2.player.getInventory().getStack(index4);
            if (!itemStack5.isEmpty()) {
                for (ServerHelper.NestedType539 value7_2 : ServerHelper.getInstance().getField12059()) {
                    if (value7_2.getField12194() == null && value7_2.operation4072(itemStack5) && !value2.field10694.stream().noneMatch(value1x -> value1x.field10699.equals(value7_2.getField12195().name))) {
                        intValue3 += itemStack5.getCount();
                        break;
                    }
                }
            }
        }
        value1_3.field7746 = new ArrayList<>();
        for (RecoveredType104.NestedType498 value9 : value2.field10694) {
            value1_3.field7746.add(RecoveredType104.operation3637(value9.field10699));
        }
        value1_3.field7745 = value1_3.field7746.isEmpty() ? ItemStack.EMPTY : value1_3.field7746.get(0);
        value1_3.field7747 = intValue3;
        value1_3.field7748 = false;
        value1_3.field9479 = intValue3 > 0;
    }

    private RecoveredType302() {
    }

    private static float operation2740(RecoveredType302.NestedType608 value0) {
        return RecoveredType243.operation2432(field7713 + (value0.field7746 == null ? 0.0F : (value0.field7746.size() - 1) * field7714), operation2744(value0));
    }

    private static float operation2744(RecoveredType302.NestedType608 value0_2) {
        float floatValue1_3 = value0_2.field7752.operation1174();
        float floatValue2_3 = operation2745(value0_2);
        float floatValue3 = value0_2.field7750.isEmpty() ? 0.0F : RecoveredType267.operation4834(RecoveredType95.SEMI, value0_2.field7750, field7712);
        return floatValue2_3 * (1.0F - floatValue1_3) + floatValue3 * floatValue1_3;
    }

    private static float operation2745(RecoveredType302.NestedType608 value0_3) {
        if (value0_3.field7751 < 0.0F) {
            value0_3.field7751 = RecoveredType267.operation4834(RecoveredType95.SEMI, value0_3.field7744, field7706);
        }
        return value0_3.field7751;
    }

    private static void operation2746(MinecraftClient client0_3, RecoveredType302.NestedType608 value1_4, ServerHelper.NestedType539 value2_2) {
        int intValue3_2 = 0;
        ItemStack itemStack4 = ItemStack.EMPTY;
        for (int index5 = 0; index5 < client0_3.player.getInventory().size(); index5++) {
            ItemStack itemStack6 = client0_3.player.getInventory().getStack(index5);
            if (value2_2.operation4072(itemStack6)) {
                intValue3_2 += itemStack6.getCount();
                if (itemStack4.isEmpty()) {
                    itemStack4 = itemStack6;
                }
            }
            if (itemStack6.get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
                for (ItemStack itemStack8 : ((BundleContentsComponent) itemStack6.get(DataComponentTypes.BUNDLE_CONTENTS)).iterate()) {
                    if (value2_2.operation4072(itemStack8)) {
                        intValue3_2 += itemStack8.getCount();
                        if (itemStack4.isEmpty()) {
                            itemStack4 = itemStack8;
                        }
                    }
                }
            }
            if (Block.getBlockFromItem(itemStack6.getItem()) instanceof ShulkerBoxBlock && itemStack6.get(DataComponentTypes.CONTAINER) != null) {
                for (ItemStack itemStack15 : ((ContainerComponentAccessor) (Object) itemStack6.get(DataComponentTypes.CONTAINER)).getItems()) {
                    if (value2_2.operation4072(itemStack15)) {
                        intValue3_2 += itemStack15.getCount();
                        if (itemStack4.isEmpty()) {
                            itemStack4 = itemStack15;
                        }
                    }
                    if (itemStack15.get(DataComponentTypes.BUNDLE_CONTENTS) != null) {
                        for (ItemStack itemStack10 : ((BundleContentsComponent) itemStack15.get(DataComponentTypes.BUNDLE_CONTENTS)).iterate()) {
                            if (value2_2.operation4072(itemStack10)) {
                                intValue3_2 += itemStack10.getCount();
                                if (itemStack4.isEmpty()) {
                                    itemStack4 = itemStack10;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!itemStack4.isEmpty()) {
            value1_4.field7745 = itemStack4.copy();
        }
        value1_4.field7747 = intValue3_2;
        value1_4.field7748 = false;
        ItemStack itemStack11 = !itemStack4.isEmpty() ? itemStack4 : (value2_2.getField12194() != null ? new ItemStack(value2_2.getField12194()) : ItemStack.EMPTY);
        if (!itemStack11.isEmpty() && client0_3.player.getItemCooldownManager().getCooldownProgress(itemStack11, 0.0F) > field7711) {
            int intValue12 = ((RecoveredType79) client0_3.player.getItemCooldownManager()).remainingCooldownTicks(itemStack11);
            value1_4.field7749 = client0_3.player.getItemCooldownManager().getCooldownProgress(itemStack11, 0.0F);
            int intValue14_2 = Math.max(0, Math.round(intValue12 / 2.0F));
            value1_4.field7750 = intValue14_2 / 10 + "." + intValue14_2 % 10 + "с";
            value1_4.field7748 = true;
            if (itemStack4.isEmpty()) {
                value1_4.field7745 = itemStack11.copy();
            }
        }
        value1_4.field9479 = intValue3_2 > 0 || value1_4.field7748;
    }

    private static void operation2747(MinecraftClient client0_4) {
        field7690.clear();
        boolean flag1 = RecoveredType44.operation1132();
        if (client0_4.player == null || client0_4.player != field7694 || client0_4.player.age != field7695 || flag1 != field7696) {
            field7694 = client0_4.player;
            field7695 = client0_4.player == null ? -1 : client0_4.player.age;
            field7696 = flag1;
            operation2735(client0_4);
        }
        for (RecoveredType302.NestedType608 value3_3 : field7689.values()) {
            if (value3_3.field9479 || value3_3.field9478.operation1174() > field7703) {
                field7690.add(value3_3);
            }
        }
        field7689.entrySet().removeIf(value0x_3 -> !value0x_3.getValue().field9479 && value0x_3.getValue().field9478.operation1174() <= field7743 && value0x_3.getValue().field9478.operation1175());
        field7690.sort(Comparator.<RecoveredType302.NestedType608>comparingInt(value0x_4 -> value0x_4.field7748 ? 1 : 0).thenComparingDouble(value0x_5 -> -(field7742 + operation2745(value0x_5))));
        for (RecoveredType302.NestedType608 value5 : field7690) {
            value5.field9478.operation1171();
            value5.field9478.operation1173(value5.field9479 ? 1.0 : 0.0, field7704, RecoveredType189.field12307);
            value5.field7752.operation1171();
            value5.field7752.operation1173(value5.field7748 ? 1.0 : 0.0, field7705, RecoveredType189.field12307);
        }
    }

    public static float operation2751(MinecraftClient client0_5, float floatValue1_2, float floatValue2_2) {
        operation2747(client0_5);
        float floatValue3_2 = 0.0F;
        float floatValue4_2 = 0.0F;
        int intValue5 = 1;
        boolean flag6 = false;
        for (RecoveredType302.NestedType608 value8 : field7690) {
            float floatValue9 = operation2740(value8);
            if (floatValue4_2 > 0.0F && floatValue4_2 + floatValue9 > field7697) {
                intValue5++;
                floatValue4_2 = 0.0F;
            }
            value8.field9481 = intValue5 - 1;
            value8.field9480 = floatValue4_2;
            floatValue4_2 += floatValue9 + 2.0F;
            floatValue3_2 = Math.max(floatValue3_2, floatValue4_2 - 2.0F);
            flag6 = true;
        }
        float floatValue15_2 = flag6 ? 2.0F + intValue5 * field7698 + (intValue5 - 1) * 2.0F : 0.0F;
        field7691.operation1171();
        field7691.operation1173(field7690.isEmpty() ? 0.0 : 1.0, field7699, RecoveredType189.field12307);
        if (flag6) {
            field7692 = Math.max(floatValue3_2, 1.0F);
            field7693 = Math.max(floatValue15_2, 1.0F);
        }
        float floatValue16 = field7691.operation1174();
        if (floatValue16 <= field7700) {
            return 0.0F;
        } else {
            float[] floatValue17_2 = RecoveredType57.operation1303(TEXT_SERVERBINDS, floatValue1_2, floatValue2_2);
            float floatValue10_2 = floatValue17_2[0] - field7692 / 2.0F;
            float floatValue11_2 = floatValue17_2[1] - field7693;
            RecoveredType57.operation1275(TEXT_SERVERBINDS_2, floatValue10_2, floatValue11_2, field7692, field7693, floatValue17_2[0], floatValue17_2[1]);
            RecoveredType44.operation1128(floatValue10_2 + field7692 / 2.0F, floatValue11_2 + field7693 / 2.0F, floatValue16);
            for (RecoveredType302.NestedType608 value13 : field7690) {
                float floatValue14 = value13.field9478.operation1174() * floatValue16;
                if (!(floatValue14 <= field7701)) {
                    operation2736(floatValue10_2 + value13.field9480, floatValue11_2 + value13.field9481 * field7702, floatValue14, value13);
                }
            }
            RecoveredType44.operation1134();
            return field7693 * floatValue16;
        }
    }

    private static final class NestedType608 extends RecoveredType347 {

        final String field7744;

        ItemStack field7745;

        ArrayList<ItemStack> field7746;

        int field7747;

        boolean field7748;

        float field7749;

        String field7750 = "";

        float field7751;

        final RecoveredType53 field7752;

        private static final float field7753 = -1.0F;

        NestedType608(String text1) {
            this.field7751 = field7753;
            this.field7752 = new RecoveredType53();
            this.field7744 = text1;
        }
    }
}
