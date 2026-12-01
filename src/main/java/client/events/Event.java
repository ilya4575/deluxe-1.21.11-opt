package client.events;

import client.utils.RecoveredType119;
import lombok.Generated;

public abstract class Event implements RecoveredType119 {

    private Event.Phase field6212;

    @Generated
    @Override
    public String toString() {
        return "EventBase(stage=" + this.getField6212() + ")";
    }

    @Generated
    public void setField6212(Event.Phase event1) {
        this.field6212 = event1;
    }

    @Generated
    @Override
    public boolean equals(Object value1) {
        if (value1 == this) {
            return true;
        } else if (!(value1 instanceof Event event2)) {
            return false;
        } else if (!event2.operation2235(this)) {
            return false;
        } else {
            Event.Phase event3 = this.getField6212();
            Event.Phase event4 = event2.getField6212();
            return event3 == null ? event4 == null : event3.equals(event4);
        }
    }

    @Generated
    @Override
    public int hashCode() {
        byte byteValue1 = 59;
        byte byteValue2 = 1;
        Event.Phase event3_2 = this.getField6212();
        return byteValue2 * 59 + (event3_2 == null ? 43 : event3_2.hashCode());
    }

    @Override
    public boolean operation1701() {
        return this.field6212 == Event.Phase.PRE;
    }

    @Override
    public boolean operation1700() {
        return this.field6212 == Event.Phase.POST;
    }

    @Generated
    protected boolean operation2235(Object value1_2) {
        return value1_2 instanceof Event;
    }

    @Generated
    public Event.Phase getField6212() {
        return this.field6212;
    }

    public static enum Phase {

        PRE, POST
    }
}
