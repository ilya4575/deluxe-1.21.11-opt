package client.utils;

import client.modules.combat.AttackAura;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType89 implements MinecraftAccess {

    private float field3840;

    private float field3841;

    private float field3842;

    private float field3843;

    private float field3844;

    private float field3845;

    private float field3846;

    private long field3847;

    private long field3848;

    private long field3849;

    private static final float field3850 = 25.0F;

    private static final float field3851 = 50.0F;

    private static final float field3852 = 248.0F;

    private static final float field3853 = 360.0F;

    private static final float field3854 = 34.0F;

    private static final float field3855 = 54.0F;

    private static final float field3856 = 8.0F;

    private static final float field3857 = 16.0F;

    private static final float field3858 = 0.04F;

    private static final float field3859 = 0.12F;

    private static final float field3860 = -1.0F;

    private static final double field3861 = 0.1;

    private static final double field3862 = 0.1;

    private static final double field3863 = -90.0;

    private static final double field3864 = 90.0;

    private static final float field3865 = 1.9F;

    private static final float field3866 = 2.3F;

    private static final float field3867 = 0.43F;

    private static final float field3868 = 0.75F;

    private static final float field3869 = 0.13F;

    private static final float field3870 = 0.25F;

    private static final float field3871 = 160.0F;

    private static final float field3872 = 0.78F;

    private static final float field3873 = 1.25F;

    private static final float field3874 = 3.6F;

    private static final float field3875 = 4.0F;

    private static final float field3876 = 3.0F;

    private static final float field3877 = 0.001F;

    private static final float field3878 = 1.25F;

    private static final float field3879 = 1.2F;

    private static final float field3880 = 1.2F;

    private static final float field3881 = 0.001F;

    private static final float field3882 = 0.68F;

    private static final float field3883 = 0.68F;

    private static final float field3884 = 0.5F;

    private static final float field3885 = 0.9F;

    private static final float field3886 = 3.9F;

    private static final float field3887 = 0.9F;

    private static final float field3888 = 1.6F;

    private static final float field3889 = 3.9F;

    private static final float field3890 = 25.0F;

    private static final float field3891 = 25.0F;

    public void operation1573() {
        this.field3840 = 0.0F;
        this.field3841 = this.field3842 = 0.0F;
        this.field3847 = this.field3848 = 0L;
        this.field3849 = 0L;
    }

    public void operation1574(LivingEntity entity1, boolean flag2, float floatValue3) {
        if (entity1 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            AttackAura value4 = AttackAura.getInstance();
            long timestamp5 = System.currentTimeMillis();
            if (this.field3849 == 0L) {
                this.field3849 = timestamp5;
            }
            if (timestamp5 - this.field3847 > this.field3848) {
                this.field3847 = timestamp5;
                this.field3848 = (long) RecoveredType51.operation1108(field3850, field3851);
                this.field3843 = RecoveredType51.operation1108(field3852, field3853);
                this.field3844 = RecoveredType51.operation1108(field3854, field3855);
                this.field3845 = RecoveredType51.operation1108(field3856, field3857);
                this.field3846 = RecoveredType51.operation1108(field3858, field3859) * (ThreadLocalRandom.current().nextBoolean() ? 1.0F : field3860);
            }
            Vec3d position7 = DELUXE_CLIENT.player.getCameraPosVec(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false));
            Vec3d position8 = entity1.getEntityPos().add(0.0, Math.max(field3861, entity1.getHeight() - field3862), 0.0).subtract(position7).normalize();
            float floatValue9 = (float) Math.toDegrees(Math.atan2(-position8.x, position8.z));
            float floatValue10 = (float) MathHelper.clamp(-Math.toDegrees(Math.atan2(position8.y, Math.hypot(position8.x, position8.z))), field3863, field3864);
            boolean flag11 = false;
            if (flag2 && RecoveredType12.operation659(entity1) < floatValue3) {
                this.field3840 = value4.operation3004(field3865, field3866);
            }
            if (this.field3840 > value4.operation3004(field3867, field3868)) {
                flag11 = true;
                this.field3840 = value4.operation3004(field3869, field3870);
            }
            float floatValue12 = MathHelper.wrapDegrees(floatValue9 - DELUXE_CLIENT.player.getYaw());
            float floatValue13 = floatValue10 - DELUXE_CLIENT.player.getPitch();
            float floatValue14 = (float) Math.hypot(floatValue12, floatValue13);
            float floatValue15 = this.field3843 * (float) RecoveredType189.field12299.operation4309(RecoveredType51.operation1090(floatValue14 / this.field3844)) * MathHelper.lerp(MathHelper.clamp((float) (timestamp5 - this.field3849) / field3871, 0.0F, 1.0F), field3872, 1.0F) * (flag11 ? field3873 : 1.0F) * field3874;
            float floatValue16 = this.field3845 * (flag11 ? field3875 : 1.0F) * field3876;
            this.field3841 = this.field3841 + MathHelper.clamp(floatValue15 * (floatValue14 < field3877 ? 0.0F : floatValue12 / floatValue14) * field3878 / (RecoveredType12.operation653(entity1) ? 2.0F : 1.0F) - this.field3841, -floatValue16 * field3879, floatValue16 * field3880);
            this.field3842 = this.field3842 + MathHelper.clamp(floatValue15 * (floatValue14 < field3881 ? 0.0F : floatValue13 / floatValue14) + this.field3841 * this.field3846 - this.field3842, -floatValue16 * field3882, floatValue16 * field3883);
            this.field3841 = MathHelper.clamp(this.field3841, -Math.abs(floatValue12), Math.abs(floatValue12));
            this.field3842 = MathHelper.clamp(this.field3842, -Math.abs(floatValue13) - Math.abs(this.field3841 * this.field3846), Math.abs(floatValue13) + Math.abs(this.field3841 * this.field3846));
            RecoveredType330.getInstance().operation3014(new RecoveredType230(floatValue9, floatValue10), new RecoveredType171(Math.min(Math.abs(this.field3841), RecoveredType12.operation651(new RecoveredType230(floatValue9, floatValue10), field3884, field3885)) * field3886, Math.min(Math.abs(this.field3842), RecoveredType12.operation669(new RecoveredType230(floatValue9, floatValue10), field3887, field3888)) * field3889, field3890, field3891), RecoveredType330.NestedType623.Empty);
        }
    }
}
