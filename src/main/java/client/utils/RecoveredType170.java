package client.utils;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class RecoveredType170 implements MinecraftAccess {

    private static final double field11916 = Math.PI / 180.0;

    private static final double field11917 = Math.PI;

    private static final double field11918 = Math.PI / 180.0;

    public static EntityHitResult operation3974(double doubleValue0, RecoveredType230 value2, Predicate<Entity> value3) {
        return DELUXE_CLIENT.getCameraEntity() == null ? null : operation3981(DELUXE_CLIENT.getCameraEntity(), DELUXE_CLIENT.getCameraEntity().getCameraPosVec(1.0F), DELUXE_CLIENT.getCameraEntity().getCameraPosVec(1.0F).add(value2.operation4552().multiply(doubleValue0)), DELUXE_CLIENT.getCameraEntity().getBoundingBox().stretch(value2.operation4552().multiply(doubleValue0)).expand(1.0, 1.0, 1.0), value1 -> !value1.isSpectator() && value3.test(value1), doubleValue0);
    }

    public static Entity operation3975(LivingEntity entity0, double doubleValue1, double doubleValue3, double doubleValue5) {
        if (entity0 != null && DELUXE_CLIENT.player != null) {
            Vec3d position7 = DELUXE_CLIENT.player.getEyePos();
            Vec3d position8 = position7.add(operation3976(doubleValue3, doubleValue1).multiply(doubleValue5));
            EntityHitResult entity9 = operation3981(DELUXE_CLIENT.player, position7, position8, entity0.getBoundingBox().expand(doubleValue5), value0x -> !value0x.isSpectator() && value0x.canHit(), doubleValue5);
            if (entity9 != null && entity9.getEntity() == entity0) {
                return entity0;
            } else {
                return entity0.getBoundingBox().raycast(position7, position8).isPresent() ? entity0 : null;
            }
        } else {
            return null;
        }
    }

    public static Vec3d operation3976(double doubleValue0_2, double doubleValue2) {
        double doubleValue4 = -doubleValue2 * field11916 - field11917;
        double doubleValue6 = -doubleValue0_2 * field11918;
        return new Vec3d(Math.sin(doubleValue4) * -Math.cos(doubleValue6), Math.sin(doubleValue6), Math.cos(doubleValue4) * -Math.cos(doubleValue6));
    }

    public static boolean operation3979(Entity entity0_2, Entity entity1) {
        return entity0_2.getEntityWorld().raycast(new RaycastContext(new Vec3d(entity0_2.getX(), entity0_2.getEyeY(), entity0_2.getZ()), new Vec3d(entity1.getX(), entity1.getEyeY(), entity1.getZ()), ShapeType.COLLIDER, FluidHandling.NONE, entity0_2)).getType() == Type.MISS;
    }

    private RecoveredType170() {
    }

    public static EntityHitResult operation3981(Entity entity0_3, Vec3d position1, Vec3d position2, Box value3_2, Predicate<Entity> value4, double doubleValue5_2) {
        double doubleValue7 = doubleValue5_2;
        Entity entity9_2 = null;
        Vec3d position10 = null;
        for (Entity entity12 : entity0_3.getEntityWorld().getOtherEntities(entity0_3, value3_2, value4)) {
            Box value13 = entity12.getBoundingBox();
            Optional value14 = value13.raycast(position1, position2);
            if (value13.contains(position1)) {
                if (doubleValue7 >= 0.0) {
                    entity9_2 = entity12;
                    position10 = position1;
                    doubleValue7 = 0.0;
                }
            } else if (value14.isPresent()) {
                double doubleValue15 = position1.distanceTo((Vec3d) value14.get());
                if (doubleValue15 < doubleValue7 || doubleValue7 == 0.0) {
                    if (entity12.getRootVehicle() == entity0_3.getRootVehicle()) {
                        if (doubleValue7 == 0.0) {
                            entity9_2 = entity12;
                            position10 = (Vec3d) value14.get();
                        }
                    } else {
                        entity9_2 = entity12;
                        position10 = (Vec3d) value14.get();
                        doubleValue7 = doubleValue15;
                    }
                }
            }
        }
        return entity9_2 == null ? null : new EntityHitResult(entity9_2, position10);
    }

    public static Entity operation3982(LivingEntity entity0_4, double doubleValue1_2, double doubleValue3_2, double doubleValue5_3) {
        if (entity0_4 != null && DELUXE_CLIENT.player != null) {
            Vec3d position7_2 = DELUXE_CLIENT.player.getEyePos();
            Vec3d position8_2 = position7_2.add(operation3976(doubleValue3_2, doubleValue1_2).multiply(doubleValue5_3));
            EntityHitResult entity9_3 = operation3981(DELUXE_CLIENT.player, position7_2, position8_2, entity0_4.getBoundingBox().expand(doubleValue5_3), value0x_2 -> !value0x_2.isSpectator(), doubleValue5_3);
            return entity9_3 == null ? null : entity9_3.getEntity();
        } else {
            return null;
        }
    }
}
