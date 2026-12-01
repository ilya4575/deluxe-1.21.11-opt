package client.utils;

import lombok.Generated;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class RecoveredType230 implements MinecraftAccess {

    private final float field15265;

    private final float field15266;

    private static final float field15267 = (float) (Math.PI / 180.0);

    private static final float field15268 = (float) (Math.PI / 180.0);

    public RecoveredType230(float floatValue1, float floatValue2) {
        this.field15265 = floatValue1;
        this.field15266 = floatValue2;
    }

    public Vec3d operation4552() {
        float floatValue1_2 = this.field15266 * field15267;
        float floatValue2_2 = -this.field15265 * field15268;
        float floatValue3 = MathHelper.cos(floatValue2_2);
        float floatValue4 = MathHelper.sin(floatValue2_2);
        float floatValue5 = MathHelper.cos(floatValue1_2);
        float floatValue6 = MathHelper.sin(floatValue1_2);
        return new Vec3d(floatValue4 * floatValue5, -floatValue6, floatValue3 * floatValue5);
    }

    public static float operation4553() {
        return (DELUXE_CLIENT.options.getPerspective() == Perspective.THIRD_PERSON_FRONT ? -1 : 1) * DELUXE_CLIENT.gameRenderer.getCamera().getPitch();
    }

    @Generated
    public float getField15265() {
        return this.field15265;
    }

    public static float operation4555() {
        return MathHelper.wrapDegrees(DELUXE_CLIENT.gameRenderer.getCamera().getYaw() + (DELUXE_CLIENT.options.getPerspective() == Perspective.THIRD_PERSON_FRONT ? 180 : 0));
    }

    @Generated
    public float getField15266() {
        return this.field15266;
    }
}
