package client.utils;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType132 implements MinecraftAccess {

    private static final double field4426 = 1.5;

    private static final double field4427 = 0.82;

    private static final double field4428 = 0.03F;

    private static final double field4429 = 0.05;

    private static final double field4430 = 2.0;

    private static final double field4431 = 0.7;

    private static final double field4432 = 0.87;

    private static final double field4433 = 0.7;

    private static final double field4434 = 0.5;

    private static final long field4435 = -30L;

    private static final long field4436 = -30L;

    private static final float field4437 = 0.5F;

    private static final float field4438 = 0.55F;

    private static final float field4439 = 0.45F;

    private static final float field4440 = 0.2F;

    private static final double field4441 = 60.0;

    private static final double field4442 = 0.7;

    private static final double field4443 = 1.7;

    private static final double field4444 = 0.5;

    private static final float field4445 = 1.8F;

    private static final float field4446 = 7.0F;

    private static final float field4447 = -4.0F;

    private static final float field4448 = 4.0F;

    private static final double field4449 = 0.55;

    private static final double field4450 = 1.3;

    private static final double field4451 = 0.4;

    private static final float field4452 = 6.0F;

    private static final float field4453 = -2.0F;

    private static final float field4454 = 0.85F;

    private static final float field4455 = 0.55F;

    private static final float field4456 = 0.85F;

    private static final float field4457 = 0.35F;

    private static final float field4458 = 90.0F;

    private static final float field4459 = 300.0F;

    private static final float field4460 = 0.1F;

    private static final float field4461 = 55.0F;

    private static final float field4462 = 80.0F;

    private static final float field4463 = 0.8F;

    private static final float field4464 = 0.95F;

    private static final float field4465 = 0.35F;

    private static final float field4466 = 18.0F;

    private static final float field4467 = 0.3F;

    private static final float field4468 = 0.15F;

    private static final long field4469 = -30L;

    private static final float field4470 = 0.35F;

    private static final float field4471 = 0.35F;

    private static final float field4472 = -89.0F;

    private static final float field4473 = 89.0F;

    private static final float field4474 = 8.0F;

    private static final float field4475 = 35.0F;

    private static final float field4476 = 22.0F;

    private static final float field4477 = 30.0F;

    private static final float field4478 = 30.0F;

    public void operation1806() {
    }

    public void operation1807(LivingEntity entity1, boolean flag2, float floatValue3) {
        if (entity1 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            float floatValue4 = DELUXE_CLIENT.player.getYaw();
            float floatValue5 = DELUXE_CLIENT.player.getPitch();
            Vec3d position6 = DELUXE_CLIENT.player.getEyePos();
            Box value7 = entity1.getBoundingBox();
            Vec3d position8 = new Vec3d(entity1.getX() - entity1.lastRenderX, 0.0, entity1.getZ() - entity1.lastRenderZ).subtract(DELUXE_CLIENT.player.getVelocity().x, 0.0, DELUXE_CLIENT.player.getVelocity().z).multiply(field4426);
            Vec3d position9 = new Vec3d(value7.getCenter().x, value7.minY + value7.getLengthY() * field4427, value7.getCenter().z).add(position8).subtract(position6);
            boolean flag10 = position9.x * position9.x + position9.z * position9.z < field4428;
            double doubleValue11 = Math.max(field4429, Math.hypot(position9.x, position9.z));
            ThreadLocalRandom value13 = ThreadLocalRandom.current();
            float floatValue14 = (float) MathHelper.clamp(doubleValue11 / field4430, field4431, 1.0);
            Vec3d position15 = new Vec3d(value7.getCenter().x, value7.minY + value7.getLengthY() * field4432, value7.getCenter().z).subtract(position6);
            float floatValue16 = flag10 ? 0.0F : MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(-position9.x, position9.z)) - floatValue4);
            float floatValue17 = (float) (-Math.toDegrees(Math.atan2(position15.y, Math.max(field4433, Math.hypot(position15.x, position15.z))))) - floatValue5;
            float floatValue18 = (float) Math.toDegrees(Math.atan2(value7.getLengthX() * field4434, doubleValue11));
            boolean flag19 = flag2 || RecoveredType338.operation3101(field4435);
            boolean flag20 = flag2 || RecoveredType338.operation3101(field4436);
            float floatValue21 = DELUXE_CLIENT.player.getAttackCooldownProgress(field4437);
            float floatValue22 = flag19 ? 0.0F : field4438 + field4439 * floatValue21 + field4440;
            double doubleValue23 = System.currentTimeMillis() / field4441;
            float floatValue25 = ((float) (Math.cos(doubleValue23 * field4442) + Math.sin(doubleValue23 * field4443) * field4444) * (floatValue18 * field4445 + field4446) + value13.nextFloat(field4447, field4448)) * floatValue22;
            float floatValue26 = ((float) (Math.sin(doubleValue23 * field4449) + Math.cos(doubleValue23 * field4450) * field4451) * field4452 + value13.nextFloat(field4453, 2.0F)) * floatValue22;
            float floatValue27 = MathHelper.clamp((flag19 ? value13.nextFloat(field4454, 1.0F) : value13.nextFloat(field4455, field4456) * (1.0F - floatValue21 * field4457)) * (1.0F + Math.min(Math.abs(floatValue16), field4458) / field4459) * floatValue14, field4460, 1.0F);
            float floatValue28 = value13.nextFloat(field4461, field4462) * floatValue14;
            float floatValue29 = MathHelper.clamp((floatValue16 + floatValue25) * floatValue27, -floatValue28, floatValue28);
            if (flag2 && !value7.contains(position6) && !value7.raycast(position6, position6.add(RecoveredType12.operation671(floatValue4 + floatValue29, floatValue5).multiply(floatValue3 + 1.0))).isPresent()) {
                floatValue29 = floatValue16;
            }
            float floatValue30 = flag20 ? floatValue17 * value13.nextFloat(field4463, field4464) : floatValue26 * field4465 + floatValue17 * (Math.abs(floatValue17) > field4466 ? field4467 : field4468);
            if (!flag2 && RecoveredType338.operation3101(field4469)) {
                floatValue29 *= field4470;
                floatValue30 *= field4471;
            }
            RecoveredType330.getInstance().operation3014(new RecoveredType230(floatValue4 + floatValue29, MathHelper.clamp(floatValue5 + floatValue30, field4472, field4473)), new RecoveredType171(flag10 ? field4474 : field4475, field4476, field4477, field4478), RecoveredType330.NestedType623.Empty);
        }
    }
}
