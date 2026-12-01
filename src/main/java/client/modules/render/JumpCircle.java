package client.modules.render;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.EventListener;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@ModuleInfo(name = "JumpCircle", description = "Светящийся круг на земле в месте прыжка.", category = Category.RENDER)
public final class JumpCircle extends Module {

    private static JumpCircle field5235;

    public RecoveredType2 field5236;

    public RecoveredType2 field5237;

    public RecoveredType2 field5238;

    public RecoveredType311 field5239;

    public BooleanSetting field5240;

    public RecoveredType2 field5241;

    public BooleanSetting field5242;

    public ColorSetting field5243;

    private final CopyOnWriteArrayList<JumpCircle.NestedType556> field5244 = new CopyOnWriteArrayList<>();

    private boolean field5245;

    private final EventListener<RecoveredType290> field5246 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (this.field5245 && !DELUXE_CLIENT.player.isOnGround() && DELUXE_CLIENT.player.getVelocity().y > field5283) {
                if (this.field5244.size() >= 16) {
                    this.field5244.remove(0);
                }
                float[] floatValue2 = new float[32];
                Vec3d position3 = new Vec3d(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.lastRenderY + field5284, DELUXE_CLIENT.player.getZ());
                double doubleValue4 = this.field5236.getValueRestored2128() + this.field5237.getValueRestored2128() * 2.0F + 1.0F;
                for (int index6 = 0; index6 < 32; index6++) {
                    BlockHitResult value7 = DELUXE_CLIENT.world.raycast(new RaycastContext(position3, new Vec3d(position3.x + Math.cos(index6 * field5285 / field5286) * doubleValue4, position3.y, position3.z + Math.sin(index6 * field5287 / field5288) * doubleValue4), ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.player));
                    floatValue2[index6] = value7.getType() == Type.MISS ? field5289 : (float) value7.getPos().distanceTo(position3);
                }
                this.field5244.add(new JumpCircle.NestedType556(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.lastRenderY, DELUXE_CLIENT.player.getZ(), System.currentTimeMillis(), floatValue2));
            }
            this.field5245 = DELUXE_CLIENT.player.isOnGround();
            this.field5244.removeIf(value1x -> (float) (System.currentTimeMillis() - value1x.bornMs()) > this.field5241.getValueRestored2128());
        }
    };

    private static final String field5247 = "Кольцо";

    private static final String field5248 = "Радиус";

    private static final String field5249 = "Радиус круга в блоках.";

    private static final double field5250 = 1.5;

    private static final double field5251 = 0.5;

    private static final double field5252 = 4.0;

    private static final double field5253 = 0.1;

    private static final String field5254 = "Свечение";

    private static final String field5255 = "Мягкость дистанс-поля кольца.";

    private static final double field5256 = 0.35;

    private static final double field5257 = 0.05;

    private static final double field5258 = 1.5;

    private static final double field5259 = 0.05;

    private static final String field5260 = "Волна радиуса";

    private static final String field5261 = "Радиус расходится волной от точки прыжка, а не статичен.";

    private static final String field5262 = "Время жизни";

    private static final String field5263 = "Сколько миллисекунд живёт круг.";

    private static final double field5264 = 600.0;

    private static final double field5265 = 300.0;

    private static final double field5266 = 3000.0;

    private static final double field5267 = 50.0;

    private static final String field5268 = "Искажение";

    private static final String field5269 = "Искажение";

    private static final String field5270 = "Сила преломления картинки.";

    private static final double field5271 = 0.35;

    private static final double field5272 = 0.05;

    private static final String field5273 = "Эффект";

    private static final String field5274 = "Как искажать картинку: волна вокруг кольца или вода с тенью.";

    private static final String field5275 = "Волна";

    private static final String field5276 = "Волна";

    private static final String field5277 = "Вода";

    private static final String field5278 = "Цвет";

    private static final String field5279 = "Свой цвет";

    private static final String field5280 = "Использовать свой цвет вместо ACCENT.";

    private static final String field5281 = "Цвет";

    private static final String field5282 = "Цвет круга.";

    private static final double field5283 = 0.3;

    private static final double field5284 = 0.6;

    private static final double field5285 = Math.PI;

    private static final double field5286 = 16.0;

    private static final double field5287 = Math.PI;

    private static final double field5288 = 16.0;

    private static final float field5289 = 999.0F;

    public CopyOnWriteArrayList<JumpCircle.NestedType556> getField5244() {
        return this.field5244;
    }

    @Override
    protected void onDisable() {
        this.field5244.clear();
    }

    private JumpCircle() {
        this.addSetting(new SeparatorSetting(field5247));
        this.field5236 = this.addSetting(new RecoveredType2(field5248, field5249, field5250, field5251, field5252, field5253));
        this.field5237 = this.addSetting(new RecoveredType2(field5254, field5255, field5256, field5257, field5258, field5259));
        this.field5240 = this.addSetting(new BooleanSetting(field5260, field5261, true));
        this.field5241 = this.addSetting(new RecoveredType2(field5262, field5263, field5264, field5265, field5266, field5267));
        this.addSetting(new SeparatorSetting(field5268));
        this.field5238 = this.addSetting(new RecoveredType2(field5269, field5270, field5271, 0.0, 1.0, field5272));
        this.field5239 = this.addSetting(new RecoveredType311(field5273, field5274, field5275, field5276, field5277));
        this.addSetting(new SeparatorSetting(field5278));
        this.field5242 = this.addSetting(new BooleanSetting(field5279, field5280, false));
        this.field5243 = this.addSetting(new ColorSetting(field5281, field5282));
        this.field5243.operation3277(() -> this.field5242.isValueRestored1601());
    }

    public float operation2100(JumpCircle.NestedType556 value1_2) {
        return Math.min(1.0F, (float) (System.currentTimeMillis() - value1_2.bornMs()) / this.field5241.getValueRestored2128());
    }

    public static JumpCircle getInstance() {
        if (field5235 == null) {
            field5235 = new JumpCircle();
        }
        return field5235;
    }

    public record NestedType556(double x, double y, double field5292, long bornMs, float[] wallDistBlocks) {

        public double field5291() {
            return this.y;
        }

        public double field5290() {
            return this.x;
        }
    }
}
