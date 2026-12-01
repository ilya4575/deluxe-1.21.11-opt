package client.utils;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType312 implements RecoveredType80, MinecraftAccess {

    private final RecoveredType175 field7972 = new RecoveredType175();

    private final RecoveredType175 field7973 = new RecoveredType175();

    private float field7974;

    private float field7975;

    private float field7976;

    private float field7977;

    private int field7978;

    private boolean field7979;

    private static final float field7980 = 0.62F;

    private static final float field7981 = 0.38F;

    private static final long field7982 = -150L;

    private static final float field7983 = 0.53F;

    private static final float field7984 = 0.69F;

    private static final float field7985 = 0.34F;

    private static final float field7986 = 0.42F;

    private static final float field7987 = 60.0F;

    private static final float field7988 = 24.0F;

    private static final double field7989 = 0.0525;

    private static final double field7990 = 0.57;

    private static final double field7991 = 0.4;

    private static final double field7992 = 0.8;

    private static final double field7993 = 0.25;

    private static final double field7994 = 0.25;

    private static final double field7995 = 0.25;

    private static final double field7996 = 8.0;

    private static final double field7997 = 0.6;

    private static final float field7998 = 90.0F;

    private static final float field7999 = 0.95F;

    private static final float field8000 = 0.45F;

    private static final float field8001 = 0.4F;

    private static final float field8002 = 0.4F;

    private static final float field8003 = 0.9F;

    private static final float field8004 = 0.5F;

    private static final float field8005 = 0.72F;

    private static final float field8006 = 0.45F;

    private static final float field8007 = 0.3F;

    private static final float field8008 = 0.9F;

    private static final float field8009 = 0.05F;

    private static final float field8010 = 0.6F;

    private static final float field8011 = 0.18F;

    private static final float field8012 = 0.13F;

    private static final float field8013 = 32.0F;

    private static final float field8014 = 18.0F;

    private static final float field8015 = 0.25F;

    private static final float field8016 = 0.6F;

    private static final float field8017 = 0.5F;

    private static final float field8018 = 0.53F;

    private static final float field8019 = 0.07F;

    private static final float field8020 = -0.05F;

    private static final float field8021 = 0.05F;

    private static final float field8022 = 0.31F;

    private static final float field8023 = 0.09F;

    private static final float field8024 = -0.06F;

    private static final float field8025 = 0.06F;

    private static final float field8026 = 12.0F;

    private static final float field8027 = 0.3F;

    private static final float field8028 = 3.0F;

    private static final float field8029 = 3.0F;

    private static final float field8030 = 12.0F;

    private static final float field8031 = 0.3F;

    private static final float field8032 = -90.0F;

    private static final float field8033 = 90.0F;

    private static final float field8034 = 0.62F;

    private static final float field8035 = 0.38F;

    @Override
    public void operation1505() {
        this.field7974 = this.field7975 = 0.0F;
        this.field7976 = field8034;
        this.field7977 = field8035;
        this.field7972.operation3999();
        this.field7973.operation3999();
    }

    @Override
    public void operation1508(LivingEntity entity1, float floatValue2) {
        if (entity1 != null && DELUXE_CLIENT.player != null && RecoveredType330.getInstance().isField8863() && DELUXE_CLIENT.player.age - this.field7978 <= 1) {
            float floatValue3_2 = DELUXE_CLIENT.player.getYaw();
            float floatValue4 = DELUXE_CLIENT.player.getPitch();
            float floatValue5 = DELUXE_CLIENT.player.getAttackCooldownProgress(floatValue2);
            Vec3d position6 = DELUXE_CLIENT.player.getCameraPosVec(floatValue2);
            Vec3d position7 = new Vec3d(entity1.getX(), entity1.getEyeY(), entity1.getZ()).subtract(position6);
            boolean flag8 = position7.x * position7.x + position7.z * position7.z < field7989;
            double doubleValue9 = Math.hypot(position7.x, position7.z);
            Box value11 = entity1.getBoundingBox().offset(entity1.getLerpedPos(floatValue2).subtract(entity1.getEntityPos()).add(new Vec3d(entity1.getX() - entity1.lastRenderX - DELUXE_CLIENT.player.getX() + DELUXE_CLIENT.player.lastRenderX, 0.0, entity1.getZ() - entity1.lastRenderZ - DELUXE_CLIENT.player.getZ() + DELUXE_CLIENT.player.lastRenderZ).multiply(field7990 * MathHelper.clamp((float) ((doubleValue9 - field7991) / field7992), 0.0F, 1.0F))));
            Vec3d position12 = new Vec3d(value11.getCenter().x, value11.minY + value11.getLengthY() * this.field7976, value11.getCenter().z);
            boolean flag13 = value11.contract(value11.getLengthX() * field7993, value11.getLengthY() * field7994, value11.getLengthZ() * field7995).raycast(position6, position6.add(RecoveredType12.operation671(floatValue3_2, floatValue4).multiply(field7996))).isPresent();
            double doubleValue14 = position12.x - position6.x;
            double doubleValue16 = position12.z - position6.z;
            double doubleValue18 = Math.max(field7997, Math.hypot(doubleValue14, doubleValue16));
            float floatValue20 = MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(doubleValue16, doubleValue14)) - field7998 - floatValue3_2);
            float floatValue21 = (float) (-Math.toDegrees(Math.atan2(position12.y - position6.y, doubleValue18))) - floatValue4;
            boolean flag22 = this.field7979 && !flag13;
            float floatValue23 = flag22 ? 1.0F : (floatValue5 >= field7999 ? field8000 : (floatValue5 < field8001 ? this.field7977 : MathHelper.clampedMap(floatValue5, field8002, field8003, field8004, field8005)));
            float floatValue24 = flag22 ? field8006 : (!(floatValue5 < field8007) && !(floatValue5 >= field8008) ? (floatValue5 < field8010 ? field8011 : field8012) : field8009);
            float floatValue25 = flag22 ? field8013 : field8014;
            if (flag13 && !flag22) {
                floatValue23 *= field8015;
            }
            if (flag8) {
                floatValue23 *= field8016;
            }
            if (RecoveredType12.operation653(entity1)) {
                floatValue23 *= field8017;
            }
            float floatValue26 = 1.0F + MathHelper.sin(DELUXE_CLIENT.player.age * field8018 + floatValue2) * field8019 + RecoveredType51.operation1108(field8020, field8021);
            float floatValue27 = 1.0F + MathHelper.cos(DELUXE_CLIENT.player.age * field8022 + floatValue2) * field8023 + RecoveredType51.operation1108(field8024, field8025);
            this.field7974 = this.field7974 + (MathHelper.clamp(floatValue20 * floatValue23 * floatValue26, -floatValue25, floatValue25) / field8026 - this.field7974) * field8027;
            this.field7975 = this.field7975 + (MathHelper.clamp(floatValue21 * floatValue24 * floatValue27, -(flag22 ? field8028 : 2.0F), flag22 ? field8029 : 2.0F) / field8030 - this.field7975) * field8031;
            if (!flag8) {
                DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = floatValue3_2 + this.field7972.operation3998(this.field7974));
            }
            DELUXE_CLIENT.player.setPitch(MathHelper.clamp(floatValue4 + this.field7973.operation3998(this.field7975), field8032, field8033));
        }
    }

    @Override
    public void operation1506(LivingEntity entity1_2, boolean flag2, float floatValue3) {
        if (entity1_2 != null && DELUXE_CLIENT.player != null) {
            this.field7978 = DELUXE_CLIENT.player.age;
            this.field7979 = flag2 || RecoveredType338.operation3101(field7982);
            if (flag2 && RecoveredType12.operation659(entity1_2) < floatValue3) {
                this.field7976 = RecoveredType51.operation1108(field7983, field7984);
                this.field7977 = RecoveredType51.operation1108(field7985, field7986);
            }
            RecoveredType330.getInstance().operation3014(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()), new RecoveredType171(0.0F, 0.0F, field7987, field7988), RecoveredType330.NestedType623.Empty);
        }
    }

    public RecoveredType312() {
        this.field7976 = field7980;
        this.field7977 = field7981;
    }
}
