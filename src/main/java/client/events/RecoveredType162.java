package client.events;

import lombok.Generated;
import net.minecraft.util.PlayerInput;

public final class RecoveredType162 extends RecoveredType152 {

    private PlayerInput field4976;

    private float field4977;

    private float field4978;

    private boolean field4979;

    private boolean field4980;

    @Generated
    public void setField4979(boolean flag1) {
        this.field4979 = flag1;
    }

    @Generated
    public float getField4978() {
        return this.field4978;
    }

    @Generated
    public void setField4980(boolean flag1_2) {
        this.field4980 = flag1_2;
    }

    @Generated
    public float getField4977() {
        return this.field4977;
    }

    @Generated
    public boolean isField4980() {
        return this.field4980;
    }

    @Generated
    public RecoveredType162(PlayerInput value1, float floatValue2, float floatValue3, boolean flag4, boolean flag5) {
        this.field4976 = value1;
        this.field4977 = floatValue2;
        this.field4978 = floatValue3;
        this.field4979 = flag4;
        this.field4980 = flag5;
    }

    @Generated
    public void setField4976(PlayerInput value1_2) {
        this.field4976 = value1_2;
    }

    @Generated
    public void setField4977(float floatValue1) {
        this.field4977 = floatValue1;
    }

    @Generated
    public void setField4978(float floatValue1_2) {
        this.field4978 = floatValue1_2;
    }

    @Generated
    public PlayerInput getField4976() {
        return this.field4976;
    }

    @Generated
    public boolean isField4979() {
        return this.field4979;
    }
}
