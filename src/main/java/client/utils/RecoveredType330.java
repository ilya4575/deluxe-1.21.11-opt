package client.utils;

import client.events.EventBus;
import client.events.RecoveredType162;
import client.events.RecoveredType290;
import client.events.RecoveredType339;
import lombok.Generated;
import net.minecraft.util.math.MathHelper;

public final class RecoveredType330 implements MinecraftAccess {

    private static RecoveredType330 field8852;

    private float field8853;

    private float field8854;

    private float field8855;

    private float field8856;

    private float field8857;

    private float field8858;

    private float field8859;

    private float field8860;

    private RecoveredType230 field8861;

    private RecoveredType171 field8862;

    private boolean field8863;

    private long field8864;

    private long field8865;

    private long field8866;

    private long field8867;

    private final RecoveredType98 field8868;

    private RecoveredType330.NestedType623 field8869;

    private RecoveredType81 field8870;

    private final EventListener<RecoveredType290> field8871;

    private final EventListener<RecoveredType339> field8872;

    private static final long field8873 = -1L;

    private static final float field8874 = 15.0F;

    private static final float field8875 = 15.0F;

    private static final long field8876 = -1L;

    private static final long field8877 = -1L;

    private static final float field8878 = 0.15F;

    private static final float field8879 = 0.15F;

    private static final float field8880 = -90.0F;

    private static final float field8881 = 90.0F;

    private static final float field8882 = 0.15F;

    private static final float field8883 = 0.15F;

    private static final float field8884 = Float.MAX_VALUE;

    private static final float field8885 = -1.0F;

    private static final float field8886 = -1.0F;

    private static final float field8887 = Float.MAX_VALUE;

    private static final float field8888 = -1.0F;

    private static final float field8889 = -1.0F;

    private static final float field8890 = -90.0F;

    private static final float field8891 = 90.0F;

    private static final float field8892 = 0.4F;

    private static final float field8893 = 0.4F;

    private static final long field8894 = -1L;

    private static final float field8895 = 35.0F;

    private static final float field8896 = 45.0F;

    private static final float field8897 = -0.4F;

    private static final float field8898 = 0.4F;

    private static final float field8899 = -0.2F;

    private static final float field8900 = 0.2F;

    private static final float field8901 = 0.85F;

    private static final float field8902 = 0.85F;

    private static final float field8903 = -90.0F;

    private static final float field8904 = 90.0F;

    private static final float field8905 = -90.0F;

    private static final float field8906 = 90.0F;

    public void operation3013(RecoveredType230 value1, RecoveredType171 value2) {
        this.operation3019(value1, value2, 0L);
    }

    public void operation3014(RecoveredType230 value1_2, RecoveredType171 value2_2, RecoveredType330.NestedType623 value3) {
        this.operation3031(value1_2, value2_2, 0L, value3);
    }

    @Generated
    public float getField8853() {
        return this.field8853;
    }

    public boolean operation3017(double doubleValue1, double doubleValue3) {
        if (!this.field8863) {
            return false;
        } else {
            this.field8855 = this.field8855 + (float) doubleValue1 * field8878;
            this.field8856 = MathHelper.clamp(this.field8856 + (float) doubleValue3 * field8879, field8880, field8881);
            this.field8859 = this.field8859 + Math.abs((float) doubleValue1 * field8882);
            this.field8860 = this.field8860 + Math.abs((float) doubleValue3 * field8883);
            return true;
        }
    }

    public static RecoveredType330 getInstance() {
        if (field8852 == null) {
            field8852 = new RecoveredType330();
            EventBus.getInstance().subscribe(field8852);
        }
        return field8852;
    }

    public void operation3019(RecoveredType230 value1_3, RecoveredType171 value2_3, long longValue3) {
        this.operation3031(value1_3, value2_3, longValue3, RecoveredType330.NestedType623.Smooth);
    }

    @Generated
    public float getField8854() {
        return this.field8854;
    }

    public static void operation3021(RecoveredType162 value0, float floatValue1) {
        float floatValue2_4 = value0.getField4977();
        float floatValue3_2 = value0.getField4978();
        double doubleValue4 = MathHelper.wrapDegrees(Math.toDegrees(operation3027(floatValue1, floatValue2_4, floatValue3_2)));
        if (floatValue2_4 != 0.0F || floatValue3_2 != 0.0F) {
            float floatValue6 = 0.0F;
            float floatValue7 = 0.0F;
            float floatValue8 = field8887;
            for (float floatValue9 = field8888; floatValue9 <= 1.0F; floatValue9++) {
                for (float floatValue10 = field8889; floatValue10 <= 1.0F; floatValue10++) {
                    if (floatValue10 != 0.0F || floatValue9 != 0.0F) {
                        double doubleValue11 = MathHelper.wrapDegrees(Math.toDegrees(operation3027(DELUXE_CLIENT.player.getYaw(), floatValue9, floatValue10)));
                        double doubleValue13 = Math.abs(doubleValue4 - doubleValue11);
                        if (doubleValue13 < floatValue8) {
                            floatValue8 = (float) doubleValue13;
                            floatValue6 = floatValue9;
                            floatValue7 = floatValue10;
                        }
                    }
                }
            }
            value0.setField4977(floatValue6);
            value0.setField4978(floatValue7);
        }
    }

    private boolean operation3022(RecoveredType230 value1_4, float floatValue2, float floatValue3) {
        float floatValue4 = MathHelper.wrapDegrees(value1_4.getField15265() - DELUXE_CLIENT.player.getYaw());
        float floatValue5 = value1_4.getField15266() - DELUXE_CLIENT.player.getPitch();
        float floatValue6_2 = Math.min(Math.abs(floatValue4), floatValue2);
        float floatValue7_2 = Math.min(Math.abs(floatValue5), floatValue3);
        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = DELUXE_CLIENT.player.headYaw + RecoveredType66.operation3189(MathHelper.clamp(floatValue4, -floatValue6_2, floatValue6_2)));
        DELUXE_CLIENT.player.setPitch(MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + RecoveredType66.operation3189(MathHelper.clamp(floatValue5, -floatValue7_2, floatValue7_2)), field8890, field8891));
        return Math.abs(floatValue4) <= floatValue2 && Math.abs(floatValue5) <= floatValue3;
    }

    @Generated
    public boolean isField8863() {
        return this.field8863;
    }

    private RecoveredType330() {
        this.field8867 = field8873;
        this.field8868 = new RecoveredType98();
        this.field8869 = RecoveredType330.NestedType623.Smooth;
        this.field8871 = value1_5 -> {
            if (DELUXE_CLIENT.player != null) {
                this.field8864++;
                this.field8857 = this.field8857 + (this.field8859 - this.field8857) * field8892;
                this.field8858 = this.field8858 + (this.field8860 - this.field8858) * field8893;
                this.field8859 = this.field8860 = 0.0F;
                if (this.field8864 - this.field8865 <= 1L && this.field8861 != null && this.field8862 != null) {
                    if (!this.field8863) {
                        this.field8855 = DELUXE_CLIENT.player.getYaw();
                        this.field8856 = DELUXE_CLIENT.player.getPitch();
                        this.field8863 = true;
                    }
                    this.operation3022(this.field8861, this.field8862.getField5039(), this.field8862.getField5040());
                } else if (this.field8863 && this.field8861 != null && !this.field8868.operation3610(this.field8866)) {
                    this.operation3022(this.field8861, this.field8862.getField5039(), this.field8862.getField5040());
                } else if (this.field8863) {
                    if (this.field8869 == RecoveredType330.NestedType623.Interpolated) {
                        return;
                    }
                    if (this.field8869 == RecoveredType330.NestedType623.SmoothFast) {
                        float floatValue12 = MathHelper.wrapDegrees(this.field8855 - DELUXE_CLIENT.player.getYaw());
                        float floatValue13 = this.field8856 - DELUXE_CLIENT.player.getPitch();
                        if (Math.abs(floatValue12) <= this.field8862.getField5041() && Math.abs(floatValue13) <= this.field8862.getField5042()) {
                            DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field8855);
                            DELUXE_CLIENT.player.setPitch(this.field8856);
                            this.field8867 = field8894;
                            this.field8863 = false;
                            return;
                        }
                        float floatValue14 = (float) Math.hypot(floatValue12, floatValue13);
                        float floatValue15 = DELUXE_CLIENT.player.getAttackCooldownProgress(1.0F) >= 1.0F ? RecoveredType51.operation1108(field8895, field8896) : 0.0F;
                        float floatValue6_3 = Math.abs(floatValue12 / floatValue14) * floatValue15;
                        float floatValue7_3 = Math.abs(floatValue13 / floatValue14) * floatValue15;
                        float floatValue8_2 = RecoveredType51.operation1108(field8897, field8898);
                        float floatValue9_2 = RecoveredType51.operation1108(field8899, field8900);
                        float floatValue10_2 = MathHelper.lerp(field8901, DELUXE_CLIENT.player.getYaw(), DELUXE_CLIENT.player.getYaw() + MathHelper.clamp(floatValue12, -floatValue6_3, floatValue6_3) + floatValue8_2);
                        float floatValue11 = MathHelper.lerp(field8902, DELUXE_CLIENT.player.getPitch(), DELUXE_CLIENT.player.getPitch() + MathHelper.clamp(floatValue13, -floatValue7_3, floatValue7_3) + floatValue9_2);
                        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = DELUXE_CLIENT.player.headYaw + RecoveredType66.operation3189(MathHelper.wrapDegrees(floatValue10_2 - DELUXE_CLIENT.player.getYaw())));
                        DELUXE_CLIENT.player.setPitch(MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + RecoveredType66.operation3189(floatValue11 - DELUXE_CLIENT.player.getPitch()), field8903, field8904));
                        return;
                    }
                    if (this.field8869 == RecoveredType330.NestedType623.Empty) {
                        this.field8863 = false;
                        return;
                    }
                    float floatValue2_5 = MathHelper.wrapDegrees(this.field8855 - DELUXE_CLIENT.player.getYaw());
                    float floatValue3_3 = this.field8856 - DELUXE_CLIENT.player.getPitch();
                    float floatValue4_2 = Math.min(Math.abs(floatValue2_5), this.field8862.getField5041());
                    float floatValue5_2 = Math.min(Math.abs(floatValue3_3), this.field8862.getField5042());
                    DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = DELUXE_CLIENT.player.headYaw + RecoveredType66.operation3189(MathHelper.clamp(floatValue2_5, -floatValue4_2, floatValue4_2)));
                    DELUXE_CLIENT.player.setPitch(MathHelper.clamp(DELUXE_CLIENT.player.getPitch() + RecoveredType66.operation3189(MathHelper.clamp(floatValue3_3, -floatValue5_2, floatValue5_2)), field8905, field8906));
                    if (Math.abs(floatValue2_5) <= this.field8862.getField5041() && Math.abs(floatValue3_3) <= this.field8862.getField5042()) {
                        DELUXE_CLIENT.player.setYaw(DELUXE_CLIENT.player.headYaw = this.field8855);
                        DELUXE_CLIENT.player.setPitch(this.field8856);
                        this.field8863 = false;
                    }
                }
            }
        };
        this.field8872 = value1_6 -> {
            if (DELUXE_CLIENT.player != null && this.field8863 && this.field8869 == RecoveredType330.NestedType623.Interpolated && this.field8864 - this.field8865 > 1L) {
                this.field8870.operation1616(new RecoveredType230(this.field8855, this.field8856));
                if (Math.abs(MathHelper.wrapDegrees(this.field8855 - DELUXE_CLIENT.player.getYaw())) <= RecoveredType66.operation3192() && Math.abs(this.field8856 - DELUXE_CLIENT.player.getPitch()) <= RecoveredType66.operation3192()) {
                    this.field8863 = false;
                }
            }
        };
    }

    public static void operation3025(RecoveredType162 value0_2, float floatValue1_2, float floatValue2_2) {
        if (value0_2.getField4977() != 0.0F || value0_2.getField4978() != 0.0F) {
            double doubleValue3_2 = MathHelper.wrapDegrees((float) Math.toDegrees(operation3027(DELUXE_CLIENT.player.isGliding() ? floatValue1_2 : floatValue2_2, value0_2.getField4977(), value0_2.getField4978())));
            float floatValue5_3 = 0.0F;
            float floatValue6_4 = 0.0F;
            float floatValue7_4 = field8884;
            for (float floatValue8_3 = field8885; floatValue8_3 <= 1.0F; floatValue8_3++) {
                for (float floatValue9_3 = field8886; floatValue9_3 <= 1.0F; floatValue9_3++) {
                    if ((floatValue9_3 != 0.0F || floatValue8_3 != 0.0F) && (float) Math.abs(doubleValue3_2 - MathHelper.wrapDegrees((float) Math.toDegrees(operation3027(floatValue1_2, floatValue8_3, floatValue9_3)))) < floatValue7_4) {
                        floatValue7_4 = (float) Math.abs(doubleValue3_2 - MathHelper.wrapDegrees((float) Math.toDegrees(operation3027(floatValue1_2, floatValue8_3, floatValue9_3))));
                        floatValue5_3 = floatValue8_3;
                        floatValue6_4 = floatValue9_3;
                    }
                }
            }
            value0_2.setField4977(floatValue5_3);
            value0_2.setField4978(floatValue6_4);
        }
    }

    public void operation3026() {
        this.field8863 = false;
        this.field8861 = null;
        this.field8867 = field8877;
    }

    private static double operation3027(float floatValue0, float floatValue1_3, float floatValue2_3) {
        return Math.atan2(floatValue1_3 * Math.cos(Math.toRadians(floatValue0)) + floatValue2_3 * Math.sin(Math.toRadians(floatValue0)), floatValue2_3 * Math.cos(Math.toRadians(floatValue0)) - floatValue1_3 * Math.sin(Math.toRadians(floatValue0)));
    }

    @Generated
    public float getField8857() {
        return this.field8857;
    }

    @Generated
    public float getField8856() {
        return this.field8856;
    }

    public void operation3030() {
        if (DELUXE_CLIENT.player != null && this.field8863) {
            this.field8855 = DELUXE_CLIENT.player.getYaw();
            this.field8856 = DELUXE_CLIENT.player.getPitch();
        }
    }

    public void operation3031(RecoveredType230 value1_7, RecoveredType171 value2_4, long longValue3_2, RecoveredType330.NestedType623 value5) {
        RecoveredType230 value6 = RecoveredType12.operation676(value1_7);
        if (value6 != value1_7) {
            value1_7 = value6;
            value2_4 = new RecoveredType171(Math.max(value2_4.getField5039(), field8874), Math.max(value2_4.getField5040(), field8875), value2_4.getField5041(), value2_4.getField5042());
        }
        this.field8869 = value5;
        this.field8861 = value1_7;
        this.field8862 = value2_4;
        this.field8865 = this.field8864;
        this.field8866 = longValue3_2;
        this.field8867 = field8876;
        this.field8868.operation3616();
    }

    @Generated
    public float getField8858() {
        return this.field8858;
    }

    public void operation3033(RecoveredType230 value1_8, RecoveredType171 value2_5, RecoveredType81 value3_2) {
        this.operation3031(value1_8, value2_5, 0L, RecoveredType330.NestedType623.Interpolated);
        this.field8870 = value3_2;
    }

    @Generated
    public float getField8855() {
        return this.field8855;
    }

    public static enum NestedType623 {

        Empty, Smooth, SmoothFast, Interpolated
    }
}
