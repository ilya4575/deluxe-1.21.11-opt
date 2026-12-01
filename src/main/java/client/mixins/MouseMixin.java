package client.mixins;

import client.modules.combat.ItemHelper;
import client.modules.player.ServerHelper;
import net.minecraft.client.Mouse;
import net.minecraft.entity.player.PlayerInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Mouse.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class MouseMixin {

    @Redirect(method = "onMouseScroll(JDD)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerInventory;setSelectedSlot(I)V"))
    private void skipBlockedScrollSlots(PlayerInventory value1, int intValue2) {
        value1.setSelectedSlot(ItemHelper.getInstance().operation2946() ? value1.getSelectedSlot() : ServerHelper.getInstance().operation4058(value1.getSelectedSlot(), intValue2));
    }
}
