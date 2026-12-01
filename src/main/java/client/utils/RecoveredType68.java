package client.utils;

public final class RecoveredType68 {

    private static float field3689 = RecoveredType68.field3693;

    private static float field3690 = 1.0F;

    private static boolean field3691;

    private static boolean field3692;

    private static final float field3693 = 24.0F;

    public static void operation1490(float floatValue0) {
        field3690 = Math.max(0.0F, Math.min(1.0F, floatValue0));
    }

    public static void setField3692(boolean flag0) {
        field3692 = flag0;
    }

    public static void operation1492(float floatValue0_2) {
        field3689 = Math.max(0.0F, floatValue0_2);
    }

    private RecoveredType68() {
    }

    public static boolean isField3692() {
        return field3692;
    }

    public static float getField3689() {
        return field3689;
    }

    public static float getField3690() {
        return field3690;
    }

    public static boolean isField3691() {
        return field3691;
    }

    public static void setField3691(boolean flag0_2) {
        field3691 = flag0_2;
    }
}
