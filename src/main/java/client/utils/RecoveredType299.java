package client.utils;

import client.modules.combat.AttackAura;
import client.modules.misc.YTMODE;
import client.modules.player.ServerHelper;
import client.modules.render.Interface;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class RecoveredType299 {

    private static final RecoveredType53 field16669 = new RecoveredType53();

    private static final RecoveredType53 field16670 = new RecoveredType53();

    private static final RecoveredType53 field16671 = new RecoveredType53();

    private static final RecoveredType53 field16672 = new RecoveredType53();

    private static final RecoveredType53 field16673 = new RecoveredType53();

    private static final Map<EntityType<?>, Identifier> field16674 = new HashMap<>();

    private static final Map<Identifier, float[]> field16675 = new HashMap<>();

    private static final ArrayList<RecoveredType299.NestedType607> field16676 = new ArrayList<>();

    private static final EquipmentSlot[] field16677 = new EquipmentSlot[] { EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    private static final EquipmentSlot[] field16678 = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    private static final Map<Identifier, String> field16679 = new HashMap<>();

    private static final RecoveredType249 field16680 = RecoveredType249.operation2463(RecoveredType299.field16792);

    private static final RecoveredType249 field16681 = RecoveredType249.operation2463(RecoveredType299.field16793);

    private static LivingEntity field16682;

    private static LivingEntity field16683;

    private static LivingEntity field16684;

    private static long field16685;

    private static int field16686;

    private static final long field16687 = 800L;

    private static final double field16688 = 0.18;

    private static final float field16689 = 0.01F;

    private static final float field16690 = 0.01F;

    private static final double field16691 = 0.32;

    private static final float field16692 = 1000.0F;

    private static final float field16693 = 0.01F;

    private static final double field16694 = 0.5;

    private static final double field16695 = 0.5;

    private static final String TEXT_TARGET = "target";

    private static final float field16696 = 46.0F;

    private static final float field16697 = 24.0F;

    private static final String TEXT_TARGET_2 = "target";

    private static final float field16698 = 92.0F;

    private static final float field16699 = 30.0F;

    private static final float field16700 = 46.0F;

    private static final float field16701 = 15.0F;

    private static final float field16702 = 92.0F;

    private static final float field16703 = 30.0F;

    private static final float field16704 = 7.0F;

    private static final float field16705 = 4.0F;

    private static final float field16706 = 16.0F;

    private static final float field16707 = 4.0F;

    private static final float field16708 = 22.0F;

    private static final float field16709 = 22.0F;

    private static final int field16710 = -16777216;

    private static final float field16711 = 0.2F;

    private static final float field16712 = 0.999F;

    private static final float field16713 = 5.0F;

    private static final float field16714 = 22.0F;

    private static final float field16715 = 5.0F;

    private static final float field16716 = 22.0F;

    private static final float field16717 = 11.0F;

    private static final float field16718 = 11.0F;

    private static final double field16719 = 0.35;

    private static final float field16720 = 7.0F;

    private static final float field16721 = 6.0F;

    private static final float field16722 = 18.0F;

    private static final float field16723 = 6.0F;

    private static final float field16724 = 30.0F;

    private static final float field16725 = 88.0F;

    private static final float field16726 = 100.0F;

    private static final String field16727 = "000.0";

    private static final String field16728 = "00.0";

    private static final float field16729 = 6.0F;

    private static final float field16730 = 12.0F;

    private static final float field16731 = 3.0F;

    private static final float field16732 = 0.01F;

    private static final float field16733 = 4.0F;

    private static final float field16734 = 10.0F;

    private static final float field16735 = 4.0F;

    private static final float field16736 = 6.0F;

    private static final float field16737 = 4.0F;

    private static final float field16738 = 3.0F;

    private static final float field16739 = 1.5F;

    private static final float field16740 = 6.0F;

    private static final double field16741 = Math.PI * 2;

    private static final double field16742 = 0.7;

    private static final float field16743 = 20.0F;

    private static final float field16744 = 14.0F;

    private static final float field16745 = 5.0F;

    private static final float field16746 = 4.0F;

    private static final float field16747 = 1000.0F;

    private static final float field16748 = 0.15F;

    private static final float field16749 = 200.0F;

    private static final float field16750 = 0.4F;

    private static final String field16751 = "assets/deluxe/textures/particles/glow.png";

    private static final float field16752 = 0.004F;

    private static final float field16753 = 0.25F;

    private static final int field16754 = -15790575;

    private static final float field16755 = 0.15F;

    private static final float field16756 = 0.6F;

    private static final float field16757 = 0.5F;

    private static final float field16758 = 4.0F;

    private static final float field16759 = 0.25F;

    private static final float field16760 = 0.5F;

    private static final float field16761 = 4.0F;

    private static final float field16762 = 0.25F;

    private static final int field16763 = -65536;

    private static final float field16764 = 0.55F;

    private static final float field16765 = 8.0F;

    private static final float field16766 = 8.0F;

    private static final float field16767 = 16.0F;

    private static final float field16768 = 16.0F;

    private static final float field16769 = 40.0F;

    private static final float field16770 = 8.0F;

    private static final float field16771 = 48.0F;

    private static final float field16772 = 16.0F;

    private static final float field16773 = 6.0F;

    private static final float field16774 = 4.0F;

    private static final int field16775 = -16777216;

    private static final float field16776 = 0.35F;

    private static final float field16777 = 0.15F;

    private static final float field16778 = 5.0F;

    private static final float field16779 = 0.5F;

    private static final float field16780 = 5.0F;

    private static final String TEXT_FUNTIME = "FunTime";

    private static final float field16781 = 0.9F;

    private static final int field16782 = -7717102;

    private static final int field16783 = -1013958;

    private static final float field16784 = 0.5F;

    private static final float field16785 = 5.0F;

    private static final float field16786 = 8.0F;

    private static final float field16787 = 8.0F;

    private static final float field16788 = 9.0F;

    private static final float field16789 = 10.0F;

    private static final long field16790 = 1000L;

    private static final long field16791 = 200L;

    private static final float field16792 = 4.0F;

    private static final float field16793 = 2.5F;

    private static int operation4927(byte[] byteValue0, int intValue1) {
        return (byteValue0[intValue1] & 0xFF) << 24 | (byteValue0[intValue1 + 1] & 0xFF) << 16 | (byteValue0[intValue1 + 2] & 0xFF) << 8 | byteValue0[intValue1 + 3] & 0xFF;
    }

    private static void operation4928(float floatValue0, float floatValue1, float floatValue2, float floatValue3) {
        RecoveredType249 value4 = field16681;
        int intValue5 = RecoveredType7.field403;
        int intValue6 = RecoveredType323.operation2924(intValue5, field16775, field16776);
        float floatValue7 = floatValue3 * field16777;
        int intValue8 = RecoveredType323.operation2922(intValue5, floatValue7);
        int intValue9 = RecoveredType323.operation2922(intValue6, floatValue7);
        RecoveredType292.operation4903(floatValue0, floatValue1, floatValue2, field16778, intValue8, intValue8, intValue9, intValue9, 1.0F, value4);
        int intValue10 = RecoveredType323.operation2922(intValue5, floatValue3);
        int intValue11 = RecoveredType323.operation2922(intValue6, floatValue3);
        float floatValue12 = floatValue2 * MathHelper.clamp(field16670.operation1174(), 0.0F, 1.0F);
        if (floatValue12 > field16779) {
            RecoveredType292.operation4903(floatValue0, floatValue1, floatValue12, field16780, intValue10, intValue10, intValue11, intValue11, 1.0F, value4);
        }
        if (!ServerHelper.getInstance().field12049.operation5067(TEXT_FUNTIME)) {
            float floatValue13 = floatValue3 * field16781;
            int intValue14 = RecoveredType323.operation2922(field16782, floatValue13);
            int intValue15 = RecoveredType323.operation2922(field16783, floatValue13);
            float floatValue16 = Math.min(floatValue2, floatValue2 * MathHelper.clamp(field16671.operation1174(), 0.0F, 1.0F));
            if (floatValue16 > field16784) {
                RecoveredType292.operation4903(floatValue0, floatValue1, floatValue16, field16785, intValue14, intValue14, intValue15, intValue15, 1.0F, value4);
            }
        }
    }

    private static Identifier operation4929(MinecraftClient client0, LivingEntity entity1) {
        if (entity1 instanceof AbstractClientPlayerEntity player6) {
            return player6.getSkin().body().texturePath();
        } else {
            EntityType entity2 = entity1.getType();
            if (field16674.containsKey(entity2)) {
                return field16674.get(entity2);
            } else {
                ResourceManager value3 = client0.getResourceManager();
                String text4 = EntityType.getId(entity2).getPath();
                Identifier value5 = Identifier.ofVanilla("textures/entity/" + text4 + ".png");
                if (value3.getResource(value5).isEmpty()) {
                    value5 = Identifier.ofVanilla("textures/entity/" + text4 + "/" + text4 + ".png");
                }
                if (value3.getResource(value5).isEmpty()) {
                    value5 = operation4934(client0, entity1);
                }
                field16674.put(entity2, value5);
                return value5;
            }
        }
    }

    private RecoveredType299() {
    }

    private static float[] operation4930(MinecraftClient client0_2, Identifier value1) {
        float[] floatValue2_7 = field16675.get(value1);
        if (floatValue2_7 != null) {
            return floatValue2_7;
        } else {
            int intValue3 = 64;
            int intValue4 = 64;
            Optional value5_2 = client0_2.getResourceManager().getResource(value1);
            if (value5_2.isPresent()) {
                boolean flag6 = false;
                try (InputStream value7 = ((Resource) value5_2.get()).getInputStream()) {
                    byte[] byteValue8 = value7.readNBytes(24);
                    if (operation4938(byteValue8)) {
                        intValue3 = Math.max(1, operation4927(byteValue8, 16));
                        intValue4 = Math.max(1, operation4927(byteValue8, 20));
                        flag6 = true;
                    }
                } catch (Exception exception18) {
                }
                if (!flag6) {
                    try (InputStream value20 = ((Resource) value5_2.get()).getInputStream()) {
                        NativeImage value22 = NativeImage.read(value20);
                        try {
                            intValue3 = Math.max(1, value22.getWidth());
                            intValue4 = Math.max(1, value22.getHeight());
                        } catch (Throwable exception14) {
                            if (value22 != null) {
                                try {
                                    value22.close();
                                } catch (Throwable exception12) {
                                    exception14.addSuppressed(exception12);
                                }
                            }
                            throw exception14;
                        }
                        if (value22 != null) {
                            value22.close();
                        }
                    } catch (Exception exception16) {
                    }
                }
            }
            float floatValue19 = intValue3 == 64 && intValue4 == 64 ? 1.0F : 0.0F;
            float[] floatValue21 = new float[] { field16765 / intValue3, field16766 / intValue4, field16767 / intValue3, field16768 / intValue4, floatValue19, field16769 / intValue3, field16770 / intValue4, field16771 / intValue3, field16772 / intValue4 };
            field16675.put(value1, floatValue21);
            return floatValue21;
        }
    }

    private static void operation4931(LivingEntity entity0, float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4) {
        float floatValue5_2 = operation4945(floatValue1_2);
        float floatValue6 = operation4945(floatValue2_2);
        float floatValue7_2 = floatValue5_2 + floatValue3_2;
        float floatValue8 = floatValue5_2;
        for (EquipmentSlot value12 : field16677) {
            ItemStack itemStack13 = entity0.getEquippedStack(value12);
            if (!itemStack13.isEmpty()) {
                if (floatValue8 + field16786 > floatValue7_2) {
                    break;
                }
                RecoveredType86.operation1554(itemStack13, floatValue8, floatValue6, field16787, RecoveredType63.decorated(floatValue4).glint(RecoveredType72.OFF));
                floatValue8 += field16788;
            }
        }
    }

    private static String operation4933(float floatValue0_2) {
        int intValue1_2 = (int) floatValue0_2;
        int intValue2 = Math.round((floatValue0_2 - intValue1_2) * field16789);
        if (intValue2 >= 10) {
            return Integer.toString(intValue1_2 + 1);
        } else {
            return intValue2 <= 0 ? Integer.toString(intValue1_2) : intValue1_2 + "." + intValue2;
        }
    }

    private static Identifier operation4934(MinecraftClient client0_3, LivingEntity entity1_2) {
        try {
            EntityRenderManager entity2_2 = client0_3.getEntityRenderDispatcher();
            if (entity2_2.getRenderer(entity1_2) instanceof LivingEntityRenderer entity3_2 && entity2_2.getAndUpdateRenderState(entity1_2, 1.0F) instanceof LivingEntityRenderState entity4) {
                Identifier value8 = entity3_2.getTexture(entity4);
                return value8 != null && client0_3.getResourceManager().getResource(value8).isPresent() ? value8 : null;
            }
        } catch (Throwable exception6) {
        }
        return null;
    }

    private static LivingEntity operation4935(MinecraftClient client0_4) {
        if (client0_4.player == null) {
            return null;
        } else if (RecoveredType44.isField2076()) {
            return client0_4.player;
        } else {
            AttackAura value1_2 = AttackAura.getInstance();
            if (value1_2.isEnabled()) {
                LivingEntity entity3 = value1_2.getField8685();
                if (entity3 instanceof LivingEntity && entity3.isAlive()) {
                    return entity3;
                }
            }
            return client0_4.targetedEntity instanceof LivingEntity entity2_3 && entity2_3 != client0_4.player && entity2_3.isAlive() ? entity2_3 : null;
        }
    }

    private static void operation4936(float floatValue0_3, float floatValue1_3, long longValue2) {
        field16676.replaceAll(value2x -> value2x.fadeFromMs() > 0L ? value2x : new RecoveredType299.NestedType607(value2x.startX(), value2x.startY(), value2x.offsetX(), value2x.offsetY(), value2x.size(), value2x.bornMs(), longValue2));
        ThreadLocalRandom value4_2 = ThreadLocalRandom.current();
        int intValue5_2 = 10 + value4_2.nextInt(4);
        for (int index6 = 0; index6 < intValue5_2; index6++) {
            double doubleValue7 = field16741 * (index6 + value4_2.nextDouble(field16742)) / intValue5_2;
            float floatValue9 = field16743 + value4_2.nextFloat() * field16744;
            float floatValue10 = field16745 + value4_2.nextFloat() * field16746;
            field16676.add(new RecoveredType299.NestedType607(floatValue0_3, floatValue1_3, (float) Math.cos(doubleValue7) * floatValue9, (float) Math.sin(doubleValue7) * floatValue9, floatValue10, longValue2, 0L));
        }
    }

    private static boolean operation4937(LivingEntity entity0_2) {
        if (entity0_2.getMainHandStack().isEmpty() && entity0_2.getOffHandStack().isEmpty()) {
            for (EquipmentSlot value4_3 : field16678) {
                if (!entity0_2.getEquippedStack(value4_3).isEmpty()) {
                    return true;
                }
            }
            return false;
        } else {
            return true;
        }
    }

    private static boolean operation4938(byte[] byteValue0_2) {
        return byteValue0_2.length == 24 && (byteValue0_2[0] & 255) == 137 && byteValue0_2[1] == 80 && byteValue0_2[2] == 78 && byteValue0_2[3] == 71 && byteValue0_2[12] == 73 && byteValue0_2[13] == 72 && byteValue0_2[14] == 68 && byteValue0_2[15] == 82;
    }

    private static void operation4939(MinecraftClient client0_5, LivingEntity entity1_3, float floatValue2_3, float floatValue3_3, float floatValue4_2, float floatValue5) {
        if (!(floatValue5 <= field16752)) {
            float floatValue6_2 = operation4945(floatValue2_3);
            float floatValue7_3 = operation4945(floatValue3_3);
            RecoveredType249 value8_2 = field16680;
            Identifier value9 = operation4929(client0_5, entity1_3);
            if (value9 == null) {
                float floatValue14 = floatValue4_2 * field16753;
                RecoveredType292.operation4893(floatValue6_2, floatValue7_3, floatValue4_2, floatValue4_2, RecoveredType323.operation2924(field16754, -1, field16755), floatValue5 * field16756, value8_2);
                RecoveredType286.USER.operation2671(floatValue6_2 + floatValue14, floatValue7_3 + floatValue14, floatValue4_2 * field16757, RecoveredType293.operation4922(RecoveredType243.operation2429(1.0F), floatValue5));
            } else {
                float[] floatValue10_2 = operation4930(client0_5, value9);
                if (field16679.size() > 256) {
                    field16679.clear();
                }
                String text11 = field16679.computeIfAbsent(value9, Identifier::toString);
                int intValue12 = RecoveredType293.operation4922(-1, floatValue5);
                RecoveredType94.operation3375(text11, floatValue6_2, floatValue7_3, floatValue4_2, floatValue4_2, field16758, field16759, floatValue10_2[0], floatValue10_2[1], floatValue10_2[2], floatValue10_2[3], intValue12);
                if (floatValue10_2[4] > field16760) {
                    RecoveredType94.operation3375(text11, floatValue6_2, floatValue7_3, floatValue4_2, floatValue4_2, field16761, field16762, floatValue10_2[5], floatValue10_2[6], floatValue10_2[7], floatValue10_2[8], intValue12);
                }
                float floatValue13_2 = entity1_3.maxHurtTime > 0 ? (float) entity1_3.hurtTime / entity1_3.maxHurtTime : 0.0F;
                if (floatValue13_2 > 0.0F) {
                    RecoveredType292.operation4893(floatValue6_2, floatValue7_3, floatValue4_2, floatValue4_2, field16763, floatValue5 * floatValue13_2 * field16764, value8_2);
                }
            }
        }
    }

    private static void operation4940(LivingEntity entity0_3, float floatValue1_4, float floatValue2_4, float floatValue3_4, float floatValue4_3) {
        String text5 = entity0_3.getName().getString();
        float floatValue6_3 = floatValue1_4 + Math.max(0.0F, floatValue3_4);
        RecoveredType267.operation4840(RecoveredType95.SEMI_BOLD, text5, floatValue1_4, floatValue2_4, field16773, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4_3), floatValue1_4, floatValue6_3, field16774, false, true);
    }

    private static void operation4941(long longValue0, float floatValue2_5) {
        field16676.removeIf(value2x_2 -> longValue0 - value2x_2.bornMs() >= field16790 || value2x_2.fadeFromMs() > 0L && longValue0 - value2x_2.fadeFromMs() >= field16791);
        if (!field16676.isEmpty()) {
            if (RecoveredType44.getField2083() != null) {
                RecoveredType44.getField2083().createNewRootLayer();
            }
            for (RecoveredType299.NestedType607 value4_4 : field16676) {
                float floatValue5_3 = (float) (longValue0 - value4_4.bornMs()) / field16747;
                float floatValue6_4 = 1.0F - floatValue5_3;
                float floatValue7_4 = 1.0F - floatValue6_4 * floatValue6_4 * floatValue6_4;
                float floatValue8_2 = Math.min(1.0F, floatValue5_3 / field16748) * floatValue6_4 * floatValue2_5;
                float floatValue9_2 = value4_4.startX() + value4_4.offsetX() * floatValue7_4;
                float floatValue10_3 = value4_4.startY() + value4_4.offsetY() * floatValue7_4;
                if (value4_4.fadeFromMs() > 0L) {
                    floatValue8_2 *= Math.max(0.0F, 1.0F - (float) (longValue0 - value4_4.fadeFromMs()) / field16749);
                }
                float floatValue11 = value4_4.size() * (1.0F - floatValue5_3 * field16750);
                float floatValue12_2 = floatValue11 / 2.0F;
                RecoveredType94.operation3351(field16751, floatValue9_2 - floatValue12_2, floatValue10_3 - floatValue12_2, floatValue11, 0.0F, 0.0F, floatValue9_2, floatValue10_3, RecoveredType293.operation4922(RecoveredType7.field403, floatValue8_2));
            }
        }
    }

    public static float operation4943() {
        return field16669.operation1174();
    }

    public static void operation4944(MinecraftClient client0_6, float floatValue1_5, float floatValue2_6, float floatValue3_5) {
        long timestamp4 = System.currentTimeMillis();
        LivingEntity entity6 = operation4935(client0_6);
        if (entity6 != null) {
            field16682 = entity6;
            field16685 = timestamp4;
        }
        boolean flag7 = field16682 == null || !field16682.isAlive() || field16682.isRemoved() || timestamp4 - field16685 > field16687;
        field16669.operation1171();
        field16669.operation1173(flag7 ? 0.0 : 1.0, field16688, RecoveredType189.field12307);
        float floatValue8_3 = field16669.operation1174();
        if (!(floatValue8_3 <= field16689) && field16682 != null) {
            if (field16682 != field16683) {
                field16684 = field16683;
                field16683 = field16682;
                field16673.operation1166(0.0);
                field16673.operation1173(1.0, field16691, RecoveredType189.field12322);
            }
            field16673.operation1171();
            float floatValue9_3 = YTMODE.getInstance().isEnabled() && field16682.isInvisible() ? field16692 : (field16682 instanceof PlayerEntity ? RecoveredType12.operation673(field16682) : field16682.getHealth());
            float floatValue10_4 = Math.max(1.0F, Math.max(field16682.getMaxHealth(), floatValue9_3));
            float floatValue11_2 = MathHelper.clamp(floatValue9_3, 0.0F, floatValue10_4);
            float floatValue12_3 = MathHelper.clamp(field16682.getAbsorptionAmount(), 0.0F, floatValue10_4);
            boolean flag13 = floatValue12_3 > field16693;
            float floatValue14_2 = floatValue11_2 / floatValue10_4;
            float floatValue15 = flag13 ? floatValue12_3 / floatValue10_4 : 0.0F;
            field16670.operation1171();
            field16670.operation1173(floatValue14_2, field16694, RecoveredType189.field12322);
            if (flag13) {
                field16671.operation1171();
                field16671.operation1173(floatValue15, field16695, RecoveredType189.field12322);
            } else {
                field16671.operation1166(0.0);
            }
            float[] floatValue16_2 = RecoveredType57.operation1303(TEXT_TARGET, floatValue1_5 / 2.0F - field16696, floatValue2_6 / 2.0F + field16697);
            RecoveredType57.operation1281(TEXT_TARGET_2, floatValue16_2[0], floatValue16_2[1], field16698, field16699);
            RecoveredType44.operation1128(floatValue16_2[0] + field16700, floatValue16_2[1] + field16701, floatValue8_3);
            float floatValue17 = floatValue16_2[0];
            float floatValue18 = floatValue16_2[1];
            float floatValue19_2 = 1.0F - (float) RecoveredType189.field12322.operation4309(floatValue8_3);
            RecoveredType243.operation2434(floatValue17, floatValue18, field16702, field16703, floatValue8_3, field16704);
            float floatValue20 = field16673.operation1174();
            float floatValue21_2 = floatValue17 + field16705 - floatValue19_2 * field16706;
            float floatValue22 = floatValue18 + field16707;
            RecoveredType292.operation4905(operation4945(floatValue21_2), operation4945(floatValue22), field16708, field16709, 2.0F, field16710, floatValue8_3 * field16711, field16680);
            if (field16684 != null && floatValue20 < field16712) {
                operation4939(client0_6, field16684, floatValue21_2 - field16713 * floatValue20, floatValue22, field16714, floatValue8_3 * (1.0F - floatValue20));
            }
            operation4939(client0_6, field16682, floatValue21_2 + field16715 * (1.0F - floatValue20), floatValue22, field16716, floatValue8_3 * (field16684 != null ? floatValue20 : 1.0F));
            if (Interface.getInstance().field11100.isValueRestored1601() && field16682.hurtTime > field16686) {
                operation4936(floatValue21_2 + field16717, floatValue22 + field16718, timestamp4);
            }
            field16686 = field16682.hurtTime;
            field16672.operation1171();
            field16672.operation1173(operation4937(field16682) ? 1.0 : 0.0, field16719, RecoveredType189.field12301);
            float floatValue23 = floatValue18 + field16720 - floatValue19_2 * field16721;
            float floatValue24 = floatValue18 + field16722 + floatValue19_2 * field16723;
            float floatValue25 = floatValue17 + field16724;
            float floatValue26 = floatValue17 + field16725;
            float floatValue27 = floatValue26 - floatValue25;
            String text28 = operation4933(floatValue11_2);
            float floatValue29 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, floatValue10_4 >= field16726 ? field16727 : field16728, field16729);
            float floatValue30 = Math.max(field16730, floatValue27 - floatValue29 - field16731);
            operation4940(field16682, floatValue25, floatValue23, floatValue27, floatValue8_3);
            float floatValue31 = field16672.operation1174();
            if (floatValue31 > field16732) {
                operation4931(field16682, floatValue17 + field16733, floatValue18 - field16734 + (1.0F - floatValue31) * field16735 - floatValue19_2 * field16736, floatValue26 - floatValue17 - field16737, floatValue8_3 * floatValue31);
            }
            operation4928(floatValue25, floatValue24, floatValue30, floatValue8_3);
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text28, floatValue25 + floatValue30 + field16738, floatValue24 - field16739, field16740, RecoveredType293.operation4922(RecoveredType7.field403, floatValue8_3));
            operation4941(timestamp4, floatValue8_3);
            RecoveredType44.operation1134();
        } else {
            if (flag7 && floatValue8_3 <= field16690) {
                field16682 = null;
            }
            field16683 = null;
            field16684 = null;
            field16673.operation1166(1.0);
        }
    }

    private static float operation4945(float floatValue0_4) {
        return Math.round(floatValue0_4 * 2.0F) / 2.0F;
    }

    private record NestedType607(float startX, float startY, float offsetX, float offsetY, float size, long bornMs, long fadeFromMs) {
    }
}
