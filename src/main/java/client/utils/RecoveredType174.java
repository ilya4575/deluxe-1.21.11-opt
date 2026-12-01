package client.utils;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public final class RecoveredType174 {

    private static final List<RecoveredType174.NestedType536> field12025 = new ArrayList<>();

    public static void operation4029(DrawContext drawContext0) {
        if (!field12025.isEmpty()) {
            for (RecoveredType174.NestedType536 value2 : new ArrayList<>(field12025)) {
                if (!value2.renderClosing(drawContext0)) {
                    field12025.remove(value2);
                }
            }
        }
    }

    public static void operation4030(RecoveredType174.NestedType536 value0) {
        if (value0 != null && !field12025.contains(value0)) {
            field12025.add(value0);
        }
    }

    private RecoveredType174() {
    }

    public static void operation4031(RecoveredType174.NestedType536 value0_2) {
        field12025.remove(value0_2);
    }

    public static boolean operation4032() {
        return field12025.isEmpty();
    }

    public static void operation4033(Class<?> value0_3) {
        field12025.removeIf(value0_3::isInstance);
    }

    public interface NestedType536 {

        boolean renderClosing(DrawContext drawContext1);
    }
}
