package client.mixins;

import io.netty.channel.Channel;
import net.minecraft.network.ClientConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientConnection.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ClientConnectionAccessor {

    @Accessor("channel")
    Channel getChannel();
}
