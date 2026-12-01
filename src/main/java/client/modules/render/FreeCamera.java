package client.modules.render;

import client.events.EventHandler;
import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
import client.utils.EventListener;
import client.utils.RecoveredType267;
import client.utils.RecoveredType70;
import client.utils.RecoveredType95;
import java.util.Locale;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "FreeCamera", description = "Отвязанная камера для полёта и обзора сквозь блоки.", category = Category.RENDER)
public final class FreeCamera extends Module {

    private static FreeCamera field8057;

    public NumberSetting field8058;

    private Vec3d field8059;

    private Vec3d field8060;

    private float field8061;

    private float field8062;

    private long field8063;

    private Vec3d field8064;

    private float field8065;

    private float field8066;

    private ClientPlayerEntity field8067;

    private final EventListener<RecoveredType290> field8068 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (this.field8059 == null || this.field8067 != DELUXE_CLIENT.player) {
                this.field8067 = DELUXE_CLIENT.player;
                this.field8059 = DELUXE_CLIENT.player.getEyePos();
                this.field8060 = this.field8059;
                this.field8061 = DELUXE_CLIENT.player.getYaw();
                this.field8062 = DELUXE_CLIENT.player.getPitch();
            }
            this.field8060 = this.field8059;
            Vec3d position2 = Vec3d.ZERO;
            if (DELUXE_CLIENT.options.forwardKey.isPressed()) {
                position2 = position2.add(Vec3d.fromPolar(0.0F, this.field8061));
            }
            if (DELUXE_CLIENT.options.backKey.isPressed()) {
                position2 = position2.subtract(Vec3d.fromPolar(0.0F, this.field8061));
            }
            if (DELUXE_CLIENT.options.rightKey.isPressed()) {
                position2 = position2.add(Vec3d.fromPolar(0.0F, this.field8061 + field8089));
            }
            if (DELUXE_CLIENT.options.leftKey.isPressed()) {
                position2 = position2.subtract(Vec3d.fromPolar(0.0F, this.field8061 + field8090));
            }
            if (DELUXE_CLIENT.options.jumpKey.isPressed()) {
                position2 = position2.add(0.0, 1.0, 0.0);
            }
            if (DELUXE_CLIENT.options.sneakKey.isPressed()) {
                position2 = position2.subtract(0.0, 1.0, 0.0);
            }
            if (position2.lengthSquared() > 0.0) {
                this.field8059 = this.field8059.add(position2.normalize().multiply(this.field8058.getValueRestored2131() * (DELUXE_CLIENT.options.sprintKey.isPressed() ? 2.0F : 1.0F)));
            }
        }
    };

    @EventHandler(100)
    private final EventListener<RecoveredType202> field8069 = value1_2 -> {
            if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && this.field8059 != null) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, String.format(Locale.US, field8083, this.field8059.x, this.field8059.y, this.field8059.z), value1_2.getField5233() * RecoveredType70.operation3202() / RecoveredType70.operation3203() / 2.0F - RecoveredType267.operation4834(RecoveredType95.SEMI, String.format(Locale.US, field8084, this.field8059.x, this.field8059.y, this.field8059.z), field8085) / 2.0F, value1_2.getField5234() * RecoveredType70.operation3202() / RecoveredType70.operation3203() / 2.0F + field8086, field8087, field8088);
        }
    };

    private static final String field8070 = "Скорость";

    private static final String field8071 = "Блоков за тик полёта камеры.";

    private static final float field8072 = 0.1F;

    private static final float field8073 = 0.1F;

    private static final float field8074 = 0.5F;

    private static final long field8075 = 350L;

    private static final double field8076 = 0.5625;

    private static final float field8077 = 0.15F;

    private static final float field8078 = -90.0F;

    private static final float field8079 = 90.0F;

    private static final float field8080 = 0.15F;

    private static final float field8081 = 350.0F;

    private static final float field8082 = 3.0F;

    private static final String field8083 = "%.1f, %.1f, %.1f";

    private static final String field8084 = "%.1f, %.1f, %.1f";

    private static final float field8085 = 5.5F;

    private static final float field8086 = 8.0F;

    private static final float field8087 = 5.5F;

    private static final int field8088 = -419430401;

    private static final float field8089 = 90.0F;

    private static final float field8090 = 90.0F;

    public void operation2837(double doubleValue1, double doubleValue3) {
        this.field8061 = this.field8061 + (float) doubleValue1 * field8077;
        this.field8062 = Math.max(field8078, Math.min(field8079, this.field8062 + (float) doubleValue3 * field8080));
    }

    public Vec3d operation2838(float floatValue1) {
        return this.isEnabled() ? this.field8060.lerp(this.field8059, floatValue1) : this.field8064.lerp(DELUXE_CLIENT.player.getCameraPosVec(floatValue1), this.operation2840());
    }

    public float operation2839() {
        return this.isEnabled() ? this.field8062 : this.field8066 + (DELUXE_CLIENT.player.getPitch() - this.field8066) * this.operation2840();
    }

    @Override
    protected void onEnable() {
        this.field8063 = 0L;
        this.field8067 = DELUXE_CLIENT.player;
        this.field8059 = DELUXE_CLIENT.player == null ? null : DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
        this.field8060 = this.field8059;
        if (DELUXE_CLIENT.player != null) {
            this.field8061 = DELUXE_CLIENT.player.getYaw();
            this.field8062 = DELUXE_CLIENT.player.getPitch();
        }
    }

    private float operation2840() {
        float floatValue1_2 = Math.min(1.0F, (float) (System.currentTimeMillis() - this.field8063) / field8081);
        return floatValue1_2 * floatValue1_2 * (field8082 - 2.0F * floatValue1_2);
    }

    public boolean operation2841() {
        return this.operation2846() && this.operation2838(1.0F).squaredDistanceTo(DELUXE_CLIENT.player.getEyePos()) > field8076;
    }

    public float operation2842() {
        return this.isEnabled() ? this.field8061 : this.field8065 + MathHelper.wrapDegrees(DELUXE_CLIENT.player.getYaw() - this.field8065) * this.operation2840();
    }

    @Override
    protected void onDisable() {
        if (this.field8059 != null) {
            this.field8063 = System.currentTimeMillis();
            this.field8064 = this.field8059;
            this.field8065 = this.field8061;
            this.field8066 = this.field8062;
        }
    }

    private FreeCamera() {
        this.field8058 = this.addSetting(new NumberSetting(field8070, field8071).operation2122(field8072, 2.0F).operation2121(field8073).operation2114(field8074));
    }

    public static FreeCamera getInstance() {
        if (field8057 == null) {
            field8057 = new FreeCamera();
        }
        return field8057;
    }

    public boolean operation2846() {
        return DELUXE_CLIENT.player != null && this.field8059 != null && (this.isEnabled() || System.currentTimeMillis() - this.field8063 < field8075);
    }
}
