package client.mixins;

import client.events.EventBus;
import client.events.RecoveredType36;
import client.events.RecoveredType88;
import client.modules.combat.MaceHelper;
import client.modules.player.ServerHelper;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ClientPlayerInteractionManagerMixin {

    @Inject(method = "clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), cancellable = true)
    private void clickSlot(int intValue1, int intValue2, int intValue3, SlotActionType value4, PlayerEntity player5, CallbackInfo value6) {
        if (EventBus.getInstance().hasListeners(RecoveredType36.class)) {
            RecoveredType36 value7 = new RecoveredType36(intValue1, intValue2, intValue3, value4);
            EventBus.getInstance().post(value7);
            if (value7.isField11298()) {
                value6.cancel();
            }
        }
    }

    @Inject(method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"), cancellable = true)
    private void failAnchorUse(ClientPlayerEntity player1, Hand value2, BlockHitResult value3, CallbackInfoReturnable<ActionResult> value4_2) {
        if (MaceHelper.getInstance().isEnabled() || ServerHelper.getInstance().isEnabled()) {
            if (player1.getEntityWorld().getBlockState(value3.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) {
                value4_2.setReturnValue(ActionResult.PASS);
            }
        }
    }

    @Inject(method = "stopUsingItem(Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), cancellable = true)
    private void stopUseItem(PlayerEntity player1_2, CallbackInfo value2_2) {
        if (EventBus.getInstance().hasListeners(RecoveredType88.class)) {
            RecoveredType88 value3_2 = new RecoveredType88();
            EventBus.getInstance().post(value3_2);
            if (value3_2.isField11298()) {
                value2_2.cancel();
            }
        }
    }
}
