package client.mixins;

import client.utils.RecoveredType331;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SpecialGuiElementRenderer.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class SpecialGuiElementRendererMixin {

    private static final float field17897 = 0.999F;

    private static final float field17898 = 255.0F;

    @ModifyArg(method = "renderElement(Lnet/minecraft/client/gui/render/state/special/SpecialGuiElementRenderState;Lnet/minecraft/client/gui/render/state/GuiRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/state/TexturedQuadGuiElementRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/texture/TextureSetup;Lorg/joml/Matrix3x2f;IIIIFFFFILnet/minecraft/client/gui/ScreenRect;Lnet/minecraft/client/gui/ScreenRect;)V"), index = 11)
    private int fadeCosmeticModel(int intValue1) {
        float floatValue2 = RecoveredType331.modelAlpha();
        if (floatValue2 >= field17897) {
            return intValue1;
        } else {
            int intValue3 = Math.round(Math.max(0.0F, floatValue2) * field17898);
            return intValue3 << 24 | intValue3 << 16 | intValue3 << 8 | intValue3;
        }
    }
}
