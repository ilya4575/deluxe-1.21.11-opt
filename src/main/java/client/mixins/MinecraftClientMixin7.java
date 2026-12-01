package client.mixins;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface MinecraftClientMixin7 {

    @Invoker("doAttack")
    boolean invokeStartAttack();

    @Invoker("doItemUse")
    void invokeStartUseItem();

    @Invoker("handleBlockBreaking")
    void invokeContinueAttack(boolean flag1);
}
