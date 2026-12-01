package client.mixins;

import client.modules.misc.BotManager;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class WorldRendererMixin2 {

    @Inject(method = "updateBlock(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/block/BlockState;I)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundBlockChange(BlockView value1, BlockPos value2, BlockState value3, BlockState value4, int intValue5, CallbackInfo value6) {
        if (BotManager.isField16061()) {
            value6.cancel();
        }
    }

    @Inject(method = "scheduleBlockRerenderIfNeeded(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/block/BlockState;)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundBlockDirty(BlockPos value1_2, BlockState value2_2, BlockState value3_2, CallbackInfo value4_2) {
        if (BotManager.isField16061()) {
            value4_2.cancel();
        }
    }

    @Inject(method = "scheduleChunkRenders3x3x3(III)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundSectionNeighbors(int intValue1, int intValue2, int intValue3, CallbackInfo value4_3) {
        if (BotManager.isField16061()) {
            value4_3.cancel();
        }
    }

    @Inject(method = "scheduleChunkRenders(IIIIII)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundSectionRange(int intValue1_2, int intValue2_2, int intValue3_2, int intValue4, int intValue5_2, int intValue6, CallbackInfo value7) {
        if (BotManager.isField16061()) {
            value7.cancel();
        }
    }

    @Inject(method = "scheduleChunkRender(III)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundSectionDirty(int intValue1_3, int intValue2_3, int intValue3_3, CallbackInfo value4_4) {
        if (BotManager.isField16061()) {
            value4_4.cancel();
        }
    }

    @Inject(method = "onChunkUnload(J)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundSectionFilled(long longValue1, CallbackInfo value3_3) {
        if (BotManager.isField16061()) {
            value3_3.cancel();
        }
    }

    @Inject(method = "setBlockBreakingInfo(ILnet/minecraft/util/math/BlockPos;I)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundDestroyProgress(int intValue1_4, BlockPos value2_3, int intValue3_4, CallbackInfo value4_5) {
        if (BotManager.isField16061()) {
            value4_5.cancel();
        }
    }

    @Inject(method = "scheduleNeighborUpdates(Lnet/minecraft/util/math/ChunkPos;)V", at = @At("HEAD"), cancellable = true)
    private void skipBackgroundChunkReady(ChunkPos value1_3, CallbackInfo value2_4) {
        if (BotManager.isField16061()) {
            value2_4.cancel();
        }
    }
}
