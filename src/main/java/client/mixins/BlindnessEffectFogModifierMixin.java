package client.mixins;

import client.modules.render.NoRender;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.BlindnessEffectFogModifier;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlindnessEffectFogModifier.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class BlindnessEffectFogModifierMixin {

    private static final String field17825 = "Туман слепоты";

    @Inject(method = "applyStartEndModifier(Lnet/minecraft/client/render/fog/FogData;Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/world/ClientWorld;FLnet/minecraft/client/render/RenderTickCounter;)V", at = @At("TAIL"))
    private void removeBlindnessFog(FogData value1, Camera value2, ClientWorld value3, float floatValue4, RenderTickCounter value5, CallbackInfo value6) {
        if (NoRender.getInstance().operation3085(field17825)) {
            value1.environmentalStart = floatValue4;
            value1.environmentalEnd = floatValue4;
            value1.skyEnd = 1.0F;
            value1.cloudEnd = 1.0F;
        }
    }
}
