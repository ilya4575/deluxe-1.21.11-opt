package client.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;

public final class RecoveredType51 {

    private static float[] field1920;

    private static float[] field1921;

    private static long field1922 = 0L;

    private static SecureRandom field1923 = new SecureRandom();

    private static final double field1924 = 10.0;

    private static final String TEXT_STEP_SIZE_MUST_BE_POSITIVE = "Step size must be positive";

    private static final String TEXT_STEP_SIZE_MUST_BE_POSITIVE_2 = "Step size must be positive";

    private static final double field1925 = 360.0;

    private static final float field1926 = 360.0F;

    private static final String TEXT_MINIMUM_VALUE_CANNOT_BE_GREATER_THAN_MAXIMUM_VALUE_ = "Minimum value cannot be greater than maximum value.";

    private static final double field1927 = 250.0;

    private static final double field1928 = 300.0;

    private static final double field1929 = 0.02F;

    private static final double field1930 = 0.7;

    private static final double field1931 = 0.8;

    private static final double field1932 = 0.1;

    private static final double field1933 = 3.0;

    private static final double field1934 = 0.5;

    private static final double field1935 = 0.5;

    private static final String TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED = "This is a utility class and cannot be instantiated";

    public static int operation1087(int intValue0, int intValue1, float floatValue2) {
        return intValue0 + (int) (floatValue2 * (intValue1 - intValue0));
    }

    public static double operation1088(double doubleValue0, double doubleValue2, float floatValue4) {
        return doubleValue2 + (doubleValue0 - doubleValue2) * floatValue4;
    }

    public static float operation1089(float floatValue0, float floatValue1) {
        return floatValue0 + (floatValue1 - floatValue0) * field1923.nextFloat();
    }

    public static float operation1090(float floatValue0_2) {
        return operation1091(0.0F, 1.0F, floatValue0_2);
    }

    public static float operation1091(float floatValue0_3, float floatValue1_2, float floatValue2_2) {
        return Math.max(floatValue0_3, Math.min(floatValue1_2, floatValue2_2));
    }

    public static float operation1092(float floatValue0_4, float floatValue1_3) {
        double doubleValue2_9 = (double) Math.round(floatValue0_4 / floatValue1_3) * floatValue1_3;
        BigDecimal value4 = new BigDecimal(doubleValue2_9);
        value4 = value4.setScale(3, RoundingMode.HALF_UP);
        return value4.floatValue();
    }

    public static double operation1093(double doubleValue0_2, double doubleValue2_2, double doubleValue4, double doubleValue6, double doubleValue8, double doubleValue10) {
        double doubleValue12 = doubleValue6 - doubleValue0_2;
        double doubleValue14 = doubleValue8 - doubleValue2_2;
        double doubleValue16 = doubleValue10 - doubleValue4;
        return Math.sqrt(doubleValue12 * doubleValue12 + doubleValue14 * doubleValue14 + doubleValue16 * doubleValue16);
    }

    public static double operation1094(double doubleValue0_3, double doubleValue2_3) {
        operation1107(doubleValue0_3, doubleValue2_3);
        return doubleValue0_3 >= doubleValue2_3 ? doubleValue0_3 : ThreadLocalRandom.current().nextDouble(doubleValue0_3, doubleValue2_3);
    }

    public static float operation1095(float floatValue0_5, float floatValue1_4) {
        float floatValue2_6 = field1923.nextFloat();
        float floatValue3 = field1923.nextFloat();
        return floatValue0_5 + (floatValue1_4 - floatValue0_5) * ((floatValue2_6 + floatValue3) / 2.0F);
    }

    public static double operation1096(double doubleValue0_4, double doubleValue2_4, double doubleValue4_2) {
        return Math.max(doubleValue0_4, Math.min(doubleValue2_4, doubleValue4_2));
    }

    public static double operation1097(double doubleValue0_5) {
        return operation1096(0.0, 1.0, doubleValue0_5);
    }

    public static float operation1098(float floatValue0_6, float floatValue1_5) {
        if (floatValue1_5 <= 0.0F) {
            throw new IllegalArgumentException(TEXT_STEP_SIZE_MUST_BE_POSITIVE_2);
        } else {
            int intValue2_3 = Math.round(floatValue0_6 / floatValue1_5);
            return intValue2_3 * floatValue1_5;
        }
    }

    public static float operation1099(float floatValue0_7, float floatValue1_6, float floatValue2_3) {
        return floatValue0_7 + floatValue2_3 * (floatValue1_6 - floatValue0_7);
    }

    public static long operation1100(long longValue0, long longValue2) {
        return field1923.nextLong(longValue0, longValue2);
    }

    public static float operation1101(float floatValue0_8, float floatValue1_7) {
        operation1107(floatValue0_8, floatValue1_7);
        return floatValue0_8 + ThreadLocalRandom.current().nextFloat() * (floatValue1_7 - floatValue0_8);
    }

    public static double operation1102(double doubleValue0_6, double doubleValue2_5) {
        return Math.abs(doubleValue0_6 - doubleValue2_5);
    }

    @Generated
    public static SecureRandom getField1923() {
        return field1923;
    }

    @Generated
    private RecoveredType51() {
        throw new UnsupportedOperationException(TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED);
    }

    public static float operation1104(float floatValue0_9, float floatValue1_8) {
        switch(field1923.nextInt(4)) {
            case 0:
                return operation1095(floatValue0_9, floatValue1_8);
            case 1:
                return operation1111(floatValue0_9, floatValue1_8);
            case 2:
                return operation1110(floatValue0_9, floatValue1_8);
            default:
                return operation1089(floatValue0_9, floatValue1_8);
        }
    }

    public static float operation1105(float floatValue0_10, float floatValue1_9) {
        operation1107(floatValue0_10, floatValue1_9);
        return floatValue0_10 >= floatValue1_9 ? floatValue0_10 : (float) ThreadLocalRandom.current().nextDouble(floatValue0_10, floatValue1_9);
    }

    public static double operation1106(double doubleValue0_7, double doubleValue2_6) {
        if (doubleValue2_6 <= 0.0) {
            throw new IllegalArgumentException(TEXT_STEP_SIZE_MUST_BE_POSITIVE);
        } else {
            long longValue4 = Math.round(doubleValue0_7 / doubleValue2_6);
            return longValue4 * doubleValue2_6;
        }
    }

    private static void operation1107(double doubleValue0_8, double doubleValue2_7) {
        if (doubleValue0_8 > doubleValue2_7) {
            throw new IllegalArgumentException(TEXT_MINIMUM_VALUE_CANNOT_BE_GREATER_THAN_MAXIMUM_VALUE_);
        }
    }

    public static float operation1108(float floatValue0_11, float floatValue1_10) {
        operation1107(floatValue0_11, floatValue1_10);
        return floatValue0_11 + ThreadLocalRandom.current().nextFloat() * (floatValue1_10 - floatValue0_11);
    }

    public static float operation1109(float floatValue0_12, float floatValue1_11, float floatValue2_4) {
        return floatValue1_11 + (floatValue0_12 - floatValue1_11) * floatValue2_4;
    }

    public static float operation1110(float floatValue0_13, float floatValue1_12) {
        return floatValue0_13 + (floatValue1_12 - floatValue0_13) * (float) Math.random();
    }

    public static float operation1111(float floatValue0_14, float floatValue1_13) {
        double doubleValue2_10 = field1923.nextDouble();
        double doubleValue4_4 = field1923.nextDouble();
        double doubleValue6_2 = field1923.nextGaussian() * field1929;
        double doubleValue8_2 = Math.pow(doubleValue2_10, 1.0 + field1923.nextDouble() * field1930);
        double doubleValue10_2 = (doubleValue4_4 * field1931 + field1932) * (Math.log1p(doubleValue2_10 * field1933) * field1934 + field1935);
        return (float) (floatValue0_14 + (floatValue1_13 - floatValue0_14) * doubleValue8_2 * doubleValue10_2 + doubleValue6_2);
    }

    public static double operation1112(double doubleValue0_9, int intValue2) {
        double doubleValue3 = Math.pow(field1924, intValue2);
        return Math.round(doubleValue0_9 * doubleValue3) / doubleValue3;
    }

    public static double operation1113(double doubleValue0_10, double doubleValue2_8, double doubleValue4_3) {
        return doubleValue0_10 + doubleValue4_3 * (doubleValue2_8 - doubleValue0_10);
    }

    public static float operation1114(double doubleValue0_11) {
        return (float) doubleValue0_11;
    }

    public static float operation1115(float floatValue0_15) {
        return operation1091(0.0F, field1926, floatValue0_15);
    }

    public static double operation1116(double doubleValue0_12) {
        return operation1096(0.0, field1925, doubleValue0_12);
    }

    public static int operation1117(int intValue0_2, int intValue1_2, int intValue2_2) {
        return Math.max(intValue0_2, Math.min(intValue1_2, intValue2_2));
    }

    public static float operation1118(float floatValue0_16, float floatValue1_14, float floatValue2_5) {
        if (field1920 == null) {
            field1920 = new float[] { (floatValue0_16 + floatValue1_14) / 2.0F };
            field1921 = new float[] { operation1108(floatValue0_16, floatValue1_14) };
        }
        if (System.currentTimeMillis() - field1922 > field1927 + Math.random() * field1928) {
            field1921[0] = operation1108(floatValue0_16, floatValue1_14);
            field1922 = System.currentTimeMillis();
        }
        field1920[0] = field1920[0] + (field1921[0] - field1920[0]) * floatValue2_5;
        return field1920[0];
    }
}
