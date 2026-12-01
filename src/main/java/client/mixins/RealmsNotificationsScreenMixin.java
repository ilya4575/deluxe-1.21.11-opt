package client.mixins;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.realms.gui.screen.RealmsNotificationsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RealmsNotificationsScreen.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class RealmsNotificationsScreenMixin {

    @Inject(method = "init()V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsInit(CallbackInfo value1) {
        value1.cancel();
    }

    @Inject(method = "onDisplayed()V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsAdded(CallbackInfo value1_2) {
        value1_2.cancel();
    }

    @Inject(method = "tick()V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsPolling(CallbackInfo value1_3) {
        value1_3.cancel();
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true)
    private void stopRealmsRender(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4, CallbackInfo value5) {
        value5.cancel();
    }
}
