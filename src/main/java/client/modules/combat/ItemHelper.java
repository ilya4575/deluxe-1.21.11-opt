package client.modules.combat;

import client.events.RecoveredType154;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.ServerHelper;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.NumberSetting;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType118;
import client.utils.RecoveredType121;
import client.utils.EventListener;
import client.utils.RecoveredType282;
import client.utils.RecoveredType33;
import client.utils.RecoveredType79;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "ItemHelper", description = "Использует предмет, пока зажата его клавиша.", category = Category.COMBAT)
public final class ItemHelper extends Module {

    private static ItemHelper field8609;

    public BooleanSetting field8610;

    public NumberSetting field8611;

    public BooleanSetting field8612;

    public BooleanSetting field8613;

    public BooleanSetting field8614;

    public BooleanSetting field8615;

    private long field8616;

    public final EventListener<RecoveredType290> field8617 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.interactionManager != null) {
            for (ItemHelper.NestedType620 value5 : ItemHelper.NestedType620.values()) {
                boolean flag6 = DELUXE_CLIENT.currentScreen == null && value5.field8652.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (value5 == ItemHelper.NestedType620.CROSSBOW) {
                    if (flag6 && !value5.field8655) {
                        this.operation2955();
                    }
                    value5.field8655 = flag6;
                } else if (!flag6) {
                    if (value5.field8653) {
                        DELUXE_CLIENT.options.useKey.setPressed(false);
                        value5.field8653 = false;
                    }
                    this.operation2944(value5);
                } else {
                    value5.field8653 = true;
                    int index7 = value5 == ItemHelper.NestedType620.HEAL_POTION ? RecoveredType118.operation1690(this::operation2947) : RecoveredType118.operation1680(value5.field8650);
                    if (index7 != -1 && value5.field8657 < 0) {
                        if (index7 <= 8) {
                            value5.field8657 = RecoveredType118.operation1682();
                            DELUXE_CLIENT.player.getInventory().setSelectedSlot(index7);
                        } else if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler && !RecoveredType121.getInstance().operation1734()) {
                            value5.field8657 = RecoveredType118.operation1682();
                            value5.field8656 = index7;
                            RecoveredType121.getInstance().operation1746(index7, value5.field8657, 1);
                        }
                    }
                    if (DELUXE_CLIENT.player.getMainHandStack().getItem() == value5.field8650) {
                        DELUXE_CLIENT.options.useKey.setPressed(true);
                        if (this.field8610.isValueRestored1601() && value5 != ItemHelper.NestedType620.CROSSBOW && DELUXE_CLIENT.player.getItemUseTime() >= 33) {
                            DELUXE_CLIENT.interactionManager.stopUsingItem(DELUXE_CLIENT.player);
                            DELUXE_CLIENT.options.useKey.setPressed(false);
                            value5.field8653 = false;
                        }
                    }
                }
            }
        }
    };

    public final EventListener<RecoveredType154> field8618 = value1_2 -> {
        if (this.operation2945()) {
            for (Slot value4x : value1_2.getField11346().getScreenHandler().slots) {
                if (value4x.hasStack()) {
                    int index2 = this.operation2941(value4x.getStack());
                    if (index2 != -1) {
                        value1_2.getField11347().fill(value4x.x, value4x.y, value4x.x + 16, value4x.y + 16, field8649 | index2);
                    }
                }
            }
        }
    };

    private static final String field8619 = "Предметы";

    private static final String field8620 = "Нажми выстрелит заряженным арбалетом.";

    private static final String field8621 = "Держи возьмёт предмет в руку и использует.";

    private static final String field8622 = "Подсвечивание";

    private static final String field8623 = "Подсвечивать при здоровье";

    private static final String field8624 = "Подсвечивает лечащие предметы, когда здоровье не выше этого.";

    private static final float field8625 = 20.0F;

    private static final float field8626 = 8.0F;

    private static final String field8627 = "Зелье исцеление";

    private static final String field8628 = "Подсвечивает зелья мгновенного исцеления.";

    private static final String field8629 = "Чарка";

    private static final String field8630 = "Подсвечивает зачарованные яблоки.";

    private static final String field8631 = "Гепл";

    private static final String field8632 = "Подсвечивает золотые яблоки.";

    private static final String field8633 = "Хорус";

    private static final String field8634 = "Подсвечивает плоды хоруса.";

    private static final String field8635 = "Отжимать при выполнении";

    private static final String field8636 = "Сам отпускает использование, когда предмет доеден.";

    private static final long field8637 = 100L;

    private static final String field8638 = "Арбалет";

    private static final String field8639 = "нет заряженного";

    private static final String field8640 = "в кд ещё ";

    private static final String field8641 = "%.1fс";

    private static final float field8642 = 20.0F;

    private static final String field8643 = "использовано";

    private static final String TEXT_SPOOKYTIME = "SpookyTime";

    private static final int field8644 = 58879;

    private static final int field8645 = 16777215;

    private static final int field8646 = 14725168;

    private static final int field8647 = 10049023;

    private static final int field8648 = Integer.MIN_VALUE;

    private static final int field8649 = Integer.MIN_VALUE;

    public int operation2941(ItemStack itemStack1) {
        if (itemStack1.isEmpty()) {
            return -1;
        } else if (this.field8613.isValueRestored1601() && itemStack1.getItem() == Items.ENCHANTED_GOLDEN_APPLE) {
            return field8644;
        } else if (this.field8612.isValueRestored1601() && this.operation2947(itemStack1)) {
            return ((PotionContentsComponent) itemStack1.get(DataComponentTypes.POTION_CONTENTS)).getColor() & field8645;
        } else if (this.field8614.isValueRestored1601() && itemStack1.getItem() == Items.GOLDEN_APPLE) {
            return field8646;
        } else {
            return this.field8615.isValueRestored1601() && itemStack1.getItem() == Items.CHORUS_FRUIT ? field8647 : -1;
        }
    }

    private ItemHelper() {
        this.addSetting(new SeparatorSetting(field8619));
        for (ItemHelper.NestedType620 value4 : ItemHelper.NestedType620.values()) {
            value4.field8652 = this.addSetting(new KeybindSetting(value4.field8651, value4 == ItemHelper.NestedType620.CROSSBOW ? field8620 : field8621));
        }
        this.addSetting(new SeparatorSetting(field8622));
        this.field8611 = this.addSetting(new NumberSetting(field8623, field8624).operation2122(0.0F, field8625).operation2121(1.0F).operation2114(field8626));
        this.field8612 = this.addSetting(new BooleanSetting(field8627, field8628, false));
        this.field8613 = this.addSetting(new BooleanSetting(field8629, field8630, false));
        this.field8614 = this.addSetting(new BooleanSetting(field8631, field8632, false));
        this.field8615 = this.addSetting(new BooleanSetting(field8633, field8634, false));
        this.field8610 = this.addSetting(new BooleanSetting(field8635, field8636, true));
    }

    public boolean operation2943(ItemStack itemStack1_2) {
        return DELUXE_CLIENT.world != null && itemStack1_2.getItem() == Items.MACE ? EnchantmentHelper.getLevel(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.BREACH), itemStack1_2) >= 3 && EnchantmentHelper.getLevel(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.DENSITY), itemStack1_2) >= 5 : false;
    }

    private void operation2944(ItemHelper.NestedType620 value1_3) {
        if (value1_3.field8657 != -1) {
            if (value1_3.field8656 == -1) {
                DELUXE_CLIENT.player.getInventory().setSelectedSlot(value1_3.field8657);
                value1_3.field8657 = -1;
            } else if (DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                RecoveredType121.getInstance().operation1746(value1_3.field8656, value1_3.field8657, 1);
                value1_3.field8656 = -1;
                value1_3.field8657 = -1;
            }
        }
    }

    public boolean operation2945() {
        return DELUXE_CLIENT.player != null && (DELUXE_CLIENT.player.getHealth() <= this.field8611.getValueRestored2131() || ServerHelper.getInstance().isEnabled() && ServerHelper.getInstance().field12049.operation5067(TEXT_SPOOKYTIME));
    }

    public boolean operation2946() {
        if (!this.isEnabled()) {
            return false;
        } else {
            for (ItemHelper.NestedType620 value4_2 : ItemHelper.NestedType620.values()) {
                if (value4_2.field8653) {
                    return true;
                }
            }
            return false;
        }
    }

    private boolean operation2947(ItemStack itemStack1_3) {
        if (itemStack1_3.getItem() == Items.POTION && itemStack1_3.get(DataComponentTypes.POTION_CONTENTS) != null) {
            for (StatusEffectInstance value3_2 : ((PotionContentsComponent) itemStack1_3.get(DataComponentTypes.POTION_CONTENTS)).getEffects()) {
                if (value3_2.getEffectType() == StatusEffects.INSTANT_HEALTH) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    public int operation2948() {
        if (this.isEnabled() && DELUXE_CLIENT.player != null) {
            for (ItemHelper.NestedType620 value4_3 : ItemHelper.NestedType620.values()) {
                if (value4_3.field8653 && value4_3.field8656 == -1 && value4_3.field8657 != -1 && value4_3.field8657 != RecoveredType118.operation1682()) {
                    return value4_3.field8657;
                }
            }
            return -1;
        } else {
            return -1;
        }
    }

    public static ItemHelper getInstance() {
        if (field8609 == null) {
            field8609 = new ItemHelper();
        }
        return field8609;
    }

    public ItemHelper.NestedType620[] operation2953() {
        return ItemHelper.NestedType620.values();
    }

    public void operation2954(DrawContext drawContext1) {
        if (this.operation2945()) {
            int intValue2 = drawContext1.getScaledWindowWidth() / 2 - 91;
            for (int index4 = 0; index4 < 9; index4++) {
                int index3 = this.operation2941(DELUXE_CLIENT.player.getInventory().getStack(index4));
                if (index3 != -1) {
                    drawContext1.fill(intValue2 + 3 + index4 * 20, drawContext1.getScaledWindowHeight() - 19, intValue2 + 3 + index4 * 20 + 16, drawContext1.getScaledWindowHeight() - 3, field8648 | index3);
                }
            }
        }
    }

    private void operation2955() {
        if (System.currentTimeMillis() - this.field8616 >= field8637 && !RecoveredType33.getInstance().operation960() && !RecoveredType121.getInstance().operation1734()) {
            int intValue1 = CrossbowItem.isCharged(DELUXE_CLIENT.player.getMainHandStack()) ? RecoveredType118.operation1682() : (RecoveredType118.operation1686(value0 -> CrossbowItem.isCharged(value0), 0, 8) != -1 ? RecoveredType118.operation1686(value0_2 -> CrossbowItem.isCharged(value0_2), 0, 8) : RecoveredType118.operation1686(value0_3 -> CrossbowItem.isCharged(value0_3), 9, 35));
            if (intValue1 == -1) {
                RecoveredType282.operation4874(this.category.getIcon(), field8638, Text.literal(field8639).setStyle(Style.EMPTY.withColor(Formatting.RED)), true);
            } else if (DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(intValue1))) {
                RecoveredType282.operation4874(this.category.getIcon(), Formatting.strip(DELUXE_CLIENT.player.getInventory().getStack(intValue1).getName().getString()), Text.literal(field8640).setStyle(Style.EMPTY.withColor(Formatting.GRAY)).append(Text.literal(String.format(Locale.US, field8641, ((RecoveredType79) DELUXE_CLIENT.player.getItemCooldownManager()).remainingCooldownTicks(DELUXE_CLIENT.player.getInventory().getStack(intValue1)) / field8642)).setStyle(Style.EMPTY.withColor(Formatting.RED))), true);
            } else {
                this.field8616 = System.currentTimeMillis();
                RecoveredType282.operation4874(this.category.getIcon(), Formatting.strip(DELUXE_CLIENT.player.getInventory().getStack(intValue1).getName().getString()), Text.literal(field8643).setStyle(Style.EMPTY.withColor(Formatting.GREEN)), true);
                RecoveredType33.getInstance().operation967(DELUXE_CLIENT.player.getInventory().getStack(intValue1).copy(), true);
            }
        }
    }

    public static enum NestedType620 {

        CROSSBOW(Items.CROSSBOW, "Арбалет"), CHORUS_FRUIT(Items.CHORUS_FRUIT, "Плод хоруса"), GOLDEN_APPLE(Items.GOLDEN_APPLE, "Золотое яблоко"), HEAL_POTION(Items.POTION, "Зелье исцеления"), ENCHANTED_GOLDEN_APPLE(Items.ENCHANTED_GOLDEN_APPLE, "Зачар. яблоко");

        final Item field8650;

        final String field8651;

        KeybindSetting field8652;

        boolean field8653;

        boolean field8654;

        boolean field8655;

        int field8656 = -1;

        int field8657 = -1;

        private NestedType620(Item value3, String text4) {
            this.field8650 = value3;
            this.field8651 = text4;
        }

        public boolean operation2956(ItemStack itemStack1_4) {
            if (itemStack1_4.isEmpty()) {
                return false;
            } else {
                return this == HEAL_POTION ? ItemHelper.getInstance().operation2947(itemStack1_4) : itemStack1_4.getItem() == this.field8650;
            }
        }

        @Generated
        public Item getField8650() {
            return this.field8650;
        }

        @Generated
        public KeybindSetting getField8652() {
            return this.field8652;
        }
    }
}
