package client.mixins;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ClientPlayerInteractionManagerMixin2 {

    @Invoker("sendSequencedPacket")
    void invokeStartPrediction(ClientWorld value1, SequencedPacketCreator packet2);

    @Invoker("syncSelectedSlot")
    void invokeEnsureHasSentCarriedItem();
}
