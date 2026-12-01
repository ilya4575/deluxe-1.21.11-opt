package client.utils;

import lombok.Generated;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class PrioritizedListener<T> {

    private final Object field5991;

    private final EventListener<T> field5992;

    private final int field5993;

    @Generated
    public Object getField5991() {
        return this.field5991;
    }

    @Generated
    public int getField5993() {
        return this.field5993;
    }

    @Generated
    public PrioritizedListener(Object value1, EventListener<T> value2, int intValue3) {
        this.field5991 = value1;
        this.field5992 = value2;
        this.field5993 = intValue3;
    }

    @Generated
    public EventListener<T> getField5992() {
        return this.field5992;
    }
}
