package client.mixins;

import client.modules.player.NoPush;
import client.utils.MinecraftAccess;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.world.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldBorder.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class WorldBorderMixin implements MinecraftAccess {

    private static final String field17899 = "Граница мира";

    @Inject(method = "canCollide(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Box;)Z", at = @At("HEAD"), cancellable = true)
    private void removeBorderPush(Entity entity1, Box value2, CallbackInfoReturnable<Boolean> value3) {
        if (entity1 == DELUXE_CLIENT.player && NoPush.getInstance().operation3942(field17899)) {
            value3.setReturnValue(false);
        }
    }
}
