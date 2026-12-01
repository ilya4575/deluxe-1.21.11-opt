package client.mixins;

import client.utils.WindowTitleManager;
import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.WindowSettings;
import net.minecraft.client.util.MonitorTracker;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Window.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class WindowMixin {

    @Shadow
    @Final
    private long handle;

    @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static String kimiko$forceInitialTitle(String text0) {
        return WindowTitleManager.getWindowTitle();
    }

    @ModifyVariable(method = "setTitle(Ljava/lang/String;)V", at = @At("HEAD"), argsOnly = true)
    private String kimiko$forceTitle(String text1) {
        return WindowTitleManager.getWindowTitle();
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void kimiko$applyDarkTitleBar(WindowEventHandler event1, MonitorTracker value2, WindowSettings set3, String text4, String text5, CallbackInfo value6) {
        WindowTitleManager.applyDarkTitleBar(this.handle);
    }
}
