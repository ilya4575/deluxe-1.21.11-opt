package client.mixins;

import client.modules.misc.BassBoost;
import client.modules.render.NoRender;
import java.util.Map;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import net.minecraft.client.sound.Channel.SourceManager;
import net.minecraft.client.sound.SoundSystem.PlayResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundSystem.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class SoundSystemMixin {

    @Shadow
    @Final
    private Map<SoundInstance, SourceManager> sources;

    @Shadow
    public abstract void stop(SoundInstance value1);

    @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)Lnet/minecraft/client/sound/SoundSystem$PlayResult;", at = @At("HEAD"), cancellable = true)
    private void muteSounds(SoundInstance value1_2, CallbackInfoReturnable<PlayResult> value2) {
        if (NoRender.getInstance().operation3087(value1_2)) {
            value2.setReturnValue(PlayResult.NOT_STARTED);
        }
    }

    @Inject(method = "tick(Z)V", at = @At("HEAD"))
    private void stopMutedPlayingSounds(boolean flag1, CallbackInfo value2_2) {
        NoRender value3 = NoRender.getInstance();
        if (value3.isEnabled()) {
            for (SoundInstance value5 : this.sources.keySet()) {
                if (value3.operation3087(value5)) {
                    this.stop(value5);
                }
            }
        }
    }

    @Inject(method = "stop()V", at = @At("HEAD"))
    private void forgetBassChain(CallbackInfo value1_3) {
        BassBoost.operation1474();
    }
}
