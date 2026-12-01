package client.utils;

import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Vector3f;

public final class RecoveredType251 implements MinecraftAccess {

    private static final float field15980 = 0.0025000002F;

    private static final float field15981 = 180.0F / (float) Math.PI;

    private static final float field15982 = 90.0F;

    private static final float field15983 = 95.0F;

    private static final float field15984 = 265.0F;

    private static final float field15985 = 180.0F;

    private static final float field15986 = 0.3F;

    private static final float field15987 = 0.3F;

    private static final float field15988 = 52.0F;

    private static final double field15989 = 1488.0;

    private static final String field15990 = "lunarclient:v2.21.5-2540    ";

    private static final float field15991 = -90.0F;

    private static final float field15992 = 90.0F;

    private static final float field15993 = -90.0F;

    private static final float field15994 = 90.0F;

    private static final float field15995 = 180.0F;

    private static final float field15996 = -180.0F;

    private static final float field15997 = 20.0F;

    private static final double field15998 = 0.08;

    private static final double field15999 = 0.01;

    private static final double field16000 = 4.0;

    private static final double field16001 = 0.08;

    private static final double field16002 = 0.01;

    private static final double field16003 = 0.98F;

    private static final String TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED = "This is a utility class and cannot be instantiated";

    public static final boolean operation4678() {
        return operation4686(1);
    }

    public static float operation4679(float floatValue0, float floatValue1, double doubleValue2, double doubleValue4, double doubleValue6, double doubleValue8, float floatValue10) {
        double doubleValue11 = doubleValue6 - doubleValue2;
        double doubleValue13 = doubleValue8 - doubleValue4;
        float floatValue15 = (float) (doubleValue11 * doubleValue11 + doubleValue13 * doubleValue13);
        float floatValue16 = floatValue1;
        float floatValue17 = DELUXE_CLIENT.player.handSwingProgress;
        if (floatValue15 > field15980) {
            float floatValue18 = (float) MathHelper.atan2(doubleValue13, doubleValue11) * field15981 - field15982;
            float floatValue19 = MathHelper.abs(MathHelper.wrapDegrees(floatValue0) - floatValue18);
            if (field15983 < floatValue19 && floatValue19 < field15984) {
                floatValue16 = floatValue18 - field15985;
            } else {
                floatValue16 = floatValue18;
            }
        }
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.handSwingProgress - field15986 > 0.0F) {
            floatValue16 = floatValue0;
        }
        float floatValue22 = MathHelper.wrapDegrees(floatValue16 - floatValue1);
        floatValue16 = floatValue1 + floatValue22 * field15987;
        float floatValue23 = MathHelper.wrapDegrees(floatValue0 - floatValue16);
        float floatValue20 = field15988;
        if (Math.abs(floatValue23) > floatValue20) {
            floatValue16 += floatValue23 - MathHelper.sign(floatValue23) * floatValue20;
        }
        return floatValue16;
    }

    public static boolean operation4680() {
        return DELUXE_CLIENT.player.input.getMovementInput().lengthSquared() > 0.0F;
    }

    public static final boolean operation4681() {
        return operation4686(3);
    }

    @Generated
    private RecoveredType251() {
        throw new UnsupportedOperationException(TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED);
    }

    public static final boolean operation4682() {
        return operation4686(0);
    }

    public static float operation4683(int intValue0) {
        Vector3f position1 = new Vector3f(0.0F, (float) DELUXE_CLIENT.player.getVelocity().y, 0.0F);
        if (position1.y != 0.0F && !DELUXE_CLIENT.player.isOnGround()) {
            float floatValue2 = 0.0F;
            double doubleValue3 = field16001;
            boolean flag5 = position1.y <= 0.0;
            if (flag5 && DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
                doubleValue3 = field16002;
            }
            for (int index6 = 0; index6 < intValue0 + 1; index6++) {
                double doubleValue7 = position1.y;
                doubleValue7 -= doubleValue3;
                position1.y = (float) (doubleValue7 * field16003);
                if (position1.y > 0.0F) {
                    floatValue2 = 0.0F;
                } else {
                    floatValue2 -= position1.y;
                }
            }
            return floatValue2;
        } else {
            return 0.0F;
        }
    }

    public static String getField15990() {
        return field15990;
    }

    public static PlayerInput operation4685(PlayerInput value0, double doubleValue1, float floatValue3) {
        boolean flag4 = value0.forward();
        boolean flag5_2 = value0.backward();
        boolean flag6 = value0.left();
        boolean flag7 = value0.right();
        if (doubleValue1 >= field15991 + floatValue3 && doubleValue1 <= field15992 - floatValue3) {
            flag4 = true;
        } else if (doubleValue1 < field15993 - floatValue3 || doubleValue1 > field15994 + floatValue3) {
            flag5_2 = true;
        }
        if (doubleValue1 >= 0.0F + floatValue3 && doubleValue1 <= field15995 - floatValue3) {
            flag7 = true;
        } else if (doubleValue1 >= field15996 + floatValue3 && doubleValue1 <= 0.0F - floatValue3) {
            flag6 = true;
        }
        return new PlayerInput(flag4, flag5_2, flag6, flag7, value0.jump(), value0.sneak(), value0.sprint());
    }

    public static final boolean operation4686(int intValue0_2) {
        boolean flag1 = DELUXE_CLIENT.options.forwardKey.isPressed();
        boolean flag2 = DELUXE_CLIENT.options.leftKey.isPressed();
        boolean flag3 = DELUXE_CLIENT.options.backKey.isPressed();
        boolean flag4_2 = DELUXE_CLIENT.options.rightKey.isPressed();
        return intValue0_2 == 0 ? flag1 : (intValue0_2 == 1 ? flag2 : (intValue0_2 == 2 ? flag3 : intValue0_2 == 3 && flag4_2));
    }

    public static double getField15989() {
        return field15989;
    }

    public static double operation4688(Vec3d position0, float floatValue1_2) {
        float floatValue2_2 = (float) Math.atan2(-position0.x, position0.z);
        double doubleValue3_2 = Math.toRadians(MathHelper.wrapDegrees(floatValue1_2));
        return Math.toDegrees(MathHelper.wrapDegrees(floatValue2_2 - doubleValue3_2));
    }

    public static PlayerInput operation4689(PlayerInput value0_2, double doubleValue1_2) {
        return operation4685(value0_2, doubleValue1_2, field15997);
    }

    public static final boolean operation4690() {
        return operation4686(2);
    }

    public static RecoveredType251.NestedType586 operation4691(PlayerEntity player0, int intValue1) {
        RecoveredType251.NestedType586 value2 = new RecoveredType251.NestedType586();
        value2.field16006 = player0.getEntityPos().toVector3f();
        value2.field16007 = player0.getVelocity().toVector3f();
        double doubleValue3_3 = player0.getEntityPos().y;
        for (int index5 = 0; index5 < intValue1; index5++) {
            double doubleValue6_2 = field15998;
            boolean flag8 = player0.getVelocity().y <= 0.0;
            if (flag8 && player0.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
                doubleValue6_2 = field15999;
            }
            value2.field16007 = value2.field16007.add(0.0F, (float) (-doubleValue6_2 / field16000), 0.0F);
            BlockHitResult value9 = player0.getEntityWorld().raycast(new RaycastContext(new Vec3d(value2.field16006), new Vec3d(value2.field16006.add(value2.field16007)), ShapeType.OUTLINE, FluidHandling.WATER, player0));
            value2.field16006 = value2.field16006.add(value2.field16007);
        }
        value2.field16005 = operation4683(intValue1);
        return value2;
    }

    public static final float operation4692(float floatValue0_2) {
        return floatValue0_2 + (!operation4678() || !operation4681() || operation4682() && operation4690() || !operation4682() && !operation4690() ? (!operation4682() || !operation4690() || operation4678() && operation4681() || !operation4678() && !operation4681() ? ((!operation4678() || !operation4681() || operation4682() && operation4690()) && (!operation4682() || !operation4690() || operation4678() && operation4681()) ? (!operation4678() && !operation4681() && !operation4690() ? 0 : (operation4682() && !operation4690() ? 45 : (!operation4690() || operation4682() ? (!operation4682() && !operation4690() || operation4682() && operation4690() ? 90 : 0) : (!operation4678() && !operation4681() ? 180 : 135))) * (operation4678() ? -1 : 1)) : 0) : (operation4678() ? -90 : (operation4681() ? 90 : 0))) : (operation4682() ? 0 : (operation4690() ? 180 : 0)));
    }

    public static double operation4693(Entity entity0) {
        return Math.sqrt(entity0.squaredDistanceTo(new Vec3d(entity0.lastX, entity0.lastY, entity0.lastZ)));
    }

    public static class NestedType586 {

        public boolean field16004 = false;

        public float field16005 = 0.0F;

        public Vector3f field16006 = new Vector3f();

        public Vector3f field16007 = new Vector3f();
    }
}
