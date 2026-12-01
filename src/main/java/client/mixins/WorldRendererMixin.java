package client.mixins;

import client.modules.render.BlockOverlay;
import client.modules.render.CustomWorld;
import client.modules.render.Tags;
import client.utils.RecoveredType226;
import client.utils.RecoveredType308;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class WorldRendererMixin {

    @Shadow
    private Framebuffer entityOutlineFramebuffer;

    private boolean playersMaskFilled;

    @Shadow
    protected abstract boolean canDrawEntityOutlines();

    @Inject(method = "renderSky(Lnet/minecraft/client/render/FrameGraphBuilder;Lnet/minecraft/client/render/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At("HEAD"), cancellable = true)
    private void replaceVanillaSky(FrameGraphBuilder value1, Camera value2, GpuBufferSlice buffer3, CallbackInfo value4) {
        if (CustomWorld.getInstance().operation2892()) {
            value4.cancel();
        }
    }

    @Inject(method = "renderTargetBlockOutline(Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/util/math/MatrixStack;ZLnet/minecraft/client/render/state/WorldRenderState;)V", at = @At("HEAD"), cancellable = true)
    private void skipVanillaOutlineForBlockOverlay(Immediate value1_2, MatrixStack matrices2, boolean flag3, WorldRenderState value4_2, CallbackInfo value5) {
        if (BlockOverlay.getInstance().isEnabled()) {
            value5.cancel();
        }
    }

    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/state/WorldRenderState;hasOutline:Z"))
    private boolean skipVanillaGlowPostChain(boolean flag1) {
        if (Tags.getInstance().operation505()) {
            this.playersMaskFilled = flag1;
            return false;
        } else {
            return flag1;
        }
    }

    @Inject(method = "drawEntityOutlinesFramebuffer()V", at = @At("HEAD"), cancellable = true)
    private void drawPlayersShaderInsteadOfGlowBlit(CallbackInfo value1_3) {
        if (!Tags.getInstance().operation505()) {
            RecoveredType308.getInstance().operation4967();
        } else {
            value1_3.cancel();
            RecoveredType308.getInstance().operation4966(this.entityOutlineFramebuffer);
            if (this.playersMaskFilled && Tags.getInstance().field11.isValueRestored1601()) {
                RecoveredType308.getInstance().operation4977(this.entityOutlineFramebuffer);
            }
            RecoveredType226.getInstance().operation4541();
        }
    }
}
