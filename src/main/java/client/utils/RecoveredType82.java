package client.utils;

import client.modules.combat.AttackAura;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class RecoveredType82 implements MinecraftAccess {

    private static final double field9738 = 0.9799995613681012;

    private static final double field9739 = 9.999995999686725E-5;

    private static final double field9740 = 9.999995680744685E-5;

    private static final List<VoxelShape> field9741 = Collections.emptyList();

    private static Vec3d field9742;

    private static int field9743 = -1;

    private static int field9744;

    private static int field9745;

    private static RecoveredType138 field9746;

    private static int field9747 = -1;

    private static Vec3d field9748;

    private static Vec3d field9749;

    private static double field9750;

    private static double field9751;

    private static int field9752 = -1;

    private static final double field9753 = 0.9799995613681012;

    private static final double field9754 = 0.5;

    private static final double field9755 = 0.9799995613681012;

    private static final double field9756 = 0.9799995613681012;

    private static final double field9757 = 0.9799995613681012;

    private static final double field9758 = -9.999995680744685E-5;

    private static final double field9759 = 9.999995999686725E-5;

    private static final double field9760 = 9.999995999686725E-5;

    private static final double field9761 = 9.999995999686725E-5;

    private static final double field9762 = 9.999995999686725E-5;

    private static final double field9763 = 1.0000000090069629E-12;

    private static final double field9764 = -9.999995680744685E-5;

    private static final double field9765 = 0.9799995613681012;

    private static final double field9766 = 2.0;

    private static final double field9767 = 1.5;

    private static final double field9768 = 1.5;

    private static final double field9769 = 2.0;

    private static final double field9770 = 2.0;

    private static final double field9771 = 2.0;

    private static final double field9772 = 1.5;

    private static final double field9773 = 1.3F;

    private static final double field9774 = -1.0;

    public static boolean operation3233() {
        if (DELUXE_CLIENT.player == null) {
            return false;
        } else if (DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE)) {
            return true;
        } else {
            return DELUXE_CLIENT.player.fallDistance < 1.0 ? false : AttackAura.getInstance().field8669.isValueRestored1601() && RecoveredType118.operation1680(Items.MACE) != -1;
        }
    }

    private RecoveredType82() {
    }

    private static boolean operation3234(LivingEntity entity0) {
        if (entity0 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            RecoveredType138 value1 = operation3250();
            Vec3d position2 = value1.field4529.add(0.0, DELUXE_CLIENT.player.getStandingEyeHeight(), 0.0);
            Vec3d position3 = new Vec3d((entity0.getX() - entity0.lastRenderX) * field9769, (entity0.getY() - entity0.lastRenderY) * field9770, (entity0.getZ() - entity0.lastRenderZ) * field9771);
            Box value4 = entity0.getBoundingBox().offset(position3);
            if (!RecoveredType12.operation655(position2, value4.getCenter())) {
                return false;
            } else {
                double doubleValue5 = AttackAura.getInstance().operation2965();
                double doubleValue7 = Math.max(Math.max(value4.minX - position2.x, position2.x - value4.maxX), 0.0);
                double doubleValue9 = Math.max(Math.max(value4.minY - position2.y, position2.y - value4.maxY), 0.0);
                double doubleValue11 = Math.max(Math.max(value4.minZ - position2.z, position2.z - value4.maxZ), 0.0);
                return doubleValue7 * doubleValue7 + doubleValue9 * doubleValue9 + doubleValue11 * doubleValue11 < doubleValue5 * doubleValue5;
            }
        } else {
            return false;
        }
    }

    public static boolean operation3235(LivingEntity entity0_2, boolean flag1) {
        if (flag1 && !operation3239() && !operation3240()) {
            Vec3d position2_2 = operation3253();
            return position2_2 == null || entity0_2 == null || position2_2.distanceTo(entity0_2.getEntityPos()) > field9766;
        } else {
            return true;
        }
    }

    public static boolean operation3236(LivingEntity entity0_3) {
        if (DELUXE_CLIENT.player != null && operation3233()) {
            if (operation3243() <= field9772) {
                field9744 = 0;
                return false;
            } else if (!operation3254() && !operation3251(entity0_3)) {
                if (operation3244(1) >= 1.0F && !operation3234(entity0_3)) {
                    field9744 = 0;
                    return false;
                } else if (++field9744 >= 10) {
                    field9744 = 0;
                    return false;
                } else {
                    return true;
                }
            } else {
                field9744 = 0;
                return false;
            }
        } else {
            field9744 = 0;
            return false;
        }
    }

    public static void operation3237() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE)) {
            field9745 = 20;
        }
    }

    public static boolean operation3238() {
        return field9745 > 0;
    }

    public static boolean operation3239() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !DELUXE_CLIENT.player.isOnGround()) {
            double doubleValue0 = DELUXE_CLIENT.player.getFinalGravity();
            double doubleValue2 = 0.0;
            Vec3d position4 = DELUXE_CLIENT.player.getVelocity();
            for (int index5 = 0; index5 < 2; index5++) {
                double doubleValue6 = (position4.y - doubleValue0) * field9753;
                Vec3d position8 = Entity.adjustMovementForCollisions(DELUXE_CLIENT.player, new Vec3d(0.0, doubleValue6, 0.0), DELUXE_CLIENT.player.getBoundingBox().offset(0.0, doubleValue2, 0.0), DELUXE_CLIENT.world, field9741);
                if (doubleValue6 < 0.0 && (index5 == 0 ? position8.y != doubleValue6 : position8.y > doubleValue6 * field9754)) {
                    return true;
                }
                doubleValue2 += position8.y;
                position4 = new Vec3d(position4.x, position8.y, position4.z);
            }
            return false;
        } else {
            return false;
        }
    }

    public static boolean operation3240() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            double doubleValue0_2 = DELUXE_CLIENT.player.getFinalGravity();
            double doubleValue2_2 = 0.0;
            Vec3d position4_2 = DELUXE_CLIENT.player.getVelocity();
            for (int index5_2 = 0; index5_2 < 2; index5_2++) {
                double doubleValue6_2 = (position4_2.y - doubleValue0_2) * field9765;
                Box value8 = DELUXE_CLIENT.player.getBoundingBox().offset(0.0, doubleValue2_2, 0.0);
                Vec3d position9 = Entity.adjustMovementForCollisions(DELUXE_CLIENT.player, new Vec3d(0.0, doubleValue6_2, 0.0), value8, DELUXE_CLIENT.world, field9741);
                if (doubleValue6_2 < 0.0 && operation3241(value8.offset(position9.x, position9.y, position9.z))) {
                    return true;
                }
                doubleValue2_2 += position9.y;
                position4_2 = new Vec3d(position4_2.x, position9.y, position4_2.z);
            }
            return false;
        } else {
            return false;
        }
    }

    private static boolean operation3241(Box value0) {
        for (BlockPos value2 : BlockPos.iterate(BlockPos.ofFloored(value0.minX, value0.minY, value0.minZ), BlockPos.ofFloored(value0.maxX, value0.maxY, value0.maxZ))) {
            BlockState value3 = DELUXE_CLIENT.world.getBlockState(value2);
            if (!value3.isOf(Blocks.COBWEB) && !value3.isOf(Blocks.SWEET_BERRY_BUSH)) {
                if (!value3.getFluidState().isIn(FluidTags.WATER) && !value3.getFluidState().isIn(FluidTags.LAVA)) {
                    continue;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public static void operation3242() {
        if (field9745 > 0) {
            field9745--;
        }
    }

    public static double operation3243() {
        if (DELUXE_CLIENT.player == null) {
            return 0.0;
        } else if (DELUXE_CLIENT.player.age == field9752) {
            return field9751;
        } else {
            field9752 = DELUXE_CLIENT.player.age;
            field9751 = operation3245();
            return field9751;
        }
    }

    public static float operation3244(int intValue0) {
        return DELUXE_CLIENT.player == null ? 0.0F : (intValue0 == 1 ? operation3250() : RecoveredType138.operation1840(intValue0)).field4535;
    }

    private static double operation3245() {
        if (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null || DELUXE_CLIENT.player.isOnGround()) {
            return 0.0;
        } else if (DELUXE_CLIENT.player.getAbilities().flying || DELUXE_CLIENT.player.isGliding() || DELUXE_CLIENT.player.hasVehicle() || DELUXE_CLIENT.player.isClimbing()) {
            return 0.0;
        } else if (!DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.LEVITATION) && !DELUXE_CLIENT.player.isTouchingWater() && !DELUXE_CLIENT.player.isInLava()) {
            RecoveredType138 value0_3 = RecoveredType138.operation1866(RecoveredType138.NestedType508.fromClientPlayer(DELUXE_CLIENT.player.input.playerInput));
            double doubleValue1 = DELUXE_CLIENT.player.fallDistance;
            for (int index3 = 0; index3 < 60; index3++) {
                value0_3.operation1610();
                doubleValue1 = Math.max(doubleValue1, (double) value0_3.field4535);
                if (value0_3.field4539 || value0_3.field4542) {
                    break;
                }
            }
            return doubleValue1;
        } else {
            return 0.0;
        }
    }

    private static Vec3d operation3246() {
        if (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null || DELUXE_CLIENT.player.isOnGround()) {
            return null;
        } else if (DELUXE_CLIENT.player.getAbilities().flying || DELUXE_CLIENT.player.isGliding() || DELUXE_CLIENT.player.hasVehicle() || DELUXE_CLIENT.player.isClimbing()) {
            return null;
        } else if (DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.LEVITATION)) {
            return null;
        } else if (!DELUXE_CLIENT.player.isTouchingWater() && !DELUXE_CLIENT.player.isInLava()) {
            double doubleValue0_3 = DELUXE_CLIENT.player.getFinalGravity();
            double doubleValue2_3 = 0.0;
            double doubleValue4 = 0.0;
            double doubleValue6_3 = 0.0;
            Box value8_2 = DELUXE_CLIENT.player.getBoundingBox();
            Vec3d position9_2 = DELUXE_CLIENT.player.getVelocity();
            for (int index10 = 0; index10 < 400; index10++) {
                double doubleValue11_2 = position9_2.x * field9755;
                double doubleValue13 = (position9_2.y - doubleValue0_3) * field9756;
                double doubleValue15 = position9_2.z * field9757;
                Vec3d position17 = new Vec3d(doubleValue11_2, doubleValue13, doubleValue15);
                Vec3d position18 = Entity.adjustMovementForCollisions(DELUXE_CLIENT.player, position17, value8_2.offset(doubleValue2_3, doubleValue4, doubleValue6_3), DELUXE_CLIENT.world, field9741);
                if (position17.y < field9758 && position18.y > position17.y + field9759) {
                    return DELUXE_CLIENT.player.getEntityPos().add(doubleValue2_3 + position18.x, doubleValue4 + position18.y, doubleValue6_3 + position18.z);
                }
                doubleValue2_3 += position18.x;
                doubleValue4 += position18.y;
                doubleValue6_3 += position18.z;
                if (operation3247(value8_2.offset(doubleValue2_3, doubleValue4, doubleValue6_3))) {
                    return DELUXE_CLIENT.player.getEntityPos().add(doubleValue2_3, doubleValue4, doubleValue6_3);
                }
                if (Math.abs(position18.x - position17.x) > field9760) {
                    doubleValue11_2 = 0.0;
                }
                if (Math.abs(position18.y - position17.y) > field9761) {
                    doubleValue13 = 0.0;
                }
                if (Math.abs(position18.z - position17.z) > field9762) {
                    doubleValue15 = 0.0;
                }
                position9_2 = new Vec3d(doubleValue11_2, doubleValue13, doubleValue15);
                if (position9_2.lengthSquared() < field9763 && position17.y >= field9764) {
                    break;
                }
            }
            return null;
        } else {
            return null;
        }
    }

    private static boolean operation3247(Box value0_2) {
        for (BlockPos value2_2 : BlockPos.iterate(BlockPos.ofFloored(value0_2.minX, value0_2.minY, value0_2.minZ), BlockPos.ofFloored(value0_2.maxX, value0_2.maxY, value0_2.maxZ))) {
            if (DELUXE_CLIENT.world.getBlockState(value2_2).getFluidState().isIn(FluidTags.WATER) || DELUXE_CLIENT.world.getBlockState(value2_2).getFluidState().isIn(FluidTags.LAVA)) {
                return true;
            }
        }
        return false;
    }

    public static void operation3248() {
        field9744 = 0;
        field9745 = 0;
    }

    public static boolean operation3249() {
        return operation3233() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.fallDistance > field9773 && field9745 <= 0;
    }

    private static RecoveredType138 operation3250() {
        if (field9746 != null && DELUXE_CLIENT.player.age == field9747 && DELUXE_CLIENT.player.fallDistance == field9750 && DELUXE_CLIENT.player.getEntityPos().equals(field9748) && DELUXE_CLIENT.player.getVelocity().equals(field9749)) {
            return field9746;
        } else {
            field9747 = DELUXE_CLIENT.player.age;
            field9750 = DELUXE_CLIENT.player.fallDistance;
            field9748 = DELUXE_CLIENT.player.getEntityPos();
            field9749 = DELUXE_CLIENT.player.getVelocity();
            field9746 = RecoveredType138.operation1840(1);
            return field9746;
        }
    }

    private static boolean operation3251(LivingEntity entity0_4) {
        if (entity0_4 != null && DELUXE_CLIENT.player != null) {
            double doubleValue1_2 = entity0_4.getY() - DELUXE_CLIENT.player.getY();
            return doubleValue1_2 > 0.0 && doubleValue1_2 <= field9768 && entity0_4.getY() - entity0_4.lastRenderY < 0.0;
        } else {
            return false;
        }
    }

    public static double operation3252() {
        Vec3d position0 = operation3253();
        return position0 != null && DELUXE_CLIENT.player != null ? DELUXE_CLIENT.player.getY() - position0.y : field9774;
    }

    public static Vec3d operation3253() {
        if (DELUXE_CLIENT.player == null) {
            return null;
        } else if (DELUXE_CLIENT.player.age == field9743) {
            return field9742;
        } else {
            field9743 = DELUXE_CLIENT.player.age;
            field9742 = operation3246();
            return field9742;
        }
    }

    public static boolean operation3254() {
        if (DELUXE_CLIENT.player != null && !(DELUXE_CLIENT.player.fallDistance <= 1.0)) {
            RecoveredType138 value0_4 = operation3250();
            return value0_4.field4539 && DELUXE_CLIENT.player.fallDistance > field9767 || value0_4.field4542;
        } else {
            return false;
        }
    }
}
