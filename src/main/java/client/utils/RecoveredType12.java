package client.utils;

import client.modules.combat.AttackAura;
import client.modules.combat.MaceHelper;
import client.modules.misc.YTMODE;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.PaneBlock;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class RecoveredType12 implements MinecraftAccess {

    private static final float field522 = (float) (180.0 / Math.PI);

    private static final double field523 = Double.MAX_VALUE;

    private static final String TEXT_PUBLICBUKKITVALUES = "PublicBukkitValues";

    private static final String field524 = "minecraft:don-item";

    private static final String field525 = "1000";

    private static final String field526 = "?";

    private static final float field527 = (float) (Math.PI / 180.0);

    private static final float field528 = (float) Math.PI;

    private static final float field529 = (float) (Math.PI / 180.0);

    private static final double field530 = 1.0E-9;

    private static final String field531 = "Неполноценные";

    private static final double field532 = 8.0;

    private static final double field533 = 8.0;

    private static final double field534 = 8.0;

    private static final double field535 = 0.05;

    private static final float field536 = (float) (180.0 / Math.PI);

    private static final float field537 = 90.0F;

    private static final float field538 = (float) (-180.0 / Math.PI);

    private static final float field539 = (float) (180.0 / Math.PI);

    private static final float field540 = 90.0F;

    private static final float field541 = (float) (-180.0 / Math.PI);

    private static final float field542 = (float) (-180.0 / Math.PI);

    private static final float field543 = 360.0F;

    private static final float field544 = 360.0F;

    private static final float field545 = 0.01F;

    private static final double field546 = 0.8;

    public static float operation651(RecoveredType230 value0, float floatValue1, float floatValue2) {
        return DELUXE_CLIENT.player == null ? field543 : Math.max(RecoveredType66.operation3195(), Math.abs(MathHelper.wrapDegrees(value0.getField15265() - DELUXE_CLIENT.player.getYaw())) / Math.max(1.0F, RecoveredType51.operation1104(floatValue1, floatValue2)));
    }

    public static float operation652(double doubleValue0, double doubleValue2, double doubleValue4) {
        return (float) Math.atan2(doubleValue2, Math.sqrt(doubleValue0 * doubleValue0 + doubleValue4 * doubleValue4)) * field542;
    }

    public static boolean operation653(LivingEntity entity0) {
        return operation677(entity0, 0.0F);
    }

    public static float operation654(float floatValue0, float floatValue1_2) {
        return Math.max(RecoveredType66.operation3195(), RecoveredType66.operation3189(RecoveredType51.operation1104(floatValue0, floatValue1_2)));
    }

    public static boolean operation655(Vec3d position0, Vec3d position1) {
        return DELUXE_CLIENT.world != null && DELUXE_CLIENT.player != null ? DELUXE_CLIENT.world.raycast(new RaycastContext(position0, position1, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player)).getType() == Type.MISS : true;
    }

    public static boolean operation656(ItemStack itemStack0) {
        return itemStack0.getItem() == Items.TOTEM_OF_UNDYING && !((NbtComponent) itemStack0.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().getCompoundOrEmpty(TEXT_PUBLICBUKKITVALUES).getString(field524, "").isEmpty();
    }

    public static boolean operation657(LivingEntity entity0_2, double doubleValue1) {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && entity0_2 != null) {
            Vec3d position3 = DELUXE_CLIENT.player.getEyePos();
            Box value4 = entity0_2.getBoundingBox().expand(entity0_2.getTargetingMargin());
            if (value4.contains(position3)) {
                return true;
            } else {
                Vec3d position5 = (Vec3d) value4.raycast(position3, position3.add(operation671(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).multiply(doubleValue1))).orElse(null);
                return position5 != null && operation674(position3, position5);
            }
        } else {
            return true;
        }
    }

    public static double operation658(LivingEntity entity0_3) {
        if (entity0_3 != null && DELUXE_CLIENT.player != null) {
            Vec3d position1_6 = DELUXE_CLIENT.player.getEyePos();
            Vec3d position2 = entity0_3.getEntityPos().add(0.0, MathHelper.clamp(position1_6.y - entity0_3.getY(), 0.0, entity0_3.getHeight() * field546), 0.0).subtract(position1_6);
            float floatValue3_5 = MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(-position2.x, position2.z)) - RecoveredType230.operation4555());
            float floatValue4_3 = (float) (-Math.toDegrees(Math.atan2(position2.y, Math.hypot(position2.x, position2.z)))) - RecoveredType230.operation4553();
            return Math.sqrt(floatValue3_5 * floatValue3_5 + floatValue4_3 * floatValue4_3);
        } else {
            return 0.0;
        }
    }

    public static double operation659(Entity entity0_4) {
        if (entity0_4 != null && DELUXE_CLIENT.player != null) {
            Vec3d position1_7 = DELUXE_CLIENT.player.getEyePos();
            Box value2_3 = entity0_4.getBoundingBox();
            double doubleValue3_2 = Math.max(Math.max(value2_3.minX - position1_7.x, position1_7.x - value2_3.maxX), 0.0);
            double doubleValue5 = Math.max(Math.max(value2_3.minY - position1_7.y, position1_7.y - value2_3.maxY), 0.0);
            double doubleValue7 = Math.max(Math.max(value2_3.minZ - position1_7.z, position1_7.z - value2_3.maxZ), 0.0);
            return Math.sqrt(doubleValue3_2 * doubleValue3_2 + doubleValue5 * doubleValue5 + doubleValue7 * doubleValue7);
        } else {
            return field523;
        }
    }

    public static boolean operation660(Entity entity0_5, double doubleValue1_2, float floatValue3, float floatValue4) {
        if (entity0_5 != null && DELUXE_CLIENT.player != null) {
            Vec3d position5_2 = DELUXE_CLIENT.player.getEyePos();
            return entity0_5.getBoundingBox().expand(entity0_5.getTargetingMargin()).contains(position5_2) || entity0_5.getBoundingBox().expand(entity0_5.getTargetingMargin()).raycast(position5_2, position5_2.add(operation671(floatValue3, floatValue4).multiply(doubleValue1_2))).isPresent();
        } else {
            return false;
        }
    }

    public static boolean operation661(BlockState value0_2, BlockPos value1) {
        if (DELUXE_CLIENT.player == null) {
            return false;
        } else {
            BlockPos value2_4 = BlockPos.ofFloored(DELUXE_CLIENT.player.getEyePos());
            if (!value2_4.equals(value1) && (!DELUXE_CLIENT.player.isInPose(EntityPose.SWIMMING) || !value2_4.up().equals(value1))) {
                Block value3_2 = value0_2.getBlock();
                return value3_2 instanceof FenceBlock || value3_2 instanceof FenceGateBlock || value3_2 instanceof WallBlock || value3_2 instanceof PaneBlock || value3_2 instanceof SlabBlock || value3_2 instanceof StairsBlock || value3_2 instanceof TrapdoorBlock || value3_2 instanceof PointedDripstoneBlock;
            } else {
                return true;
            }
        }
    }

    public static boolean operation662(Vec3d position0_2, Vec3d position1_2, Box value2, double doubleValue3) {
        double doubleValue5_2 = 0.0;
        double doubleValue7_2 = doubleValue3;
        double doubleValue9 = position0_2.x;
        double doubleValue11 = position0_2.y;
        double doubleValue13 = position0_2.z;
        for (int index15 = 0; index15 < 3; index15++) {
            double doubleValue16 = index15 == 0 ? position1_2.x : (index15 == 1 ? position1_2.y : position1_2.z);
            double doubleValue18 = index15 == 0 ? doubleValue9 : (index15 == 1 ? doubleValue11 : doubleValue13);
            double doubleValue20 = index15 == 0 ? value2.minX : (index15 == 1 ? value2.minY : value2.minZ);
            double doubleValue22 = index15 == 0 ? value2.maxX : (index15 == 1 ? value2.maxY : value2.maxZ);
            if (Math.abs(doubleValue16) < field530) {
                if (doubleValue18 < doubleValue20 || doubleValue18 > doubleValue22) {
                    return false;
                }
            } else {
                double doubleValue24 = 1.0 / doubleValue16;
                double doubleValue26 = (doubleValue20 - doubleValue18) * doubleValue24;
                double doubleValue28 = (doubleValue22 - doubleValue18) * doubleValue24;
                if (doubleValue26 > doubleValue28) {
                    double doubleValue30 = doubleValue26;
                    doubleValue26 = doubleValue28;
                    doubleValue28 = doubleValue30;
                }
                doubleValue5_2 = Math.max(doubleValue5_2, doubleValue26);
                doubleValue7_2 = Math.min(doubleValue7_2, doubleValue28);
                if (doubleValue5_2 > doubleValue7_2) {
                    return false;
                }
            }
        }
        return doubleValue7_2 >= 0.0 && doubleValue5_2 <= doubleValue3;
    }

    public static float[] operation663(double doubleValue0_2, double doubleValue2_2, double doubleValue4_2, double doubleValue6, double doubleValue8, double doubleValue10) {
        double[] doubleValue12 = new double[] { doubleValue0_2 - doubleValue6, doubleValue2_2 - doubleValue8, doubleValue4_2 - doubleValue10 };
        doubleValue12 = new double[] { doubleValue12[0], doubleValue12[1], doubleValue12[2], Math.sqrt(doubleValue12[0] * doubleValue12[0] + doubleValue12[2] * doubleValue12[2]) };
        return new float[] { (float) Math.atan2(doubleValue12[2], doubleValue12[0]) * field539 - field540, (float) Math.atan2(doubleValue12[1], doubleValue12[3]) * field541 };
    }

    public static float operation664(double doubleValue0_3, double doubleValue2_3) {
        return (float) Math.atan2(doubleValue2_3, doubleValue0_3);
    }

    private RecoveredType12() {
    }

    public static float operation666(float floatValue0_2, float floatValue1_3, float floatValue2_2, float floatValue3_2) {
        return RecoveredType51.operation1091(floatValue2_2, floatValue3_2, Math.abs(floatValue0_2) * RecoveredType51.operation1090(floatValue1_3));
    }

    public static boolean operation667(Vec3d position0_3, Vec3d position1_3) {
        return DELUXE_CLIENT.world != null && DELUXE_CLIENT.player != null ? (Boolean) BlockView.raycast(position0_3, position1_3, null, (value2_2, value3) -> {
            BlockState value4_2 = DELUXE_CLIENT.world.getBlockState(value3);
            if (operation661(value4_2, value3)) {
                return null;
            } else {
                VoxelShape value5 = value4_2.getCollisionShape(DELUXE_CLIENT.world, value3);
                return !value5.isEmpty() && value5.raycast(position0_3, position1_3, value3) != null ? Boolean.FALSE : null;
            }
        }, value0x -> Boolean.TRUE) : true;
    }

    public static float operation668(int intValue0, int intValue1) {
        return Math.max(1, Math.round((float) RecoveredType51.operation1100(intValue0, intValue1))) * RecoveredType66.operation3195();
    }

    public static float operation669(RecoveredType230 value0_3, float floatValue1_4, float floatValue2_3) {
        return DELUXE_CLIENT.player == null ? field544 : Math.max(RecoveredType66.operation3195(), Math.abs(value0_3.getField15266() - DELUXE_CLIENT.player.getPitch()) / Math.max(1.0F, RecoveredType51.operation1104(floatValue1_4, floatValue2_3)));
    }

    public static float[] operation670(Vec3d position0_4, Vec3d position1_4) {
        double[] doubleValue2_4 = new double[] { position0_4.getX() - position1_4.getX(), position0_4.getY() - position1_4.getY(), position0_4.getZ() - position1_4.getZ() };
        doubleValue2_4 = new double[] { doubleValue2_4[0], doubleValue2_4[1], doubleValue2_4[2], Math.sqrt(doubleValue2_4[0] * doubleValue2_4[0] + doubleValue2_4[2] * doubleValue2_4[2]) };
        return new float[] { (float) Math.atan2(doubleValue2_4[2], doubleValue2_4[0]) * field536 - field537, (float) Math.atan2(doubleValue2_4[1], doubleValue2_4[3]) * field538 };
    }

    public static Vec3d operation671(float floatValue0_3, float floatValue1_5) {
        float floatValue2_6 = -floatValue0_3 * field527 - field528;
        float floatValue3_6 = -floatValue1_5 * field529;
        return new Vec3d((float) Math.sin(floatValue2_6) * -((float) Math.cos(floatValue3_6)), (float) Math.sin(floatValue3_6), (float) Math.cos(floatValue2_6) * -((float) Math.cos(floatValue3_6)));
    }

    public static String operation672(LivingEntity entity0_6) {
        if (YTMODE.getInstance().isEnabled() && entity0_6.isInvisible()) {
            return field525;
        } else {
            return Math.round(operation673(entity0_6)) == 1000 ? field526 : String.valueOf(Math.round(operation673(entity0_6)));
        }
    }

    public static float operation673(LivingEntity entity0_7) {
        if (DELUXE_CLIENT.world != null) {
            for (ScoreboardObjective value2_5 : DELUXE_CLIENT.world.getScoreboard().getObjectives()) {
                ReadableScoreboardScore value3_3 = DELUXE_CLIENT.world.getScoreboard().getScore(entity0_7, value2_5);
                if (value3_3 != null) {
                    return value3_3.getScore();
                }
            }
        }
        return entity0_7.getHealth() + entity0_7.getAbsorptionAmount();
    }

    private static boolean operation674(Vec3d position0_5, Vec3d position1_5) {
        Vec3d position2_2 = position1_5.add(position0_5.subtract(position1_5).normalize().multiply(field535));
        return operation667(position0_5, position2_2);
    }

    public static RecoveredType171 operation675(RecoveredType230 value0_4, float floatValue1_6, float floatValue2_4, float floatValue3_3, float floatValue4_2) {
        return new RecoveredType171(RecoveredType66.operation3189(operation651(value0_4, floatValue1_6, floatValue2_4)), RecoveredType66.operation3189(operation669(value0_4, floatValue1_6, floatValue2_4)), floatValue3_3, floatValue4_2);
    }

    public static RecoveredType230 operation676(RecoveredType230 value0_5) {
        AttackAura value1_2 = AttackAura.getInstance();
        if (!value1_2.isEnabled() || value1_2.getField8685() == null || !value1_2.field8666.operation5067(field531)) {
            return value0_5;
        } else if (DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null) {
            return value0_5;
        } else if (!MaceHelper.getInstance().operation4958() && !value1_2.operation2974()) {
            LivingEntity entity2 = value1_2.getField8685();
            Vec3d position3_2 = DELUXE_CLIENT.player.getEyePos();
            Box value4_3 = entity2.getBoundingBox();
            double doubleValue5_3 = value1_2.operation2965();
            Vec3d position7 = (Vec3d) value4_3.raycast(position3_2, position3_2.add(operation671(value0_5.getField15265(), value0_5.getField15266()).normalize().multiply(doubleValue5_3 + 1.0))).orElse(null);
            if (position7 != null && !operation674(position3_2, position7)) {
                ArrayList list8 = new ArrayList();
                Vec3d position9 = Vec3d.ZERO;
                for (int index10 = 0; index10 <= 8; index10++) {
                    for (int index11 = 0; index11 <= 8; index11++) {
                        for (int index12 = 0; index12 <= 8; index12++) {
                            if (index10 == 0 || index10 == 8 || index11 == 0 || index11 == 8 || index12 == 0 || index12 == 8) {
                                Vec3d position13 = new Vec3d(MathHelper.lerp(index10 / field532, value4_3.minX, value4_3.maxX), MathHelper.lerp(index11 / field533, value4_3.minY, value4_3.maxY), MathHelper.lerp(index12 / field534, value4_3.minZ, value4_3.maxZ));
                                if (!(position3_2.squaredDistanceTo(position13) > doubleValue5_3 * doubleValue5_3) && operation674(position3_2, position13)) {
                                    list8.add(position13);
                                    position9 = position9.add(position13);
                                }
                            }
                        }
                    }
                }
                if (list8.isEmpty()) {
                    return value0_5;
                } else {
                    Vec3d position14 = position9.multiply(1.0 / list8.size());
                    Vec3d position15 = (Vec3d) list8.get(0);
                    for (Vec3d position18 : (Iterable<Vec3d>) (Iterable<?>) (list8)) {
                        if (position18.squaredDistanceTo(position14) < position15.squaredDistanceTo(position14)) {
                            position15 = position18;
                        }
                    }
                    float[] floatValue17 = operation670(position15, position3_2);
                    return new RecoveredType230(floatValue17[0], floatValue17[1]);
                }
            } else {
                return value0_5;
            }
        } else {
            return value0_5;
        }
    }

    public static boolean operation677(LivingEntity entity0_8, float floatValue1_7) {
        Box value2_6 = DELUXE_CLIENT.player.getBoundingBox();
        Box value3_4 = entity0_8.getBoundingBox().stretch(floatValue1_7, 0.0, floatValue1_7);
        return value2_6.intersects(value3_4);
    }

    public static float operation678(Entity entity0_9, float floatValue1_8, float floatValue2_5, float floatValue3_4) {
        return RecoveredType51.operation1099(floatValue1_8, floatValue2_5, RecoveredType51.operation1090((float) (operation659(entity0_9) / Math.max(field545, floatValue3_4))));
    }
}
