package client.mixins;

import client.events.EventBus;
import client.events.RecoveredType207;
import client.modules.combat.BackTrack;
import client.modules.movement.AutoSprint;
import client.utils.MinecraftAccess;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class PlayerEntityMixin implements MinecraftAccess {

    @Redirect(method = "knockbackTarget(Lnet/minecraft/entity/Entity;FLnet/minecraft/util/math/Vec3d;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec3d;multiply(DDD)Lnet/minecraft/util/math/Vec3d;"))
    private Vec3d keepAttackSprintVelocity(Vec3d position1, double doubleValue2, double doubleValue4, double doubleValue6) {
        return (Object) (Object) this == DELUXE_CLIENT.player && AutoSprint.getInstance().operation3749() ? position1.multiply(1.0, doubleValue4, 1.0) : position1.multiply(doubleValue2, doubleValue4, doubleValue6);
    }

    @Inject(method = "hasBlindnessEffect()Z", at = @At("HEAD"), cancellable = true)
    private void sprintThroughBlindness(CallbackInfoReturnable<Boolean> value1) {
        if ((Object) (Object) this == DELUXE_CLIENT.player && AutoSprint.getInstance().operation3752()) {
            value1.setReturnValue(false);
        }
    }

    @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("TAIL"))
    private void keepSprintAfterAttack(Entity entity1, CallbackInfo value2) {
        if ((Object) (Object) this == DELUXE_CLIENT.player && EventBus.getInstance().hasListeners(RecoveredType207.class)) {
            EventBus.getInstance().post(new RecoveredType207());
        }
    }

    @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"))
    private void trackOwnHitForBackTrack(Entity entity1_2, CallbackInfo value2_2) {
        if ((Object) (Object) this == DELUXE_CLIENT.player) {
            BackTrack.getInstance().operation4379(entity1_2);
        }
    }
}
