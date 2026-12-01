package client.mixins;

import client.modules.movement.NoFall;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Dynamic.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class DynamicMixin {

    @Shadow
    private float dynamicDeltaTicks;

    @Inject(method = "beginRenderTick(J)I", at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/RenderTickCounter$Dynamic;dynamicDeltaTicks:F", opcode = 181, shift = Shift.AFTER))
    private void scaleGameTimeByTimerSpeed(long longValue1, CallbackInfoReturnable<Integer> value3) {
        this.dynamicDeltaTicks = this.dynamicDeltaTicks * NoFall.getInstance().operation2730();
    }
}
