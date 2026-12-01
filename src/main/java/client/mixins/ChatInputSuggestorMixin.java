package client.mixins;

import client.DeluxeClient;
import client.utils.RecoveredType143;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatInputSuggestor.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ChatInputSuggestorMixin {

    @Shadow
    @Final
    TextFieldWidget textField;

    @Shadow
    @Final
    private List<OrderedText> messages;

    @Shadow
    boolean completingSuggestions;

    @Shadow
    private CompletableFuture<Suggestions> pendingSuggestions;

    private static final String field17824 = " ";

    @Shadow
    public abstract void show(boolean flag1);

    @Shadow
    public abstract boolean isOpen();

    @Shadow
    public abstract void clearWindow();

    @Inject(method = "refresh()V", at = @At("HEAD"), cancellable = true)
    private void suggestClientCommands(CallbackInfo value1) {
        if (DeluxeClient.inst().commandDispatcher() != null && this.textField.getText().startsWith(DeluxeClient.inst().commandDispatcher().getField16997())) {
            if (this.isOpen() && this.completingSuggestions) {
                value1.cancel();
            } else {
                this.textField.setSuggestion(null);
                this.messages.clear();
                SuggestionsBuilder value2 = new SuggestionsBuilder(this.textField.getText(), this.textField.getText().lastIndexOf(32) + 1);
                if (this.textField.getText().contains(field17824)) {
                    for (String text4 : DeluxeClient.inst().commandDispatcher().operation4983(this.textField.getText())) {
                        value2.suggest(text4);
                    }
                } else {
                    for (RecoveredType143 value6 : DeluxeClient.inst().commandDispatcher().operation4982(this.textField.getText())) {
                        value2.suggest(DeluxeClient.inst().commandDispatcher().getField16997() + value6.getTEXT_HELP(), Text.literal(value6.getField4071()));
                    }
                }
                this.pendingSuggestions = value2.buildFuture();
                this.clearWindow();
                this.show(false);
                value1.cancel();
            }
        }
    }
}
