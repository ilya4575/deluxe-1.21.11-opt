package client.utils;

import client.mixins.MinecraftClientMixin7;
import java.security.SecureRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;

public final class RecoveredType106 implements RecoveredType80, MinecraftAccess, RecoveredType81 {

    private boolean field3973;

    private int field3974;

    private int field3975;

    private int field3976;

    private int field3977;

    private int field3978;

    private float field3979;

    private float field3980;

    private SecureRandom field3981 = new SecureRandom();

    private static final float field3982 = 5.0F;

    private static final double field3983 = 0.4;

    private static final double field3984 = 3.0;

    private static final double field3985 = 0.95;

    private static final double field3986 = 1.4;

    private static final double field3987 = 2.0;

    private static final double field3988 = 0.5;

    private static final double field3989 = 0.7;

    private static final double field3990 = 0.5;

    private static final double field3991 = 0.78;

    private static final double field3992 = 3.1;

    private static final double field3993 = 1.5;

    private static final float field3994 = 0.1F;

    private static final float field3995 = 0.4F;

    private static final long field3996 = -150L;

    private static final double field3997 = 0.16477328182606651;

    private static final long field3998 = -150L;

    private static final double field3999 = 0.16477328182606651;

    private static final float field4000 = -0.05F;

    private static final float field4001 = 0.05F;

    private static final float field4002 = -0.05F;

    private static final float field4003 = 0.05F;

    private static final float field4004 = -90.0F;

    private static final float field4005 = 90.0F;

    private static final long field4006 = -150L;

    private static final double field4007 = 0.16477328182606651;

    private static final double field4008 = 0.9;

    private static final double field4009 = 0.2;

    private static final float field4010 = 0.22F;

    private static final float field4011 = 0.3F;

    private static final float field4012 = 0.22F;

    private static final float field4013 = 0.3F;

    private static final float field4014 = -90.0F;

    private static final float field4015 = 90.0F;

    private static final float field4016 = 0.1F;

    private static final float field4017 = 0.45F;

    private static final double field4018 = 0.31;

    private static final double field4019 = 0.5;

    private static final double field4020 = 0.73;

    private static final double field4021 = 1.1;

    private static final double field4022 = 0.3;

    private static final double field4023 = 1.7;

    private static final double field4024 = 2.6;

    private static final double field4025 = 0.2;

    private static final double field4026 = 3.0;

    private static final float field4027 = 0.1F;

    private static final float field4028 = 0.45F;

    private static final double field4029 = 0.31;

    private static final double field4030 = 0.5;

    private static final double field4031 = 0.73;

    private static final double field4032 = 1.1;

    private static final double field4033 = 0.3;

    private static final double field4034 = 1.7;

    private static final double field4035 = 2.6;

    private static final double field4036 = 0.2;

    private static final double field4037 = 3.0;

    private static final float field4038 = -90.0F;

    private static final float field4039 = 90.0F;

    private static final float field4040 = 0.5F;

    private static final float field4041 = 0.22F;

    private static final float field4042 = 0.3F;

    private static final float field4043 = 0.5F;

    private static final float field4044 = 0.22F;

    private static final float field4045 = 0.3F;

    private static final float field4046 = -90.0F;

    private static final float field4047 = 90.0F;

    @Override
    public void operation1505() {
        this.field3981 = new SecureRandom();
    }

    @Override
    public boolean operation1504(LivingEntity entity1, float floatValue2) {
        if (!this.field3973 || entity1 == null || DELUXE_CLIENT.player == null || DELUXE_CLIENT.currentScreen != null || DELUXE_CLIENT.player.isUsingItem() || DELUXE_CLIENT.crosshairTarget == null || DELUXE_CLIENT.crosshairTarget.getType() != Type.MISS) {
            return false;
        } else if (RecoveredType338.operation3110() && !(RecoveredType12.operation659(entity1) >= floatValue2) && !RecoveredType338.operation3111(entity1, floatValue2)) {
            ((MinecraftClientMixin7) DELUXE_CLIENT).invokeStartAttack();
            ChatUtils.operation2021("&cGhostHit&r по " + entity1.getName().getString());
            this.field3973 = false;
            return true;
        } else {
            return false;
        }
    }

    public void operation1615() {
        if (!this.field3973 && this.field3974++ != 1 && this.field3974 % 470 == 0) {
            this.field3973 = true;
            this.field3974 = 0;
        }
    }

    @Override
    public void operation1508(LivingEntity entity1_2, float floatValue2_2) {
        if (entity1_2 != null && DELUXE_CLIENT.player != null && RecoveredType330.getInstance().isField8863() && DELUXE_CLIENT.player.age - this.field3975 <= 1) {
            DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = RecoveredType66.operation3188(DELUXE_CLIENT.player.getYaw() + MathHelper.wrapDegrees(this.field3979 - DELUXE_CLIENT.player.getYaw()) * this.field3981.nextFloat(field4010, field4011)));
            DELUXE_CLIENT.player.setPitch(MathHelper.clamp(RecoveredType66.operation3188(DELUXE_CLIENT.player.getPitch() + (this.field3980 - DELUXE_CLIENT.player.getPitch()) * this.field3981.nextFloat(field4012, field4013)), field4014, field4015));
        }
    }

    @Override
    public void operation1616(RecoveredType230 value1) {
        if (this.field3978 != DELUXE_CLIENT.player.age) {
            this.field3978 = DELUXE_CLIENT.player.age;
            this.field3979 = DELUXE_CLIENT.player.getYaw() + MathHelper.wrapDegrees(value1.getField15265() - DELUXE_CLIENT.player.getYaw()) * (DELUXE_CLIENT.player.age - this.field3975 > 9 ? 1.0F : this.field3981.nextFloat(field4016, field4017)) + (DELUXE_CLIENT.player.age - this.field3975 > 9 ? 0.0F : (float) ((Math.sin(DELUXE_CLIENT.player.age * field4018) * field4019 + Math.sin(DELUXE_CLIENT.player.age * field4020 + field4021) * field4022 + Math.sin(DELUXE_CLIENT.player.age * field4023 + field4024) * field4025) * field4026));
            this.field3980 = MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + (value1.getField15266() - DELUXE_CLIENT.player.getPitch()) * (DELUXE_CLIENT.player.age - this.field3975 > 9 ? 1.0F : this.field3981.nextFloat(field4027, field4028)) + (DELUXE_CLIENT.player.age - this.field3975 > 9 ? 0.0F : (float) ((Math.sin(DELUXE_CLIENT.player.age * field4029) * field4030 + Math.sin(DELUXE_CLIENT.player.age * field4031 + field4032) * field4033 + Math.sin(DELUXE_CLIENT.player.age * field4034 + field4035) * field4036) * field4037)), field4038, field4039);
        }
        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = Math.abs(MathHelper.wrapDegrees(this.field3979 - DELUXE_CLIENT.player.getYaw())) < field4040 ? this.field3979 : RecoveredType66.operation3188(DELUXE_CLIENT.player.getYaw() + MathHelper.wrapDegrees(this.field3979 - DELUXE_CLIENT.player.getYaw()) * this.field3981.nextFloat(field4041, field4042)));
        DELUXE_CLIENT.player.setPitch(Math.abs(this.field3980 - DELUXE_CLIENT.player.getPitch()) < field4043 ? this.field3980 : MathHelper.clamp(RecoveredType66.operation3188(DELUXE_CLIENT.player.getPitch() + (this.field3980 - DELUXE_CLIENT.player.getPitch()) * this.field3981.nextFloat(field4044, field4045)), field4046, field4047));
    }

    @Override
    public void operation1506(LivingEntity entity1_3, boolean flag2, float floatValue3) {
        if (entity1_3 != null && DELUXE_CLIENT.player != null) {
            if (RecoveredType305.operation2807(entity1_3.getBoundingBox())) {
                this.field3975 = DELUXE_CLIENT.player.age;
                RecoveredType330.getInstance().operation3033(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()), new RecoveredType171(0.0F, 0.0F, field3982, 2.0F), this);
                float floatValue4 = (float) (Math.sin(DELUXE_CLIENT.player.age * field3983) * field3984 + Math.sin(DELUXE_CLIENT.player.age * field3985 + field3986) * field3987);
                float floatValue5 = (float) (Math.cos(DELUXE_CLIENT.player.age * field3988 + field3989) * field3990 + Math.cos(DELUXE_CLIENT.player.age * field3991 + field3992) * field3993);
                float floatValue6 = DELUXE_CLIENT.player.getYaw() + MathHelper.wrapDegrees(RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[0] + floatValue4 - DELUXE_CLIENT.player.getYaw()) * this.field3981.nextFloat(field3994, field3995);
                if (DELUXE_CLIENT.player.age - this.field3977 <= 4 && this.field3976 % 2 == 0) {
                    floatValue6 = DELUXE_CLIENT.player.getYaw();
                }
                if ((flag2 || RecoveredType338.operation3101(field3996) && !DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().y <= field3997) && RecoveredType12.operation659(entity1_3) < floatValue3 + 1.0F && Math.hypot(MathHelper.wrapDegrees(RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[0] - RecoveredType230.operation4555()), RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[1] - RecoveredType230.operation4553()) < ((Integer) DELUXE_CLIENT.options.getFov().getValue()).intValue() / 2.0F && !this.field3973 && !RecoveredType12.operation660(entity1_3, floatValue3, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch())) {
                    floatValue6 = DELUXE_CLIENT.player.getYaw() + MathHelper.wrapDegrees(RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[0] - DELUXE_CLIENT.player.getYaw());
                }
                if ((flag2 || RecoveredType338.operation3101(field3998) && !DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().y <= field3999) && RecoveredType12.operation659(entity1_3) < floatValue3 + 1.0F && Math.hypot(MathHelper.wrapDegrees(RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[0] - RecoveredType230.operation4555()), RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[1] - RecoveredType230.operation4553()) < ((Integer) DELUXE_CLIENT.options.getFov().getValue()).intValue() / 2.0F && !this.field3973) {
                    floatValue4 = MathHelper.clamp(floatValue4, field4000, field4001);
                    floatValue5 = MathHelper.clamp(floatValue5, field4002, field4003);
                }
                this.field3979 = floatValue6 + floatValue4;
                this.field3980 = MathHelper.clamp((RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8856() : DELUXE_CLIENT.player.getPitch()) + floatValue5, field4004, field4005);
                if ((flag2 || RecoveredType338.operation3101(field4006) && !DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().y <= field4007) && RecoveredType12.operation659(entity1_3) < floatValue3 + 1.0F && Math.hypot(MathHelper.wrapDegrees(RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[0] - RecoveredType230.operation4555()), RecoveredType12.operation670(entity1_3.getBoundingBox().getCenter(), DELUXE_CLIENT.player.getEyePos())[1] - RecoveredType230.operation4553()) < ((Integer) DELUXE_CLIENT.options.getFov().getValue()).intValue() / 2.0F && !this.field3973) {
                    this.field3980 = MathHelper.clamp(this.field3980, RecoveredType12.operation663(entity1_3.getBoundingBox().getCenter().x, entity1_3.getBoundingBox().minY + entity1_3.getBoundingBox().getLengthY() * field4008, entity1_3.getBoundingBox().getCenter().z, DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getEyeY(), DELUXE_CLIENT.player.getZ())[1], RecoveredType12.operation663(entity1_3.getBoundingBox().getCenter().x, entity1_3.getBoundingBox().minY + entity1_3.getBoundingBox().getLengthY() * field4009, entity1_3.getBoundingBox().getCenter().z, DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getEyeY(), DELUXE_CLIENT.player.getZ())[1]);
                }
            }
        }
    }

    @Override
    public void operation1507() {
        this.field3976++;
        this.field3977 = DELUXE_CLIENT.player.age;
    }
}
