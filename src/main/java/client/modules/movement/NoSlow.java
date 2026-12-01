package client.modules.movement;

import client.events.RecoveredType272;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType311;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

@ModuleInfo(name = "NoSlow", description = "Убирает замедление при использовании предметов.", category = Category.MOVEMENT)
public final class NoSlow extends Module {

    private static NoSlow instance;

    private final RecoveredType311 mode;

    private int grimTicks;

    private boolean akulaDropSent;

    private final EventListener<RecoveredType290> onTick;

    private final EventListener<RecoveredType272> onItemSlow;

    public static NoSlow getInstance() {
        if (instance == null) {
            instance = new NoSlow();
        }
        return instance;
    }

    private NoSlow() {
        this.mode = this.addSetting(new RecoveredType311(
                "Режим",
                "Способ обхода замедления.",
                "Grim Ticks",
                "Vanilla", "Grim Ticks", "Арбалет", "Akula"
        ));

        this.onTick = event -> {
            if (DELUXE_CLIENT.player == null) return;

            if (this.mode.is("Grim Ticks")) {
                if (DELUXE_CLIENT.player.isUsingItem()) {
                    this.grimTicks++;
                } else {
                    this.grimTicks = 0;
                }
            } else if (this.mode.is("Akula")) {
                boolean isEatingOffhand = DELUXE_CLIENT.player.isUsingItem()
                        && DELUXE_CLIENT.player.getActiveHand() == Hand.OFF_HAND
                        && DELUXE_CLIENT.player.getActiveItem().getUseAction() == UseAction.EAT;

                if (!isEatingOffhand) {
                    this.akulaDropSent = false;
                } else if (!this.akulaDropSent && DELUXE_CLIENT.player.currentScreenHandler == DELUXE_CLIENT.player.playerScreenHandler) {
                    RecoveredType118.clickSlot(45, 0, SlotActionType.THROW, false);
                    this.akulaDropSent = true;
                }
            }
        };

        this.onItemSlow = event -> {
            if (DELUXE_CLIENT.player == null) return;

            // Восстанавливаем спринт при движении вперед во время использования предмета
            DELUXE_CLIENT.player.setSprinting(DELUXE_CLIENT.player.input.hasForwardMovement());

            if (this.mode.is("Grim Ticks")) {
                if (this.grimTicks > 1) {
                    event.cancel();
                    this.grimTicks = 0;
                }
            } else if (this.mode.is("Арбалет")) {
                if (DELUXE_CLIENT.player.getMainHandStack().getItem() instanceof CrossbowItem) {
                    event.cancel();
                }
            } else if (this.mode.is("Vanilla")) {
                event.cancel();
            } else if (this.mode.is("Akula")
                    && DELUXE_CLIENT.player.isUsingItem()
                    && DELUXE_CLIENT.player.getActiveHand() == Hand.OFF_HAND) {
                event.cancel();
            }
        };
    }

    @Override
    protected void onDisable() {
        this.grimTicks = 0;
        this.akulaDropSent = false;
        super.onDisable();
    }

    public RecoveredType311 getMode() {
        return this.mode;
    }
}
