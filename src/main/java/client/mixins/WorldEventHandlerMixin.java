package client.mixins;

import client.events.EventBus;
import client.events.RecoveredType252;
import client.utils.RecoveredType164;
import client.utils.RecoveredType19;
import net.minecraft.client.world.WorldEventHandler;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldEventHandler.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class WorldEventHandlerMixin {

    @Inject(method = { "processWorldEvent(ILnet/minecraft/util/math/BlockPos;I)V", "processGlobalEvent(ILnet/minecraft/util/math/BlockPos;I)V" }, at = @At("HEAD"))
    private void firePotionSplash(int intValue1, BlockPos value2, int intValue3, CallbackInfo value4) {
        if (intValue1 == 2002 || intValue1 == 2007) {
            RecoveredType19 value5 = RecoveredType19.operation721(value2, intValue3);
            if (value5 != null) {
                RecoveredType164.operation1904(value5, value2);
            }
            if (EventBus.getInstance().hasListeners(RecoveredType252.class)) {
                EventBus.getInstance().post(new RecoveredType252(intValue3, value2));
            }
        }
    }
}
