package client.utils;

import client.mixins.BossBarHudAccessor;
import client.modules.combat.AttackAura;
import client.modules.player.ServerHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType166 implements MinecraftAccess {

    private static final EquipmentSlot[] field4810 = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    private static final HashMap<String, Item> field4811 = new HashMap<>();

    private static final HashMap<String, Item> field4812 = new HashMap<>();

    private static final HashMap<Item, Integer> field4813 = new HashMap<>();

    private static final HashMap<Item, Long> field4814 = new HashMap<>();

    private static final HashMap<UUID, RecoveredType166.NestedType530> field4815 = new HashMap<>();

    private static final HashSet<Integer> field4816 = new HashSet<>();

    private static final RecoveredType53 field4817 = new RecoveredType53();

    private static final RecoveredType53 field4818 = new RecoveredType53();

    private static final RecoveredType53 field4819 = new RecoveredType53();

    private static final RecoveredType53 field4820 = new RecoveredType53();

    private static final RecoveredType53 field4821 = new RecoveredType53();

    private static final RecoveredType53 field4822 = new RecoveredType53();

    private static final RecoveredType53 field4823 = new RecoveredType53();

    private static UUID field4824;

    private static long field4825;

    private static boolean field4826;

    private static long field4827;

    private static ClientWorld field4828;

    private static RecoveredType166.NestedType530 field4829;

    private static int field4830 = -1;

    private static UUID field4831;

    private static final long field4832 = 2500L;

    private static final long field4833 = 2500L;

    private static final double field4834 = 36.0;

    private static final long field4835 = 2500L;

    private static final double field4836 = 36.0;

    private static final String field4837 = "minecraft:instant_health";

    private static final double field4838 = 0.6;

    private static final double field4839 = 0.6;

    private static final float field4840 = 0.001F;

    private static final float field4841 = 0.001F;

    private static final double field4842 = 0.4;

    private static final float field4843 = 15.0F;

    private static final String TEXT_TARGET = "Target";

    private static final double field4844 = 0.6;

    private static final double field4845 = 0.6;

    private static final double field4846 = 0.6;

    private static final float field4847 = 13.0F;

    private static final float field4848 = 14.0F;

    private static final float field4849 = 17.0F;

    private static final float field4850 = 0.001F;

    private static final String TEXT_TARGET_2 = "Target";

    private static final String TEXT_TARGET_3 = "Target";

    private static final String TEXT_TARGET_4 = "Target";

    private static final float field4851 = 15.0F;

    private static final float field4852 = 15.0F;

    private static final float field4853 = 13.0F;

    private static final float field4854 = 12.5F;

    private static final float field4855 = 6.0F;

    private static final float field4856 = 3.0F;

    private static final float field4857 = 7.0F;

    private static final float field4858 = 4.0F;

    private static final float field4859 = 6.0F;

    private static final float field4860 = 0.001F;

    private static final float field4861 = 1.5F;

    private static final float field4862 = 11.0F;

    private static final float field4863 = 8.0F;

    private static final float field4864 = 8.0F;

    private static final float field4865 = 3.0F;

    private static final float field4866 = 0.25F;

    private static final float field4867 = 0.125F;

    private static final float field4868 = 0.125F;

    private static final float field4869 = 0.25F;

    private static final float field4870 = 0.25F;

    private static final float field4871 = 12.5F;

    private static final float field4872 = 6.0F;

    private static final float field4873 = 12.5F;

    private static final float field4874 = 6.0F;

    private static final float field4875 = 3.0F;

    private static final float field4876 = 0.5F;

    private static final float field4877 = 8.0F;

    private static final float field4878 = 7.0F;

    private static final float field4879 = 11.0F;

    private static final float field4880 = 4.0F;

    private static final float field4881 = 6.0F;

    private static final float field4882 = 0.001F;

    private static final float field4883 = 15.0F;

    private static final float field4884 = 13.0F;

    private static final float field4885 = 13.0F;

    private static final float field4886 = 3.0F;

    private static final float field4887 = 2.1F;

    private static final float field4888 = 2.1F;

    private static final float field4889 = 8.8F;

    private static final float field4890 = 13.0F;

    private static final float field4891 = 1.5F;

    private static final float field4892 = 5.0F;

    private static final float field4893 = 7.0F;

    private static final float field4894 = 5.0F;

    private static final String field4895 = "99";

    private static final float field4896 = 6.5F;

    private static final float field4897 = 13.0F;

    private static final float field4898 = 11.0F;

    private static final float field4899 = 6.5F;

    private static final int field4900 = -50384;

    private static final float field4901 = 0.9F;

    private static final double field4902 = 0.01;

    private static final float field4903 = 90.0F;

    private static final double field4904 = 0.25;

    private static final long field4905 = 2000L;

    private static final String TEXT_EXAMPLE_PLAYER = "Example Player";

    private static final long field4906 = 3000L;

    private static final String field4907 = "minecraft:entity.illusioner.mirror_move";

    private static final String field4908 = "minecraft:entity.blaze.shoot";

    private static final String field4909 = "minecraft:entity.wind_charge.throw";

    public static void operation1908(Item value0) {
        field4814.put(value0, System.currentTimeMillis());
    }

    private static void operation1909(MinecraftClient client0, long longValue1) {
        RecoveredType166.NestedType530 value3 = field4824 == null ? null : field4815.get(field4824);
        if (value3 != null) {
            for (Entity entity5 : client0.world.getEntities()) {
                if (entity5 instanceof ProjectileEntity entity6 && !field4816.contains(entity5.getId()) && entity6.getOwner() != null) {
                    field4816.add(entity5.getId());
                    if (entity6.getOwner().getUuid().equals(field4824)) {
                        if (entity5 instanceof ThrownItemEntity entity7 && !entity7.getStack().isEmpty()) {
                            value3.operation1930(entity7.getStack().getItem(), longValue1);
                        } else if (entity5.getType() == EntityType.WIND_CHARGE) {
                            value3.operation1930(Items.WIND_CHARGE, longValue1);
                        } else if (entity5.getType() == EntityType.SMALL_FIREBALL) {
                            value3.operation1930(Items.FIRE_CHARGE, longValue1);
                        }
                    }
                }
            }
            if (field4816.size() > 256) {
                field4816.clear();
            }
        }
    }

    static {
        field4813.put(Items.DRIED_KELP, 10);
        field4813.put(Items.NETHERITE_SCRAP, 10);
        field4813.put(Items.SNOWBALL, 20);
        field4813.put(Items.ENDER_EYE, 60);
        field4813.put(Items.FIRE_CHARGE, 30);
        field4813.put(Items.SUGAR, 60);
        field4813.put(Items.ENCHANTED_GOLDEN_APPLE, 150);
        field4813.put(Items.GOLDEN_APPLE, 30);
        field4812.put(field4907, Items.ENDER_EYE);
        field4811.put(field4908, Items.FIRE_CHARGE);
        field4811.put(field4909, Items.WIND_CHARGE);
    }

    private static boolean operation1910(ItemStack itemStack0) {
        return operation1918(itemStack0) && operation1912(itemStack0) <= 0 || itemStack0.isOf(Items.ENCHANTED_GOLDEN_APPLE) || itemStack0.isOf(Items.GOLDEN_APPLE) || itemStack0.isOf(Items.GOLDEN_CARROT);
    }

    private static float operation1911(MinecraftClient client0_2, RecoveredType166.NestedType530 value1) {
        float floatValue2_4 = 0.0F;
        if (client0_2.player != null && value1.field4924 != null) {
            double doubleValue3_2 = value1.field4924.x - client0_2.player.getX();
            double doubleValue5_2 = value1.field4924.z - client0_2.player.getZ();
            if (doubleValue3_2 * doubleValue3_2 + doubleValue5_2 * doubleValue5_2 >= field4902) {
                floatValue2_4 = (float) Math.toDegrees(Math.atan2(doubleValue5_2, doubleValue3_2)) - field4903 - RecoveredType230.operation4555();
            }
        }
        field4823.operation1171();
        field4823.operation1173(field4823.operation1174() + MathHelper.wrapDegrees(floatValue2_4 - field4823.operation1174()), field4904, RecoveredType189.field12307);
        return field4823.operation1174();
    }

    private RecoveredType166() {
    }

    private static int operation1912(ItemStack itemStack0_2) {
        for (ServerHelper.NestedType539 value2 : ServerHelper.getInstance().getField12059()) {
            if (value2.getField12195().operation3280() && value2.operation4072(itemStack0_2)) {
                return 3;
            }
        }
        return 0;
    }

    private static void operation1913(RecoveredType166.NestedType530 value0_2, float floatValue1, float floatValue2, float floatValue3) {
        if (!(floatValue3 <= field4882) && !value0_2.field4918.isEmpty()) {
            float floatValue4_2 = RecoveredType243.operation2439(floatValue3);
            ArrayList list5 = new ArrayList<>(value0_2.field4918.values());
            for (int index6 = 0; index6 < list5.size(); index6++) {
                RecoveredType166.NestedType529 value7 = (RecoveredType166.NestedType529) list5.get(list5.size() - 1 - index6);
                float floatValue8 = floatValue1 + index6 * field4883 - floatValue4_2;
                RecoveredType243.operation2442(floatValue8, floatValue2, field4884, field4885, floatValue3, field4886);
                RecoveredType86.operation1554(value7.field4910, Math.round((floatValue8 + field4887) * 2.0F) / 2.0F, Math.round((floatValue2 + field4888) * 2.0F) / 2.0F, field4889, RecoveredType63.noDecorations(floatValue3).glint(RecoveredType72.OFF));
                if (value7.field4910.getCount() > 1) {
                    RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(value7.field4910.getCount()), floatValue8 + field4890 - field4891 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(value7.field4910.getCount()), field4892), floatValue2 + field4893, field4894, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue3));
                }
                int index9 = value7.operation1925(System.currentTimeMillis());
                if (index9 > 0) {
                    String text10 = index9 > 99 ? field4895 : String.valueOf(index9);
                    float floatValue11 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text10, field4896);
                    RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text10, floatValue8 + (field4897 - floatValue11) / 2.0F, floatValue2 + field4898, field4899, RecoveredType293.operation4922(field4900, floatValue3 * field4901));
                }
            }
        }
    }

    public static void operation1914(boolean flag0, boolean flag1) {
        RecoveredType166.NestedType530 value2_2 = field4824 == null ? null : field4815.get(field4824);
        if (value2_2 != null) {
            Item value3_2 = flag0 ? Items.NETHERITE_SCRAP : Items.DRIED_KELP;
            if (System.currentTimeMillis() - field4814.getOrDefault(value3_2, 0L) >= field4832) {
                value2_2.operation1930(value3_2, System.currentTimeMillis());
                RecoveredType166.NestedType529 value4 = value2_2.field4918.get(value3_2);
                if (value4 != null) {
                    value4.field4914 = flag1 ? 15 : 10;
                }
            }
        }
    }

    public static void operation1915(PlayerEntity player0) {
        field4824 = player0.getUuid();
    }

    private static int operation1916(ItemStack itemStack0_3) {
        return operation1918(itemStack0_3) ? 15 : field4813.getOrDefault(itemStack0_3.getItem(), 0);
    }

    private static void operation1917(MinecraftClient client0_3) {
        if (client0_3.player != null && client0_3.world != null) {
            if (client0_3.world != field4828) {
                field4828 = client0_3.world;
                field4824 = null;
                field4826 = false;
                field4815.clear();
            }
            long timestamp1 = System.currentTimeMillis();
            if (field4824 != null && client0_3.inGameHud != null) {
                if (!((BossBarHudAccessor) client0_3.inGameHud.getBossBarHud()).getEvents().isEmpty()) {
                    field4826 = true;
                    field4827 = 0L;
                } else if (field4826 && field4827 == 0L) {
                    field4827 = timestamp1;
                } else if (field4826 && timestamp1 - field4827 > field4905) {
                    field4824 = null;
                    field4826 = false;
                    field4827 = 0L;
                    field4815.clear();
                }
            }
            PlayerEntity player3 = AttackAura.getInstance().isEnabled() && AttackAura.getInstance().getField8685() instanceof PlayerEntity player4 ? player4 : null;
            if (player3 != null && !RecoveredType191.operation2041(player3.getGameProfile().name())) {
                field4825 = timestamp1;
                if (!player3.getUuid().equals(field4824)) {
                    field4824 = player3.getUuid();
                    field4826 = false;
                    field4827 = 0L;
                }
            }
            boolean flag8 = field4824 != null && field4824.equals(client0_3.player.getUuid());
            if (player3 != null || !RecoveredType44.operation1132() || field4824 != null && !flag8) {
                if (field4824 != null && (!flag8 || RecoveredType44.operation1132()) && (player3 != null || timestamp1 - field4825 <= field4906 || field4826 || RecoveredType44.operation1132())) {
                    if (client0_3.player.age != field4830 || !field4824.equals(field4831) || !field4815.containsKey(field4824)) {
                        field4830 = client0_3.player.age;
                        field4831 = field4824;
                        PlayerEntity player9 = null;
                        for (PlayerEntity player7 : client0_3.world.getPlayers()) {
                            if (player7.getUuid().equals(field4824)) {
                                player9 = player7;
                            }
                        }
                        if (player9 != null && RecoveredType12.operation673(player9) <= 0.0F) {
                            field4815.clear();
                            field4824 = null;
                        } else if (player9 != null || field4815.containsKey(field4824)) {
                            if (player9 != null) {
                                field4815.computeIfAbsent(field4824, RecoveredType166.NestedType530::new).operation1927(client0_3, player9, timestamp1);
                            }
                            field4815.keySet().removeIf(value0x -> !value0x.equals(field4824));
                            operation1909(client0_3, timestamp1);
                        }
                    }
                } else {
                    field4815.clear();
                    field4824 = null;
                }
            } else {
                field4824 = client0_3.player.getUuid();
                field4815.computeIfAbsent(field4824, RecoveredType166.NestedType530::new).operation1927(client0_3, client0_3.player, timestamp1);
                field4815.get(field4824).field4920 = TEXT_EXAMPLE_PLAYER;
            }
        }
    }

    private static boolean operation1918(ItemStack itemStack0_4) {
        for (StatusEffectInstance value2_3 : ((PotionContentsComponent) itemStack0_4.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).getEffects()) {
            if (value2_3.getEffectType().getIdAsString().equals(field4837)) {
                return true;
            }
        }
        return false;
    }

    private static float operation1919(RecoveredType166.NestedType530 value0_3) {
        return RecoveredType243.operation2441(RecoveredType267.operation4834(RecoveredType95.SEMI, (int) value0_3.field4923 + "HP", field4859));
    }

    public static void operation1920(MinecraftClient client0_4, float floatValue1_2, float floatValue2_2) {
        operation1917(client0_4);
        RecoveredType166.NestedType530 value3_3 = field4824 == null ? null : field4815.get(field4824);
        if (value3_3 != null) {
            field4829 = value3_3;
        }
        field4818.operation1171();
        field4818.operation1173(value3_3 != null ? 1.0 : 0.0, field4838, RecoveredType189.field12307);
        field4822.operation1171();
        field4822.operation1173(value3_3 != null && !value3_3.field4918.isEmpty() ? 1.0 : 0.0, field4839, RecoveredType189.field12307);
        field4817.operation1171();
        field4817.operation1173(value3_3 == null && !(field4818.operation1174() > field4840) && !(field4822.operation1174() > field4841) ? 0.0 : 1.0, field4842, RecoveredType189.field12307);
        if (field4829 != null) {
            RecoveredType166.NestedType530 value4_2 = field4829;
            float floatValue5_2 = operation1922(value4_2);
            float floatValue6_2 = operation1919(value4_2);
            float floatValue7 = Math.max(floatValue5_2 + 2.0F + floatValue6_2, value4_2.field4918.size() * field4843 - 2.0F);
            float floatValue8_2 = Math.max(Math.max(RecoveredType243.operation2430(TEXT_TARGET), floatValue7), 1.0F);
            field4819.operation1171();
            field4819.operation1173(floatValue8_2, field4844, RecoveredType189.field12307);
            field4820.operation1171();
            field4820.operation1173(floatValue8_2, field4845, RecoveredType189.field12307);
            field4821.operation1171();
            field4821.operation1173(floatValue6_2, field4846, RecoveredType189.field12307);
            float floatValue9 = field4819.operation1174();
            float floatValue10 = Math.max(field4847 + field4848 * field4818.operation1174() + field4849 * field4822.operation1174(), 1.0F);
            float floatValue11_2 = field4817.operation1174();
            if (!(floatValue11_2 <= field4850)) {
                float[] floatValue12 = RecoveredType57.operation1303(TEXT_TARGET_2, floatValue1_2, floatValue2_2);
                RecoveredType57.operation1281(TEXT_TARGET_3, floatValue12[0], floatValue12[1], floatValue9, floatValue10);
                RecoveredType44.operation1128(floatValue12[0] + floatValue9 / 2.0F, floatValue12[1] + floatValue10 / 2.0F, floatValue11_2);
                RecoveredType243.operation2438(floatValue12[0], floatValue12[1], Math.max(field4820.operation1174(), 1.0F), floatValue11_2, RecoveredType286.ENVIRONMENT, TEXT_TARGET_4);
                operation1923(client0_4, value4_2, floatValue12[0], floatValue12[1] + field4851, floatValue5_2, floatValue6_2, field4818.operation1174() * floatValue11_2);
                operation1913(value4_2, floatValue12[0], floatValue12[1] + field4852 + field4853 * field4818.operation1174() - 1.0F, field4822.operation1174() * floatValue11_2);
                RecoveredType44.operation1134();
            }
        }
    }

    public static void operation1921(PlayerEntity player0_2, double doubleValue1, double doubleValue3, double doubleValue5, String text7) {
        if (field4824 != null && field4815.get(field4824) != null) {
            PlayerEntity player8 = null;
            for (PlayerEntity player10 : player0_2.getEntityWorld().getPlayers()) {
                if (player10.getUuid().equals(field4824)) {
                    player8 = player10;
                }
            }
            if (player8 != null) {
                Item value11 = field4812.get(text7);
                if (value11 == null) {
                    Item value12 = field4811.get(text7);
                    if (value12 != null) {
                        if (System.currentTimeMillis() - field4814.getOrDefault(value12, 0L) >= field4835) {
                            if (!(player8.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5) > field4836) && !(player8.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5) > player0_2.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5))) {
                                field4815.get(field4824).operation1930(value12, System.currentTimeMillis());
                            }
                        }
                    }
                } else if (System.currentTimeMillis() - field4814.getOrDefault(value11, 0L) >= field4833) {
                    if (!(player0_2.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5) > field4834) && !(player0_2.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5) > player8.squaredDistanceTo(doubleValue1, doubleValue3, doubleValue5))) {
                        field4815.get(field4824).operation1930(value11, System.currentTimeMillis());
                    }
                }
            }
        }
    }

    private static float operation1922(RecoveredType166.NestedType530 value0_4) {
        int intValue1 = operation1924(value0_4);
        return field4854 + RecoveredType267.operation4834(RecoveredType95.SEMI, value0_4.field4920, field4855) + (intValue1 > 0 ? field4856 + intValue1 * field4857 - 1.0F : 0.0F) + field4858;
    }

    private static void operation1923(MinecraftClient client0_5, RecoveredType166.NestedType530 value1_2, float floatValue2_3, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6) {
        if (!(floatValue6 <= field4860)) {
            float floatValue7_2 = RecoveredType243.operation2439(floatValue6);
            float floatValue8_3 = floatValue2_3 - floatValue7_2;
            float floatValue9_2 = floatValue2_3 + field4821.operation1174() + 2.0F - floatValue7_2;
            floatValue4 = Math.max(floatValue4, field4820.operation1174() - field4821.operation1174() - 2.0F);
            float floatValue10_2 = RecoveredType243.operation2440(floatValue3_2);
            float floatValue11_3 = Math.round((floatValue3_2 + field4861) * 2.0F) / 2.0F;
            RecoveredType243.operation2436(floatValue9_2, floatValue3_2, floatValue4, field4862, floatValue6);
            if (value1_2.field4921 != null) {
                RecoveredType94.operation3375(value1_2.field4922, Math.round((floatValue9_2 + 2.0F) * 2.0F) / 2.0F, floatValue11_3, field4863, field4864, field4865, field4866, field4867, field4868, field4869, field4870, RecoveredType293.operation4922(-1, floatValue6));
            }
            RecoveredType267.operation4839(RecoveredType95.SEMI, value1_2.field4920, floatValue9_2 + field4871, floatValue10_2, field4872, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue6));
            float floatValue12_2 = floatValue9_2 + field4873 + RecoveredType267.operation4834(RecoveredType95.SEMI, value1_2.field4920, field4874) + field4875;
            for (int index13 = 0; index13 < 4; index13++) {
                if (!value1_2.field4919[index13].isEmpty()) {
                    RecoveredType86.operation1554(value1_2.field4919[index13], Math.round((floatValue12_2 - field4876) * 2.0F) / 2.0F, floatValue11_3, field4877, RecoveredType63.noDecorations(floatValue6).glint(RecoveredType72.OFF));
                    floatValue12_2 += field4878;
                }
            }
            RecoveredType243.operation2436(floatValue8_3, floatValue3_2, floatValue5, field4879, floatValue6);
            RecoveredType267.operation4839(RecoveredType95.SEMI, (int) value1_2.field4923 + "HP", floatValue8_3 + field4880, floatValue10_2, field4881, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue6));
        }
    }

    private static int operation1924(RecoveredType166.NestedType530 value0_5) {
        int intValue1_2 = 0;
        for (int index2 = 0; index2 < 4; index2++) {
            if (!value0_5.field4919[index2].isEmpty()) {
                intValue1_2++;
            }
        }
        return intValue1_2;
    }

    private static final class NestedType529 {

        final ItemStack field4910;

        long field4911;

        long field4912;

        int field4913;

        int field4914;

        int field4915 = -1;

        private static final long field4916 = 1000L;

        private static final double field4917 = 1000.0;

        NestedType529(ItemStack itemStack1, int intValue2) {
            this.field4910 = itemStack1.copy();
            this.field4910.setDamage(0);
            this.field4913 = intValue2;
        }

        int operation1925(long longValue1_2) {
            if (this.field4915 < 0) {
                this.field4915 = RecoveredType166.operation1916(this.field4910);
            }
            int intValue3 = this.field4914 > 0 ? this.field4914 : this.field4915;
            return intValue3 != 0 && this.field4911 != 0L ? Math.max((int) Math.ceil((intValue3 * field4916 - (longValue1_2 - this.field4911)) / field4917), 0) : 0;
        }
    }

    private static final class NestedType530 {

        final LinkedHashMap<Item, RecoveredType166.NestedType529> field4918 = new LinkedHashMap<>();

        final ItemStack[] field4919 = new ItemStack[6];

        String field4920 = "";

        Identifier field4921;

        String field4922;

        float field4923;

        Vec3d field4924;

        boolean field4925;

        int field4926;

        ItemStack field4927 = ItemStack.EMPTY;

        private static final double field4928 = 2.0;

        private static final long field4929 = 10000L;

        void operation1927(MinecraftClient client1, PlayerEntity player2, long longValue3) {
            this.field4920 = player2.getName().getString();
            if (player2 instanceof AbstractClientPlayerEntity player5) {
                Identifier value6 = player5.getSkin().body().texturePath();
                if (this.field4921 == null || !this.field4921.equals(value6)) {
                    this.field4922 = value6.toString();
                }
                this.field4921 = value6;
            }
            this.field4923 = RecoveredType12.operation673(player2);
            this.field4924 = player2.getEntityPos();
            for (int index7 = 0; index7 < 4; index7++) {
                this.field4919[index7] = player2.getEquippedStack(RecoveredType166.field4810[index7]);
            }
            for (RecoveredType166.NestedType529 value10 : this.field4918.values()) {
                if (value10.field4912 == 0L && value10.field4910.getCount() == 1 && this.field4919[value10.field4913].isOf(value10.field4910.getItem()) && (value10.field4913 == 4 ? player2.getMainHandStack() : player2.getOffHandStack()).isEmpty()) {
                    value10.field4912 = longValue3;
                }
            }
            this.field4919[4] = player2.getMainHandStack();
            this.field4919[5] = player2.getOffHandStack();
            if (player2.isUsingItem() && !player2.getActiveItem().isEmpty()) {
                if (player2.getItemUseTimeLeft() <= 1 && !this.field4925) {
                    this.field4925 = true;
                    this.operation1929(player2.getActiveItem().copyWithCount(1), longValue3);
                }
            } else {
                this.field4925 = false;
            }
            for (int index9_2 = 4; index9_2 < 6; index9_2++) {
                if (RecoveredType166.operation1912(this.field4919[index9_2]) > 0 || RecoveredType166.operation1910(this.field4919[index9_2])) {
                    this.operation1928(client1, player2, this.field4919[index9_2], index9_2, longValue3);
                }
            }
            this.field4918.values().removeIf(value2x -> value2x.field4912 != 0L && longValue3 - value2x.field4912 > field4929 && value2x.operation1925(longValue3) <= 0);
        }

        private void operation1928(MinecraftClient client1_2, PlayerEntity player2_2, ItemStack itemStack3, int intValue4, long longValue5) {
            RecoveredType166.NestedType529 value7_2 = this.field4918.remove(itemStack3.getItem());
            if (value7_2 != null) {
                if (itemStack3.getCount() < value7_2.field4910.getCount() && RecoveredType166.operation1916(itemStack3) > 0 && client1_2.world.getEntitiesByClass(ItemEntity.class, player2_2.getBoundingBox().expand(field4928), value1x -> value1x.getStack().isOf(itemStack3.getItem())).isEmpty()) {
                    value7_2.field4911 = longValue5;
                }
                value7_2.field4910.setCount(itemStack3.getCount());
                value7_2.field4913 = intValue4;
                value7_2.field4912 = 0L;
                this.field4918.put(itemStack3.getItem(), value7_2);
            } else {
                if (this.field4918.size() >= 9) {
                    for (Item value9 : new ArrayList<>(this.field4918.keySet())) {
                        if (RecoveredType166.operation1912(this.field4918.get(value9).field4910) < RecoveredType166.operation1912(itemStack3)) {
                            this.field4918.remove(value9);
                            break;
                        }
                    }
                    if (this.field4918.size() >= 9) {
                        return;
                    }
                }
                this.field4918.put(itemStack3.getItem(), new RecoveredType166.NestedType529(itemStack3, intValue4));
            }
        }

        void operation1929(ItemStack itemStack1_2, long longValue2) {
            if (RecoveredType166.operation1918(itemStack1_2) && RecoveredType166.operation1912(itemStack1_2) <= 0 || itemStack1_2.isOf(Items.ENCHANTED_GOLDEN_APPLE) || itemStack1_2.isOf(Items.GOLDEN_APPLE) || itemStack1_2.isOf(Items.GOLDEN_CARROT) || RecoveredType166.operation1912(itemStack1_2) > 0 && !itemStack1_2.isOf(Items.POTION) && !itemStack1_2.isOf(Items.SPLASH_POTION) && !itemStack1_2.isOf(Items.LINGERING_POTION)) {
                RecoveredType166.NestedType529 value4_3 = this.field4918.remove(itemStack1_2.getItem());
                if (value4_3 == null) {
                    value4_3 = new RecoveredType166.NestedType529(itemStack1_2, 4);
                } else if (RecoveredType166.operation1910(value4_3.field4910) && value4_3.field4910.getCount() > 1) {
                    value4_3.field4910.setCount(value4_3.field4910.getCount() - 1);
                }
                value4_3.field4911 = longValue2;
                value4_3.field4912 = longValue2;
                if (this.field4918.size() >= 9) {
                    this.field4918.remove(this.field4918.keySet().iterator().next());
                }
                this.field4918.put(itemStack1_2.getItem(), value4_3);
            }
        }

        NestedType530(UUID value1_3) {
            Arrays.fill(this.field4919, ItemStack.EMPTY);
        }

        void operation1930(Item value1_4, long longValue2_2) {
            this.operation1929(new ItemStack(value1_4), longValue2_2);
        }
    }
}
