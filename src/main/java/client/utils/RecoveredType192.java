package client.utils;

import client.events.EventBus;
import client.events.RecoveredType145;
import client.events.RecoveredType290;
import java.util.Locale;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.util.Identifier;

public final class RecoveredType192 implements MinecraftAccess {

    private static RecoveredType192 field12723;

    private final RecoveredType193 field12724 = new RecoveredType193();

    private RecoveredType204 field12725;

    private boolean field12726;

    private final EventListener<RecoveredType145> field12727 = value1 -> {
        if (value1.operation1880()) {
            if (value1.getField4685() instanceof GameJoinS2CPacket) {
                this.field12726 = true;
            }
        } else if (this.field12725 != null) {
            if (value1.getField4685() instanceof CustomPayloadC2SPacket packet5) {
                if (packet5.payload() instanceof BrandCustomPayload) {
                    value1.setField4685(new CustomPayloadC2SPacket(new BrandCustomPayload(this.field12725.getField12989().operation2012(this.field12725.getField12990()))));
                } else {
                    Identifier value8 = packet5.payload().getId().id();
                    if (!value8.getNamespace().equals(TEXT_MINECRAFT) || value8.getPath().equals(TEXT_REGISTER) || value8.getPath().equals(TEXT_UNREGISTER)) {
                        value1.operation3820();
                    }
                }
            } else {
                if (value1.getField4685() instanceof ClientOptionsC2SPacket packet2) {
                    SyncedClientOptions value7 = packet2.options();
                    SyncedClientOptions value4 = this.field12725.getField12991();
                    value1.setField4685(new ClientOptionsC2SPacket(new SyncedClientOptions(value4.language(), Math.max(value7.viewDistance(), value4.viewDistance()), value7.chatVisibility(), value7.chatColorsEnabled(), value4.playerModelParts(), value4.mainArm(), value4.filtersText(), value4.allowsServerListing(), value4.particleStatus())));
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field12728 = value1_2 -> {
        if (this.field12726 && this.field12725 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
            this.field12726 = false;
            DELUXE_CLIENT.inGameHud.getChatHud().clear(true);
        }
    };

    private static final String TEXT_HOLYWORLD = "holyworld";

    private static final String TEXT_MINECRAFT = "minecraft";

    private static final String TEXT_REGISTER = "register";

    private static final String TEXT_UNREGISTER = "unregister";

    public void operation4231(String text1) {
        this.field12726 = false;
        if (text1 != null && text1.toLowerCase(Locale.ROOT).contains(TEXT_HOLYWORLD)) {
            this.field12725 = this.field12724.operation4234();
            EventBus.getInstance().subscribe(this);
        } else {
            this.field12725 = null;
            EventBus.getInstance().unsubscribe(this);
        }
    }

    public static RecoveredType192 getInstance() {
        if (field12723 == null) {
            field12723 = new RecoveredType192();
        }
        return field12723;
    }
}
