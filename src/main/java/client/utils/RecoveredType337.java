package client.utils;

import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public final class RecoveredType337 {

    private static final int field9003 = -16777216;

    private static int operation3048(String text0, int intValue1) {
        int intValue2_3 = 0;
        for (int index3 = 0; index3 < 6; index3++) {
            if (text0.charAt(intValue1 + index3 * 2) != 167 || Character.digit(text0.charAt(intValue1 + index3 * 2 + 1), 16) < 0) {
                return -1;
            }
            intValue2_3 = intValue2_3 << 4 | Character.digit(text0.charAt(intValue1 + index3 * 2 + 1), 16);
        }
        return intValue2_3;
    }

    private static RecoveredType337.NestedType625 operation3049(Style value0, String text1, int intValue2) {
        return new RecoveredType337.NestedType625(text1, operation3051(value0, intValue2), value0.isBold(), value0.isItalic(), value0.isUnderlined(), value0.isStrikethrough(), value0.isObfuscated());
    }

    private static int operation3051(Style value0_2, int intValue1_2) {
        TextColor color2 = value0_2.getColor();
        return color2 != null ? color2.getRgb() | field9003 : intValue1_2;
    }

    private static Style operation3052(char character0, Style value1) {
        Formatting value2_3 = Formatting.byCode(character0);
        if (value2_3 == null) {
            return value1;
        } else if (value2_3 == Formatting.RESET) {
            return Style.EMPTY;
        } else if (value2_3 == Formatting.BOLD) {
            return value1.withBold(true);
        } else if (value2_3 == Formatting.ITALIC) {
            return value1.withItalic(true);
        } else if (value2_3 == Formatting.UNDERLINE) {
            return value1.withUnderline(true);
        } else if (value2_3 == Formatting.STRIKETHROUGH) {
            return value1.withStrikethrough(true);
        } else if (value2_3 == Formatting.OBFUSCATED) {
            return value1.withObfuscated(true);
        } else {
            return value2_3.getColorValue() != null ? value1.withColor(TextColor.fromFormatting(value2_3)) : value1;
        }
    }

    private static void operation3053(ArrayList<RecoveredType337.NestedType625> list0, Text value1_2, Style value2, int intValue3) {
        Style value4 = value1_2.getStyle().withParent(value2);
        value1_2.getContent().visit((value2x, value3x) -> {
            if (value3x.isEmpty()) {
                return Optional.empty();
            } else {
                if (value3x.indexOf(167) >= 0) {
                    operation3058(list0, value3x, intValue3);
                } else {
                    list0.add(operation3049(value2x, value3x, intValue3));
                }
                return Optional.empty();
            }
        }, value4);
        for (Text value6 : value1_2.getSiblings()) {
            operation3053(list0, value6, value4, intValue3);
        }
    }

    public static ArrayList<RecoveredType337.NestedType625> operation3054(Text value0_3, int intValue1_3) {
        ArrayList list2 = new ArrayList();
        operation3053(list2, value0_3, Style.EMPTY, intValue1_3);
        return list2;
    }

    public static ArrayList<RecoveredType337.NestedType625> operation3055(String text0_2, int intValue1_4) {
        ArrayList list2_2 = new ArrayList();
        operation3058(list2_2, text0_2, intValue1_4);
        return list2_2;
    }

    public static String operation3056(String text0_3) {
        StringBuilder text1_4 = new StringBuilder(text0_3.length());
        for (int index2 = 0; index2 < text0_3.length(); index2++) {
            if (text0_3.charAt(index2) != 167) {
                text1_4.append(text0_3.charAt(index2));
            } else {
                if (index2 + 1 >= text0_3.length()) {
                    break;
                }
                if (text0_3.charAt(index2 + 1) == 'x' && index2 + 13 < text0_3.length() && operation3048(text0_3, index2 + 2) >= 0) {
                    index2 += 13;
                } else {
                    index2++;
                }
            }
        }
        return text1_4.toString();
    }

    private static void operation3057(ArrayList<RecoveredType337.NestedType625> list0_2, StringBuilder text1_2, Style value2_2, int intValue3_2) {
        if (!text1_2.isEmpty()) {
            list0_2.add(operation3049(value2_2, text1_2.toString(), intValue3_2));
            text1_2.setLength(0);
        }
    }

    private RecoveredType337() {
    }

    private static void operation3058(ArrayList<RecoveredType337.NestedType625> list0_3, String text1_3, int intValue2_2) {
        Style value3 = Style.EMPTY;
        StringBuilder text4 = new StringBuilder();
        for (int index5 = 0; index5 < text1_3.length(); index5++) {
            if (text1_3.charAt(index5) != 167) {
                text4.append(text1_3.charAt(index5));
            } else {
                if (index5 + 1 >= text1_3.length()) {
                    break;
                }
                operation3057(list0_3, text4, value3, intValue2_2);
                char character6 = text1_3.charAt(index5 + 1);
                if (character6 == 'x' && index5 + 13 < text1_3.length()) {
                    int index7 = operation3048(text1_3, index5 + 2);
                    if (index7 >= 0) {
                        value3 = Style.EMPTY.withColor(TextColor.fromRgb(index7));
                        index5 += 13;
                        continue;
                    }
                }
                value3 = operation3052(character6, value3);
                index5++;
            }
        }
        operation3057(list0_3, text4, value3, intValue2_2);
    }

    public record NestedType625(String text, int color, boolean bold, boolean italic, boolean underlined, boolean strikethrough, boolean obfuscated) {
    }
}
