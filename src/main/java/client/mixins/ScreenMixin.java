package client.mixins;

import client.modules.render.ShulkerPreview;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ScreenMixin {

    @Inject(method = "renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
    private void renderShulkerToolip(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4, CallbackInfo value5) {
        if ((Object) (Object) this instanceof HandledScreen value6) {
            if (((HandledScreenAccessor) value6).hoveredSlot() != null && ((HandledScreenAccessor) value6).hoveredSlot().hasStack()) {
                ShulkerPreview.getInstance().operation2402(drawContext1, ((HandledScreenAccessor) value6).hoveredSlot().getStack(), intValue2, intValue3);
            }
        }
    }
}
