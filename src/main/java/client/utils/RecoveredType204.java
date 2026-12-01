package client.utils;

import lombok.Generated;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.util.Arm;

public class RecoveredType204 {

    private RecoveredType188 field12989;

    private String field12990;

    private SyncedClientOptions field12991;

    private static final String field12992 = "%s %s (%s) · %s · %d чанков · %s";

    private static final String field12993 = "левша";

    private static final String field12994 = "правша";

    public String operation4312() {
        return field12992.formatted(this.field12989.getField5059(), this.field12990, this.field12989.operation2012(this.field12990), this.field12991.language(), this.field12991.viewDistance(), this.field12991.mainArm() == Arm.LEFT ? field12993 : field12994);
    }

    @Generated
    public RecoveredType188 getField12989() {
        return this.field12989;
    }

    @Generated
    public SyncedClientOptions getField12991() {
        return this.field12991;
    }

    @Generated
    public RecoveredType204(RecoveredType188 value1, String text2, SyncedClientOptions value3) {
        this.field12989 = value1;
        this.field12990 = text2;
        this.field12991 = value3;
    }

    @Generated
    public String getField12990() {
        return this.field12990;
    }
}
