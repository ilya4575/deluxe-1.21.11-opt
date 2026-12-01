package client.mixins;

import client.DeluxeClient;
import client.utils.RecoveredType340;
import client.utils.RecoveredType39;
import client.utils.RecoveredType57;
import client.utils.RecoveredType76;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ChatScreenMixin extends Screen {

    @Shadow
    protected TextFieldWidget chatField;

    private static final String field17855 = "@";

    protected ChatScreenMixin(Text value1) {
        super(value1);
    }

    @Inject(method = "sendMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void dispatchClientCommand(String text1, boolean flag2, CallbackInfo value3) {
        if (DeluxeClient.inst().commandDispatcher() != null && DeluxeClient.inst().commandDispatcher().operation4985(text1)) {
            this.client.inGameHud.getChatHud().addToMessageHistory(text1);
            value3.cancel();
        }
    }

    @Inject(method = "sendMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void sendIrcMessage(String text1_2, boolean flag2_2, CallbackInfo value3_2) {
        if (RecoveredType340.getInstance().isField9359() && text1_2.startsWith(field17855)) {
            RecoveredType340.getInstance().operation3141(text1_2.substring(1).trim());
            this.client.inGameHud.getChatHud().addToMessageHistory(text1_2);
            value3_2.cancel();
        }
    }

    @Inject(method = "mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at = @At("HEAD"), cancellable = true)
    private void dragClick(Click value1_2, boolean flag2_3, CallbackInfoReturnable<Boolean> value3_3) {
        if (RecoveredType76.operation1488(value1_2.x(), value1_2.y(), value1_2.button())) {
            value3_3.setReturnValue(true);
        } else if (RecoveredType39.operation1032(value1_2.x(), value1_2.y(), value1_2.button())) {
            value3_3.setReturnValue(true);
        } else {
            if (RecoveredType57.operation1294(value1_2.x(), value1_2.y(), value1_2.button())) {
                value3_3.setReturnValue(true);
            }
        }
    }

    @Inject(method = "removed()V", at = @At("HEAD"))
    private void dragRemoved(CallbackInfo value1_3) {
        RecoveredType39.operation1034();
        RecoveredType57.operation1300();
    }

    public boolean mouseReleased(Click value1_4) {
        RecoveredType76.operation1483();
        RecoveredType39.operation1034();
        RecoveredType57.operation1299(value1_4.button());
        return super.mouseReleased(value1_4);
    }
}
