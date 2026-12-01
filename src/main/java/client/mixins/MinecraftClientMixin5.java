package client.mixins;

import client.DeluxeClient;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MinecraftClient.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class MinecraftClientMixin5 {

    @Unique
    private boolean rendersThisFrame = true;

    @WrapWithCondition(method = "render(Z)V", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearColorAndDepthTextures(Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V"))
    private boolean skipClearOnSyncedFrame(CommandEncoder value1, GpuTexture value2, int intValue3, GpuTexture value4, double doubleValue5) {
        this.rendersThisFrame = DeluxeClient.inst().framelibrary().operation3224();
        return this.rendersThisFrame;
    }

    @WrapWithCondition(method = "render(Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;render(Lnet/minecraft/client/render/RenderTickCounter;Z)V"))
    private boolean skipRenderOnSyncedFrame(GameRenderer value1_2, RenderTickCounter value2_2, boolean flag3) {
        return this.rendersThisFrame;
    }
}
