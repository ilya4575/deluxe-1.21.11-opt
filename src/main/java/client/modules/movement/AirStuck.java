package client.modules.movement;

import client.events.RecoveredType145;
import client.events.RecoveredType157;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "AirStuck", description = "Зависает в воздухе.", category = Category.MOVEMENT)
public final class AirStuck extends Module {

    private static AirStuck field16362;

    private Vec3d field16363 = Vec3d.ZERO;

    private float field16364 = Float.NaN;

    private float field16365 = Float.NaN;

    private boolean field16366;

    private final EventListener<RecoveredType157> field16367 = value1 -> {
        if (DELUXE_CLIENT.player != null) {
            if (!this.field16366) {
                boolean flag2 = (DELUXE_CLIENT.player.getVelocity().y < field16369 || value1.getField11368().y < field16370) && !DELUXE_CLIENT.player.isOnGround();
                if (flag2 && DELUXE_CLIENT.player.fallDistance > 0.0) {
                    this.field16363 = DELUXE_CLIENT.player.getEntityPos();
                    this.field16364 = this.field16365 = Float.NaN;
                    this.field16366 = true;
                }
            }
            if (this.field16366) {
                value1.setField11368(Vec3d.ZERO);
                DELUXE_CLIENT.player.setPosition(this.field16363.x, this.field16363.y, this.field16363.z);
                DELUXE_CLIENT.player.setVelocity(Vec3d.ZERO);
            }
        }
    };

    private final EventListener<RecoveredType145> field16368 = value1_2 -> {
        if (this.field16366 && DELUXE_CLIENT.player != null && value1_2.operation1876()) {
            if (value1_2.getField4685() instanceof PlayerMoveC2SPacket) {
                value1_2.operation3820();
            } else if (value1_2.getField4685() instanceof PlayerInteractEntityC2SPacket && (DELUXE_CLIENT.player.getYaw() != this.field16364 || DELUXE_CLIENT.player.getPitch() != this.field16365)) {
                this.field16364 = DELUXE_CLIENT.player.getYaw();
                this.field16365 = DELUXE_CLIENT.player.getPitch();
                DELUXE_CLIENT.player.networkHandler.getConnection().send(new LookAndOnGround(this.field16364, this.field16365, DELUXE_CLIENT.player.isOnGround(), DELUXE_CLIENT.player.horizontalCollision), null);
            }
        }
    };

    private static final double field16369 = -0.05;

    private static final double field16370 = -0.05;

    @Override
    protected void onEnable() {
        this.field16366 = false;
    }

    public static AirStuck getInstance() {
        if (field16362 == null) {
            field16362 = new AirStuck();
        }
        return field16362;
    }

    private AirStuck() {
    }

    @Override
    protected void onDisable() {
        this.field16366 = false;
    }

    public boolean operation4847() {
        return this.isEnabled() && this.field16366;
    }
}
