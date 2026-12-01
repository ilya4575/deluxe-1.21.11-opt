package client.mixins;

import client.modules.render.Tags;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityRenderer.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class PlayerEntityRendererMixin {

    @Inject(method = "hasLabel(Lnet/minecraft/entity/PlayerLikeEntity;D)Z", at = @At("HEAD"), cancellable = true)
    private void hideVanillaNameTag(PlayerLikeEntity entity1, double doubleValue2, CallbackInfoReturnable<Boolean> value4) {
        if (Tags.getInstance().isEnabled() && entity1 instanceof AbstractClientPlayerEntity) {
            value4.setReturnValue(false);
        }
    }
}
