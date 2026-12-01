package client.utils;

import client.modules.misc.Globals;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class RecoveredType179 {

    private static final RecoveredType179 field11942 = new RecoveredType179();

    private static final int field11943 = 4;

    private static final int field11944 = 10;

    private final HashMap<UUID, RecoveredType179.NestedType538> field11945 = new HashMap<>();

    private final HashSet<UUID> field11946 = new HashSet<>();

    private Object field11947;

    private static final double field11948 = 1.3;

    private static final float field11949 = 0.05F;

    private static final float field11950 = 180.0F;

    private static final int field11951 = 15728880;

    private static final float field11952 = 20.0F;

    private static final double field11953 = 4.0E-4;

    private static final double field11954 = 1.3;

    private static final double field11955 = 4.0;

    private static final double field11956 = 7.0;

    private static final double field11957 = 3.5;

    private static final double field11958 = 6.0;

    private static final double field11959 = 3.0;

    private static final double field11960 = 1.4;

    private static final double field11961 = 4.0;

    private static final double field11962 = 6.5;

    private static final double field11963 = 1.3;

    private static final double field11964 = 0.22;

    private static final double field11965 = 0.075;

    private static final float field11966 = 0.25F;

    private static final double field11967 = Math.PI;

    private static final double field11968 = 2.0;

    private static final double field11969 = 0.02;

    private static final double field11970 = 15.0;

    private static final double field11971 = 0.12;

    private static final float field11972 = 0.28F;

    private static final double field11973 = -0.32;

    private static final double field11974 = 0.32;

    private static final double field11975 = 0.12;

    private static final double field11976 = 1.25;

    private static final double field11977 = 1.25;

    private static final double field11978 = 1.25;

    private static final float field11979 = 0.28F;

    private static final double field11980 = 0.85;

    private static final double field11981 = 0.08;

    private static final double field11982 = 0.001;

    private static final double field11983 = 4.0;

    private static final double field11984 = 12.0;

    private static final double field11985 = 0.35;

    private static final double field11986 = 64.0;

    private static final double field11987 = 0.5;

    private static final double field11988 = 0.5;

    private static final double field11989 = Math.PI / 2;

    private static final double field11990 = 1.25;

    private static final double field11991 = Math.PI / 2;

    private static final double field11992 = 1.25;

    private static final double field11993 = 1.75;

    private static final double field11994 = 1.75;

    private double operation4011(MinecraftClient client1, Vec3d position2, Vec3d position3) {
        BlockHitResult value4 = client1.world.raycast(new RaycastContext(position2, position3, ShapeType.COLLIDER, FluidHandling.NONE, client1.player));
        if (value4 instanceof BlockHitResult value5_2 && value4.getType() != Type.MISS) {
            BlockPos value6 = value5_2.getBlockPos();
            BlockPos value7 = value6.up();
            if (client1.world.getBlockState(value6).getCollisionShape(client1.world, value6).isEmpty()) {
                return Double.NaN;
            } else {
                return client1.world.getBlockState(value7).getCollisionShape(client1.world, value7).isEmpty() && client1.world.getBlockState(value7.up()).getCollisionShape(client1.world, value7.up()).isEmpty() ? value4.getPos().y : Double.NaN;
            }
        } else {
            return Double.NaN;
        }
    }

    public void operation4012(MatrixStack matrices1, VertexConsumerProvider value2, MinecraftClient client3) {
        if (client3.player != null && client3.world != null && matrices1 != null && value2 != null) {
            float floatValue4 = client3.getRenderTickCounter().getTickProgress(false);
            Vec3d position5 = client3.gameRenderer.getCamera().getCameraPos();
            for (RecoveredType179.NestedType538 value7_2 : this.field11945.values()) {
                double doubleValue8_2 = MathHelper.lerp(floatValue4, value7_2.field12000, value7_2.field11997) - position5.x;
                double doubleValue10 = MathHelper.lerp(floatValue4, value7_2.field12001, value7_2.field11998) - position5.y;
                double doubleValue12 = MathHelper.lerp(floatValue4, value7_2.field12002, value7_2.field11999) - position5.z;
                RecoveredType26 value14 = RecoveredType26.operation872(value7_2.field11995);
                if (value14 != null) {
                    RecoveredType229 value15 = value7_2.field11995.placement();
                    float floatValue16 = value7_2.field12008 + MathHelper.wrapDegrees(value7_2.field12007 - value7_2.field12008) * floatValue4;
                    float floatValue17 = Math.max(field11949, value15.scale());
                    matrices1.push();
                    matrices1.translate(doubleValue8_2, doubleValue10, doubleValue12);
                    matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(field11950 - floatValue16));
                    matrices1.translate(value15.field6213(), value15.field6214(), value15.field6215());
                    matrices1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(value15.rotationX()));
                    matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(value15.rotationY()));
                    matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(value15.rotationZ()));
                    matrices1.scale(floatValue17, floatValue17, floatValue17);
                    value14.operation885(matrices1, value2, field11951, (value7_2.field12013 + floatValue4) / field11952, MathHelper.lerp(floatValue4, value7_2.field12011, value7_2.field12010));
                    matrices1.pop();
                }
            }
        }
    }

    private boolean operation4013(MinecraftClient client1_2, RecoveredType179.NestedType538 value2_2, double doubleValue3, double doubleValue5) {
        double doubleValue7 = this.operation4016(client1_2, doubleValue3, doubleValue5, value2_2.field11998);
        if (Double.isNaN(doubleValue7) || doubleValue7 < value2_2.field11998 - field11976) {
            doubleValue7 = this.operation4024(client1_2, doubleValue3, doubleValue5, value2_2.field11998);
        }
        if (!Double.isNaN(doubleValue7) && !(doubleValue7 > value2_2.field11998 + field11977)) {
            double doubleValue9 = doubleValue3 - value2_2.field11997;
            double doubleValue11 = doubleValue5 - value2_2.field11999;
            value2_2.field11997 = doubleValue3;
            value2_2.field11999 = doubleValue5;
            if (doubleValue7 < value2_2.field11998 - field11978) {
                this.operation4014(value2_2, doubleValue7);
            } else {
                value2_2.field11998 = doubleValue7;
                value2_2.field12005 = 0.0;
            }
            value2_2.field12007 = value2_2.field12007 + MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(-doubleValue9, doubleValue11)) - value2_2.field12007) * field11979;
            return true;
        } else {
            return false;
        }
    }

    private boolean operation4014(RecoveredType179.NestedType538 value1, double doubleValue2) {
        value1.field12005 = Math.min(field11980, value1.field12005 + field11981);
        value1.field11998 = Math.max(doubleValue2, value1.field11998 - value1.field12005);
        if (value1.field11998 > doubleValue2 + field11982) {
            return true;
        } else {
            value1.field11998 = doubleValue2;
            value1.field12005 = 0.0;
            return false;
        }
    }

    private static Vec3d operation4015(Vec3d position0, float floatValue1, boolean flag2) {
        double doubleValue3_4 = Math.toRadians(floatValue1);
        return flag2 ? new Vec3d(position0.x + Math.cos(doubleValue3_4 - field11989) * field11990, position0.y, position0.z + Math.sin(doubleValue3_4 - field11991) * field11992) : new Vec3d(position0.x + Math.sin(doubleValue3_4) * field11993, position0.y, position0.z - Math.cos(doubleValue3_4) * field11994);
    }

    private double operation4016(MinecraftClient client1_3, double doubleValue2_2, double doubleValue4, double doubleValue6) {
        return this.operation4011(client1_3, new Vec3d(doubleValue2_2, doubleValue6 + field11983, doubleValue4), new Vec3d(doubleValue2_2, doubleValue6 - field11984, doubleValue4));
    }

    public static RecoveredType179 getField11942() {
        return field11942;
    }

    private boolean operation4018(MinecraftClient client1_4, RecoveredType179.NestedType538 value2_3, Vec3d position3_2, double doubleValue4_2, boolean flag6) {
        double doubleValue7_2 = position3_2.x - value2_3.field11997;
        double doubleValue9_2 = position3_2.z - value2_3.field11999;
        double doubleValue11_2 = Math.sqrt(doubleValue7_2 * doubleValue7_2 + doubleValue9_2 * doubleValue9_2);
        boolean flag13 = false;
        if (!flag6) {
            double doubleValue14;
            if (value2_3.field12021 && value2_3.field12014 < 10 && value2_3.field12016 == value2_3.field11997 && value2_3.field12017 == value2_3.field11999 && value2_3.field12018 == value2_3.field11998) {
                value2_3.field12014++;
                doubleValue14 = value2_3.field12019;
            } else {
                doubleValue14 = this.operation4024(client1_4, value2_3.field11997, value2_3.field11999, value2_3.field11998);
                value2_3.field12016 = value2_3.field11997;
                value2_3.field12017 = value2_3.field11999;
                value2_3.field12018 = value2_3.field11998;
                value2_3.field12019 = doubleValue14;
                value2_3.field12014 = 0;
                value2_3.field12021 = true;
            }
            if (!Double.isNaN(doubleValue14) && doubleValue14 < value2_3.field11998 - field11969) {
                flag13 = this.operation4014(value2_3, doubleValue14);
            } else if (!Double.isNaN(doubleValue14)) {
                value2_3.field11998 = doubleValue14;
                value2_3.field12005 = 0.0;
            }
        }
        if (doubleValue11_2 > field11970) {
            if (flag6) {
                value2_3.operation4026(position3_2.x, position3_2.y, position3_2.z);
            } else {
                Vec3d position22 = this.operation4023(client1_4, position3_2.x, position3_2.z, position3_2.y);
                if (position22 != null) {
                    value2_3.operation4026(position22.x, position22.y, position22.z);
                }
            }
            return false;
        } else {
            boolean flag21 = false;
            if (doubleValue11_2 > field11971) {
                double doubleValue15 = Math.min(doubleValue4_2, doubleValue11_2);
                double doubleValue17 = doubleValue7_2 / doubleValue11_2;
                double doubleValue19 = doubleValue9_2 / doubleValue11_2;
                if (flag6) {
                    value2_3.field11997 += doubleValue17 * doubleValue15;
                    value2_3.field11999 += doubleValue19 * doubleValue15;
                    value2_3.field12007 = value2_3.field12007 + MathHelper.wrapDegrees((float) Math.toDegrees(Math.atan2(-doubleValue7_2, doubleValue9_2)) - value2_3.field12007) * field11972;
                    flag21 = true;
                } else {
                    flag21 = this.operation4013(client1_4, value2_3, value2_3.field11997 + doubleValue17 * doubleValue15, value2_3.field11999 + doubleValue19 * doubleValue15);
                    if (!flag21) {
                        flag21 = this.operation4013(client1_4, value2_3, value2_3.field11997 - doubleValue19 * doubleValue15 * value2_3.field12006, value2_3.field11999 + doubleValue17 * doubleValue15 * value2_3.field12006);
                    }
                    if (!flag21) {
                        value2_3.field12006 = -value2_3.field12006;
                        flag21 = this.operation4013(client1_4, value2_3, value2_3.field11997 - doubleValue19 * doubleValue15 * value2_3.field12006, value2_3.field11999 + doubleValue17 * doubleValue15 * value2_3.field12006);
                    }
                }
            }
            if (flag6) {
                value2_3.field12005 = 0.0;
                value2_3.field11998 = value2_3.field11998 + MathHelper.clamp(position3_2.y - value2_3.field11998, field11973, field11974);
            }
            if (!flag21 && !flag13 && doubleValue11_2 > field11975) {
                value2_3.field12012 = Math.min(value2_3.field12012, 5);
            }
            return flag21 || flag13;
        }
    }

    private double operation4019(MinecraftClient client1_5, double doubleValue2_3, double doubleValue4_3, double doubleValue6_2) {
        double doubleValue8_3 = this.operation4016(client1_5, doubleValue2_3, doubleValue4_3, doubleValue6_2);
        return Double.isNaN(doubleValue8_3) ? doubleValue6_2 : doubleValue8_3;
    }

    private Vec3d operation4020(RecoveredType179.NestedType538 value1_2, Vec3d position2_2, double doubleValue3_2, double doubleValue5_2) {
        if (--value1_2.field12012 <= 0 || operation4021(new Vec3d(value1_2.field12003, position2_2.y, value1_2.field12004), position2_2) > doubleValue5_2 * doubleValue5_2) {
            double doubleValue7_3 = value1_2.field11996.nextDouble() * field11967 * field11968;
            double doubleValue9_3 = doubleValue3_2 + value1_2.field11996.nextDouble() * (doubleValue5_2 - doubleValue3_2);
            value1_2.field12003 = position2_2.x + Math.cos(doubleValue7_3) * doubleValue9_3;
            value1_2.field12004 = position2_2.z + Math.sin(doubleValue7_3) * doubleValue9_3;
            value1_2.field12012 = 45 + value1_2.field11996.nextInt(90);
        }
        return new Vec3d(value1_2.field12003, position2_2.y, value1_2.field12004);
    }

    private static double operation4021(Vec3d position0_2, Vec3d position1) {
        double doubleValue2_6 = position0_2.x - position1.x;
        double doubleValue4_7 = position0_2.z - position1.z;
        return doubleValue2_6 * doubleValue2_6 + doubleValue4_7 * doubleValue4_7;
    }

    private void operation4022(MinecraftClient client1_6, AbstractClientPlayerEntity player2, RecoveredType179.NestedType538 value3) {
        boolean flag4 = value3.field11995.placement().flying();
        Vec3d position5_2 = player2.getEntityPos();
        boolean flag6_2 = value3.field12022 != null && operation4021(position5_2, value3.field12022) > field11953;
        value3.field12022 = position5_2;
        if (flag6_2) {
            value3.field12009 = player2.bodyYaw;
        }
        Vec3d position7 = operation4015(position5_2, value3.field12009, flag4);
        if (flag4) {
            position7 = new Vec3d(position7.x, position5_2.y + field11954, position7.z);
        }
        value3.field12000 = value3.field11997;
        value3.field12001 = value3.field11998;
        value3.field12002 = value3.field11999;
        value3.field12008 = value3.field12007;
        value3.field12011 = value3.field12010;
        value3.field12013++;
        double doubleValue8_4 = operation4021(new Vec3d(value3.field11997, value3.field11998, value3.field11999), position5_2);
        double doubleValue10_2 = flag4 ? field11955 : field11956;
        double doubleValue12_2 = flag4 ? field11957 : field11958;
        if (doubleValue8_4 > doubleValue10_2 * doubleValue10_2) {
            value3.field12020 = true;
        } else if (doubleValue8_4 < doubleValue12_2 * doubleValue12_2) {
            value3.field12020 = false;
        }
        Vec3d position14 = value3.field12020 ? position7 : this.operation4020(value3, position5_2, flag4 ? field11959 : field11960, flag4 ? field11961 : field11962);
        if (flag4) {
            position14 = new Vec3d(position14.x, position5_2.y + field11963, position14.z);
        }
        boolean flag15 = this.operation4018(client1_6, value3, position14, value3.field12020 ? field11964 : field11965, flag4);
        value3.field12010 = value3.field12010 + ((flag15 ? 1.0F : 0.0F) - value3.field12010) * field11966;
    }

    private Vec3d operation4023(MinecraftClient client1_7, double doubleValue2_4, double doubleValue4_4, double doubleValue6_3) {
        for (int index8 = 0; index8 <= 4; index8++) {
            for (int index9 = -index8; index9 <= index8; index9++) {
                for (int index10 = -index8; index10 <= index8; index10++) {
                    if (index8 <= 0 || Math.abs(index9) == index8 || Math.abs(index10) == index8) {
                        double doubleValue11_3 = index8 == 0 ? doubleValue2_4 : Math.floor(doubleValue2_4) + index9 + field11987;
                        double doubleValue13 = index8 == 0 ? doubleValue4_4 : Math.floor(doubleValue4_4) + index10 + field11988;
                        double doubleValue15_2 = this.operation4016(client1_7, doubleValue11_3, doubleValue13, doubleValue6_3);
                        if (!Double.isNaN(doubleValue15_2)) {
                            return new Vec3d(doubleValue11_3, doubleValue15_2, doubleValue13);
                        }
                    }
                }
            }
        }
        return null;
    }

    private double operation4024(MinecraftClient client1_8, double doubleValue2_5, double doubleValue4_5, double doubleValue6_4) {
        return this.operation4011(client1_8, new Vec3d(doubleValue2_5, doubleValue6_4 + field11985, doubleValue4_5), new Vec3d(doubleValue2_5, doubleValue6_4 - field11986, doubleValue4_5));
    }

    public void operation4025(MinecraftClient client1_9) {
        if (client1_9.player != null && client1_9.world != null) {
            if (this.field11947 != client1_9.world) {
                this.field11945.clear();
                this.field11947 = client1_9.world;
            }
            HashSet set2 = this.field11946;
            set2.clear();
            for (AbstractClientPlayerEntity player4 : client1_9.world.getPlayers()) {
                RecoveredType271 value5 = player4 == client1_9.player ? RecoveredType32.operation953(RecoveredType34.PET) : (!player4.isSpectator() && !player4.isInvisible() && Globals.getInstance().operation4270() ? Globals.getInstance().operation4264(player4.getGameProfile().name(), RecoveredType34.PET) : null);
                if (value5 != null && value5.placement() != null && value5.placement().isPet()) {
                    set2.add(player4.getUuid());
                    RecoveredType179.NestedType538 value6_2 = this.field11945.get(player4.getUuid());
                    if (value6_2 == null || value6_2.field11995.field16361() != value5.field16361()) {
                        Vec3d position7_2 = operation4015(player4.getEntityPos(), player4.bodyYaw, value5.placement().flying());
                        double doubleValue8_5 = value5.placement().flying() ? player4.getY() + field11948 : this.operation4019(client1_9, position7_2.x, position7_2.z, player4.getY());
                        value6_2 = new RecoveredType179.NestedType538(value5, player4.getUuid().getLeastSignificantBits() ^ value5.field16361(), position7_2.x, doubleValue8_5, position7_2.z, player4.bodyYaw);
                        this.field11945.put(player4.getUuid(), value6_2);
                    }
                    this.operation4022(client1_9, player4, value6_2);
                }
            }
            this.field11945.keySet().retainAll(set2);
        } else {
            this.field11945.clear();
            this.field11947 = null;
        }
    }

    private static final class NestedType538 {

        private final RecoveredType271 field11995;

        private final Random field11996;

        private double field11997;

        private double field11998;

        private double field11999;

        private double field12000;

        private double field12001;

        private double field12002;

        private double field12003;

        private double field12004;

        private double field12005;

        private double field12006;

        private float field12007;

        private float field12008;

        private float field12009;

        private float field12010;

        private float field12011;

        private int field12012;

        private int field12013;

        private int field12014;

        private final int field12015;

        private double field12016;

        private double field12017;

        private double field12018;

        private double field12019;

        private boolean field12020;

        private boolean field12021;

        private Vec3d field12022;

        private static final long field12023 = 2147483647L;

        private static final double field12024 = -1.0;

        private void operation4026(double doubleValue1, double doubleValue3_3, double doubleValue5_3) {
            this.field11997 = this.field12000 = this.field12003 = doubleValue1;
            this.field11998 = this.field12001 = doubleValue3_3;
            this.field11999 = this.field12002 = this.field12004 = doubleValue5_3;
            this.field12005 = 0.0;
        }

        private void operation4027() {
            this.field12000 = this.field11997;
            this.field12001 = this.field11998;
            this.field12002 = this.field11999;
            this.field12008 = this.field12007;
            this.field12011 = this.field12010;
        }

        private NestedType538(RecoveredType271 value1_3, long longValue2, double doubleValue4_6, double doubleValue6_5, double doubleValue8, float floatValue10) {
            this.field11995 = value1_3;
            this.field11996 = new Random(longValue2);
            this.field12015 = (int) (longValue2 & field12023) % 4;
            this.field11997 = this.field12000 = this.field12003 = doubleValue4_6;
            this.field11998 = this.field12001 = doubleValue6_5;
            this.field11999 = this.field12002 = this.field12004 = doubleValue8;
            this.field12007 = this.field12008 = this.field12009 = floatValue10;
            this.field12006 = this.field11996.nextBoolean() ? 1.0 : field12024;
        }
    }
}
