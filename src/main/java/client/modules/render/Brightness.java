package client.modules.render;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

@ModuleInfo(name = "Brightness", description = "Убирает темноту: поднимает гамму мира или вешает ночное зрение.", category = Category.RENDER)
public final class Brightness extends Module {

    private static Brightness field11348;

    public RecoveredType311 field11349;

    public RecoveredType2 field11350;

    private boolean field11351;

    private final EventListener<RecoveredType290> field11352 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (this.field11349.operation5067(field11363)) {
                DELUXE_CLIENT.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 0, false, false));
                this.field11351 = true;
            } else if (this.field11351) {
                DELUXE_CLIENT.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
                this.field11351 = false;
            }
        }
    };

    private static final String field11353 = "Освещение";

    private static final String field11354 = "Чем светить в темноте.";

    private static final String field11355 = "Гамма";

    private static final String field11356 = "Гамма";

    private static final String field11357 = "Зелье";

    private static final String field11358 = "Сила гаммы";

    private static final String field11359 = "Во сколько раз поднять яркость мира.";

    private static final double field11360 = 5.0;

    private static final double field11361 = 15.0;

    private static final double field11362 = 0.1;

    private static final String field11363 = "Зелье";

    private static final String field11364 = "Гамма";

    public static Brightness getInstance() {
        if (field11348 == null) {
            field11348 = new Brightness();
        }
        return field11348;
    }

    @Override
    protected void onDisable() {
        if (DELUXE_CLIENT.player != null && this.field11351) {
            DELUXE_CLIENT.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
        this.field11351 = false;
    }

    private Brightness() {
        this.field11349 = this.addSetting(new RecoveredType311(field11353, field11354, field11355, field11356, field11357));
        this.field11350 = this.addSetting(new RecoveredType2(field11358, field11359, field11360, 1.0, field11361, field11362));
        this.field11350.operation3277(() -> this.field11349.operation5067(field11364));
    }
}
