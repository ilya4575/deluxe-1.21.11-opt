package client.mixins;

import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.boss.BossBar.Color;
import net.minecraft.entity.boss.BossBar.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.hud.BossBarHud$1")
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class BossBarPacketConsumerMixin {

    @Inject(method = "remove(Ljava/util/UUID;)V", at = @At("HEAD"), cancellable = true)
    private void skipUnknownRemove(UUID value1, CallbackInfo value2) {
        if (unknownBar(value1)) {
            value2.cancel();
        }
    }

    @Inject(method = "updateProgress(Ljava/util/UUID;F)V", at = @At("HEAD"), cancellable = true)
    private void skipUnknownProgress(UUID value1_2, float floatValue2, CallbackInfo value3) {
        if (unknownBar(value1_2)) {
            value3.cancel();
        }
    }

    @Inject(method = "updateName(Ljava/util/UUID;Lnet/minecraft/text/Text;)V", at = @At("HEAD"), cancellable = true)
    private void skipUnknownName(UUID value1_3, Text value2_2, CallbackInfo value3_2) {
        if (unknownBar(value1_3)) {
            value3_2.cancel();
        }
    }

    @Inject(method = "updateStyle(Ljava/util/UUID;Lnet/minecraft/entity/boss/BossBar$Color;Lnet/minecraft/entity/boss/BossBar$Style;)V", at = @At("HEAD"), cancellable = true)
    private void skipUnknownStyle(UUID value1_4, Color color2, Style value3_3, CallbackInfo value4) {
        if (unknownBar(value1_4)) {
            value4.cancel();
        }
    }

    @Inject(method = "updateProperties(Ljava/util/UUID;ZZZ)V", at = @At("HEAD"), cancellable = true)
    private void skipUnknownProperties(UUID value1_5, boolean flag2, boolean flag3, boolean flag4, CallbackInfo value5) {
        if (unknownBar(value1_5)) {
            value5.cancel();
        }
    }

    private static boolean unknownBar(UUID value0) {
        return !((BossBarHudAccessor) MinecraftClient.getInstance().inGameHud.getBossBarHud()).getEvents().containsKey(value0);
    }
}
