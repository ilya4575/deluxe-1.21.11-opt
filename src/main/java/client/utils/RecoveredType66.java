package client.utils;

public final class RecoveredType66 implements MinecraftAccess {

    private static final double field9594 = 0.6;

    private static final double field9595 = 0.2;

    private static final double field9596 = 3.0;

    private static final double field9597 = 8.0;

    private static final double field9598 = 0.15;

    private static final float field9599 = 0.2F;

    private static final double field9600 = 0.15;

    private static final double field9601 = 0.6F;

    private static final double field9602 = 0.2F;

    private static final double field9603 = 3.0;

    private static final double field9604 = 8.0;

    private static final double field9605 = 0.6;

    private static final double field9606 = 0.2;

    private static final double field9607 = 3.0;

    private static final double field9608 = 0.78;

    private static final float field9609 = 0.15F;

    public static float operation3185(float floatValue0) {
        return operation3193(floatValue0) == 0.0F && Math.abs(floatValue0) >= operation3195() * field9599 ? Math.signum(floatValue0) * operation3195() : operation3189(floatValue0);
    }

    public float operation3186() {
        return (float) (Math.pow((Double) DELUXE_CLIENT.options.getMouseSensitivity().getValue() * field9594 + field9595, field9596) * field9597 * field9598);
    }

    public static float operation3187(float floatValue0_2) {
        return floatValue0_2 / operation3192() * operation3192();
    }

    public static float operation3188(float floatValue0_3) {
        return Math.round(floatValue0_3 / operation3192()) * operation3192();
    }

    public static float operation3189(float floatValue0_4) {
        return operation3193(floatValue0_4) * operation3195();
    }

    public float operation3190(float floatValue1) {
        return Math.round(floatValue1 / this.operation3186()) * this.operation3186();
    }

    public static float operation3191() {
        double doubleValue0 = (Double) DELUXE_CLIENT.options.getMouseSensitivity().getValue();
        return (float) (Math.pow(doubleValue0 * field9601 + field9602, field9603) * field9604);
    }

    public static float operation3192() {
        return operation3194() * field9609;
    }

    public static float operation3193(float floatValue0_5) {
        return Math.round(floatValue0_5 / operation3195());
    }

    public static float operation3194() {
        return (float) (Math.pow((Double) DELUXE_CLIENT.options.getMouseSensitivity().getValue() * field9605 + field9606, field9607) * field9608);
    }

    public static float operation3195() {
        return (float) (operation3191() * field9600);
    }
}
