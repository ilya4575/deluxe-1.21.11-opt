package client.mixins;

import client.modules.misc.StreamerMod;
import client.modules.misc.YTMODE;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.BossBar.Color;
import net.minecraft.entity.boss.BossBar.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossBarHud.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class BossBarHudMixin {

    @Unique
    private int barIndex;

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"))
    private void resetBarIndex(DrawContext drawContext1, CallbackInfo value2) {
        this.barIndex = 0;
    }

    @Inject(method = "renderBossBar(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/entity/boss/BossBar;)V", at = @At("HEAD"))
    private void countBar(DrawContext drawContext1_2, int intValue2, int intValue3, BossBar value4, CallbackInfo value5) {
        this.barIndex++;
    }

    @Unique
    private boolean maskedTopBar() {
        return YTMODE.getInstance().operation3757() && this.barIndex == 1;
    }

    @ModifyExpressionValue(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ClientBossBar;getName()Lnet/minecraft/text/Text;"))
    private Text maskDuelBossBarTitle(Text value1) {
        if (this.maskedTopBar()) {
            return YTMODE.getInstance().operation3759();
        } else {
            return !StreamerMod.getInstance().isEnabled() ? value1 : StreamerMod.getInstance().operation2004();
        }
    }

    @ModifyExpressionValue(method = "renderBossBar(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/entity/boss/BossBar;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/boss/BossBar;getPercent()F"))
    private float freezeDuelBossBarProgress(float floatValue1) {
        return !StreamerMod.getInstance().isEnabled() && !this.maskedTopBar() ? floatValue1 : 1.0F;
    }

    @ModifyExpressionValue(method = "renderBossBar(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/entity/boss/BossBar;I[Lnet/minecraft/util/Identifier;[Lnet/minecraft/util/Identifier;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/boss/BossBar;getColor()Lnet/minecraft/entity/boss/BossBar$Color;"))
    private Color recolorDuelBossBar(Color color1) {
        if (this.maskedTopBar()) {
            return YTMODE.getInstance().operation3755();
        } else {
            return !StreamerMod.getInstance().isEnabled() ? color1 : Color.BLUE;
        }
    }

    @ModifyExpressionValue(method = "renderBossBar(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/entity/boss/BossBar;I[Lnet/minecraft/util/Identifier;[Lnet/minecraft/util/Identifier;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/boss/BossBar;getStyle()Lnet/minecraft/entity/boss/BossBar$Style;"))
    private Style notchDuelBossBar(Style value1_2) {
        return !StreamerMod.getInstance().isEnabled() && !this.maskedTopBar() ? value1_2 : Style.NOTCHED_20;
    }
}
