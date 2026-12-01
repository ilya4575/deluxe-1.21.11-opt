package client.mixins;

import client.modules.render.Interface;
import client.utils.RecoveredType293;
import client.utils.RecoveredType70;
import client.utils.RecoveredType94;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class SplashOverlayMixin {

    @Shadow
    @Final
    private MinecraftClient client;

    @Shadow
    @Final
    private boolean reloading;

    @Shadow
    private long reloadCompleteTime;

    @Shadow
    private long reloadStartTime;

    @Unique
    private long deluxe$shownAtMs;

    @Unique
    private boolean deluxe$sceneMode;

    private static final long field17828 = -1L;

    private static final long field17829 = -1L;

    private static final float field17830 = 1000.0F;

    private static final float field17831 = -1.0F;

    private static final long field17832 = -1L;

    private static final float field17833 = 500.0F;

    private static final float field17834 = -1.0F;

    private static final float field17835 = 255.0F;

    private static final int field17836 = 1381139;

    private static final float field17837 = 0.15F;

    private static final float field17838 = 255.0F;

    private static final int field17839 = 1381139;

    private static final int field17840 = -15396077;

    private static final String field17841 = "assets/deluxe/textures/gui/mainmenu/background/loading.png";

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true)
    private void renderDeluxeOverlay(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4, CallbackInfo value5) {
        long longValue6 = Util.getMeasuringTimeMs();
        if (this.reloading && this.reloadStartTime == field17828) {
            this.reloadStartTime = longValue6;
        }
        if (this.deluxe$shownAtMs == 0L) {
            this.deluxe$shownAtMs = System.currentTimeMillis();
            this.deluxe$sceneMode = RecoveredType293.field16579;
        }
        float floatValue8 = this.reloadCompleteTime > field17829 ? (float) (longValue6 - this.reloadCompleteTime) / field17830 : field17831;
        float floatValue9 = this.reloadStartTime > field17832 ? (float) (longValue6 - this.reloadStartTime) / field17833 : field17834;
        float floatValue10;
        if (floatValue8 >= 1.0F) {
            if (this.client.currentScreen != null) {
                this.client.currentScreen.renderWithTooltip(drawContext1, 0, 0, floatValue4);
            } else {
                this.client.inGameHud.renderDeferredSubtitles();
            }
            floatValue10 = 1.0F - MathHelper.clamp(floatValue8 - 1.0F, 0.0F, 1.0F);
            drawContext1.createNewRootLayer();
            drawContext1.fill(0, 0, drawContext1.getScaledWindowWidth(), drawContext1.getScaledWindowHeight(), MathHelper.ceil(floatValue10 * field17835) << 24 | field17836);
        } else if (this.reloading) {
            if (this.client.currentScreen != null && floatValue9 < 1.0F) {
                this.client.currentScreen.renderWithTooltip(drawContext1, intValue2, intValue3, floatValue4);
            } else {
                this.client.inGameHud.renderDeferredSubtitles();
            }
            floatValue10 = MathHelper.clamp(floatValue9, 0.0F, 1.0F);
            drawContext1.createNewRootLayer();
            drawContext1.fill(0, 0, drawContext1.getScaledWindowWidth(), drawContext1.getScaledWindowHeight(), MathHelper.ceil(MathHelper.clamp(floatValue9, field17837, 1.0F) * field17838) << 24 | field17839);
        } else {
            floatValue10 = 1.0F;
            drawContext1.fill(0, 0, drawContext1.getScaledWindowWidth(), drawContext1.getScaledWindowHeight(), field17840);
        }
        if (this.deluxe$sceneMode) {
            this.deluxe$drawLoaderScene(drawContext1, floatValue10);
        }
        if (floatValue8 >= 2.0F) {
            this.client.setOverlay(null);
        }
        value5.cancel();
    }

    private void deluxe$drawLoaderScene(DrawContext drawContext1_2, float floatValue2) {
        Interface.getInstance().operation3767();
        float floatValue3 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
        float floatValue4_2 = drawContext1_2.getScaledWindowWidth() * floatValue3;
        float floatValue5 = drawContext1_2.getScaledWindowHeight() * floatValue3;
        RecoveredType94.operation3352(drawContext1_2);
        RecoveredType94.operation3339(floatValue2);
        RecoveredType293.operation4912(field17841, floatValue4_2, floatValue5, 1.0F);
        RecoveredType293.operation4923(this.deluxe$shownAtMs, floatValue4_2, floatValue5);
        RecoveredType94.operation3415();
        RecoveredType94.operation3413();
    }
}
