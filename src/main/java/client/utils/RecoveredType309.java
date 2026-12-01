package client.utils;

import client.modules.combat.AttackAura;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType309 implements MinecraftAccess {

    private float field7806;

    private float field7807;

    private float field7808;

    private long field7809;

    private long field7810;

    private float field7811;

    private float field7812;

    private float field7813;

    private float field7814;

    private float field7815;

    private float field7816;

    private float field7817;

    private float field7818;

    private float field7819;

    private long field7820;

    private long field7821;

    private long field7822;

    private long field7823;

    private float field7824;

    private float field7825;

    private float field7826;

    private float field7827;

    private static final float field7828 = 0.66F;

    private static final float field7829 = 0.92F;

    private static final float field7830 = 25.0F;

    private static final float field7831 = 50.0F;

    private static final float field7832 = 142.0F;

    private static final float field7833 = 200.0F;

    private static final float field7834 = 34.0F;

    private static final float field7835 = 54.0F;

    private static final float field7836 = 7.0F;

    private static final float field7837 = 14.0F;

    private static final float field7838 = 0.04F;

    private static final float field7839 = 0.12F;

    private static final float field7840 = -1.0F;

    private static final float field7841 = 0.4F;

    private static final float field7842 = 0.9F;

    private static final String field7843 = "Неполноценные";

    private static final double field7844 = -90.0;

    private static final double field7845 = 90.0;

    private static final float field7846 = 1.9F;

    private static final float field7847 = 2.3F;

    private static final float field7848 = 0.74F;

    private static final float field7849 = 0.95F;

    private static final float field7850 = -0.12F;

    private static final float field7851 = 0.12F;

    private static final float field7852 = -0.12F;

    private static final float field7853 = 0.12F;

    private static final float field7854 = 0.43F;

    private static final float field7855 = 0.75F;

    private static final float field7856 = 0.13F;

    private static final float field7857 = 0.25F;

    private static final float field7858 = 4.0F;

    private static final float field7859 = 220.0F;

    private static final float field7860 = 0.78F;

    private static final float field7861 = 0.35F;

    private static final float field7862 = 1.25F;

    private static final float field7863 = 3.2F;

    private static final float field7864 = 0.2F;

    private static final float field7865 = 0.4F;

    private static final float field7866 = 0.5F;

    private static final float field7867 = 4.0F;

    private static final float field7868 = 2.6F;

    private static final float field7869 = 0.001F;

    private static final float field7870 = 1.25F;

    private static final float field7871 = 0.6F;

    private static final float field7872 = 1.2F;

    private static final float field7873 = 0.6F;

    private static final float field7874 = 1.2F;

    private static final float field7875 = 0.001F;

    private static final float field7876 = 0.68F;

    private static final float field7877 = 0.68F;

    private static final float field7878 = 0.6F;

    private static final float field7879 = 1.5F;

    private static final float field7880 = 3.4F;

    private static final float field7881 = 2.5F;

    private static final float field7882 = 1.8F;

    private static final float field7883 = 4.0F;

    private static final float field7884 = 3.4F;

    private static final float field7885 = 25.0F;

    private static final float field7886 = 25.0F;

    private static final double field7887 = 0.1;

    private static final double field7888 = 0.1;

    private static final double field7889 = 0.1;

    private static final float field7890 = 50.0F;

    private static final double field7891 = 1.5;

    private static final float field7892 = 0.1F;

    private static final float field7893 = 0.62F;

    private static final float field7894 = 0.25F;

    private static final float field7895 = 0.5F;

    private static final float field7896 = 0.3F;

    private static final float field7897 = 0.6F;

    public void operation2788() {
        this.field7806 = 0.0F;
        this.field7807 = this.field7808 = 0.0F;
        this.field7809 = this.field7810 = 0L;
        this.field7811 = this.field7812 = 0.0F;
        this.field7813 = this.field7814 = 0.0F;
        this.field7820 = this.field7821 = 0L;
        this.field7822 = 0L;
        this.field7823 = 0L;
        this.field7824 = 0.0F;
        this.field7825 = 0.0F;
        this.field7826 = this.field7827 = 0.0F;
    }

    public void operation2789(LivingEntity entity1, boolean flag2, float floatValue3) {
        if (entity1 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            AttackAura value4 = AttackAura.getInstance();
            long timestamp5 = System.currentTimeMillis();
            boolean flag7 = DELUXE_CLIENT.player.getMainHandStack().isOf(Items.MACE) && !DELUXE_CLIENT.player.isOnGround();
            if (this.field7822 == 0L) {
                this.field7822 = timestamp5;
            }
            if (this.field7825 == 0.0F) {
                this.field7825 = RecoveredType51.operation1108(field7828, field7829);
                this.operation2790();
            }
            if (timestamp5 - this.field7820 > this.field7821) {
                this.field7820 = timestamp5;
                this.field7821 = (long) RecoveredType51.operation1108(field7830, field7831);
                this.field7815 = RecoveredType51.operation1108(field7832, field7833);
                this.field7816 = RecoveredType51.operation1108(field7834, field7835);
                this.field7817 = RecoveredType51.operation1108(field7836, field7837);
                this.field7818 = RecoveredType51.operation1108(field7838, field7839) * (ThreadLocalRandom.current().nextBoolean() ? 1.0F : field7840);
                this.field7819 = RecoveredType51.operation1108(field7841, field7842);
            }
            Vec3d position8 = DELUXE_CLIENT.player.getCameraPosVec(DELUXE_CLIENT.getRenderTickCounter().getTickProgress(false));
            boolean flag9 = AttackAura.getInstance().field8666.operation5067(field7843) && !RecoveredType12.operation655(position8, entity1.getBoundingBox().getCenter()) && RecoveredType12.operation667(position8, entity1.getBoundingBox().getCenter());
            Vec3d position10 = this.operation2791(entity1, flag7 ? 1.0 : this.field7825, !flag7 && !flag9 ? this.field7826 : 0.0, 0.0, !flag7 && !flag9 ? this.field7827 : 0.0).subtract(position8).normalize();
            float floatValue11 = (float) Math.toDegrees(Math.atan2(-position10.x, position10.z));
            float floatValue12 = (float) MathHelper.clamp(-Math.toDegrees(Math.atan2(position10.y, Math.hypot(position10.x, position10.z))), field7844, field7845);
            float floatValue13 = DELUXE_CLIENT.player.getYaw();
            float floatValue14 = DELUXE_CLIENT.player.getPitch();
            boolean flag15 = false;
            if (flag2 && RecoveredType12.operation659(entity1) < floatValue3) {
                this.field7806 = value4.operation3004(field7846, field7847);
                this.field7809 = timestamp5;
                this.operation2790();
                this.field7825 = RecoveredType51.operation1108(field7848, field7849);
                this.field7826 = RecoveredType51.operation1108(field7850, field7851);
                this.field7827 = RecoveredType51.operation1108(field7852, field7853);
            }
            if (this.field7806 > value4.operation3004(field7854, field7855)) {
                flag15 = true;
                this.field7806 = value4.operation3004(field7856, field7857);
            }
            if (flag15) {
                this.field7807 = floatValue11;
                this.field7808 = floatValue12;
            } else if (timestamp5 - this.field7809 < this.field7810) {
                floatValue11 = this.field7807;
                floatValue12 = this.field7808;
            }
            if (RecoveredType12.operation662(DELUXE_CLIENT.player.getEyePos(), new RecoveredType230(floatValue13, floatValue14).operation4552(), entity1.getBoundingBox(), floatValue3 + 1.0)) {
                if (this.field7823 == 0L) {
                    this.field7823 = timestamp5;
                }
            } else {
                this.field7823 = 0L;
            }
            float floatValue16 = MathHelper.clamp(((float) (this.field7823 == 0L ? 0L : timestamp5 - this.field7823) - this.field7811) / this.field7812, 0.0F, 1.0F);
            if (floatValue16 >= this.field7824) {
                this.field7824 = floatValue16;
            } else {
                this.field7824 = this.field7824 + (floatValue16 - this.field7824) * field7858;
            }
            float floatValue17 = MathHelper.wrapDegrees(floatValue11 - floatValue13);
            float floatValue18 = floatValue12 - floatValue14;
            float floatValue19 = (float) Math.hypot(floatValue17, floatValue18);
            float floatValue20 = this.field7815 * (float) RecoveredType189.field12299.operation4309(RecoveredType51.operation1090(floatValue19 / this.field7816)) * MathHelper.lerp(MathHelper.clamp((float) (timestamp5 - this.field7822) / field7859, 0.0F, 1.0F), field7860, 1.0F) * (1.0F - RecoveredType51.operation1090(this.field7824) * (flag7 ? field7861 : 1.0F)) * (flag15 ? field7862 : 1.0F) * (flag7 ? field7863 : 1.0F) * (DELUXE_CLIENT.player.handSwingTicks > value4.operation3004(field7864, field7865) && !flag7 ? field7866 : 1.0F);
            float floatValue21 = this.field7817 * (flag15 ? field7867 : 1.0F) * (flag7 ? field7868 : 1.0F);
            this.field7813 = this.field7813 + MathHelper.clamp(floatValue20 * (floatValue19 < field7869 ? 0.0F : floatValue17 / floatValue19) * field7870 / (RecoveredType12.operation653(entity1) ? 2.0F : 1.0F) - this.field7813, -floatValue21 * (flag7 ? field7871 : field7872), floatValue21 * (flag7 ? field7873 : field7874));
            this.field7814 = this.field7814 + MathHelper.clamp(floatValue20 * (floatValue19 < field7875 ? 0.0F : floatValue18 / floatValue19) + this.field7813 * this.field7818 - this.field7814, -floatValue21 * field7876, floatValue21 * field7877);
            this.field7813 = MathHelper.clamp(this.field7813, -Math.abs(floatValue17), Math.abs(floatValue17));
            this.field7814 = MathHelper.clamp(this.field7814, -Math.abs(floatValue18) - Math.abs(this.field7813 * this.field7818), Math.abs(floatValue18) + Math.abs(this.field7813 * this.field7818));
            if (floatValue19 < this.field7819) {
                this.field7813 = this.field7814 = 0.0F;
            }
            RecoveredType330.getInstance().operation3014(new RecoveredType230(floatValue11, floatValue12), new RecoveredType171(Math.min(Math.abs(this.field7813), RecoveredType12.operation651(new RecoveredType230(floatValue11, floatValue12), flag7 ? field7878 : 1.0F, flag7 ? 1.0F : field7879)) * (flag7 ? field7880 : 1.0F), Math.min(Math.abs(this.field7814), RecoveredType12.operation669(new RecoveredType230(floatValue11, floatValue12), flag7 ? 1.0F : field7881, flag7 ? field7882 : field7883)) * (flag7 ? field7884 : 1.0F), field7885, field7886), RecoveredType330.NestedType623.Empty);
        }
    }

    private void operation2790() {
        float floatValue1 = DELUXE_CLIENT.player.getAttackCooldownProgressPerTick() * field7890;
        this.field7810 = (long) (floatValue1 * MathHelper.lerp((float) Math.pow(RecoveredType51.operation1108(0.0F, 1.0F), field7891), field7892, field7893));
        this.field7811 = floatValue1 * RecoveredType51.operation1108(field7894, field7895);
        this.field7812 = floatValue1 * RecoveredType51.operation1108(field7896, field7897);
    }

    private Vec3d operation2791(LivingEntity entity1_2, double doubleValue2, double doubleValue4, double doubleValue6, double doubleValue8) {
        return entity1_2.getEntityPos().add(doubleValue4, MathHelper.clamp(entity1_2.getHeight() * doubleValue2 + doubleValue6, field7887, Math.max(field7888, entity1_2.getHeight() - field7889)), doubleValue8);
    }
}
