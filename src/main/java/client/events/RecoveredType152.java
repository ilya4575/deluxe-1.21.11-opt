package client.events;

import lombok.Generated;

public class RecoveredType152 extends Event {

    private boolean field11298;

    @Generated
    public boolean isField11298() {
        return this.field11298;
    }

    public boolean isCancelled() {
        return this.field11298;
    }

    public void operation3818() {
        this.field11298 = true;
    }

    public void setField11298(boolean flag1) {
        this.field11298 = flag1;
    }

    public void setCancelled(boolean cancelled) {
        this.field11298 = cancelled;
    }

    public void operation3820() {
        this.field11298 = true;
    }

    public void cancel() {
        this.field11298 = true;
    }
}
