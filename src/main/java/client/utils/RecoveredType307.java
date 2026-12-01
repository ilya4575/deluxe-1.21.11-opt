package client.utils;

import client.events.EventBus;
import client.events.RecoveredType290;
import java.util.LinkedList;
import java.util.Queue;

public class RecoveredType307 {

    private Queue<RecoveredType307.NestedType618> field7799 = new LinkedList<>();

    private final EventListener<RecoveredType290> field7800 = value1 -> this.operation2781(value1);

    public void operation2779(RecoveredType307.NestedType618 value1_2) {
        this.field7799.clear();
        this.field7799.add(value1_2);
        this.operation2781(new RecoveredType290());
    }

    public void operation2780() {
        this.field7799.clear();
    }

    public RecoveredType307() {
        EventBus.getInstance().subscribe(this);
    }

    public void operation2781(Object value1_3) {
        if (this.field7799.peek() != null) {
            if (this.field7799.peek().operation2786(value1_3)) {
                this.field7799.poll();
            }
        }
    }

    public static class NestedType618 {

        private Queue<RecoveredType307$NestedType617<?>> field7803 = new LinkedList<>();

        private int field7804 = 0;

        private int field7805 = 400;

        public RecoveredType307.NestedType618 operation2785(int intValue1) {
            this.field7805 = Math.max(1, intValue1);
            return this;
        }

        public boolean operation2786(Object value1_4) {
            if (this.field7803.peek() == null) {
                return true;
            } else {
                for (int index2 = 0; index2 < 64 && this.field7803.peek() != null && this.field7803.peek().field7801.isInstance(value1_4) && this.field7803.peek().operation2784(value1_4); index2++) {
                    this.field7803.poll();
                    this.field7804 = 0;
                }
                if (this.field7803.isEmpty()) {
                    return true;
                } else if (++this.field7804 > this.field7805) {
                    this.field7803.clear();
                    return true;
                } else {
                    return false;
                }
            }
        }

        public <E> RecoveredType307.NestedType618 operation2787(Class<E> value1_5, RecoveredType307$NestedType616<E> value2) {
            this.field7803.add(new RecoveredType307$NestedType617(value1_5, value2));
            return this;
        }
    }
}
