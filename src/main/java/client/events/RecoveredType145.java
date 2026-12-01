package client.events;

import lombok.Generated;
import net.minecraft.network.packet.Packet;

public class RecoveredType145 extends RecoveredType152 {

    private final RecoveredType145.NestedType509 field4684;

    private Packet<?> field4685;

    public boolean operation1876() {
        return this.getField4684() == RecoveredType145.NestedType509.SENT;
    }

    @Generated
    public void setField4685(Packet<?> packet1) {
        this.field4685 = packet1;
    }

    @Generated
    public Packet<?> getField4685() {
        return this.field4685;
    }

    @Generated
    public RecoveredType145.NestedType509 getField4684() {
        return this.field4684;
    }

    public boolean operation1880() {
        return this.getField4684() == RecoveredType145.NestedType509.RECEIVE;
    }

    @Generated
    public RecoveredType145(RecoveredType145.NestedType509 value1, Packet<?> packet2) {
        this.field4684 = value1;
        this.field4685 = packet2;
    }

    public static enum NestedType509 {

        SENT, RECEIVE
    }
}
