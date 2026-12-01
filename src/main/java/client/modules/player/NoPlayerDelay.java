package client.modules.player;

import client.events.RecoveredType290;
import client.mixins.LivingEntityAccessor;
import client.mixins.MinecraftClientAccessor3;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;
import client.utils.EventListener;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.GlassBottleItem;

@ModuleInfo(name = "NoPlayerDelay", description = "Убирает выбранные задержки действий игрока.", category = Category.PLAYER)
public final class NoPlayerDelay extends Module {

    private static NoPlayerDelay field3210;

    public RecoveredType197 field3211;

    private final EventListener<RecoveredType290> field3212 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (this.field3211.operation3993(field3219)) {
                ((LivingEntityAccessor) DELUXE_CLIENT.player).setNoJumpDelay(0);
            }
            if (DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof BlockItem && this.field3211.operation3993(field3220) || DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof ExperienceBottleItem && this.field3211.operation3993(field3221) || DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof GlassBottleItem && this.field3211.operation3993(field3222)) {
                ((MinecraftClientAccessor3) DELUXE_CLIENT).setRightClickDelay(0);
            }
        }
    };

    private static final String field3213 = "Задержки";

    private static final String field3214 = "Где отключать задержку.";

    private static final String field3215 = "Ставка блоков";

    private static final String field3216 = "Прыжок";

    private static final String field3217 = "Пузырьки опыта";

    private static final String field3218 = "Бутыльки без воды";

    private static final String field3219 = "Прыжок";

    private static final String field3220 = "Ставка блоков";

    private static final String field3221 = "Пузырьки опыта";

    private static final String field3222 = "Бутыльки без воды";

    private NoPlayerDelay() {
        this.field3211 = this.addSetting(new RecoveredType197(field3213, field3214, new String[] { field3215, field3216, field3217, field3218 }));
    }

    public static NoPlayerDelay getInstance() {
        if (field3210 == null) {
            field3210 = new NoPlayerDelay();
        }
        return field3210;
    }
}
