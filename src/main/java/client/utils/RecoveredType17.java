package client.utils;

import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BiPredicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;

public record RecoveredType17(String name, ItemStack displayStack, Item item, String category, ArrayList<String> tooltip, ArrayList<RecoveredType41> attributes, ArrayList<RecoveredType18> effects, ArrayList<RecoveredType62> enchantments, ArrayList<Pair<String, String>> tags) implements MinecraftAccess {

    public static final BiPredicate<ItemStack, RecoveredType17> CHECKER = (value0, value1) -> {
        if (value0.getItem() != value1.item) {
            return false;
        } else {
            for (RecoveredType62 value3 : value1.enchantments) {
                int index4 = 0;
                for (Entry entry6 : value0.getEnchantments().getEnchantmentEntries()) {
                    if (((RegistryEntry) entry6.getKey()).matchesKey(value3.enchantment())) {
                        index4 = entry6.getIntValue();
                    }
                }
                if (index4 != value3.level()) {
                    return false;
                }
            }
            if (!value1.attributes.isEmpty()) {
                AttributeModifiersComponent value8 = (AttributeModifiersComponent) value0.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
                if (value8 == null) {
                    return false;
                }
                for (RecoveredType41 value16 : value1.attributes) {
                    if (value8.modifiers().stream().noneMatch(value1x -> value16.attribute().value() == value1x.attribute().value() && value16.amount() == value1x.modifier().value() && value16.operation() == value1x.modifier().operation())) {
                        return false;
                    }
                }
            }
            if (!value1.tooltip.isEmpty()) {
                if (DELUXE_CLIENT.player == null) {
                    return false;
                }
                for (String text13 : value1.tooltip) {
                    if (value0.getTooltip(TooltipContext.create(DELUXE_CLIENT.world), DELUXE_CLIENT.player, TooltipType.BASIC).stream().noneMatch(value1x_2 -> text13.equalsIgnoreCase(Formatting.strip(value1x_2.getString())))) {
                        return false;
                    }
                }
            }
            if (!value1.effects.isEmpty()) {
                PotionContentsComponent value10 = (PotionContentsComponent) value0.get(DataComponentTypes.POTION_CONTENTS);
                if (value10 == null) {
                    return false;
                }
                for (RecoveredType18 value17 : value1.effects) {
                    boolean flag19 = false;
                    for (StatusEffectInstance value7 : value10.getEffects()) {
                        if (value7.getEffectType().value() == value17.effect().value() && value7.getDuration() >= value17.durationTicks() && value7.getAmplifier() >= value17.amplifier()) {
                            flag19 = true;
                        }
                    }
                    if (!flag19) {
                        return false;
                    }
                }
            }
            if (!value1.tags.isEmpty()) {
                NbtComponent value11 = (NbtComponent) value0.get(DataComponentTypes.CUSTOM_DATA);
                if (value11 == null) {
                    return false;
                }
                for (Pair value18 : value1.tags) {
                    if (!value11.copyNbt().getCompoundOrEmpty("PublicBukkitValues").getString((String) value18.getFirst(), "").equalsIgnoreCase((String) value18.getSecond())) {
                        return false;
                    }
                }
            }
            return true;
        }
    };

    public ItemStack displayStack() {
        return this.displayStack.isEmpty() ? this.item.getDefaultStack() : this.displayStack;
    }

    public static final class NestedType453 {

        private String field721;

        private String field722;

        private ItemStack field723;

        private Item field724;

        private ArrayList<String> field725;

        private ArrayList<RecoveredType41> field726;

        private ArrayList<RecoveredType18> field727;

        private ArrayList<RecoveredType62> field728;

        private ArrayList<Pair<String, String>> field729;

        private static final String field730 = "Прочее";

        private static final String TEXT_NO_ITEM_IN_BUILDER = "No item in Builder";

        private static final String TEXT_NO_NAME_IN_BUILDER = "No name in Builder";

        public RecoveredType17.NestedType453 operation702(RecoveredType41... value1_2) {
            this.field726.addAll(Arrays.asList(value1_2));
            return this;
        }

        @SafeVarargs
        public final RecoveredType17.NestedType453 operation703(Pair<String, String>... value1_3) {
            this.field729.addAll(Arrays.asList(value1_3));
            return this;
        }

        public RecoveredType17.NestedType453 operation704(String... text1) {
            this.field725.addAll(Arrays.asList(text1));
            return this;
        }

        public RecoveredType17.NestedType453 withField724(Item value1_4) {
            this.field724 = value1_4;
            return this;
        }

        public RecoveredType17.NestedType453 withField721(String text1_2) {
            this.field721 = text1_2;
            return this;
        }

        public RecoveredType17.NestedType453 operation707(RecoveredType62... value1_5) {
            this.field728.addAll(Arrays.asList(value1_5));
            return this;
        }

        public RecoveredType17 operation708() {
            if (this.field724 == null) {
                throw new IllegalArgumentException(TEXT_NO_ITEM_IN_BUILDER);
            } else if (this.field721 != null && !this.field721.isEmpty()) {
                return new RecoveredType17(this.field721, this.field723, this.field724, this.field722, this.field725, this.field726, this.field727, this.field728, this.field729);
            } else {
                throw new IllegalArgumentException(TEXT_NO_NAME_IN_BUILDER);
            }
        }

        public NestedType453() {
            this.field722 = field730;
            this.field723 = ItemStack.EMPTY;
            this.field725 = new ArrayList<>();
            this.field726 = new ArrayList<>();
            this.field727 = new ArrayList<>();
            this.field728 = new ArrayList<>();
            this.field729 = new ArrayList<>();
        }

        public RecoveredType17.NestedType453 operation709(RecoveredType18... value1_6) {
            this.field727.addAll(Arrays.asList(value1_6));
            return this;
        }

        public RecoveredType17.NestedType453 withField722(String text1_3) {
            this.field722 = text1_3;
            return this;
        }

        public RecoveredType17.NestedType453 withField723(ItemStack itemStack1) {
            this.field723 = itemStack1;
            return this;
        }
    }
}
