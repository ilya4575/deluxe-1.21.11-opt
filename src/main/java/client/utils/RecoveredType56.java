package client.utils;

import client.events.EventBus;
import client.events.EventHandler;
import client.events.RecoveredType162;
import client.events.RecoveredType290;

public class RecoveredType56 implements MinecraftAccess {

    private static RecoveredType56 field2899;

    private int field2900 = -1;

    @EventHandler(Integer.MIN_VALUE)
    private final EventListener<RecoveredType290> field2901 = value1 -> {
        if (this.field2900 > 0) {
            this.field2900--;
        } else if (this.field2900 == 0) {
            this.field2900 = -1;
        }
    };

    @EventHandler(Integer.MIN_VALUE)
    private final EventListener<RecoveredType162> field2902 = value1_2 -> {
        if (this.field2900 >= 0) {
            value1_2.setField4977(0.0F);
            value1_2.setField4978(0.0F);
            value1_2.setField4979(false);
        }
    };

    public boolean operation1219() {
        return this.field2900 != -1;
    }

    private RecoveredType56() {
    }

    public static RecoveredType56 getInstance() {
        if (field2899 == null) {
            field2899 = new RecoveredType56();
            EventBus.getInstance().subscribe(field2899);
        }
        return field2899;
    }

    public void setField2900(int intValue1) {
        this.field2900 = intValue1;
    }

    public int getField2900() {
        return this.field2900;
    }
}
