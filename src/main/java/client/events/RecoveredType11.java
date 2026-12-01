package client.events;

import lombok.Generated;
import net.minecraft.entity.Entity;

public class RecoveredType11 extends RecoveredType333 {

    private Entity field392;

    private float field393;

    @Generated
    public RecoveredType11(Entity entity1, float floatValue2) {
        this.field392 = entity1;
        this.field393 = floatValue2;
    }

    @Generated
    public Entity getField392() {
        return this.field392;
    }

    @Generated
    public float getField393() {
        return this.field393;
    }

    @Generated
    public void setField392(Entity entity1_2) {
        this.field392 = entity1_2;
    }

    @Generated
    public void setField393(float floatValue1) {
        this.field393 = floatValue1;
    }
}
