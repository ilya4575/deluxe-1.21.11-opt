package client.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/client/realms/util/PeriodicRunnerFactory$RunnersManager")
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class MinecraftMixin4 {

    @Inject(method = "runAll()V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsTick(CallbackInfo value1) {
        value1.cancel();
    }
}
