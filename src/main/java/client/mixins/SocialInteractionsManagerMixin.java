package client.mixins;

import java.util.UUID;
import net.minecraft.client.network.SocialInteractionsManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SocialInteractionsManager.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class SocialInteractionsManagerMixin {

    @Inject(method = "isPlayerBlocked(Ljava/util/UUID;)Z", at = @At("HEAD"), cancellable = true)
    private void skipBlockingBlocklistFetch(UUID value1, CallbackInfoReturnable<Boolean> value2) {
        value2.setReturnValue(false);
    }
}
