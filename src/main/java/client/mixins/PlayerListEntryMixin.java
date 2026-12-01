package client.mixins;

import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.world.GameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PlayerListEntry.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface PlayerListEntryMixin {

    @Invoker("setGameMode")
    void invokeSetGameMode(GameMode value1);
}
