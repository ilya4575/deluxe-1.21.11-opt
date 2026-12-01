package client.mixins;

import java.util.List;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatHud.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ChatHudAccessor {

    @Accessor("messages")
    List<ChatHudLine> allMessages();

    @Accessor("scrolledLines")
    int chatScrollbarPos();

    @Invoker("refresh")
    void invokeRefreshTrimmedMessages();
}
