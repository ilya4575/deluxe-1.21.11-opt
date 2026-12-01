package client.mixins;

import client.DeluxeClient;
import client.events.EventBus;
import client.events.RecoveredType145;
import io.netty.channel.Channel;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public abstract class ClientConnectionMixin {

    @Unique
    private static boolean resendGuard;

    @Shadow
    private Channel channel;

    private static final String field17900 = "[Net] Слушатель входящего пакета {} упал";

    private static final String TEXT_DELUXE_BOT_TAP = "deluxe_bot_tap";

    private static final String field17901 = "[Net] Слушатель исходящего пакета {} упал";

    @Inject(method = "handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)V", at = @At("HEAD"), cancellable = true)
    private static void receivePacket(Packet<?> packet0, PacketListener packet1, CallbackInfo value2) {
        if (EventBus.getInstance().hasListeners(RecoveredType145.class)) {
            RecoveredType145 value3 = new RecoveredType145(RecoveredType145.NestedType509.RECEIVE, packet0);
            try {
                EventBus.getInstance().post(value3);
            } catch (Throwable exception5) {
                DeluxeClient.logger().error(field17900, packet0.getClass().getSimpleName(), exception5);
                return;
            }
            if (value3.isField11298()) {
                value2.cancel();
            }
        }
    }

    @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void sendPacket(Packet<?> packet1_2, CallbackInfo value2_2) {
        if (!resendGuard && EventBus.getInstance().hasListeners(RecoveredType145.class) && (this.channel == null || this.channel.pipeline().get(TEXT_DELUXE_BOT_TAP) == null)) {
            RecoveredType145 value3_2 = new RecoveredType145(RecoveredType145.NestedType509.SENT, packet1_2);
            try {
                EventBus.getInstance().post(value3_2);
            } catch (Throwable exception5_2) {
                DeluxeClient.logger().error(field17901, packet1_2.getClass().getSimpleName(), exception5_2);
                return;
            }
            if (value3_2.isField11298()) {
                value2_2.cancel();
            } else {
                if (value3_2.getField4685() != packet1_2) {
                    value2_2.cancel();
                    resendGuard = true;
                    ((ClientConnection) (Object) this).send(value3_2.getField4685());
                    resendGuard = false;
                }
            }
        }
    }
}
