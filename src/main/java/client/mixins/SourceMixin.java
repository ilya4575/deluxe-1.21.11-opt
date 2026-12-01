package client.mixins;

import client.modules.misc.BassBoost;
import net.minecraft.client.sound.Source;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Source.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class SourceMixin {

    @Shadow
    @Final
    private int pointer;

    @Inject(method = "play()V", at = @At("HEAD"))
    private void attachBassBoost(CallbackInfo value1) {
        BassBoost.operation1476(this.pointer);
    }
}
