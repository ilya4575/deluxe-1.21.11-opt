package client.mixins;

import client.modules.combat.NoServerPack;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonNetworkHandler.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ClientCommonNetworkHandlerMixin {

    @Shadow
    @Final
    protected ClientConnection connection;

    @Inject(method = "onResourcePackSend(Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;)V", at = @At("HEAD"), cancellable = true)
    private void skipServerPackDownload(ResourcePackSendS2CPacket packet1, CallbackInfo value2) {
        if (NoServerPack.getInstance().isEnabled()) {
            this.connection.send(new ResourcePackStatusC2SPacket(packet1.id(), Status.ACCEPTED));
            this.connection.send(new ResourcePackStatusC2SPacket(packet1.id(), Status.SUCCESSFULLY_LOADED));
            value2.cancel();
        }
    }
}
