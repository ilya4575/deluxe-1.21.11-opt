package client.utils;

import client.modules.combat.AttackAura;
import client.modules.combat.MaceHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType217 implements RecoveredType80, MinecraftAccess {

    private final RecoveredType175 field14003 = new RecoveredType175();

    private final RecoveredType175 field14004 = new RecoveredType175();

    private float field14005;

    private float field14006;

    private float field14007;

    private float field14008;

    private float field14009;

    private float field14010;

    private int field14011;

    private int field14012;

    private int field14013;

    private int field14014;

    private boolean field14015;

    private boolean field14016;

    private static final float field14017 = 0.21F;

    private static final float field14018 = 0.05F;

    private static final float field14019 = 0.32F;

    private static final float field14020 = 60.0F;

    private static final float field14021 = 24.0F;

    private static final double field14022 = 0.4;

    private static final double field14023 = 0.4;

    private static final float field14024 = 90.0F;

    private static final float field14025 = 0.85F;

    private static final float field14026 = -1.2F;

    private static final float field14027 = 1.2F;

    private static final float field14028 = 0.08F;

    private static final float field14029 = (float) (Math.PI / 180.0);

    private static final float field14030 = (float) (Math.PI / 180.0);

    private static final double field14031 = 0.6;

    private static final float field14032 = 90.0F;

    private static final float field14033 = 1.45F;

    private static final double field14034 = 0.25;

    private static final double field14035 = 0.05;

    private static final double field14036 = 0.5;

    private static final double field14037 = 0.6;

    private static final double field14038 = 0.5;

    private static final double field14039 = 0.6;

    private static final float field14040 = 0.55F;

    private static final float field14041 = 1.3F;

    private static final float field14042 = 0.4F;

    private static final float field14043 = 3.99F;

    private static final float field14044 = 0.5F;

    private static final float field14045 = (float) Math.PI;

    private static final float field14046 = 1.25F;

    private static final float field14047 = 1.6F;

    private static final float field14048 = 0.55F;

    private static final float field14049 = 25.0F;

    private static final float field14050 = 90.0F;

    private static final float field14051 = 0.12F;

    private static final float field14052 = 0.75F;

    private static final float field14053 = 49.0F;

    private static final float field14054 = 38.0F;

    private static final float field14055 = 26.0F;

    private static final float field14056 = 10.0F;

    private static final float field14057 = 7.0F;

    private static final float field14058 = 1.28F;

    private static final float field14059 = 5.0F;

    private static final float field14060 = 60.0F;

    private static final float field14061 = 1.05F;

    private static final float field14062 = 0.62F;

    private static final float field14063 = 1.4F;

    private static final float field14064 = 0.9F;

    private static final float field14065 = 0.32F;

    private static final float field14066 = 0.8F;

    private static final float field14067 = 0.47F;

    private static final float field14068 = 0.08F;

    private static final float field14069 = -0.05F;

    private static final float field14070 = 0.05F;

    private static final float field14071 = 10.8F;

    private static final float field14072 = 12.0F;

    private static final float field14073 = 0.56F;

    private static final long field14074 = 180L;

    private static final long field14075 = 450L;

    private static final float field14076 = 0.9F;

    private static final float field14077 = 0.29F;

    private static final float field14078 = 0.1F;

    private static final float field14079 = -0.06F;

    private static final float field14080 = 0.06F;

    private static final float field14081 = 12.0F;

    private static final float field14082 = 0.56F;

    private static final long field14083 = 70L;

    private static final float field14084 = -90.0F;

    private static final float field14085 = 90.0F;

    private static final float field14086 = 2.5F;

    private static final double field14087 = 1.6;

    private static final double field14088 = 1.6;

    private static final float field14089 = 29.0F;

    private static final double field14090 = 2.0;

    private static final float field14091 = 30.0F;

    private static final float field14092 = 0.05F;

    private static final float field14093 = 0.21F;

    @Override
    public void operation1508(LivingEntity entity1, float floatValue2) {
        if (entity1 != null && DELUXE_CLIENT.player != null && RecoveredType330.getInstance().isField8863() && DELUXE_CLIENT.player.age - this.field14011 <= 1) {
            float floatValue3_2 = DELUXE_CLIENT.player.getYaw();
            float floatValue4 = DELUXE_CLIENT.player.getPitch();
            float floatValue5 = DELUXE_CLIENT.player.getAttackCooldownProgress(floatValue2);
            Vec3d position6 = DELUXE_CLIENT.player.getCameraPosVec(floatValue2);
            Box value7 = entity1.getBoundingBox().offset(entity1.getLerpedPos(floatValue2).subtract(entity1.getEntityPos()));
            Box value8 = value7.contract(value7.getLengthX() * field14022, 0.0, value7.getLengthZ() * field14023);
            boolean flag9 = position6.x > value7.minX && position6.x < value7.maxX && position6.z > value7.minZ && position6.z < value7.maxZ;
            float floatValue10 = (float) Math.toDegrees(Math.atan2(value7.getCenter().z - position6.z, value7.getCenter().x - position6.x)) - field14024;
            if (flag9) {
                this.field14008 = this.field14008 * field14025;
            } else if (this.field14016) {
                this.field14008 = this.field14008 + (MathHelper.clamp(MathHelper.wrapDegrees(floatValue10 - this.field14009), field14026, field14027) - this.field14008) * field14028;
            }
            this.field14016 = !flag9;
            this.field14009 = floatValue10;
            double doubleValue11 = Math.hypot(value7.getCenter().x - position6.x, value7.getCenter().z - position6.z);
            double doubleValue13 = position6.x - MathHelper.sin(floatValue3_2 * field14029) * doubleValue11;
            double doubleValue15 = position6.z + MathHelper.cos(floatValue3_2 * field14030) * doubleValue11;
            double doubleValue17 = MathHelper.clamp(doubleValue13, value8.minX, value8.maxX) - position6.x;
            double doubleValue19 = MathHelper.clamp(doubleValue15, value8.minZ, value8.maxZ) - position6.z;
            double doubleValue21 = Math.max(field14031, Math.hypot(doubleValue17, doubleValue19));
            float floatValue23 = MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(doubleValue19, doubleValue17)) - field14032 - floatValue3_2);
            float floatValue24 = !AttackAura.getInstance().operation2974() && (!MaceHelper.getInstance().isField16832() || DELUXE_CLIENT.player.isOnGround()) ? 1.0F : field14033;
            float floatValue25 = (float) (-Math.toDegrees(Math.atan2((floatValue24 > 1.0F ? value7.maxY - field14034 : value7.getCenter().y + this.field14007) - position6.y, floatValue24 > 1.0F ? Math.max(field14035, doubleValue11) : doubleValue21))) - floatValue4;
            float floatValue26 = (float) Math.toDegrees(Math.atan2(Math.max(value7.getLengthX(), value7.getLengthZ()) * field14036 + entity1.getTargetingMargin(), Math.max(field14037, doubleValue11)));
            float floatValue27 = (float) Math.toDegrees(Math.atan2(value7.getLengthY() * field14038, Math.max(field14039, doubleValue11)));
            float floatValue28 = Math.abs(MathHelper.wrapDegrees(floatValue10 - floatValue3_2));
            float floatValue29 = Math.abs(floatValue25);
            float floatValue30 = MathHelper.clampedMap((float) doubleValue11, field14040, field14041, 0.0F, 1.0F);
            boolean flag31 = flag9 || floatValue28 < floatValue26 && floatValue29 < floatValue27;
            boolean flag32 = this.field14015 && !flag31;
            boolean flag33 = !flag32 && (flag9 || floatValue28 < floatValue26 * field14042);
            if (this.field14012 != DELUXE_CLIENT.player.age) {
                this.field14012 = DELUXE_CLIENT.player.age;
                if (++this.field14013 >= this.field14014) {
                    this.field14013 = 0;
                    this.field14014 = (int) RecoveredType51.operation1108(1.0F, field14043);
                }
                this.field14010 = 1.0F + (MathHelper.sin((this.field14013 + field14044) / this.field14014 * field14045) * RecoveredType51.operation1108(field14046, field14047) - 1.0F) * field14048;
            }
            float floatValue34 = Math.abs(floatValue23);
            float floatValue35 = this.operation4433(floatValue5);
            float floatValue36 = MathHelper.clampedMap(floatValue34, field14049, field14050, field14051, field14052);
            float floatValue37 = (flag32 ? field14053 : field14054) * floatValue24;
            float floatValue38 = floatValue24 > 1.0F ? field14055 : (flag32 ? field14056 : field14057);
            float floatValue39 = (flag32 ? field14058 : MathHelper.clampedMap(floatValue34, field14059, field14060, field14061, field14062) * Math.max(floatValue35, floatValue36)) * floatValue24;
            float floatValue40 = floatValue24 > 1.0F ? field14063 : (flag32 ? field14064 : field14065 * floatValue35);
            if (flag33) {
                this.field14005 = this.field14005 * field14066;
            } else {
                float floatValue41 = 1.0F + MathHelper.sin(DELUXE_CLIENT.player.age * field14067 + floatValue2) * field14068 + RecoveredType51.operation1108(field14069, field14070);
                this.field14005 = this.field14005 + (MathHelper.clamp(floatValue23 * floatValue39 * floatValue41 + this.field14008 * field14071 * floatValue30, -floatValue37, floatValue37) / field14072 - this.field14005) * field14073;
                if (RecoveredType338.operation3101(-RecoveredType51.operation1100(field14074, field14075))) {
                    DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = floatValue3_2 + this.field14003.operation3998(this.field14005 * (flag32 ? Math.max(field14076, this.field14010) : this.field14010)));
                }
            }
            float floatValue42 = 1.0F + MathHelper.cos(DELUXE_CLIENT.player.age * field14077 + floatValue2) * field14078 + RecoveredType51.operation1108(field14079, field14080);
            this.field14006 = this.field14006 + (MathHelper.clamp(floatValue25 * floatValue40 * floatValue42, -floatValue38, floatValue38) / field14081 - this.field14006) * field14082;
            if (floatValue24 > 1.0F || RecoveredType338.operation3101(field14083)) {
                DELUXE_CLIENT.player.setPitch(MathHelper.clamp(floatValue4 + this.field14004.operation3998(this.field14006), field14084, field14085));
            }
        }
    }

    public RecoveredType217() {
        this.field14007 = field14017;
        this.field14010 = 1.0F;
        this.field14012 = -1;
        this.field14014 = 2;
    }

    @Override
    public void operation1506(LivingEntity entity1_2, boolean flag2, float floatValue3) {
        if (entity1_2 != null && DELUXE_CLIENT.player != null) {
            this.field14011 = DELUXE_CLIENT.player.age;
            this.field14015 = flag2;
            if (flag2 && RecoveredType12.operation659(entity1_2) < floatValue3) {
                this.field14007 = RecoveredType51.operation1108(field14018, field14019);
            }
            RecoveredType330.getInstance().operation3014(new RecoveredType230(DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getPitch()), new RecoveredType171(0.0F, 0.0F, field14020, field14021), RecoveredType330.NestedType623.Empty);
        }
    }

    private float operation4433(float floatValue1) {
        float floatValue2_2 = Math.min(1.0F, floatValue1 + field14086 / DELUXE_CLIENT.player.getAttackCooldownProgressPerTick());
        double doubleValue3 = DELUXE_CLIENT.player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
        if (doubleValue3 > field14087) {
            floatValue2_2 *= (float) (field14088 / doubleValue3);
        }
        return MathHelper.clamp((1.0F + field14089 * (float) (doubleValue3 < field14090 ? RecoveredType189.field12324.operation4309(floatValue2_2) : RecoveredType189.field12308.operation4309(floatValue2_2))) / field14091, field14092, 1.0F);
    }

    @Override
    public void operation1505() {
        this.field14005 = this.field14006 = this.field14008 = 0.0F;
        this.field14010 = 1.0F;
        this.field14012 = -1;
        this.field14013 = 0;
        this.field14014 = 2;
        this.field14007 = field14093;
        this.field14015 = this.field14016 = false;
        this.field14003.operation3999();
        this.field14004.operation3999();
    }
}
