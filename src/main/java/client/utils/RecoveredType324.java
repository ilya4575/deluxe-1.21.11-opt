package client.utils;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;

public final class RecoveredType324 {

    private static final ScreenRect field8536 = new ScreenRect(0, 0, 0, 0);

    private static final Deque<ScreenRect> field8537 = new ArrayDeque<>();

    public static void operation2916(Matrix3x2f value0, float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        if (value0 == null) {
            operation2919(floatValue1, floatValue2, floatValue3, floatValue4);
        } else {
            ScreenRect value5 = new ScreenRect(Math.round(floatValue1), Math.round(floatValue2), Math.max(0, Math.round(floatValue3)), Math.max(0, Math.round(floatValue4))).transformEachVertex(value0);
            operation2921(value5);
        }
    }

    public static void operation2917() {
        field8537.clear();
    }

    public static void operation2918() {
        if (!field8537.isEmpty()) {
            field8537.pop();
        }
    }

    public static void operation2919(float floatValue0, float floatValue1_2, float floatValue2_2, float floatValue3_2) {
        int intValue4 = RecoveredType70.operation3206(floatValue0);
        int intValue5 = RecoveredType70.operation3206(floatValue1_2);
        int intValue6 = RecoveredType70.operation3206(floatValue0 + floatValue2_2);
        int intValue7 = RecoveredType70.operation3206(floatValue1_2 + floatValue3_2);
        operation2921(new ScreenRect(intValue4, intValue5, Math.max(0, intValue6 - intValue4), Math.max(0, intValue7 - intValue5)));
    }

    public static ScreenRect operation2920() {
        return field8537.peek();
    }

    private RecoveredType324() {
    }

    private static void operation2921(ScreenRect value0_2) {
        ScreenRect value1 = field8537.peek();
        ScreenRect value2 = value1 == null ? value0_2 : value1.intersection(value0_2);
        field8537.push(value2 == null ? field8536 : value2);
    }
}
