package client.mixins;

import client.modules.misc.BotManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class MinecraftClientMixin8 {

    @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundScreen(Screen value1, CallbackInfo value2) {
        if (BotManager.isField16061()) {
            value2.cancel();
        }
    }

    @Inject(method = "setScreenAndRender(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundForcedScreen(Screen value1_2, CallbackInfo value2_2) {
        if (BotManager.isField16061()) {
            value2_2.cancel();
        }
    }

    @Inject(method = "setWorld(Lnet/minecraft/client/world/ClientWorld;Z)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundLevelEngines(ClientWorld value1_3, boolean flag2, CallbackInfo value3) {
        if (BotManager.isField16061()) {
            value3.cancel();
        }
    }

    @Inject(method = "setCameraEntity(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundCamera(Entity entity1, CallbackInfo value2_3) {
        if (BotManager.isField16061()) {
            value2_3.cancel();
        }
    }

    @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;ZZ)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundDisconnect(Screen value1_4, boolean flag2_2, boolean flag3, CallbackInfo value4) {
        if (BotManager.isField16061()) {
            value4.cancel();
        }
    }

    @Inject(method = "enterReconfiguration(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
    private void clearBackgroundLevelOnly(Screen value1_5, CallbackInfo value2_4) {
        if (BotManager.isField16061()) {
            if (((MinecraftClient) (Object) this).getNetworkHandler() != null) {
                ((MinecraftClient) (Object) this).getNetworkHandler().clearWorld();
            }
            ((MinecraftClient) (Object) this).world = null;
            ((MinecraftClient) (Object) this).player = null;
            ((MinecraftClient) (Object) this).interactionManager = null;
            value2_4.cancel();
        }
    }
}
