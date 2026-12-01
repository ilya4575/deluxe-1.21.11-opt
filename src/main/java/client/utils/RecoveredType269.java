package client.utils;

import java.util.HashMap;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public final class RecoveredType269 {

    private static final double field7372 = 4.0E-4;

    private static final int field7373 = 2;

    private static final HashMap<Integer, RecoveredType269> field7374 = new HashMap<>();

    private double field7375;

    private double field7376;

    private int field7377;

    private int field7378;

    private boolean field7379;

    private static final int field7380 = Integer.MIN_VALUE;

    private static final double field7381 = 4.0E-4;

    private RecoveredType269() {
        this.field7377 = field7380;
    }

    private boolean operation2626(AbstractClientPlayerEntity player1) {
        int intValue2 = player1.age;
        if (intValue2 == this.field7377) {
            return this.field7379;
        } else if (intValue2 >= this.field7377 && intValue2 - this.field7377 <= 20) {
            double doubleValue3 = player1.getX() - this.field7375;
            double doubleValue5 = player1.getZ() - this.field7376;
            this.field7375 = player1.getX();
            this.field7376 = player1.getZ();
            this.field7377 = intValue2;
            if (doubleValue3 * doubleValue3 + doubleValue5 * doubleValue5 >= field7381) {
                this.field7378 = 0;
                this.field7379 = true;
            } else if (++this.field7378 >= 2) {
                this.field7379 = false;
            }
            return this.field7379;
        } else {
            this.field7375 = player1.getX();
            this.field7376 = player1.getZ();
            this.field7377 = intValue2;
            this.field7378 = 0;
            this.field7379 = false;
            return false;
        }
    }

    public static boolean operation2628(AbstractClientPlayerEntity player0) {
        if (field7374.size() > 128) {
            field7374.clear();
        }
        return field7374.computeIfAbsent(player0.getId(), value0x -> new RecoveredType269()).operation2626(player0);
    }
}
