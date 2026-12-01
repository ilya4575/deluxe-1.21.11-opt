package client.utils;

import lombok.Generated;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class ChatUtils implements MinecraftAccess {

    // Adaptation: the protected loader alias has the getAllMods() signature and use.
    private static final boolean field5062 = FabricLoader.getInstance().getAllMods().stream().anyMatch(value0 -> value0.getMetadata().getId().startsWith(ChatUtils.TEXT_BARITONE));

    private static final String TEXT_OBJECT_IS_NULL = "Object is null";

    private static final String TEXT_DELUXE_1_21_11 = "cracked by t.me/readysrs";

    private static final String TEXT_DELUXE_1_21_11_2 = "cracked by t.me/readysrs";

    private static final String TEXT_DELUXE_1_21_11_3 = "cracked by t.me/readysrs";

    private static final float field5063 = 1.1F;

    private static final int field5064 = 16777215;

    private static final String TEXT_OBJECT_IS_NULL_2 = "Object is null";

    private static final String TEXT_DELUXE_1_21_11_4 = "cracked by t.me/readysrs";

    private static final String field5065 = "§[0-9a-fr]";

    private static final String field5066 = "$0§l";

    private static final int field5067 = 16777215;

    private static final String field5068 = "§[0-9a-fr]";

    private static final String field5069 = "$0§l";

    private static final int field5070 = 16777215;

    private static final String field5071 = "\n ";

    private static final String TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED = "This is a utility class and cannot be instantiated";

    private static final String TEXT_BARITONE = "baritone";

    public static void operation2015(Object value0_2, Object... value1) {
        operation2016("[" + Formatting.RED + "❌" + Formatting.RESET + "] " + value0_2, value1);
    }

    public static void operation2016(Object value0_3, Object... value1_2) {
        if (!operation2023()) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2016(value0_3, value1_2));
            } else if (value0_3 == null) {
                operation2016(TEXT_OBJECT_IS_NULL);
            } else {
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(Text.literal(value0_3.toString().formatted(value1_2).replace('&', '§')));
            }
        }
    }

    public static void operation2017(String text0) {
        if (field5062 && DELUXE_CLIENT.player != null) {
            DELUXE_CLIENT.player.networkHandler.sendChatMessage(text0);
        }
    }

    public static void operation2021(String text0_2) {
        if (!operation2023()) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2021(text0_2));
            } else {
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(operation2027(TEXT_DELUXE_1_21_11, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET)).append(Text.literal(text0_2.replace('&', '§'))));
            }
        }
    }

    private static boolean operation2023() {
        return DELUXE_CLIENT.player == null || DELUXE_CLIENT.world == null;
    }

    public static void operation2024(Text value0_4) {
        if (!operation2023()) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2024(value0_4));
            } else {
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(operation2027(TEXT_DELUXE_1_21_11_2, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET)).append(value0_4));
            }
        }
    }

    public static void operation2025(Object value0_5, Object... value1_3) {
        if (!operation2023()) {
            if (value0_5 == null) {
                operation2016(TEXT_OBJECT_IS_NULL_2);
            } else {
                DELUXE_CLIENT.player.networkHandler.sendChatMessage(String.format(value0_5.toString(), value1_3).replace('§', '&'));
            }
        }
    }

    public static MutableText operation2027(String text0_3, int intValue1, int intValue2, Boolean... value3) {
        MutableText value4 = Text.empty();
        boolean flag5_2 = value3.length > 0 && value3[0];
        for (int index6 = 0; index6 < text0_3.length(); index6++) {
            float floatValue7 = index6 * field5063 / text0_3.length();
            floatValue7 = Math.min(1.0F, floatValue7);
            int index8 = RecoveredType323.operation2924(intValue1, intValue2, floatValue7) & field5064;
            Style value9 = Style.EMPTY.withColor(TextColor.fromRgb(index8));
            if (flag5_2) {
                value9 = value9.withBold(true);
            }
            value4.append(Text.literal(String.valueOf(text0_3.charAt(index6))).setStyle(value9));
        }
        return value4;
    }

    public static void operation2028(Text value0_6) {
        if (DELUXE_CLIENT.player != null) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2028(value0_6));
            } else {
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(value0_6);
            }
        }
    }

    public static void operation2030(String text0_4, boolean flag1, boolean flag2, Integer value3_2, boolean flag4, boolean flag5, Integer value6, String... text7) {
        if (DELUXE_CLIENT.player != null) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2030(text0_4, flag1, flag2, value3_2, flag4, flag5, value6, text7));
            } else {
                MutableText value8 = operation2027(TEXT_DELUXE_1_21_11_4, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET));
                MutableText value9_2 = Text.literal(flag1 ? text0_4.replace('&', '§').replaceAll(field5065, field5066) : text0_4.replace('&', '§'));
                Style value10 = value9_2.getStyle();
                if (value3_2 != null) {
                    value10 = value10.withColor(TextColor.fromRgb(value3_2 & field5067));
                }
                if (flag1) {
                    value10 = value10.withBold(true);
                }
                if (flag2) {
                    value10 = value10.withItalic(true);
                }
                value9_2.setStyle(value10);
                value8.append(value9_2);
                for (String text14 : text7) {
                    MutableText value15 = Text.literal(flag4 ? text14.replace('&', '§').replaceAll(field5068, field5069) : text14.replace('&', '§'));
                    Style value16 = value15.getStyle();
                    if (value6 != null) {
                        value16 = value16.withColor(TextColor.fromRgb(value6 & field5070));
                    }
                    if (flag4) {
                        value16 = value16.withBold(true);
                    }
                    if (flag5) {
                        value16 = value16.withItalic(true);
                    }
                    value15.setStyle(value16);
                    value8.append(Text.literal(field5071)).append(value15);
                }
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(value8);
            }
        }
    }

    public static void operation2031(String text0_5) {
        if (DELUXE_CLIENT.player != null) {
            if (!DELUXE_CLIENT.isOnThread()) {
                DELUXE_CLIENT.execute(() -> operation2031(text0_5));
            } else {
                DELUXE_CLIENT.inGameHud.getChatHud().addMessage(operation2027(TEXT_DELUXE_1_21_11_3, RecoveredType293.field16524, RecoveredType293.field16526, true).append(Text.literal(Formatting.DARK_GRAY + " » " + Formatting.RESET)).append(Text.literal(text0_5)));
            }
        }
    }

    @Generated
    private ChatUtils() {
        throw new UnsupportedOperationException(TEXT_THIS_IS_A_UTILITY_CLASS_AND_CANNOT_BE_INSTANTIATED);
    }

    public static void operation2033(String text0_6, String... text1) {
        operation2030(text0_6, false, false, null, false, false, null, text1);
    }
}
