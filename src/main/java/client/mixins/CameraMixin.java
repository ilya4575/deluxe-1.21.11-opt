package client.mixins;

import client.modules.player.GodMode;
import client.modules.render.CameraFeature;
import client.modules.render.FreeCamera;
import client.modules.render.SmoothFeature;
import client.utils.MinecraftAccess;
import client.utils.RecoveredType330;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class CameraMixin implements MinecraftAccess {

    @Shadow
    protected abstract void setPos(Vec3d position1);

    @Shadow
    protected abstract void setRotation(float floatValue1, float floatValue2);

    @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"))
    private void moveCameraToFreeCamera(World value1, Entity entity2, boolean flag3, boolean flag4, float floatValue5, CallbackInfo value6) {
        if (FreeCamera.getInstance().operation2846()) {
            this.setRotation(FreeCamera.getInstance().operation2842(), FreeCamera.getInstance().operation2839());
            this.setPos(FreeCamera.getInstance().operation2838(floatValue5));
        } else if (CameraFeature.getInstance().operation1782()) {
            this.setRotation(CameraFeature.getInstance().operation1785(), CameraFeature.getInstance().operation1790());
            this.setPos(CameraFeature.getInstance().operation1792(floatValue5));
        }
    }

    @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"))
    private void glideCameraAfterFlag(World value1_2, Entity entity2_2, boolean flag3_2, boolean flag4_2, float floatValue5_2, CallbackInfo value6_2) {
        if (SmoothFeature.getInstance().operation2606()) {
            this.setPos(((Camera) (Object) this).getCameraPos().add(SmoothFeature.getInstance().operation2610()));
        }
    }

    @Redirect(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"))
    private float steerCameraYaw(Entity entity1, float floatValue2_2) {
        return entity1 == DELUXE_CLIENT.player && RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8855() : entity1.getYaw(floatValue2_2);
    }

    @Redirect(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"))
    private float steerCameraPitch(Entity entity1_2, float floatValue2_3) {
        return entity1_2 == DELUXE_CLIENT.player && RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8856() : entity1_2.getPitch(floatValue2_3);
    }

    @Inject(method = "isThirdPerson()Z", at = @At("HEAD"), cancellable = true)
    private void forceDetachedWhileFreeCamera(CallbackInfoReturnable<Boolean> value1_3) {
        if (FreeCamera.getInstance().operation2841() || CameraFeature.getInstance().operation1778()) {
            value1_3.setReturnValue(true);
        }
    }

    @Inject(method = "clipToSpace(F)F", at = @At("HEAD"), cancellable = true)
    private void skipZoomClipInGodMode(float floatValue1_2, CallbackInfoReturnable<Float> value2) {
        if (GodMode.getInstance().isEnabled()) {
            value2.setReturnValue(floatValue1_2);
        }
    }
}
