package client.modules.render;

import client.events.RecoveredType202;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.settings.ColorSetting;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType230;
import client.utils.RecoveredType323;
import client.utils.RecoveredType44;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType94;
import java.awt.Color;
import java.util.HashMap;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;

@ModuleInfo(name = "Arrows", description = "Кольцо стрелок вокруг прицела показывает, куда повернуться до игрока.", category = Category.RENDER)
public final class Arrows extends Module {

    private static Arrows field645;

    public RecoveredType197 field646;

    public ColorSetting field647;

    public RecoveredType311 field648;

    public BooleanSetting field649;

    public RecoveredType2 field650;

    public RecoveredType2 field651;

    public BooleanSetting field652;

    public RecoveredType2 field653;

    public BooleanSetting field654;

    public RecoveredType2 field655;

    private float field656;

    private final HashMap<Integer, float[]> field657;

    private final EventListener<RecoveredType202> field658;

    private static final float field659 = 50.0F;

    private static final String field660 = "Кого показывать";

    private static final String field661 = "На кого вести стрелки.";

    private static final String field662 = "Игроки";

    private static final String field663 = "Друзья";

    private static final String field664 = "Мобы";

    private static final String field665 = "Игроки";

    private static final String field666 = "Друзья";

    private static final String field667 = "Цвет друзей";

    private static final String field668 = "Каким цветом вести стрелку на друга.";

    private static final String field669 = "Рендерить в 3д";

    private static final String field670 = "Кладёт кольцо стрелок на плоскость по наклону взгляда.";

    private static final String field671 = "Размер";

    private static final String field672 = "Размер стрелки.";

    private static final double field673 = 15.0;

    private static final double field674 = 6.0;

    private static final double field675 = 40.0;

    private static final double field676 = 0.5;

    private static final String field677 = "Радиус";

    private static final String field678 = "Радиус кольца стрелок.";

    private static final double field679 = 50.0;

    private static final double field680 = 25.0;

    private static final double field681 = 150.0;

    private static final double field682 = 0.1;

    private static final String field683 = "Менять при спринте";

    private static final String field684 = "Разводить кольцо шире, пока бежишь.";

    private static final String field685 = "Радиус при спринте";

    private static final String field686 = "Радиус кольца во время спринта.";

    private static final double field687 = 100.0;

    private static final double field688 = 25.0;

    private static final double field689 = 150.0;

    private static final double field690 = 0.1;

    private static final String field691 = "Менять в меню";

    private static final String field692 = "Разводить кольцо шире с открытым инвентарём или контейнером.";

    private static final String field693 = "Радиус в меню";

    private static final String field694 = "Радиус кольца с открытым инвентарём или контейнером.";

    private static final double field695 = 130.0;

    private static final double field696 = 25.0;

    private static final double field697 = 150.0;

    private static final double field698 = 0.1;

    private static final String field699 = "assets/deluxe/textures/images/arrow_nav_hollow.png";

    private static final float field700 = 90.0F;

    private static final String field701 = "Друзья";

    private static final String field702 = "Игроки";

    private static final String field703 = "Мобы";

    private static final float field704 = 52.0F;

    private static final float field705 = 90.0F;

    private static final float field706 = -60.0F;

    private static final float field707 = 60.0F;

    private static final float field708 = 0.01F;

    @Override
    protected void onDisable() {
        this.field657.clear();
    }

    private boolean operation680(LivingEntity entity1) {
        if (entity1 == DELUXE_CLIENT.player || entity1 instanceof ArmorStandEntity || !entity1.isAlive()) {
            return false;
        } else if (entity1 instanceof PlayerEntity player2) {
            return RecoveredType191.operation2041(player2.getGameProfile().name()) ? this.field646.operation3993(field701) : this.field646.operation3993(field702);
        } else {
            return this.field646.operation3993(field703);
        }
    }

    private Arrows() {
        this.field656 = field659;
        this.field657 = new HashMap<>();
        this.field658 = value1 -> {
            if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                float floatValue2_2 = MathHelper.clamp(field704 / Math.max(1, DELUXE_CLIENT.getCurrentFps()), 0.0F, 1.0F);
                float floatValue3_2 = value1.getField5233() / 2.0F * RecoveredType70.operation3202() / RecoveredType70.operation3203();
                float floatValue4 = value1.getField5234() / 2.0F * RecoveredType70.operation3202() / RecoveredType70.operation3203();
                this.field656 = this.field656 + ((this.field654.isValueRestored1601() && DELUXE_CLIENT.currentScreen instanceof HandledScreen ? this.field655.getValueRestored2128() : (this.field652.isValueRestored1601() && DELUXE_CLIENT.player.isSprinting() ? this.field653.getValueRestored2128() : this.field651.getValueRestored2128())) - this.field656) * floatValue2_2;
                float floatValue5 = (float) Math.toRadians(RecoveredType230.operation4555());
                RecoveredType44.setField2083(value1.getField5231());
                if (this.field649.isValueRestored1601()) {
                    RecoveredType44.operation1136(floatValue3_2, floatValue4, 1.0F, MathHelper.cos(Math.toRadians(MathHelper.clamp(-RecoveredType230.operation4553() + field705, field706, field707))));
                }
                for (Entity entity7 : DELUXE_CLIENT.world.getEntities()) {
                    if (entity7 instanceof LivingEntity entity8 && this.operation680(entity8)) {
                        double doubleValue9 = entity8.getLerpedPos(value1.getField5232()).x - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
                        double doubleValue11 = entity8.getLerpedPos(value1.getField5232()).z - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
                        float floatValue13 = (float) Math.toDegrees(Math.atan2(-(doubleValue11 * MathHelper.cos(floatValue5) - doubleValue9 * MathHelper.sin(floatValue5)), -(doubleValue9 * MathHelper.cos(floatValue5) + doubleValue11 * MathHelper.sin(floatValue5))));
                        float floatValue14 = entity8 instanceof PlayerEntity player15 && RecoveredType191.operation2041(player15.getGameProfile().name()) ? 1.0F : 0.0F;
                        float[] floatValue16 = this.field657.computeIfAbsent(entity8.getId(), value2x -> new float[] { floatValue13, 0.0F, floatValue14 });
                        floatValue16[0] = MathHelper.lerpAngleDegrees(floatValue2_2, floatValue16[0], floatValue13);
                        floatValue16[1] += (1.0F - floatValue16[1]) * floatValue2_2;
                        floatValue16[2] += (floatValue14 - floatValue16[2]) * floatValue2_2;
                        this.operation684(floatValue16, floatValue3_2, floatValue4);
                    }
                }
                this.field657.entrySet().removeIf(value4x -> {
                    if (DELUXE_CLIENT.world.getEntityById(value4x.getKey()) instanceof LivingEntity entity5x && this.operation680(entity5x)) {
                        return false;
                    } else {
                        value4x.getValue()[1] -= ((float[]) value4x.getValue())[1] * floatValue2_2;
                        this.operation684(value4x.getValue(), floatValue3_2, floatValue4);
                        return value4x.getValue()[1] < field708;
                    }
                });
                if (this.field649.isValueRestored1601()) {
                    RecoveredType44.operation1134();
                }
            }
        };
        this.field646 = this.addSetting(new RecoveredType197(field660, field661, new String[] { field662, field663, field664 }, field665, field666));
        this.field647 = this.addSetting(new ColorSetting(field667, field668, new Color(60, 232, 107)));
        this.field649 = this.addSetting(new BooleanSetting(field669, field670, false));
        this.field650 = this.addSetting(new RecoveredType2(field671, field672, field673, field674, field675, field676));
        this.field651 = this.addSetting(new RecoveredType2(field677, field678, field679, field680, field681, field682));
        this.field652 = this.addSetting(new BooleanSetting(field683, field684, true));
        this.field653 = this.addSetting(new RecoveredType2(field685, field686, field687, field688, field689, field690));
        this.field653.operation3277(() -> this.field652.isValueRestored1601());
        this.field654 = this.addSetting(new BooleanSetting(field691, field692, true));
        this.field655 = this.addSetting(new RecoveredType2(field693, field694, field695, field696, field697, field698));
        this.field655.operation3277(() -> this.field654.isValueRestored1601());
    }

    private void operation684(float[] floatValue1, float floatValue2, float floatValue3) {
        float floatValue4_2 = floatValue2 + this.field656 * MathHelper.cos(Math.toRadians(floatValue1[0])) - this.field650.getValueRestored2128() / 2.0F;
        float floatValue5_2 = floatValue3 + this.field656 * MathHelper.sin(Math.toRadians(floatValue1[0])) - this.field650.getValueRestored2128() / 2.0F;
        RecoveredType94.operation3351(field699, floatValue4_2, floatValue5_2, this.field650.getValueRestored2128(), 0.0F, floatValue1[0] + field700, floatValue4_2 + this.field650.getValueRestored2128() / 2.0F, floatValue5_2 + this.field650.getValueRestored2128() / 2.0F, RecoveredType323.operation2922(RecoveredType323.operation2924(RecoveredType7.field403, this.field647.getArgbRestored5027(), floatValue1[2]), floatValue1[1]));
    }

    public static Arrows getInstance() {
        if (field645 == null) {
            field645 = new Arrows();
        }
        return field645;
    }
}
