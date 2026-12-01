package client.utils;

import client.modules.render.Interface;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;

public final class RecoveredType158 {

    private static final Set<RegistryEntry<StatusEffect>> field11369 = Set.of(StatusEffects.STRENGTH, StatusEffects.SPEED, StatusEffects.FIRE_RESISTANCE, StatusEffects.RESISTANCE, StatusEffects.ABSORPTION, StatusEffects.REGENERATION);

    private static final List<RegistryEntry<StatusEffect>> field11370 = List.of(StatusEffects.SPEED, StatusEffects.STRENGTH, StatusEffects.REGENERATION, StatusEffects.FIRE_RESISTANCE, StatusEffects.WATER_BREATHING, StatusEffects.POISON);

    private static final RecoveredType158.NestedType518 field11371 = new RecoveredType158.NestedType518(RecoveredType158.TEXT_EXAMPLE_POTION, 0);

    private static long field11372;

    private static int field11373;

    private static final Map<RecoveredType19, RecoveredType158.NestedType518> field11374 = new EnumMap<>(RecoveredType19.class);

    private static final Map<RegistryEntry<StatusEffect>, RecoveredType158.NestedType518> field11375 = new IdentityHashMap<>();

    private static final List<RecoveredType158.NestedType518> field11376 = new ArrayList<>();

    private static final RecoveredType53 field11377 = new RecoveredType53();

    private static final RecoveredType53 field11378 = new RecoveredType53();

    private static final RecoveredType53 field11379 = new RecoveredType53();

    private static final RecoveredType53 field11380 = new RecoveredType53();

    private static float field11381;

    private static float field11382;

    private static final String TEXT_POTIONS = "Potions";

    private static final float field11383 = 13.0F;

    private static final float field11384 = 8.0F;

    private static final float field11385 = 14.0F;

    private static final double field11386 = 0.4;

    private static final double field11387 = 0.6;

    private static final double field11388 = 0.6;

    private static final double field11389 = 0.6;

    private static final float field11390 = 0.001F;

    private static final String TEXT_POTIONS_2 = "potions";

    private static final String TEXT_POTIONS_3 = "potions";

    private static final String TEXT_POTIONS_4 = "Potions";

    private static final float field11391 = 15.0F;

    private static final float field11392 = 13.0F;

    private static final float field11393 = 8.0F;

    private static final float field11394 = -1.0F;

    private static final double field11395 = 0.001;

    private static final double field11396 = 0.001;

    private static final long field11397 = 10000L;

    private static final float field11398 = 1000.0F;

    private static final float field11399 = 10.0F;

    private static final double field11400 = 0.001;

    private static final double field11401 = 0.6;

    private static final float field11402 = -1.0F;

    private static final float field11403 = 6.0F;

    private static final float field11404 = 6.0F;

    private static final float field11405 = 6.0F;

    private static final float field11406 = 0.001F;

    private static final float field11407 = 8.0F;

    private static final float field11408 = 11.0F;

    private static final float field11409 = 8.0F;

    private static final float field11410 = 0.25F;

    private static final float field11411 = 5.5F;

    private static final float field11412 = 3.0F;

    private static final float field11413 = 8.0F;

    private static final float field11414 = 5.5F;

    private static final float field11415 = 4.0F;

    private static final float field11416 = 8.0F;

    private static final float field11417 = 6.0F;

    private static final float field11418 = 11.0F;

    private static final int field11419 = -44976;

    private static final float field11420 = 4.0F;

    private static final float field11421 = 6.0F;

    private static final float field11422 = 4.0F;

    private static final float field11423 = 6.0F;

    private static final float field11424 = 4.0F;

    private static final float field11425 = 6.0F;

    private static final float field11426 = 6.0F;

    private static final String TEXT_INF = "INF";

    private static final double field11427 = 0.001;

    private static final double field11428 = 0.001;

    private static final String TEXT_EXAMPLE_POTION = "Example Potion";

    static int operation3872(RegistryEntry<StatusEffect> entry0) {
        if (field11369.contains(entry0)) {
            return 0;
        } else {
            StatusEffectCategory value1_2 = ((StatusEffect) entry0.value()).getCategory();
            if (value1_2 == StatusEffectCategory.BENEFICIAL) {
                return 1;
            } else {
                return value1_2 == StatusEffectCategory.NEUTRAL ? 2 : 3;
            }
        }
    }

    static {
        field11378.operation1166(1.0);
    }

    private static String operation3874(StatusEffectInstance value0) {
        if (value0.isInfinite()) {
            return TEXT_INF;
        } else {
            int intValue1 = value0.getDuration() / 20;
            int intValue2_2 = intValue1 / 60;
            int intValue3 = intValue1 % 60;
            return intValue2_2 > 0 ? intValue2_2 + "м " + intValue3 + "с" : intValue3 + "с";
        }
    }

    private static void operation3875(float floatValue0, float floatValue1, float floatValue2, RecoveredType158.NestedType518 value3) {
        float floatValue4 = value3.field9478.operation1174() * floatValue2;
        if (!(floatValue4 <= field11406)) {
            float floatValue5 = RecoveredType243.operation2439(floatValue4);
            float floatValue6 = operation3878(value3);
            float floatValue7 = RecoveredType243.operation2432(field11407, floatValue6);
            float floatValue8 = RecoveredType243.operation2441(operation3880(value3));
            float floatValue9 = floatValue0 - floatValue5;
            float floatValue10 = floatValue0 + field11380.operation1174() + 2.0F - floatValue5;
            float floatValue11 = RecoveredType243.operation2440(floatValue1);
            RecoveredType243.operation2436(floatValue9, floatValue1, floatValue7, field11408, floatValue4);
            float floatValue12 = floatValue9 + 2.0F + field11409 + 1.0F;
            float floatValue13 = floatValue12 + field11410;
            RecoveredType243.operation2435(floatValue12, floatValue1 + field11411, floatValue4, field11412);
            if (value3.field11432 != null) {
                RecoveredType94.operation3339(floatValue4);
                RecoveredType94.operation3302(value3.field11432.getEffectType(), floatValue9 + (floatValue13 - floatValue9 - field11413) / 2.0F, floatValue1 + field11414 - field11415, field11416);
                RecoveredType94.operation3415();
            }
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field11431, floatValue13 + (floatValue9 + floatValue7 - floatValue13 - floatValue6) / 2.0F, floatValue11, field11417, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4));
            RecoveredType243.operation2436(floatValue10, floatValue1, floatValue8, field11418, floatValue4);
            boolean flag14 = value3.field11432 != null && ((StatusEffect) value3.field11432.getEffectType().value()).getCategory() == StatusEffectCategory.HARMFUL;
            int intValue15 = RecoveredType293.operation4922(flag14 ? field11419 : -1, floatValue4);
            if (value3.field11435 != null) {
                RecoveredType267.operation4837(RecoveredType95.SEMI_BOLD, value3.field11435, floatValue10 + field11420, floatValue11, field11421, RecoveredType293.operation4922(-1, floatValue4));
            } else {
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field11429, floatValue10 + field11422, floatValue11, field11423, intValue15);
            }
            if (!value3.field11430.isEmpty()) {
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field11430, floatValue10 + field11424 + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value3.field11429, field11425), floatValue11, field11426, RecoveredType293.operation4922(RecoveredType7.field403, floatValue4));
            }
        }
    }

    public static float operation3877(MinecraftClient client0, float floatValue1_2, float floatValue2_2) {
        operation3881(client0);
        float floatValue3 = RecoveredType243.operation2430(TEXT_POTIONS);
        float floatValue4_2 = 0.0F;
        float floatValue5_2 = 0.0F;
        float floatValue6_2 = field11383;
        for (RecoveredType158.NestedType518 value8 : field11376) {
            floatValue4_2 = Math.max(floatValue4_2, RecoveredType243.operation2432(field11384, operation3878(value8)));
            floatValue5_2 = Math.max(floatValue5_2, RecoveredType243.operation2441(operation3880(value8)));
            floatValue6_2 += field11385 * value8.field9478.operation1174();
        }
        float floatValue17 = floatValue4_2 + (floatValue4_2 > 0.0F && floatValue5_2 > 0.0F ? 2.0F : 0.0F) + floatValue5_2;
        float floatValue18 = Math.max(floatValue3, Math.max(floatValue17, 1.0F));
        boolean flag9 = !field11376.isEmpty() || RecoveredType44.operation1132();
        field11377.operation1171();
        field11377.operation1173(flag9 ? 1.0 : 0.0, field11386, RecoveredType189.field12307);
        field11378.operation1171();
        if (!field11376.isEmpty()) {
            field11378.operation1173(Math.max(floatValue18, 1.0F), field11387, RecoveredType189.field12307);
        }
        field11379.operation1171();
        if (!field11376.isEmpty()) {
            field11379.operation1173(Math.max(floatValue18, 1.0F), field11388, RecoveredType189.field12307);
        }
        field11380.operation1171();
        if (!field11376.isEmpty()) {
            field11380.operation1173(Math.max(floatValue4_2, 0.0F), field11389, RecoveredType189.field12307);
        }
        field11381 = field11378.operation1174();
        field11382 = Math.max(floatValue6_2, 1.0F);
        float floatValue10_2 = field11377.operation1174();
        if (floatValue10_2 <= field11390) {
            return 0.0F;
        } else {
            float[] floatValue11_2 = RecoveredType57.operation1303(TEXT_POTIONS_2, floatValue1_2 - field11381, floatValue2_2);
            float floatValue12_2 = floatValue11_2[0];
            float floatValue13_2 = floatValue11_2[1];
            RecoveredType57.operation1281(TEXT_POTIONS_3, floatValue12_2, floatValue13_2, field11381, field11382);
            RecoveredType44.operation1128(floatValue12_2 + field11381 / 2.0F, floatValue13_2 + field11382 / 2.0F, floatValue10_2);
            RecoveredType243.operation2438(floatValue12_2, floatValue13_2, Math.max(field11379.operation1174(), 1.0F), floatValue10_2, RecoveredType286.POTIONS, TEXT_POTIONS_4);
            float floatValue14 = floatValue13_2 + field11391;
            for (RecoveredType158.NestedType518 value16 : field11376) {
                operation3875(floatValue12_2, floatValue14, floatValue10_2, value16);
                floatValue14 += field11392 * value16.field9478.operation1174();
            }
            RecoveredType44.operation1134();
            return field11382 * floatValue10_2 + field11393 * floatValue10_2;
        }
    }

    private static float operation3878(RecoveredType158.NestedType518 value0_2) {
        if (value0_2.field11437 < 0.0F) {
            value0_2.field11437 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_2.field11431, field11403);
        }
        return value0_2.field11437;
    }

    private static void operation3879(MinecraftClient client0_2) {
        field11374.values().forEach(value0x -> value0x.field9479 = false);
        if (client0_2.player != null && client0_2.world != null && Interface.getInstance().field11099.isValueRestored1601() && RecoveredType19.operation725()) {
            RecoveredType164.operation1905(client0_2.world);
            for (RecoveredType19 value2 : RecoveredType164.operation1903(client0_2.player).keySet()) {
                StatusEffectInstance value3_2 = value2.operation722(client0_2.player);
                if (value3_2 != null) {
                    RecoveredType158.NestedType518 value4 = field11374.computeIfAbsent(value2, value0x_2 -> {
                        RecoveredType158.NestedType518 value1_3 = new RecoveredType158.NestedType518(value0x_2.getField735(), 0);
                        value1_3.field11435 = value0x_2.getField733();
                        return value1_3;
                    });
                    for (RecoveredType19.NestedType454 value6 : value2.getField732()) {
                        RecoveredType158.NestedType518 value7 = field11375.get(value6.effect());
                        if (value7 != null) {
                            value7.field9479 = false;
                        }
                    }
                    value4.field11432 = value3_2;
                    operation3884(value4, value3_2);
                    value4.field9479 = true;
                }
            }
        }
    }

    private static float operation3880(RecoveredType158.NestedType518 value0_3) {
        if (value0_3.field11438 < 0.0F) {
            value0_3.field11438 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_3.field11429, field11404) + RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_3.field11430, field11405);
        }
        return value0_3.field11438;
    }

    private static void operation3881(MinecraftClient client0_3) {
        field11376.clear();
        field11375.values().forEach(value0x_3 -> value0x_3.field9479 = false);
        if (client0_3.player != null) {
            for (StatusEffectInstance value2_2 : client0_3.player.getStatusEffects()) {
                RecoveredType158.NestedType518 value3_3 = field11375.computeIfAbsent(value2_2.getEffectType(), RecoveredType158.NestedType518::new);
                int index4 = value2_2.getAmplifier();
                if (index4 != value3_3.field11434) {
                    value3_3.field11434 = index4;
                    value3_3.field11430 = index4 > 0 ? " " + (index4 + 1) : "";
                    value3_3.field11438 = field11394;
                }
                value3_3.field11432 = value2_2;
                operation3884(value3_3, value2_2);
                value3_3.field9479 = true;
            }
        }
        operation3879(client0_3);
        for (RecoveredType158.NestedType518 value9 : field11375.values()) {
            if (value9.field9479 || value9.field9478.operation1174() > field11395) {
                field11376.add(value9);
            }
        }
        for (RecoveredType158.NestedType518 value10 : field11374.values()) {
            if (value10.field9479 || value10.field9478.operation1174() > field11396) {
                field11376.add(value10);
            }
        }
        field11375.entrySet().removeIf(value0x_4 -> !value0x_4.getValue().field9479 && value0x_4.getValue().field9478.operation1174() <= field11428 && value0x_4.getValue().field9478.operation1175());
        field11374.entrySet().removeIf(value0x_5 -> !value0x_5.getValue().field9479 && value0x_5.getValue().field9478.operation1174() <= field11427 && value0x_5.getValue().field9478.operation1175());
        field11371.field9479 = field11376.isEmpty() && RecoveredType44.operation1132();
        if (field11371.field9479) {
            long timestamp7 = System.currentTimeMillis();
            float floatValue12_3 = (float) (field11397 - (timestamp7 - field11372)) / field11398;
            if (floatValue12_3 <= 0.0F) {
                field11372 = timestamp7;
                field11373++;
                floatValue12_3 = field11399;
            }
            field11371.field11432 = new StatusEffectInstance(field11370.get(field11373 % field11370.size()), (int) Math.ceil(Math.max(1.0F, floatValue12_3)) * 20, 0);
            operation3884(field11371, field11371.field11432);
        } else {
            field11372 = 0L;
        }
        if (field11371.field9479 || field11371.field9478.operation1174() > field11400) {
            field11376.add(field11371);
        }
        field11376.sort(Comparator.<RecoveredType158.NestedType518, Integer>comparing(value0x_6 -> value0x_6.field11433).thenComparing(Comparator.<RecoveredType158.NestedType518>comparingDouble(value0x_7 -> operation3880(value0x_7)).reversed()));
        for (RecoveredType158.NestedType518 value11 : field11376) {
            value11.field9478.operation1171();
            value11.field9478.operation1173(value11.field9479 ? 1.0 : 0.0, field11401, RecoveredType189.field12307);
        }
    }

    private static void operation3884(RecoveredType158.NestedType518 value0_4, StatusEffectInstance value1) {
        int intValue2_3 = value1.isInfinite() ? -1 : value1.getDuration() / 20;
        if (intValue2_3 != value0_4.field11436 || value0_4.field11431 == null) {
            value0_4.field11436 = intValue2_3;
            value0_4.field11431 = operation3874(value1);
            value0_4.field11437 = field11402;
        }
    }

    private RecoveredType158() {
    }

    private static final class NestedType518 extends RecoveredType347 {

        final String field11429;

        String field11430 = "";

        String field11431 = "";

        StatusEffectInstance field11432;

        final int field11433;

        int field11434 = -1;

        Text field11435;

        int field11436 = -2;

        float field11437;

        float field11438;

        private static final float field11439 = -1.0F;

        private static final float field11440 = -1.0F;

        private static final float field11441 = -1.0F;

        private static final float field11442 = -1.0F;

        NestedType518(String text1, int intValue2) {
            this.field11437 = field11441;
            this.field11438 = field11442;
            this.field11429 = text1;
            this.field11433 = intValue2;
        }

        NestedType518(RegistryEntry<StatusEffect> entry1) {
            this.field11437 = field11439;
            this.field11438 = field11440;
            this.field11429 = ((StatusEffect) entry1.value()).getName().getString();
            this.field11433 = RecoveredType158.operation3872(entry1);
        }
    }
}
