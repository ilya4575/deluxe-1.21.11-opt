package client.modules.movement;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.utils.EventListener;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UseEffectsComponent;

@ModuleInfo(name = "AutoSprint", description = "Автоспринт: не теряет скорость при ударе и умеет игнорить слепоту.", category = Category.MOVEMENT)
public final class AutoSprint extends Module {

    private static AutoSprint field11050;

    public BooleanSetting field11051;

    public BooleanSetting field11052;

    private final EventListener<RecoveredType290> field11053 = value0 -> {
        if (DELUXE_CLIENT.player != null) {
            DELUXE_CLIENT.player.setSprinting(DELUXE_CLIENT.player.input.hasForwardMovement() && !DELUXE_CLIENT.player.hasBlindnessEffect() && (DELUXE_CLIENT.player.hasVehicle() ? DELUXE_CLIENT.player.getVehicle().canSprintAsVehicle() && DELUXE_CLIENT.player.getVehicle().isLogicalSideForUpdatingMovement() : DELUXE_CLIENT.player.getHungerManager().canSprint() || DELUXE_CLIENT.player.getAbilities().allowFlying) && (DELUXE_CLIENT.player.getAbilities().flying || !DELUXE_CLIENT.player.isPartlyTouchingWater()) && (!DELUXE_CLIENT.player.isUsingItem() || ((UseEffectsComponent) DELUXE_CLIENT.player.getActiveItem().getOrDefault(DataComponentTypes.USE_EFFECTS, UseEffectsComponent.DEFAULT)).canSprint()) && (!DELUXE_CLIENT.player.isGliding() || DELUXE_CLIENT.player.isSubmergedInWater()) && (!DELUXE_CLIENT.player.shouldSlowDown() || DELUXE_CLIENT.player.isSubmergedInWater()));
        }
    };

    private static final String field11054 = "Кип спринт";

    private static final String field11055 = "Не сбрасывать скорость спринта при ударе.";

    private static final String field11056 = "Игнор слепоты";

    private static final String field11057 = "Спринтить даже под эффектом слепоты.";

    private AutoSprint() {
        this.field11051 = this.addSetting(new BooleanSetting(field11054, field11055, false));
        this.field11052 = this.addSetting(new BooleanSetting(field11056, field11057, false));
    }

    public boolean operation3749() {
        return this.isEnabled() && this.field11051.isValueRestored1601();
    }

    public static AutoSprint getInstance() {
        if (field11050 == null) {
            field11050 = new AutoSprint();
        }
        return field11050;
    }

    public boolean operation3752() {
        return this.isEnabled() && this.field11052.isValueRestored1601();
    }
}
