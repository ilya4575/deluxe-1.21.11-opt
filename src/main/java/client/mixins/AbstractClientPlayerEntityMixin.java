package client.mixins;

import client.modules.misc.YTMODE;
import client.modules.render.CameraFeature;
import client.modules.render.NoRender;
import client.utils.MinecraftAccess;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class AbstractClientPlayerEntityMixin implements MinecraftAccess {

    private static final String field17854 = "Эффекты FOV";

    @Inject(method = "getFovMultiplier(ZF)F", at = @At("HEAD"), cancellable = true)
    private void overrideFovModifier(boolean flag1, float floatValue2, CallbackInfoReturnable<Float> value3) {
        if (CameraFeature.getInstance().operation1789() > 0.0F) {
            value3.setReturnValue(CameraFeature.getInstance().operation1789());
        } else if (NoRender.getInstance().operation3085(field17854)) {
            value3.setReturnValue(1.0F);
        }
    }

    @Inject(method = "getSkin()Lnet/minecraft/entity/player/SkinTextures;", at = @At("HEAD"), cancellable = true)
    private void wearMySkinOnEveryone(CallbackInfoReturnable<SkinTextures> value1) {
        if (YTMODE.getInstance().isEnabled() && DELUXE_CLIENT.player != null && (Object) (Object) this != DELUXE_CLIENT.player) {
            value1.setReturnValue(DELUXE_CLIENT.player.getSkin());
        }
    }
}
