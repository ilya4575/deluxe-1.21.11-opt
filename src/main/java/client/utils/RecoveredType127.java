package client.utils;

import client.modules.render.Interface;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public final class RecoveredType127 {

    private static final Item[] field10737 = new Item[] { Items.ENDER_EYE, Items.ENDER_PEARL, Items.SUGAR, Items.MACE, Items.ENCHANTED_GOLDEN_APPLE, Items.TRIDENT, Items.CROSSBOW, Items.DRIED_KELP, Items.NETHERITE_SCRAP };

    private static final RecoveredType127.NestedType506 field10738 = new RecoveredType127.NestedType506(Items.ENDER_EYE);

    private static long field10739;

    private static int field10740;

    private static final Map<Item, RecoveredType127.NestedType506> field10741 = new LinkedHashMap<>();

    private static final Map<Item, RecoveredType127.NestedType507> field10742 = new LinkedHashMap<>();

    private static final List<RecoveredType127.NestedType506> field10743 = new ArrayList<>();

    private static final RecoveredType53 field10744 = new RecoveredType53();

    private static final RecoveredType53 field10745 = new RecoveredType53();

    private static final RecoveredType53 field10746 = new RecoveredType53();

    private static final RecoveredType53 field10747 = new RecoveredType53();

    private static float field10748;

    private static float field10749;

    private static Object field10750;

    private static int field10751 = -1;

    private static final String TEXT_COOLDOWNS = "Cooldowns";

    private static final float field10752 = 13.0F;

    private static final float field10753 = 8.0F;

    private static final float field10754 = 14.0F;

    private static final double field10755 = 0.4;

    private static final double field10756 = 0.6;

    private static final double field10757 = 0.6;

    private static final double field10758 = 0.6;

    private static final float field10759 = 0.001F;

    private static final String TEXT_COOLDOWNS_2 = "cooldowns";

    private static final String TEXT_COOLDOWNS_3 = "cooldowns";

    private static final String TEXT_COOLDOWNS_4 = "Cooldowns";

    private static final float field10760 = 15.0F;

    private static final float field10761 = 13.0F;

    private static final float field10762 = 8.0F;

    private static final float field10763 = 1000.0F;

    private static final float field10764 = 10.0F;

    private static final double field10765 = 0.001;

    private static final long field10766 = 10000L;

    private static final float field10767 = 1000.0F;

    private static final float field10768 = 10.0F;

    private static final String TEXT_EXAMPLE_COOLDOWN = "Example Cooldown";

    private static final float field10769 = 10.0F;

    private static final double field10770 = 0.001;

    private static final double field10771 = 0.6;

    private static final float field10772 = 0.001F;

    private static final long field10773 = 1000L;

    private static final String field10774 = "/";

    private static final float field10775 = 6.0F;

    private static final float field10776 = -1.0F;

    private static final float field10777 = 0.001F;

    private static final float field10778 = 8.0F;

    private static final float field10779 = 11.0F;

    private static final float field10780 = 8.0F;

    private static final float field10781 = 0.25F;

    private static final float field10782 = 5.5F;

    private static final float field10783 = 3.0F;

    private static final float field10784 = 8.0F;

    private static final float field10785 = 5.5F;

    private static final float field10786 = 4.0F;

    private static final float field10787 = 8.0F;

    private static final float field10788 = 6.0F;

    private static final float field10789 = 11.0F;

    private static final float field10790 = 4.0F;

    private static final float field10791 = 1000.0F;

    private static final float field10792 = 1000.0F;

    private static final float field10793 = 20.0F;

    private static final float field10794 = 0.05F;

    private static final float field10795 = 91.0F;

    private static final float field10796 = 3.0F;

    private static final float field10797 = 20.0F;

    private static final float field10798 = 19.0F;

    private static final float field10799 = 16.0F;

    private static final float field10800 = 16.0F;

    private static final float field10801 = 2.55F;

    private static final float field10802 = 5.0F;

    private static final float field10803 = 0.7F;

    private static final float field10804 = 19.0F;

    private static final float field10805 = 2.5F;

    private static final float field10806 = 30.0F;

    private static final int field10807 = -50384;

    private static final float field10808 = 5.0F;

    private static final int field10809 = -12517568;

    private static final float field10810 = 15.0F;

    private static final int field10811 = -34264;

    private static final int field10812 = -16777216;

    private static final int field10813 = -16777216;

    private static final int field10814 = -16777216;

    private static final int field10815 = -16777216;

    private static final int field10816 = 16777215;

    private static final int field10817 = -16777216;

    private static final float field10818 = 6.0F;

    private static final float field10819 = 6.0F;

    private static final float field10820 = 6.0F;

    private static final double field10821 = 0.001;

    private static final float field10822 = 1000.0F;

    private static Text operation3655(RecoveredType127.NestedType506 value0) {
        if (value0.field10838 == null || value0.field10839 != value0.field10837 || value0.field10840 != value0.field10830 || value0.field10841 != value0.field10835) {
            value0.field10838 = operation3675(value0);
            value0.field10839 = value0.field10837;
            value0.field10840 = value0.field10830;
            value0.field10841 = value0.field10835;
            value0.field10842 = field10776;
        }
        return value0.field10838;
    }

    private static float operation3656(RecoveredType127.NestedType506 value0_2) {
        Text value1_7 = operation3655(value0_2);
        if (value0_2.field10842 >= 0.0F) {
            return value0_2.field10842;
        } else {
            float[] floatValue2_5 = new float[] { 0.0F };
            value1_7.visit((value1x, value2x) -> {
                floatValue2_5[0] += RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value2x, field10820);
                return Optional.empty();
            }, Style.EMPTY);
            value0_2.field10842 = floatValue2_5[0];
            return floatValue2_5[0];
        }
    }

    private static void operation3657(MinecraftClient client0) {
        field10743.clear();
        field10741.values().forEach(value0x -> value0x.field9479 = false);
        if (client0.player != null) {
            if (client0.player == field10750 && client0.player.age == field10751) {
                field10741.values().forEach(value0x_2 -> {
                    value0x_2.field9479 = value0x_2.field10836;
                    if (value0x_2.field10836) {
                        value0x_2.field10835 = false;
                    }
                });
            } else {
                field10750 = client0.player;
                field10751 = client0.player.age;
                field10741.values().forEach(value0x_3 -> value0x_3.field10836 = false);
                for (int index1 = 0; index1 < client0.player.getInventory().size(); index1++) {
                    operation3660(client0, client0.player.getInventory().getStack(index1));
                }
                operation3660(client0, client0.player.getOffHandStack());
            }
            field10742.values().removeIf(value0x_4 -> (float) (System.currentTimeMillis() - value0x_4.field10824) >= value0x_4.field10825 * field10822);
            for (Entry entry2 : field10742.entrySet()) {
                RecoveredType127.NestedType507 value3_2 = (RecoveredType127.NestedType507) entry2.getValue();
                float floatValue4 = Math.max(0.0F, value3_2.field10825 - (float) (System.currentTimeMillis() - value3_2.field10824) / field10763);
                RecoveredType127.NestedType506 value5 = field10741.computeIfAbsent((Item) entry2.getKey(), RecoveredType127.NestedType506::new);
                value5.field10837 = operation3664(client0, (Item) entry2.getKey(), value3_2);
                value5.field10830 = value3_2.field10823;
                value5.field10835 = true;
                operation3673(value5, Math.round(floatValue4 * field10764));
                value5.field9479 = true;
            }
        }
        for (RecoveredType127.NestedType506 value11 : field10741.values()) {
            if (value11.field9479 || value11.field9478.operation1174() > field10765) {
                field10743.add(value11);
            }
        }
        field10741.entrySet().removeIf(value0x_5 -> !value0x_5.getValue().field9479 && value0x_5.getValue().field9478.operation1174() <= field10821 && value0x_5.getValue().field9478.operation1175());
        field10738.field9479 = field10743.isEmpty() && RecoveredType44.operation1132();
        if (field10738.field9479) {
            long timestamp8 = System.currentTimeMillis();
            float floatValue14 = (float) (field10766 - (timestamp8 - field10739)) / field10767;
            if (floatValue14 <= 0.0F) {
                field10739 = timestamp8;
                field10740++;
                floatValue14 = field10768;
            }
            Item value15 = field10737[field10740 % field10737.length];
            if (field10738.field10837 == null || !field10738.field10837.isOf(value15)) {
                field10738.field10837 = new ItemStack(value15);
            }
            field10738.field10830 = TEXT_EXAMPLE_COOLDOWN;
            field10738.field10835 = true;
            operation3673(field10738, Math.round(Math.max(1.0F, floatValue14) * field10769));
        } else {
            field10739 = 0L;
        }
        if (field10738.field9479 || field10738.field9478.operation1174() > field10770) {
            field10743.add(field10738);
        }
        for (RecoveredType127.NestedType506 value12 : field10743) {
            value12.field10833 = operation3656(value12);
        }
        field10743.sort(Comparator.<RecoveredType127.NestedType506>comparingDouble(value0x_6 -> value0x_6.field10833).reversed());
        for (RecoveredType127.NestedType506 value13 : field10743) {
            value13.field9478.operation1171();
            value13.field9478.operation1173(value13.field9479 ? 1.0 : 0.0, field10771, RecoveredType189.field12307);
        }
    }

    private static ItemStack operation3658(MinecraftClient client0_2, Item value1, String text2) {
        ItemStack itemStack3 = ItemStack.EMPTY;
        String[] text4 = text2.toLowerCase(Locale.ROOT).split(field10774);
        for (int index5 = 0; index5 < client0_2.player.getInventory().size() + 1; index5++) {
            ItemStack itemStack6 = index5 < client0_2.player.getInventory().size() ? client0_2.player.getInventory().getStack(index5) : client0_2.player.getOffHandStack();
            if (!itemStack6.isEmpty() && itemStack6.isOf(value1)) {
                if (itemStack3.isEmpty()) {
                    itemStack3 = itemStack6;
                }
                String text7 = Formatting.strip(itemStack6.getName().getString());
                if (text7 != null) {
                    text7 = text7.toLowerCase(Locale.ROOT);
                    for (String text11 : text4) {
                        if (!text11.isBlank() && text7.contains(text11.trim())) {
                            return itemStack6.copy();
                        }
                    }
                }
            }
        }
        return itemStack3.isEmpty() ? new ItemStack(value1) : itemStack3.copy();
    }

    private static void operation3660(MinecraftClient client0_3, ItemStack itemStack1) {
        if (!itemStack1.isEmpty() && !itemStack1.isOf(Items.BOW) && !itemStack1.isOf(Items.CROSSBOW) && !itemStack1.isOf(Items.TRIDENT)) {
            if (!(client0_3.player.getItemCooldownManager().getCooldownProgress(itemStack1, 0.0F) <= field10772)) {
                RecoveredType127.NestedType506 value2_3 = field10741.computeIfAbsent(itemStack1.getItem(), RecoveredType127.NestedType506::new);
                if (!value2_3.field9479) {
                    int intValue3 = ((RecoveredType79) client0_3.player.getItemCooldownManager()).remainingCooldownTicks(itemStack1);
                    operation3673(value2_3, Math.max(0, Math.round(intValue3 / 2.0F)));
                    if (value2_3.field10837 == null || value2_3.field10837.getItem() != itemStack1.getItem()) {
                        value2_3.field10837 = itemStack1.copy();
                        value2_3.field10830 = itemStack1.getName().getString();
                    }
                    value2_3.field10835 = false;
                    value2_3.field9479 = true;
                    value2_3.field10836 = true;
                }
            }
        }
    }

    public static float operation3663(MinecraftClient client0_4, float floatValue1, float floatValue2) {
        operation3657(client0_4);
        float floatValue3 = RecoveredType243.operation2430(TEXT_COOLDOWNS);
        float floatValue4_2 = 0.0F;
        float floatValue5 = 0.0F;
        float floatValue6 = field10752;
        for (RecoveredType127.NestedType506 value8 : field10743) {
            floatValue4_2 = Math.max(floatValue4_2, RecoveredType243.operation2432(field10753, value8.field10832));
            floatValue5 = Math.max(floatValue5, RecoveredType243.operation2441(value8.field10833));
            floatValue6 += field10754 * value8.field9478.operation1174();
        }
        float floatValue17 = floatValue4_2 + (floatValue4_2 > 0.0F && floatValue5 > 0.0F ? 2.0F : 0.0F) + floatValue5;
        float floatValue18 = Math.max(floatValue3, Math.max(floatValue17, 1.0F));
        boolean flag9 = !field10743.isEmpty() || RecoveredType44.operation1132();
        field10744.operation1171();
        field10744.operation1173(flag9 ? 1.0 : 0.0, field10755, RecoveredType189.field12307);
        field10745.operation1171();
        if (!field10743.isEmpty()) {
            field10745.operation1173(Math.max(floatValue18, 1.0F), field10756, RecoveredType189.field12307);
        }
        field10746.operation1171();
        if (!field10743.isEmpty()) {
            field10746.operation1173(Math.max(floatValue18, 1.0F), field10757, RecoveredType189.field12307);
        }
        field10747.operation1171();
        if (!field10743.isEmpty()) {
            field10747.operation1173(Math.max(floatValue4_2, 0.0F), field10758, RecoveredType189.field12307);
        }
        field10748 = field10745.operation1174();
        field10749 = Math.max(floatValue6, 1.0F);
        float floatValue10 = field10744.operation1174();
        if (floatValue10 <= field10759) {
            return 0.0F;
        } else {
            float[] floatValue11 = RecoveredType57.operation1303(TEXT_COOLDOWNS_2, floatValue1 - field10748, floatValue2);
            float floatValue12 = floatValue11[0];
            float floatValue13 = floatValue11[1];
            RecoveredType57.operation1281(TEXT_COOLDOWNS_3, floatValue12, floatValue13, field10748, field10749);
            RecoveredType44.operation1128(floatValue12 + field10748 / 2.0F, floatValue13 + field10749 / 2.0F, floatValue10);
            RecoveredType243.operation2438(floatValue12, floatValue13, Math.max(field10746.operation1174(), 1.0F), floatValue10, RecoveredType286.COOLDOWNS, TEXT_COOLDOWNS_4);
            float floatValue14_2 = floatValue13 + field10760;
            for (RecoveredType127.NestedType506 value16 : field10743) {
                operation3667(floatValue12, floatValue14_2, floatValue10, value16);
                floatValue14_2 += field10761 * value16.field9478.operation1174();
            }
            RecoveredType44.operation1134();
            return field10749 * floatValue10 + field10762 * floatValue10;
        }
    }

    private static ItemStack operation3664(MinecraftClient client0_5, Item value1_2, RecoveredType127.NestedType507 value2) {
        int intValue3_2 = client0_5.player.getInventory().getChangeCount();
        long timestamp4 = System.currentTimeMillis();
        if (value2.field10826 == null || value2.field10827 != client0_5.player || value2.field10828 != intValue3_2 || timestamp4 - value2.field10829 >= field10773) {
            value2.field10826 = operation3658(client0_5, value1_2, value2.field10823);
            value2.field10827 = client0_5.player;
            value2.field10828 = intValue3_2;
            value2.field10829 = timestamp4;
        }
        return value2.field10826;
    }

    public static void operation3665(String text0, Item value1_3, float floatValue2_2) {
        RecoveredType127.NestedType507 value3_3 = field10742.get(value1_3);
        if (value3_3 == null || !((float) (System.currentTimeMillis() - value3_3.field10824) < value3_3.field10825 * field10791)) {
            RecoveredType127.NestedType507 value4 = new RecoveredType127.NestedType507();
            value4.field10823 = text0;
            value4.field10824 = System.currentTimeMillis();
            value4.field10825 = floatValue2_2;
            field10742.put(value1_3, value4);
        }
    }

    private static TextColor operation3666(ItemStack itemStack0) {
        TextColor[] color1 = new TextColor[] { null };
        itemStack0.getName().visit((value1x_2, value2_2) -> {
            if (color1[0] == null && value1x_2.getColor() != null && !value2_2.isBlank()) {
                color1[0] = value1x_2.getColor();
            }
            return Optional.empty();
        }, Style.EMPTY);
        return color1[0] != null ? color1[0] : TextColor.fromFormatting(itemStack0.getRarity().getFormatting());
    }

    private static void operation3667(float floatValue0, float floatValue1_2, float floatValue2_3, RecoveredType127.NestedType506 value3) {
        float floatValue4_3 = value3.field9478.operation1174() * floatValue2_3;
        if (!(floatValue4_3 <= field10777)) {
            float floatValue5_2 = RecoveredType243.operation2439(floatValue4_3);
            float floatValue6_2 = value3.field10832;
            float floatValue7 = RecoveredType243.operation2432(field10778, floatValue6_2);
            float floatValue8 = RecoveredType243.operation2441(value3.field10833);
            float floatValue9 = floatValue0 - floatValue5_2;
            float floatValue10_2 = floatValue0 + field10747.operation1174() + 2.0F - floatValue5_2;
            float floatValue11_2 = RecoveredType243.operation2440(floatValue1_2);
            RecoveredType243.operation2436(floatValue9, floatValue1_2, floatValue7, field10779, floatValue4_3);
            float floatValue12_2 = floatValue9 + 2.0F + field10780 + 1.0F;
            float floatValue13_2 = floatValue12_2 + field10781;
            RecoveredType243.operation2435(floatValue12_2, floatValue1_2 + field10782, floatValue4_3, field10783);
            if (value3.field10837 != null && !value3.field10837.isEmpty()) {
                float floatValue14_3 = Math.round((floatValue9 + (floatValue13_2 - floatValue9 - field10784) / 2.0F) * 2.0F) / 2.0F;
                float floatValue15 = Math.round((floatValue1_2 + field10785 - field10786) * 2.0F) / 2.0F;
                RecoveredType86.operation1554(value3.field10837, floatValue14_3, floatValue15, field10787, RecoveredType63.noDecorations(floatValue4_3));
            }
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field10831, floatValue13_2 + (floatValue9 + floatValue7 - floatValue13_2 - floatValue6_2) / 2.0F, floatValue11_2, field10788, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4_3));
            RecoveredType243.operation2436(floatValue10_2, floatValue1_2, floatValue8, field10789, floatValue4_3);
            int intValue16 = RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4_3);
            float[] floatValue17_2 = new float[] { floatValue10_2 + field10790 };
            operation3655(value3).visit((value3x, value4x) -> {
                if (!value4x.isEmpty()) {
                    int intValue5x = value3x.getColor() != null ? value3x.getColor().getRgb() & field10816 | intValue16 & field10817 : intValue16;
                    RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value4x, floatValue17_2[0], floatValue11_2, field10818, intValue5x);
                    floatValue17_2[0] += RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value4x, field10819);
                }
                return Optional.empty();
            }, Style.EMPTY);
        }
    }

    static float operation3669(Item value0_3) {
        RecoveredType127.NestedType507 value1_8 = field10742.get(value0_3);
        return value1_8 == null ? 0.0F : Math.max(0.0F, value1_8.field10825 - (float) (System.currentTimeMillis() - value1_8.field10824) / field10792);
    }

    public static void operation3671(MinecraftClient client0_6, float floatValue1_3, float floatValue2_4) {
        if (client0_6.player != null) {
            float floatValue3_2 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
            for (int index4 = 0; index4 < 9; index4++) {
                ItemStack itemStack5 = client0_6.player.getInventory().getStack(index4);
                if (!itemStack5.isEmpty() && !itemStack5.isOf(Items.BOW) && !itemStack5.isOf(Items.CROSSBOW) && !itemStack5.isOf(Items.TRIDENT)) {
                    float floatValue6_3 = Math.max(((RecoveredType79) client0_6.player.getItemCooldownManager()).remainingCooldownTicks(itemStack5) / field10793, operation3669(itemStack5.getItem()));
                    if (!(floatValue6_3 <= field10794)) {
                        float floatValue7_2 = floatValue1_3 / 2.0F - field10795 + field10796 + index4 * field10797;
                        RecoveredType94.operation3371(floatValue7_2 * floatValue3_2, (floatValue2_4 - field10798) * floatValue3_2, field10799 * floatValue3_2, field10800 * floatValue3_2, 2.0F * floatValue3_2, Math.round(Interface.getInstance().field11095.getValueRestored2131() * field10801) << 24);
                        String text8 = String.valueOf((int) Math.ceil(floatValue6_3));
                        float floatValue9_2 = field10802 * floatValue3_2;
                        float floatValue10_3 = field10803 * floatValue3_2;
                        float floatValue11_3 = (floatValue7_2 + 1.0F) * floatValue3_2;
                        float floatValue12_3 = (floatValue2_4 - field10804 + field10805) * floatValue3_2 - floatValue9_2 / 2.0F;
                        int index13 = floatValue6_3 > field10806 ? field10807 : (floatValue6_3 <= field10808 ? field10809 : (floatValue6_3 < field10810 ? -20440 : field10811));
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text8, floatValue11_3 - floatValue10_3, floatValue12_3, floatValue9_2, field10812);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text8, floatValue11_3 + floatValue10_3, floatValue12_3, floatValue9_2, field10813);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text8, floatValue11_3, floatValue12_3 - floatValue10_3, floatValue9_2, field10814);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text8, floatValue11_3, floatValue12_3 + floatValue10_3, floatValue9_2, field10815);
                        RecoveredType267.operation4839(RecoveredType95.BOLD, text8, floatValue11_3, floatValue12_3, floatValue9_2, index13);
                    }
                }
            }
        }
    }

    private static void operation3673(RecoveredType127.NestedType506 value0_4, int intValue1) {
        if (intValue1 != value0_4.field10834) {
            value0_4.field10834 = intValue1;
            int intValue2 = (intValue1 + 9) / 10;
            int intValue3_3 = intValue2 / 60;
            int intValue4 = intValue2 % 60;
            value0_4.field10831 = intValue3_3 > 0 ? intValue3_3 + "м " + intValue4 + "с" : intValue4 + "с";
            value0_4.field10832 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_4.field10831, field10775);
        }
    }

    private RecoveredType127() {
    }

    private static Text operation3675(RecoveredType127.NestedType506 value0_5) {
        if (value0_5.field10837 == null || value0_5.field10837.isEmpty()) {
            return Text.literal(value0_5.field10830);
        } else {
            return value0_5.field10835 ? Text.literal(value0_5.field10830).styled(value1_4 -> value1_4.withColor(operation3666(value0_5.field10837))) : value0_5.field10837.getName().copy().styled(value1_5 -> value1_5.getColor() == null ? value1_5.withColor(value0_5.field10837.getRarity().getFormatting()) : value1_5);
        }
    }

    static {
        field10745.operation1166(1.0);
    }

    private static final class NestedType506 extends RecoveredType347 {

        String field10830 = "";

        String field10831 = "";

        float field10832;

        float field10833;

        int field10834 = -1;

        boolean field10835;

        boolean field10836;

        ItemStack field10837;

        Text field10838;

        ItemStack field10839;

        String field10840;

        boolean field10841;

        float field10842;

        private static final float field10843 = -1.0F;

        NestedType506(Item value1_6) {
            this.field10842 = field10843;
        }
    }

    private static final class NestedType507 {

        String field10823 = "";

        long field10824;

        float field10825;

        ItemStack field10826;

        Object field10827;

        int field10828;

        long field10829;
    }
}
