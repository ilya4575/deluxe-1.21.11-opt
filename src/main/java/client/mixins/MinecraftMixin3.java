package client.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/client/realms/util/PeriodicRunnerFactory$PeriodicRunner")
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class MinecraftMixin3 {

    @Inject(method = "run(J)V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsUpdate(long longValue1, CallbackInfo value3) {
        value3.cancel();
    }
}
