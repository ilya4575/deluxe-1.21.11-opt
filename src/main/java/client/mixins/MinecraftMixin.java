package client.mixins;

import client.modules.render.NoRender;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/client/gui/hud/InGameHud$HeartType")
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class MinecraftMixin {

    private static final String field17826 = "Иссушающие сердца";

    private static final String TEXT_WITHERED = "WITHERED";

    private static final String TEXT_NORMAL = "NORMAL";

    @Inject(method = "fromPlayerState(Lnet/minecraft/entity/player/PlayerEntity;)Lnet/minecraft/client/gui/hud/InGameHud$HeartType;", at = @At("RETURN"), cancellable = true)
    private static void removeWitherHearts(PlayerEntity player0, CallbackInfoReturnable<Object> value1) {
        if (NoRender.getInstance().operation3085(field17826) && value1.getReturnValue() instanceof Enum value2 && value2.name().equals(TEXT_WITHERED)) {
            value1.setReturnValue(Enum.valueOf(value2.getClass(), TEXT_NORMAL));
        }
    }
}
