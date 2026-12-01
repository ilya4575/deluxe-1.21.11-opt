package client.utils;

import client.modules.combat.AimAssist;
import client.modules.combat.AttackAura;
import client.modules.combat.MaceHelper;
import client.modules.combat.TriggerBot;
import client.modules.movement.AirStuck;
import java.util.Arrays;
import lombok.Generated;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class RecoveredType338 implements MinecraftAccess {

    private static final RecoveredType98 field9315 = new RecoveredType98();

    private static int field9316;

    private static long field9317;

    private static boolean field9318;

    private static int field9319;

    private static float field9320 = RecoveredType51.getField1923().nextBoolean() ? 0.0F : RecoveredType338.field9352;

    private static final long field9321 = 7L;

    private static final long field9322 = 3L;

    private static final double field9323 = 1.5;

    private static final String TEXT_FUNTIME = "FunTime";

    private static final long field9324 = 3L;

    private static final long field9325 = 50L;

    private static final float field9326 = 0.5F;

    private static final float field9327 = 50.0F;

    private static final float field9328 = 0.9F;

    private static final float field9329 = 0.5F;

    private static final float field9330 = 50.0F;

    private static final float field9331 = 0.9F;

    private static final long field9332 = 10L;

    private static final long field9333 = 50L;

    private static final long field9334 = 50L;

    private static final float field9335 = 10.0F;

    private static final long field9336 = 50L;

    private static final float field9337 = 0.1F;

    private static final double field9338 = 2.0;

    private static final double field9339 = 255.0;

    private static final double field9340 = -64.0;

    private static final float field9341 = 0.01F;

    private static final double field9342 = -0.0784000015258789;

    private static final String TEXT_FUNTIME_2 = "FunTime";

    private static final String field9343 = "Быстрый";

    private static final long field9344 = -50L;

    private static final double field9345 = 0.0030162615090425808;

    private static final String field9346 = "Легитный";

    private static final long field9347 = -150L;

    private static final double field9348 = 0.16477328182606651;

    private static final long field9349 = 250L;

    private static final long field9350 = 150L;

    private static final double field9351 = 6.0;

    private static final float field9352 = 0.1F;

    public static float operation3100() {
        return Math.min(field9316 / field9335, 1.0F);
    }

    public static boolean operation3101(long longValue0) {
        if (DELUXE_CLIENT.player == null) {
            return false;
        } else if (!AttackAura.getInstance().operation2996() && !TriggerBot.getInstance().operation2651()) {
            if (!(DELUXE_CLIENT.player.fallDistance > field9323) || AttackAura.getInstance().isEnabled() && AttackAura.getInstance().field8659.operation5067(TEXT_FUNTIME)) {
                return DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) ? !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack()) && DELUXE_CLIENT.player.getAttackCooldownProgress(field9326 + (float) Math.max(0L, -longValue0) / field9327) >= field9328 : DELUXE_CLIENT.player.getAttackCooldownProgress(field9329 + (float) Math.max(0L, -longValue0) / field9330) >= field9331 && field9316 >= field9332 + longValue0 / field9333;
            } else {
                return !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack()) && field9316 > field9324 + longValue0 / field9325;
            }
        } else {
            return !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getMainHandStack());
        }
    }

    public static double operation3102(int intValue0) {
        if (DELUXE_CLIENT.world == null) {
            return 1.0;
        } else {
            Vec3d position1 = DELUXE_CLIENT.player.getEyePos();
            double doubleValue2 = intValue0 * field9338;
            double doubleValue4 = field9339;
            double doubleValue6 = field9340;
            float floatValue8 = DELUXE_CLIENT.player.getWidth() / 2.0F - field9341;
            for (Vec3d position10 : Arrays.asList(position1.add(-floatValue8, 0.0, -floatValue8), position1.add(floatValue8, 0.0, floatValue8), position1.add(floatValue8, 0.0, -floatValue8), position1.add(-floatValue8, 0.0, floatValue8))) {
                double doubleValue11 = DELUXE_CLIENT.world.raycast(new RaycastContext(position10, position10.add(0.0, -intValue0, 0.0), ShapeType.VISUAL, FluidHandling.ANY, DELUXE_CLIENT.player)).getPos().y;
                double doubleValue13 = DELUXE_CLIENT.world.raycast(new RaycastContext(position10, position10.add(0.0, intValue0, 0.0), ShapeType.VISUAL, FluidHandling.ANY, DELUXE_CLIENT.player)).getPos().y;
                if (doubleValue4 > doubleValue13) {
                    doubleValue4 = doubleValue13;
                }
                if (doubleValue6 < doubleValue11) {
                    doubleValue6 = doubleValue11;
                }
                if (doubleValue2 > doubleValue4 - doubleValue6) {
                    doubleValue2 = doubleValue4 - doubleValue6;
                }
            }
            return doubleValue2 - DELUXE_CLIENT.player.getHeight();
        }
    }

    @Generated
    public static RecoveredType98 getField9315() {
        return field9315;
    }

    public static boolean operation3104(boolean flag0) {
        if (operation3119() && DELUXE_CLIENT.player != null && !DELUXE_CLIENT.player.isOnGround() && RecoveredType118.operation1680(Items.MACE) != -1 && !DELUXE_CLIENT.player.getItemCooldownManager().isCoolingDown(DELUXE_CLIENT.player.getInventory().getStack(RecoveredType118.operation1680(Items.MACE)))) {
            if (RecoveredType82.operation3236(operation3117())) {
                return false;
            }
            if (MaceItem.shouldDealAdditionalDamage(DELUXE_CLIENT.player) && DELUXE_CLIENT.player.getVelocity().y < 0.0) {
                return true;
            }
        }
        if (!flag0) {
            return true;
        } else {
            boolean flag1_4 = AttackAura.getInstance().isEnabled() && AttackAura.getInstance().operation2966() || TriggerBot.getInstance().isEnabled() && TriggerBot.getInstance().operation2642() || AimAssist.getInstance().isEnabled() && AimAssist.getInstance().operation2218();
            FluidState value2_2 = DELUXE_CLIENT.world.getFluidState(BlockPos.ofFloored(DELUXE_CLIENT.player.getEyePos()));
            boolean flag3_3 = !DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.LEVITATION) && !DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.BLINDNESS) && !value2_2.isIn(FluidTags.WATER) && !value2_2.isIn(FluidTags.LAVA) && !DELUXE_CLIENT.player.getAbilities().flying && !DELUXE_CLIENT.player.isGliding() && !DELUXE_CLIENT.player.isClimbing() && !DELUXE_CLIENT.player.hasVehicle();
            return flag3_3 && DELUXE_CLIENT.player.fallDistance > (!AirStuck.getInstance().operation4847() && (!AttackAura.getInstance().isEnabled() || !AttackAura.getInstance().field8659.operation5067(TEXT_FUNTIME_2)) ? operation3124() : 0.0) && !DELUXE_CLIENT.player.isOnGround() || flag1_4 && DELUXE_CLIENT.player.isOnGround() && !DELUXE_CLIENT.player.input.playerInput.jump() || !flag3_3;
        }
    }

    public static boolean operation3105() {
        return field9317 % field9321 == field9322;
    }

    public static void operation3106() {
        field9317++;
    }

    public static void operation3109() {
        field9317 = 0L;
    }

    public static boolean operation3110() {
        return operation3101(0L);
    }

    public static boolean operation3111(LivingEntity entity0, double doubleValue1) {
        return entity0 != null && RecoveredType12.operation660(entity0, doubleValue1, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch());
    }

    public static boolean operation3112(LivingEntity entity0_2, float[] floatValue1, String text2) {
        if (field9343.equals(text2)) {
            if (entity0_2 != null && operation3114(entity0_2, false, false, false, field9344, floatValue1) && !DELUXE_CLIENT.player.isOnGround() && !DELUXE_CLIENT.player.isSubmergedInWater() && DELUXE_CLIENT.player.getVelocity().y <= field9345) {
                return true;
            }
        } else if (field9346.equals(text2) && entity0_2 != null && operation3114(entity0_2, false, false, false, field9347, floatValue1) && !DELUXE_CLIENT.player.isOnGround() && !DELUXE_CLIENT.player.isSubmergedInWater() && DELUXE_CLIENT.player.getVelocity().y <= field9348) {
            return true;
        }
        return false;
    }

    private RecoveredType338() {
    }

    public static boolean operation3113(LivingEntity entity0_3, Runnable value1, Runnable value2, Hand value3, boolean flag4) {
        if (entity0_3 != null && DELUXE_CLIENT.interactionManager != null) {
            if (value1 != null) {
                value1.run();
            }
            DELUXE_CLIENT.interactionManager.attackEntity(DELUXE_CLIENT.player, entity0_3);
            if (flag4) {
                operation3106();
            } else {
                operation3109();
            }
            field9316 = 0;
            field9320 = RecoveredType51.getField1923().nextBoolean() ? 0.0F : field9337;
            if (value3 != null) {
                DELUXE_CLIENT.player.swingHand(value3);
            }
            if (value2 != null) {
                value2.run();
            }
            return true;
        } else {
            return false;
        }
    }

    public static boolean operation3114(LivingEntity entity0_4, boolean flag1, boolean flag2, boolean flag3, long longValue4, float[] floatValue6) {
        float floatValue7 = floatValue6.length > 2 ? floatValue6[2] : floatValue6[0];
        if (flag2 && entity0_4 != null && !operation3121(entity0_4, floatValue7)) {
            return false;
        } else if (!operation3101(longValue4)) {
            return false;
        } else {
            boolean flag8 = operation3104(flag3);
            if (flag8 && flag1 && !operation3111(entity0_4, floatValue6[0])) {
                flag8 = false;
            }
            return flag8;
        }
    }

    public static boolean operation3115(LivingEntity entity0_5, boolean flag1_2, boolean flag2_2, long longValue3, float[] floatValue5) {
        return operation3114(entity0_5, flag1_2, true, flag2_2, longValue3, floatValue5);
    }

    public static void operation3116(LivingEntity entity0_6, boolean flag1_3, boolean flag2_3, boolean flag3_2) {
        if (entity0_6 == null || field9319 == 0 || !flag3_2 || entity0_6.hurtTime != 0) {
            operation3125();
        }
        if (flag3_2 && entity0_6 != null && !(entity0_6 instanceof PlayerEntity) && !DELUXE_CLIENT.player.isUsingItem() && operation3118(operation3105() ? field9349 : field9350) && DELUXE_CLIENT.player.handSwinging) {
            if (!field9318 && field9319 == 0 && entity0_6.hurtTime == 0) {
                field9318 = true;
                field9319 = operation3123();
            }
            if (field9318 && field9319 > 0 && (!flag2_3 || operation3111(entity0_6, field9351)) && operation3113(entity0_6, () -> {
            }, () -> {
            }, Hand.MAIN_HAND, flag1_3)) {
                field9319--;
            }
        }
    }

    private static LivingEntity operation3117() {
        return AttackAura.getInstance().getField8685() != null ? AttackAura.getInstance().getField8685() : TriggerBot.getInstance().getField7419();
    }

    public static boolean operation3118(long longValue0_2) {
        return field9316 * field9334 >= longValue0_2;
    }

    private static boolean operation3119() {
        return AttackAura.getInstance().operation2963() || TriggerBot.getInstance().operation2654() || RecoveredType82.operation3233();
    }

    private static boolean operation3120() {
        return MaceHelper.getInstance().field16818.isValueRestored1601();
    }

    public static boolean operation3121(LivingEntity entity0_7, float floatValue1_2) {
        return entity0_7 != null && DELUXE_CLIENT.player != null ? DELUXE_CLIENT.player.squaredDistanceTo(entity0_7) <= floatValue1_2 * floatValue1_2 : true;
    }

    public static void operation3122() {
        field9316++;
    }

    private static int operation3123() {
        return 3;
    }

    public static double operation3124() {
        double doubleValue0 = DELUXE_CLIENT.player.fallDistance;
        if (DELUXE_CLIENT.world != null && !DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().y < field9342 && !DELUXE_CLIENT.world.getBlockState(DELUXE_CLIENT.player.getBlockPos()).getFluidState().isIn(FluidTags.WATER) && !DELUXE_CLIENT.world.getBlockState(DELUXE_CLIENT.player.getBlockPos().up()).getFluidState().isIn(FluidTags.WATER)) {
            doubleValue0 = -DELUXE_CLIENT.player.getVelocity().y;
        }
        return doubleValue0;
    }

    public static void operation3125() {
        field9318 = false;
        field9319 = 0;
    }

    public static long operation3126() {
        return field9316 * field9336;
    }
}
