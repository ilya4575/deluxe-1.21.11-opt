package client.modules.render;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.NumberSetting;
import client.utils.EventListener;
import client.utils.RecoveredType220;
import client.utils.RecoveredType330;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "CameraFeature", description = "Фрилук, зум и плавное переключение камеры на F5.", category = Category.RENDER)
public final class CameraFeature extends Module {

    private static CameraFeature field4374;

    public KeybindSetting field4375;

    public KeybindSetting field4376;

    public NumberSetting field4377;

    public BooleanSetting field4378;

    private boolean field4379;

    private boolean field4380;

    private float field4381;

    private float field4382;

    private final RecoveredType220 field4383;

    private final RecoveredType220 field4384;

    private final EventListener<RecoveredType290> field4385;

    private static final long field4386 = 280L;

    private static final long field4387 = 240L;

    private static final String field4388 = "Обзор";

    private static final String field4389 = "Свободный обзор не позволяющий сменить траекторию вашего игрока.";

    private static final String field4390 = "Зум";

    private static final String field4391 = "Зум который был вырезан в 1.16.";

    private static final String field4392 = "Сила зума";

    private static final String field4393 = "Во сколько раз приближать.";

    private static final float field4394 = 10.0F;

    private static final float field4395 = 0.5F;

    private static final float field4396 = 4.0F;

    private static final String field4397 = "Плавная смена вида";

    private static final String field4398 = "Анимация переключения камеры по F5.";

    private static final float field4399 = 0.15F;

    private static final float field4400 = -90.0F;

    private static final float field4401 = 90.0F;

    private static final float field4402 = 0.15F;

    private static final float field4403 = -1.0F;

    private static final double field4404 = 0.001;

    private static final double field4405 = 0.999;

    private static final float field4406 = 0.15F;

    private static final double field4407 = -1.0;

    private static final double field4408 = 4.0;

    private static final double field4409 = -0.1;

    private static final double field4410 = 0.1;

    private static final double field4411 = -0.1;

    private static final double field4412 = 0.1;

    private static final double field4413 = -0.1;

    private static final double field4414 = 0.1;

    private static final double field4415 = 0.001;

    public boolean operation1778() {
        return this.operation1782() && this.operation1791() > field4406;
    }

    public void operation1779(double doubleValue1, double doubleValue3) {
        this.field4381 = this.field4381 + (float) doubleValue1 * field4399;
        this.field4382 = Math.max(field4400, Math.min(field4401, this.field4382 + (float) doubleValue3 * field4402));
    }

    public boolean operation1780(double doubleValue1_2, double doubleValue3_2) {
        if (this.isEnabled() && DELUXE_CLIENT.player != null && this.field4375.operation1984() && this.field4375.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle())) {
            if (!this.field4379) {
                this.field4381 = DELUXE_CLIENT.player.getYaw();
                this.field4382 = DELUXE_CLIENT.player.getPitch();
                this.field4379 = true;
                this.field4383.operation4384(1.0);
            }
            this.operation1779(doubleValue1_2, doubleValue3_2);
            return true;
        } else {
            return false;
        }
    }

    public float operation1781() {
        return this.isEnabled() ? (float) this.field4383.operation4387() : 0.0F;
    }

    public boolean operation1782() {
        return this.isEnabled() && DELUXE_CLIENT.player != null && (this.operation1784() || this.field4378.isValueRestored1601() && DELUXE_CLIENT.options != null && DELUXE_CLIENT.options.getPerspective() == Perspective.THIRD_PERSON_BACK && this.field4384.operation4387() > field4404 && this.field4384.operation4387() < field4405);
    }

    public boolean operation1783() {
        return this.isEnabled() && this.field4379;
    }

    private boolean operation1784() {
        return this.field4379 || this.field4383.operation4387() > field4415;
    }

    public float operation1785() {
        return this.operation1784() ? MathHelper.lerpAngleDegrees(1.0F - (float) this.field4383.operation4387(), this.field4381, RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8855() : DELUXE_CLIENT.player.getYaw()) : (RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8855() : DELUXE_CLIENT.player.getYaw());
    }

    public static CameraFeature getInstance() {
        if (field4374 == null) {
            field4374 = new CameraFeature();
        }
        return field4374;
    }

    private double operation1788(Vec3d position1, Vec3d position2, double doubleValue3_3) {
        if (DELUXE_CLIENT.world == null) {
            return doubleValue3_3;
        } else {
            double doubleValue5 = doubleValue3_3;
            for (int index7 = 0; index7 < 8; index7++) {
                Vec3d position8 = position1.add((index7 & 1) == 0 ? field4409 : field4410, (index7 >> 1 & 1) == 0 ? field4411 : field4412, (index7 >> 2 & 1) == 0 ? field4413 : field4414);
                BlockHitResult value9 = DELUXE_CLIENT.world.raycast(new RaycastContext(position8, position8.add(position2.multiply(doubleValue3_3)), ShapeType.VISUAL, FluidHandling.NONE, DELUXE_CLIENT.player));
                if (value9.getType() != Type.MISS) {
                    doubleValue5 = Math.min(doubleValue5, value9.getPos().distanceTo(position1));
                }
            }
            return doubleValue5;
        }
    }

    @Override
    protected void onEnable() {
        this.field4379 = false;
        this.field4380 = false;
        this.field4383.operation4386(0.0);
        this.field4384.operation4386(DELUXE_CLIENT.options != null && DELUXE_CLIENT.options.getPerspective() == Perspective.THIRD_PERSON_BACK ? 1.0 : 0.0);
    }

    public float operation1789() {
        return this.isEnabled() && this.field4380 ? 1.0F / this.field4377.getValueRestored2131() : field4403;
    }

    public float operation1790() {
        return this.operation1784() ? this.field4382 + ((RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8856() : DELUXE_CLIENT.player.getPitch()) - this.field4382) * (1.0F - (float) this.field4383.operation4387()) : (RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8856() : DELUXE_CLIENT.player.getPitch());
    }

    private float operation1791() {
        return this.operation1784() ? (float) this.field4383.operation4387() : (float) this.field4384.operation4387();
    }

    public Vec3d operation1792(float floatValue1) {
        Vec3d position2_2 = Vec3d.fromPolar(this.operation1790(), this.operation1785()).multiply(field4407);
        return DELUXE_CLIENT.player.getCameraPosVec(floatValue1).add(position2_2.multiply(this.operation1788(DELUXE_CLIENT.player.getCameraPosVec(floatValue1), position2_2, field4408 * (this.operation1784() ? Math.max(this.field4383.operation4387(), DELUXE_CLIENT.options != null && DELUXE_CLIENT.options.getPerspective() != Perspective.FIRST_PERSON ? 1.0 : 0.0) : this.field4384.operation4387()))));
    }

    @Override
    protected void onDisable() {
        this.field4379 = false;
        this.field4380 = false;
    }

    private CameraFeature() {
        this.field4383 = new RecoveredType220(field4386);
        this.field4384 = new RecoveredType220(field4387);
        this.field4385 = value1 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.options != null) {
                boolean flag2 = this.field4375.operation1984() && this.field4375.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (flag2 && !this.field4379) {
                    this.field4381 = DELUXE_CLIENT.player.getYaw();
                    this.field4382 = DELUXE_CLIENT.player.getPitch();
                }
                this.field4379 = flag2;
                this.field4380 = this.field4376.operation1984() && this.field4376.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                this.field4383.operation4384(this.field4379 ? 1.0 : 0.0);
                this.field4384.operation4384(this.field4378.isValueRestored1601() && DELUXE_CLIENT.options.getPerspective() == Perspective.THIRD_PERSON_BACK ? 1.0 : 0.0);
            }
        };
        this.field4375 = this.addSetting(new KeybindSetting(field4388, field4389));
        this.field4376 = this.addSetting(new KeybindSetting(field4390, field4391));
        this.field4377 = this.addSetting(new NumberSetting(field4392, field4393).operation2122(2.0F, field4394).operation2121(field4395).operation2114(field4396));
        this.field4378 = this.addSetting(new BooleanSetting(field4397, field4398, true));
    }
}
