package client.modules.movement;

import client.events.ClientTickEvent;
import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import client.utils.RecoveredType98;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;

@ModuleInfo(name = "NoFall", description = "Убирает урон от падения на SpookyTime.", category = Category.MOVEMENT)
public final class NoFall extends Module {

    private static NoFall field7678;

    private final RecoveredType98 field7679 = new RecoveredType98();

    private int field7680;

    private boolean field7681;

    private boolean field7682;

    private final EventListener<RecoveredType145> field7683 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (!(value1.getField4685() instanceof GameJoinS2CPacket) && !(value1.getField4685() instanceof DisconnectS2CPacket) && !(value1.getField4685() instanceof PlayerRespawnS2CPacket)) {
                if (value1.operation1876() && value1.getField4685() instanceof PlayerMoveC2SPacket packet2 && this.field7681 && packet2.isOnGround() && this.field7680 == 0) {
                    DELUXE_CLIENT.player.networkHandler.getConnection().send(new OnGroundOnly(true, false), null);
                    this.field7679.operation3616();
                    this.field7682 = true;
                }
                if (value1.getField4685() instanceof PlayerPositionLookS2CPacket && this.field7682) {
                    this.field7680 = 2;
                    this.field7682 = false;
                }
            } else {
                this.operation2734();
            }
        }
    };

    private final EventListener<ClientTickEvent> field7684 = value1_2 -> {
        if (value1_2.operation1701() && DELUXE_CLIENT.player != null) {
            this.field7681 = DELUXE_CLIENT.player.fallDistance > field7687;
            if (this.field7680 > 0) {
                this.field7680--;
            }
            if (this.field7679.operation3614(field7688)) {
                this.field7682 = false;
                this.field7680 = 0;
            }
        }
    };

    private final EventListener<RecoveredType162> field7685 = value1_3 -> {
        if (DELUXE_CLIENT.player != null) {
            if (this.field7682 || this.field7680 == 2) {
                value1_3.setField4979(false);
            }
            if (this.field7680 == 1) {
                value1_3.setField4979(true);
            }
        }
    };

    private static final float field7686 = 0.5F;

    private static final double field7687 = 3.0;

    private static final double field7688 = 300.0;

    public float operation2730() {
        return this.isEnabled() && this.field7680 == 1 ? field7686 : 1.0F;
    }

    @Override
    protected void onDisable() {
        this.operation2734();
    }

    public static NoFall getInstance() {
        if (field7678 == null) {
            field7678 = new NoFall();
        }
        return field7678;
    }

    private void operation2734() {
        this.field7680 = 0;
        this.field7681 = false;
        this.field7682 = false;
    }

    private NoFall() {
    }
}
