package client.mixins;

import client.events.EventBus;
import client.events.RecoveredType190;
import client.events.RecoveredType272;
import client.events.RecoveredType290;
import client.modules.combat.BlockSlot;
import client.modules.combat.NoEntityTrace;
import client.modules.misc.ChestStealer;
import client.modules.movement.Spider;
import client.modules.player.NoPush;
import client.utils.RecoveredType209;
import client.utils.RecoveredType330;
import client.utils.RecoveredType338;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ClientPlayerEntityMixin implements RecoveredType209 {

    @Unique
    private int ticksOnGround;

    private static final String field17853 = "Блоки";

    @Inject(method = "tick()V", at = @At("HEAD"))
    private void tick(CallbackInfo value1) {
        RecoveredType338.operation3122();
        if (EventBus.getInstance().hasListeners(RecoveredType290.class)) {
            EventBus.getInstance().post(new RecoveredType290());
        }
    }

    @Inject(method = "sendMovementPackets()V", at = @At("HEAD"))
    private void countGroundTicks(CallbackInfo value1_2) {
        if (((ClientPlayerEntity) (Object) this).isOnGround()) {
            this.ticksOnGround++;
        } else {
            this.ticksOnGround = 0;
        }
    }

    @Inject(method = "sendMovementPackets()V", at = @At("HEAD"))
    private void spiderPreMotion(CallbackInfo value1_3) {
        Spider.getInstance().operation4191();
    }

    @Override
    public int ticksOnGround() {
        return this.ticksOnGround;
    }

    @Inject(method = "closeHandledScreen()V", at = @At("HEAD"), cancellable = true)
    private void closeContainer(CallbackInfo value1_4) {
        if (MinecraftClient.getInstance().currentScreen == null) {
            value1_4.cancel();
        } else if (EventBus.getInstance().hasListeners(RecoveredType190.class)) {
            RecoveredType190 value2_2 = new RecoveredType190(MinecraftClient.getInstance().currentScreen);
            EventBus.getInstance().post(value2_2);
            if (value2_2.isField11298()) {
                value1_4.cancel();
            }
        }
    }

    @Inject(method = "pushOutOfBlocks(DD)V", at = @At("HEAD"), cancellable = true)
    private void removeBlockPush(double doubleValue1, double doubleValue3, CallbackInfo value5) {
        if (NoPush.getInstance().operation3942(field17853)) {
            value5.cancel();
        }
    }

    @Inject(method = "getActiveItemSpeedMultiplier()F", at = @At("HEAD"), cancellable = true)
    private void liftItemUseSlow(CallbackInfoReturnable<Float> value1_5) {
        if (EventBus.getInstance().hasListeners(RecoveredType272.class)) {
            RecoveredType272 value2_3 = new RecoveredType272();
            EventBus.getInstance().post(value2_3);
            if (value2_3.isField11298()) {
                value1_5.setReturnValue(1.0F);
            }
        }
    }

    @Inject(method = "getCrosshairTarget(FLnet/minecraft/entity/Entity;)Lnet/minecraft/util/hit/HitResult;", at = @At("HEAD"), cancellable = true)
    private void traceThroughEntities(float floatValue1, Entity entity2, CallbackInfoReturnable<HitResult> value3) {
        if (NoEntityTrace.getInstance().isEnabled() || ChestStealer.getInstance().isEnabled() && ChestStealer.getInstance().field16046.isValueRestored1601()) {
            value3.setReturnValue(entity2.raycast(((ClientPlayerEntity) (Object) this).getBlockInteractionRange(), floatValue1, false));
        }
    }

    @Inject(method = "dropSelectedItem(Z)Z", at = @At("HEAD"), cancellable = true)
    private void blockSelectedSlotDrop(boolean flag1, CallbackInfoReturnable<Boolean> value2) {
        if (BlockSlot.getInstance().operation1873(((ClientPlayerEntity) (Object) this).getInventory().getSelectedSlot())) {
            value2.setReturnValue(false);
        }
    }

    @Redirect(method = "tickMovementInput()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch()F"))
    private float steerHandBobPitch(ClientPlayerEntity player1) {
        return RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8856() : player1.getPitch();
    }

    @Redirect(method = "tickMovementInput()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F"))
    private float steerHandBobYaw(ClientPlayerEntity player1_2) {
        return RecoveredType330.getInstance().isField8863() ? RecoveredType330.getInstance().getField8855() : player1_2.getYaw();
    }
}
