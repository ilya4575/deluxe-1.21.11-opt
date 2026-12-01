package client.mixins;

import client.modules.misc.AutoAccept;
import client.modules.misc.AutoMine;
import client.modules.misc.AutoVillager;
import client.modules.misc.AutoWarden;
import client.modules.misc.StreamerMod;
import client.modules.misc.YTMODE;
import client.modules.render.SmoothFeature;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ChatHudMixin {

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"), cancellable = true)
    private void muteBaritoneChat(Text value1, CallbackInfo value2) {
        if (AutoMine.getInstance().isEnabled() && AutoMine.getInstance().operation777(value1.getString())) {
            value2.cancel();
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"), cancellable = true)
    private void muteVillagerBaritoneChat(Text value1_2, CallbackInfo value2_2) {
        if (AutoVillager.operation2293() && AutoMine.getInstance().operation777(value1_2.getString())) {
            value2_2.cancel();
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"), cancellable = true)
    private void muteWardenBaritoneChat(Text value1_3, CallbackInfo value2_3) {
        if (AutoWarden.operation1345() && AutoMine.getInstance().operation777(value1_3.getString())) {
            value2_3.cancel();
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"), cancellable = true)
    private void muteServerGreetingChat(Text value1_4, CallbackInfo value2_4) {
        if (YTMODE.getInstance().isEnabled() && YTMODE.getInstance().operation3753(value1_4.getString()) || StreamerMod.getInstance().isEnabled() && StreamerMod.getInstance().operation2000(value1_4.getString())) {
            value2_4.cancel();
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"))
    private void acceptChatInvites(Text value1_5, CallbackInfo value2_5) {
        AutoAccept.getInstance().operation2818(value1_5.getString());
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V", at = @At("HEAD"), cancellable = true)
    private void stackDuplicateChatSpam(Text value1_6, MessageSignatureData value2_6, MessageIndicator value3, CallbackInfo value4) {
        if (SmoothFeature.getInstance().operation2609((ChatHud) (Object) this, value1_6)) {
            value4.cancel();
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V", at = @At("TAIL"))
    private void slideChatOnNewLine(Text value1_7, MessageSignatureData value2_7, MessageIndicator value3_2, CallbackInfo value4_2) {
        SmoothFeature.getInstance().operation2613();
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("HEAD"))
    private void beginChatSlideRender(DrawContext drawContext1, TextRenderer value2_8, int intValue3, int intValue4, int intValue5, boolean flag6, boolean flag7, CallbackInfo value8) {
        SmoothFeature.getInstance().operation2611((ChatHud) (Object) this, drawContext1);
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("RETURN"))
    private void endChatSlideRender(DrawContext drawContext1_2, TextRenderer value2_9, int intValue3_2, int intValue4_2, int intValue5_2, boolean flag6_2, boolean flag7_2, CallbackInfo value8_2) {
        SmoothFeature.getInstance().operation2608(drawContext1_2);
    }
}
