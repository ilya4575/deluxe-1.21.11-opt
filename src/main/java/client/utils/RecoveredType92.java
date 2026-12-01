package client.utils;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType92 implements MinecraftAccess {

    private float field3892;

    private float field3893;

    private float field3894;

    private float field3895;

    private long field3896;

    private static final float field3897 = 100.0F;

    private static final float field3898 = 50.0F;

    private static final double field3899 = 0.25;

    private static final double field3900 = 0.2;

    private static final double field3901 = 0.25;

    private static final float field3902 = 100.0F;

    private static final float field3903 = 25.0F;

    private static final float field3904 = 0.15F;

    private static final float field3905 = -15.0F;

    private static final float field3906 = 15.0F;

    private static final float field3907 = -5.0F;

    private static final float field3908 = 5.0F;

    private static final float field3909 = 0.4F;

    private static final float field3910 = 0.4F;

    private static final float field3911 = -90.0F;

    private static final float field3912 = 90.0F;

    private static final float field3913 = -90.0F;

    private static final float field3914 = 90.0F;

    public void operation1575(LivingEntity entity1) {
        if (entity1 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            float floatValue2 = Math.max(1.0F, Math.min((float) (System.currentTimeMillis() - this.field3896), field3897)) / field3898;
            this.field3896 = System.currentTimeMillis();
            Vec3d position3 = DELUXE_CLIENT.player.getEyePos();
            Box value4 = entity1.getBoundingBox().contract(entity1.getWidth() * field3899, entity1.getHeight() * field3900, entity1.getWidth() * field3901);
            Vec3d position5 = position3.add(RecoveredType12.operation671(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()).multiply(position3.distanceTo(value4.getCenter())));
            float[] floatValue6 = RecoveredType12.operation670(new Vec3d(MathHelper.clamp(position5.x, value4.minX, value4.maxX), MathHelper.clamp(position5.y, value4.minY, value4.maxY), MathHelper.clamp(position5.z, value4.minZ, value4.maxZ)), position3);
            float floatValue7 = MathHelper.wrapDegrees(floatValue6[0] - DELUXE_CLIENT.player.getYaw());
            float floatValue8 = floatValue6[1] - DELUXE_CLIENT.player.getPitch();
            float floatValue9 = RecoveredType51.operation1090((field3902 - (float) Math.hypot(floatValue7, floatValue8)) / Math.max(1.0F, field3903));
            if (!(floatValue9 <= 0.0F)) {
                float floatValue10 = field3904;
                float floatValue11 = MathHelper.clamp(floatValue7 * floatValue10, field3905, field3906) * floatValue9;
                float floatValue12 = MathHelper.clamp(floatValue8 * floatValue10, field3907, field3908) * floatValue9;
                this.field3892 = this.field3892 + (floatValue11 - this.field3892) * RecoveredType51.operation1090(field3909 * floatValue2);
                this.field3893 = this.field3893 + (floatValue12 - this.field3893) * RecoveredType51.operation1090(field3910 * floatValue2);
                this.field3894 = this.field3894 + MathHelper.clamp(this.field3892 * floatValue2, -Math.abs(floatValue7), Math.abs(floatValue7));
                this.field3895 = this.field3895 + MathHelper.clamp(this.field3893 * floatValue2, -Math.abs(floatValue8), Math.abs(floatValue8));
                float floatValue13 = RecoveredType66.operation3189(this.field3894);
                float floatValue14 = RecoveredType66.operation3189(this.field3895);
                this.field3894 -= floatValue13;
                this.field3895 -= floatValue14;
                DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.getYaw() + floatValue13);
                DELUXE_CLIENT.player.setPitch(MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + floatValue14, field3911, field3912));
                DELUXE_CLIENT.player.lastYaw += floatValue13;
                DELUXE_CLIENT.player.lastPitch = MathHelper.clamp(DELUXE_CLIENT.player.lastPitch + floatValue14, field3913, field3914);
            }
        }
    }

    public void operation1576() {
        this.field3892 = this.field3893 = 0.0F;
        this.field3894 = this.field3895 = 0.0F;
        this.field3896 = 0L;
    }
}
