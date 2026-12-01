package client.utils;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType129 implements MinecraftAccess {

    private static Vec3d field4307 = Vec3d.ZERO;

    private static Vec3d field4308 = Vec3d.ZERO;

    private static float field4309;

    private static float field4310;

    private static long field4311;

    private static final float field4312 = 0.65F;

    private static final float field4313 = 0.85F;

    private static final float field4314 = 0.65F;

    private static final float field4315 = 0.85F;

    private static final float field4316 = 0.65F;

    private static final float field4317 = 0.85F;

    private static final float field4318 = 0.65F;

    private static final float field4319 = 0.85F;

    private static final long field4320 = 25L;

    private static final long field4321 = 67L;

    private static final long field4322 = 87L;

    private static final long field4323 = 185L;

    private static final float field4324 = 0.29F;

    private static final float field4325 = 0.45F;

    private static final float field4326 = 0.69F;

    private static final long field4327 = 25L;

    private static final long field4328 = 67L;

    private static final long field4329 = 55L;

    private static final long field4330 = 115L;

    private static final float field4331 = 0.15F;

    private static final float field4332 = 0.35F;

    private static final double field4333 = 0.45F;

    private static final double field4334 = 0.65F;

    private static final float field4335 = 0.35F;

    private static final float field4336 = 0.55F;

    private static final float field4337 = 0.75F;

    private static final float field4338 = 0.9F;

    private static final double field4339 = 90.0;

    private static final float field4340 = 0.38F;

    private static final float field4341 = 0.55F;

    private static final float field4342 = 0.38F;

    private static final float field4343 = 0.55F;

    private static final float field4344 = 90.0F;

    private static final float field4345 = -90.0F;

    private static final float field4346 = 90.0F;

    public static void operation1755() {
        field4307 = Vec3d.ZERO;
        field4308 = Vec3d.ZERO;
        field4309 = RecoveredType51.operation1104(field4340, field4341);
        field4310 = RecoveredType51.operation1104(field4342, field4343);
        field4311 = 0L;
    }

    public static Vec3d operation1756(LivingEntity entity0, boolean flag1) {
        return operation1757(entity0, flag1, false);
    }

    public static Vec3d operation1757(LivingEntity entity0_2, boolean flag1_2, boolean flag2) {
        field4309 = MathHelper.lerp(RecoveredType51.operation1104(field4312, field4313), field4309, RecoveredType51.operation1104(field4314, field4315));
        field4310 = MathHelper.lerp(RecoveredType51.operation1104(field4316, field4317), field4310, RecoveredType51.operation1104(field4318, field4319));
        if (field4308 == Vec3d.ZERO) {
            field4308 = entity0_2.getLerpedPos(1.0F);
        }
        if (field4307 == Vec3d.ZERO) {
            field4307 = DELUXE_CLIENT.player.getCameraPosVec(1.0F);
        }
        if (!flag2 && System.currentTimeMillis() - field4311 > (flag1_2 ? RecoveredType51.operation1100(field4320, field4321) : RecoveredType51.operation1100(field4322, field4323))) {
            field4311 = System.currentTimeMillis();
            field4308 = new Vec3d(field4308.x, MathHelper.lerp(RecoveredType51.operation1104(field4324, Math.abs(entity0_2.getY() - DELUXE_CLIENT.player.getY()) > 1.0 ? field4325 : field4326), field4308.y, entity0_2.getY() + entity0_2.getHeight() / 2.0F), field4308.z);
        }
        if (System.currentTimeMillis() - field4311 > (flag1_2 ? RecoveredType51.operation1100(field4327, field4328) : RecoveredType51.operation1100(field4329, field4330))) {
            field4311 = System.currentTimeMillis();
            field4307 = new Vec3d(field4307.x, MathHelper.lerp(RecoveredType51.operation1104(field4331, field4332), field4307.y, DELUXE_CLIENT.player.getCameraPosVec(1.0F).y), field4307.z);
        }
        field4307 = new Vec3d(MathHelper.lerp(field4309, field4307.x, DELUXE_CLIENT.player.getCameraPosVec(1.0F).x), field4307.y, MathHelper.lerp(field4310, field4307.z, DELUXE_CLIENT.player.getCameraPosVec(1.0F).z));
        if (flag2) {
            Vec3d position3 = operation1758(entity0_2, field4307);
            field4308 = new Vec3d(MathHelper.lerp(field4309, field4308.x, position3.x), MathHelper.lerp(flag1_2 ? field4333 : field4334, field4308.y, position3.y), MathHelper.lerp(field4310, field4308.z, position3.z));
            return field4308.subtract(field4307);
        } else {
            field4308 = new Vec3d(MathHelper.lerp(field4309, field4308.x, entity0_2.getX()), field4308.y, MathHelper.lerp(field4310, field4308.z, entity0_2.getZ()));
            return field4308.subtract(field4307);
        }
    }

    private static Vec3d operation1758(LivingEntity entity0_3, Vec3d position1) {
        Vec3d position2 = entity0_3.getBoundingBox().raycast(position1, position1.add(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).operation4552().multiply(DELUXE_CLIENT.player.distanceTo(entity0_3) + entity0_3.getWidth() + 1.0F))).orElse(new Vec3d(MathHelper.clamp(position1.x, entity0_3.getBoundingBox().minX, entity0_3.getBoundingBox().maxX), MathHelper.clamp(position1.y, entity0_3.getBoundingBox().minY, entity0_3.getBoundingBox().maxY), MathHelper.clamp(position1.z, entity0_3.getBoundingBox().minZ, entity0_3.getBoundingBox().maxZ)));
        float floatValue3 = operation1759(position1, position2);
        for (float floatValue7 : new float[] { field4335, field4336, field4337, field4338 }) {
            Vec3d position8 = new Vec3d(MathHelper.clamp(position1.x, entity0_3.getBoundingBox().minX, entity0_3.getBoundingBox().maxX), entity0_3.getBoundingBox().minY + (entity0_3.getBoundingBox().maxY - entity0_3.getBoundingBox().minY) * floatValue7, MathHelper.clamp(position1.z, entity0_3.getBoundingBox().minZ, entity0_3.getBoundingBox().maxZ));
            float floatValue9 = operation1759(position1, position8);
            if (floatValue9 < floatValue3) {
                floatValue3 = floatValue9;
                position2 = position8;
            }
        }
        return position2;
    }

    private static float operation1759(Vec3d position0, Vec3d position1_2) {
        return (float) Math.hypot(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(position1_2.subtract(position0).z, position1_2.subtract(position0).x)) - field4339 - DELUXE_CLIENT.player.getYaw()), -Math.toDegrees(Math.atan2(position1_2.subtract(position0).y, Math.hypot(position1_2.subtract(position0).x, position1_2.subtract(position0).z))) - DELUXE_CLIENT.player.getPitch());
    }

    private RecoveredType129() {
    }

    public static RecoveredType230 operation1760(Vec3d position0_2) {
        double doubleValue1 = Math.sqrt(position0_2.x * position0_2.x + position0_2.z * position0_2.z);
        float floatValue3_2 = (float) Math.toDegrees(Math.atan2(position0_2.z, position0_2.x)) - field4344;
        float floatValue4 = (float) (-Math.toDegrees(Math.atan2(position0_2.y, doubleValue1)));
        return new RecoveredType230(MathHelper.wrapDegrees(floatValue3_2), MathHelper.clamp(floatValue4, field4345, field4346));
    }
}
