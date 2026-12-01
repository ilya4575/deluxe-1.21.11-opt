package client.mixins;

import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.ClientConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientCommonNetworkHandler.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ClientCommonNetworkHandlerAccessor {

    @Accessor("connection")
    ClientConnection connection();
}
