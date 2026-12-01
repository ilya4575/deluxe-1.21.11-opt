package client.mixins;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface ClientPlayerEntityAccessor {

    @Accessor("lastSprinting")
    boolean serverSprintState();

    @Accessor("lastSprinting")
    @Mutable
    void setServerSprintState(boolean flag1);
}
