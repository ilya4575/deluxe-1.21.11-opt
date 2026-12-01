package client.mixins;

import client.utils.RecoveredType16;
import client.utils.RecoveredType236;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(MinecraftClient.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class MinecraftClientMixin6 {

    @Unique
    private static boolean deluxe$loadingShown;

    @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), argsOnly = true)
    private Screen replaceTitleScreen(Screen value1) {
        if (!(value1 instanceof TitleScreen) || value1 instanceof RecoveredType236) {
            return value1;
        } else if (!deluxe$loadingShown) {
            deluxe$loadingShown = true;
            return new RecoveredType16();
        } else {
            return new RecoveredType236();
        }
    }

    @ModifyVariable(method = "setScreenAndRender(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), argsOnly = true)
    private Screen replaceQuitWorldTitleScreen(Screen value1_2) {
        return (Screen) (value1_2 instanceof TitleScreen && !(value1_2 instanceof RecoveredType236) ? new RecoveredType236() : value1_2);
    }
}
