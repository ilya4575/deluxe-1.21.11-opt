package client.utils;

import client.DeluxeClient;
import client.mixins.DrawContextAccessor;
import client.modules.misc.NameProtect;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;

public final class RecoveredType94 {

    private static boolean field9859;

    private static boolean field9860;

    private static final int field9861 = -1;

    private static String field9862 = RecoveredType94.field9916;

    private static final HashMap<String, String> field9863 = new HashMap<>();

    private static final ConcurrentHashMap<RecoveredType94.NestedType489, Float> field9864 = new ConcurrentHashMap<>();

    private static final ConcurrentHashMap<String, String> field9865 = new ConcurrentHashMap<>();

    private static final String field9866 = new String("");

    private static final ArrayDeque<Float> field9867 = new ArrayDeque<>();

    private static float field9868 = 1.0F;

    private static final String field9869 = "[Render2D] Render2D initialized";

    private static final float field9870 = 16.0F;

    private static final float field9871 = 36.0F;

    private static final float field9872 = 36.0F;

    private static final float field9873 = 36.0F;

    private static final float field9874 = 255.0F;

    private static final float field9875 = 240.0F;

    private static final float field9876 = 100.0F;

    private static final float field9877 = 50.0F;

    private static final int field9878 = -16777216;

    private static final float field9879 = 255.0F;

    private static final float field9880 = 240.0F;

    private static final float field9881 = 100.0F;

    private static final float field9882 = 50.0F;

    private static final int field9883 = -16777216;

    private static final float field9884 = 0.5F;

    private static final float field9885 = 0.25F;

    private static final float field9886 = 0.5F;

    private static final int field9887 = 16777215;

    private static final int field9888 = -16777216;

    private static final int field9889 = 16777215;

    private static final int field9890 = -16777216;

    private static final long field9891 = 10L;

    private static final long field9892 = 1337L;

    private static final long field9893 = -7046029254386353131L;

    private static final int field9894 = 16777215;

    private static final int field9895 = -16777216;

    private static final int field9896 = 16777215;

    private static final int field9897 = -16777216;

    private static final float field9898 = 0.5F;

    private static final float field9899 = 25.0F;

    private static final float field9900 = 0.5F;

    private static final float field9901 = 25.0F;

    private static final float field9902 = 0.001F;

    private static final float field9903 = 0.01F;

    private static final float field9904 = 0.5F;

    private static final float field9905 = 0.01F;

    private static final float field9906 = 0.5F;

    private static final float field9907 = 0.5F;

    private static final float field9908 = 0.5F;

    private static final String field9909 = "[Render2D] textures reloaded";

    private static final String field9910 = "[Render2D] Render2D closed";

    private static final float field9911 = 0.85F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_RENDER2D_MSDF_CACHE = "render2d_msdf_cache";

    private static final String TEXT_MONTSERRAT = "montserrat";

    private static final String TEXT_MONTSERRAT_REGULAR = "montserrat_regular";

    private static final String TEXT_MONTSERRAT_MEDIUM = "montserrat_medium";

    private static final String TEXT_MONTSERRAT_SEMIBOLD = "montserrat_semibold";

    private static final String TEXT_MONTSERRAT_SEMI_BOLD = "montserrat_semi_bold";

    private static final String TEXT_MONTSERRAT_BOLD = "montserrat_bold";

    private static final String TEXT_MONTSERRAT_EXTRABOLD = "montserrat_extrabold";

    private static final String TEXT_MONTSERRAT_EXTRA_BOLD = "montserrat_extra_bold";

    private static final String TEXT_MONTSERRAT_BLACK = "montserrat_black";

    private static final String TEXT_MONTSERRAT_LIGHT = "montserrat_light";

    private static final String TEXT_MONTSERRAT_EXTRALIGHT = "montserrat_extralight";

    private static final String TEXT_MONTSERRAT_EXTRA_LIGHT = "montserrat_extra_light";

    private static final String TEXT_MONTSERRAT_THIN = "montserrat_thin";

    private static final String field9912 = "sf";

    private static final String TEXT_SF_REGULAR = "sf_regular";

    private static final String TEXT_SF_MEDIUM = "sf_medium";

    private static final String TEXT_SF_BOLD = "sf_bold";

    private static final String TEXT_KIMIKO = "kimiko";

    private static final String TEXT_EVENT_ICONS = "event_icons";

    private static final String TEXT_EVENTS_ICONS = "events_icons";

    private static final String TEXT_EVENTICONS = "eventicons";

    private static final String TEXT_ICONS = "icons";

    private static final String TEXT_ICON = "icon";

    private static final String TEXT_TEST = "test";

    private static final String TEXT_SEMIBOLD = "semibold";

    private static final String TEXT_THIN = "thin";

    private static final String TEXT_MINI = "mini";

    private static final String TEXT_LIGHT = "light";

    private static final String TEXT_SEMI = "semi";

    private static final String TEXT_MEDIUM = "medium";

    private static final String TEXT_SEMI_BOLD = "semi_bold";

    private static final String TEXT_SEMI_BOLD_2 = "semi-bold";

    private static final String TEXT_BOLD = "bold";

    private static final String TEXT_MONTSERRAT_REGULAR_2 = "montserrat-regular";

    private static final String TEXT_MONTSERRAT_MEDIUM_2 = "montserrat-medium";

    private static final String TEXT_MONTSERRAT_SEMIBOLD_2 = "montserrat-semibold";

    private static final String TEXT_MONTSERRAT_BOLD_2 = "montserrat-bold";

    private static final String TEXT_MONTSERRAT_EXTRABOLD_2 = "montserrat-extrabold";

    private static final String TEXT_MONTSERRAT_BLACK_2 = "montserrat-black";

    private static final String TEXT_MONTSERRAT_LIGHT_2 = "montserrat-light";

    private static final String TEXT_MONTSERRAT_EXTRALIGHT_2 = "montserrat-extralight";

    private static final String TEXT_MONTSERRAT_THIN_2 = "montserrat-thin";

    private static final String TEXT_SF_REGULAR_2 = "sf-regular";

    private static final String TEXT_SF_MEDIUM_2 = "sf-medium";

    private static final String TEXT_SF_BOLD_2 = "sf-bold";

    private static final String TEXT_KIMIKO_2 = "kimiko";

    private static final String TEXT_EVENT_ICONS_2 = "event-icons";

    private static final String TEXT_ICONS_2 = "icons";

    private static final String TEXT_TEST_2 = "test";

    private static final String TEXT_THIN_2 = "thin";

    private static final String TEXT_MINI_2 = "mini";

    private static final String TEXT_SEMI_2 = "semi";

    private static final String TEXT_SEMI_BOLD_3 = "semi_bold";

    private static final String TEXT_BOLD_2 = "bold";

    private static final float field9913 = 0.999F;

    private static final int field9914 = 16777215;

    private static final float field9915 = 0.999F;

    private static final String field9916 = "∅∆∏∑√∞∫≈≠₡₣₤₦₩₫₭₮₱₲₴₵₸₹₺₼₽ƏƒƠƷǅǎǓǤǯǺȞȫȷʒѢѫѲҊҝҠӿḈḝṚẅẎẓẞΔΩμπ№™℮‰†‡ĐđĦħĿŀŁłŊŋŒœŦŧĲĳĸſǆǇǈǉǊǋǌǪǫǮǻǼǽǾǿȀȁȂȃȄȅȆȇȈȉȊȋȌȍȎȏȐȑȒȓȘșȚțȟȪȬȭȰȱȲȳəʹʻʾˆˇ˘˙˚˛˜˝ЀЂЃЄЅІЇЈЉЊЋЌЍЎЏѣѳѴѵҋҌҍҎҏҐґҒғҔҕҖҗҘҙҚқҜҡҢңҤҥҦҧҨҩҪҫҬҭҮүҰұҲҳҴҵҶҷҸҹҺһҼҽҾҿӀӁӂӃӄӆӇӈӉӊӋӌӍӎӏӔӕӘәӚӛӜӝӞӟӠӡӢӣӤӥӦӧӨөӪӫӬӭӮӯӰӱӲӳӴӵӶӷӸӹӺӻӼӽӾԯḉḌḍḎḏḔḕḖḗḜḠḡḤḥḪḫḮḯḶḷḺḻṂṃṄṅṆṇṈṉṌṍṎṏṐṑṒṓṛṞṟṠṡṢṣṤṥṦṧṨṩṬṭṮṯṸṹṺṻẀẁẂẃẄẏẒẗẠạẢảẤấẦầẨẩẪẫẬậẮắẰằẲẳẴẵẶặẸẹẺẻẼẽẾếỀềỂểỄễỆệỈỉỊịỌọỎỏỐốỒồỔổỖỗỘộỚớỜờỞởỠỡỢợỤụỦủỨứỪừỬửỮữỰựỲỳỴỵỶỷỸỹ⁰⁴⁵⁶⁷⁸⁹₀₁₂₃₄₅₆₇₈₉€₧ℓ′″⁄⁒•…アイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲン天地火水木金土日月山川風雨雷電光闇魔剣龍神鬼王力心目手口人大小中上下左右前後東西南北春夏秋冬星空海島城門道車馬鳥魚虎狼熊蛇竜獣霊魂死生愛憎戦争平和";

    private static String operation3283(String text0) {
        String text1_21 = operation3353(text0);
        if (text1_21 == null) {
            return field9862;
        } else {
            String text2_2 = field9863.get(text1_21);
            if (text2_2 != null) {
                return text2_2;
            } else {
                StringBuilder text3 = new StringBuilder(field9862.length());
                for (int index4 = 0; index4 < field9862.length(); index4++) {
                    if (operation3421().operation1963(text1_21, field9862.charAt(index4))) {
                        text3.append(field9862.charAt(index4));
                    }
                }
                text2_2 = text3.length() < 16 ? field9862 : text3.toString();
                field9863.put(text1_21, text2_2);
                return text2_2;
            }
        }
    }

    public static void operation3284(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, int intValue7, int intValue8, int intValue9, int intValue10) {
        operation3305();
        operation3337().operation2580(new RecoveredType210(floatValue0, floatValue1, floatValue2, floatValue3, floatValue4, floatValue6, floatValue5).withColors(intValue7, intValue8, intValue9, intValue10));
    }

    private static RecoveredType141 operation3285() {
        return RecoveredType141.operation3789();
    }

    public static void operation3286(RecoveredType245 value0) {
        operation3320().operation4714(value0);
    }

    public static void operation3287(float floatValue0_2, float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6_2, float floatValue7, float floatValue8, int intValue9_2) {
        operation3304().operation3835(new RecoveredType184(floatValue0_2, floatValue1_2, floatValue2_2, floatValue3_2, floatValue4_2, floatValue5_2, floatValue6_2, floatValue7, floatValue8, intValue9_2));
    }

    public static void operation3288(DrawContext drawContext0, float floatValue1_3, float floatValue2_3, float floatValue3_3, float floatValue4_3, float floatValue5_3, float floatValue6_3, int intValue7_2) {
        operation3352(drawContext0);
        operation3397(floatValue1_3, floatValue2_3, floatValue3_3, floatValue4_3, floatValue5_3, floatValue6_3, intValue7_2);
        operation3413();
    }

    private static RecoveredType150 operation3289() {
        return RecoveredType150.operation3846();
    }

    private static RecoveredType115 operation3290() {
        return RecoveredType115.operation1622();
    }

    public static void operation3291(String text0_2, float floatValue1_4, float floatValue2_4, float floatValue3_4, float floatValue4_4, int... intValue5) {
        int[] intValue6_15 = new int[intValue5.length];
        for (int index7 = 0; index7 < intValue5.length; index7++) {
            intValue6_15[index7] = operation3396(intValue5[index7]);
        }
        operation3307().operation3956(new RecoveredType264(text0_2, floatValue1_4, floatValue2_4, floatValue3_4, floatValue4_4).withColors(intValue6_15));
    }

    public static void operation3292(float floatValue0_3, float floatValue1_5, float floatValue2_5, float floatValue3_5, float floatValue4_5, int intValue5_2, int intValue6, String text7, String text8, float floatValue9, float floatValue10, float floatValue11, float floatValue12) {
        operation3360(new RecoveredType91(floatValue0_3, floatValue1_5, floatValue2_5, floatValue3_5, floatValue4_5, intValue5_2, text7, text8, floatValue9, intValue6, floatValue10, floatValue11, floatValue12));
    }

    public static void operation3293(float floatValue0_4, float floatValue1_6, float floatValue2_6, float floatValue3_6, float floatValue4_6, int intValue5_3, float floatValue6_4, float floatValue7_2) {
        operation3372().operation1080(new RecoveredType27(floatValue0_4, floatValue1_6, floatValue2_6, floatValue3_6, floatValue4_6, intValue5_3, floatValue6_4, floatValue7_2));
    }

    public static void operation3294(String text0_3, String text1, float floatValue2_7, float floatValue3_7, float floatValue4_7, int intValue5_4, int intValue6_2, int intValue7_3, int intValue8_2, float floatValue9_2, float floatValue10_2, float floatValue11_2) {
        operation3305();
        text1 = NameProtect.getInstance().operation4582(text1);
        String text12 = operation3353(text0_3);
        if (text12 != null) {
            operation3421().operation1942(new RecoveredType90(text12, text1, floatValue2_7, floatValue3_7, floatValue4_7, operation3373(intValue5_4), operation3373(intValue6_2), operation3373(intValue7_3), operation3373(intValue8_2), floatValue9_2, floatValue10_2, floatValue11_2));
        } else {
            operation3383().operation3896(new RecoveredType254(text0_3, text1, floatValue2_7, floatValue3_7, floatValue4_7, intValue5_4, intValue6_2, intValue7_3, intValue8_2, floatValue9_2, floatValue10_2, floatValue11_2, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, true));
        }
    }

    public static void operation3295(float floatValue0_5, float floatValue1_7, float floatValue2_8, float floatValue3_8, float floatValue4_8, int intValue5_5, float floatValue6_5, float floatValue7_3, int intValue8_3) {
        float floatValue9_15 = floatValue2_8 - floatValue0_5;
        float floatValue10_10 = floatValue3_8 - floatValue1_7;
        float floatValue11_6 = (float) Math.sqrt(floatValue9_15 * floatValue9_15 + floatValue10_10 * floatValue10_10);
        if (!(floatValue11_6 < field9903) && intValue5_5 >>> 24 != 0 && !(floatValue4_8 <= 0.0F)) {
            float floatValue12_8 = floatValue9_15 / floatValue11_6;
            float floatValue13_5 = floatValue10_10 / floatValue11_6;
            float floatValue14_6 = Math.max(field9904, floatValue6_5 + floatValue7_3);
            int intValue15 = (int) Math.ceil(floatValue11_6 / floatValue14_6);
            if (intValue8_3 > 0 && intValue15 > intValue8_3) {
                intValue15 = intValue8_3;
            }
            for (int index16 = 0; index16 < intValue15; index16++) {
                float floatValue17_3 = index16 * floatValue14_6;
                float floatValue18_2 = Math.min(floatValue17_3 + floatValue6_5, floatValue11_6);
                if (!(floatValue18_2 <= floatValue17_3)) {
                    operation3297(floatValue0_5 + floatValue12_8 * floatValue17_3, floatValue1_7 + floatValue13_5 * floatValue17_3, floatValue0_5 + floatValue12_8 * floatValue18_2, floatValue1_7 + floatValue13_5 * floatValue18_2, floatValue4_8, intValue5_5);
                }
            }
        }
    }

    public static void operation3296(float floatValue0_6, float floatValue1_8, float floatValue2_9, float floatValue3_9, float floatValue4_9, int intValue5_6) {
        operation3305();
        operation3398().operation3706(new RecoveredType85(floatValue0_6, floatValue1_8, floatValue2_9, floatValue3_9, floatValue4_9, field9911, intValue5_6));
    }

    public static void operation3297(float floatValue0_7, float floatValue1_9, float floatValue2_10, float floatValue3_10, float floatValue4_10, int intValue5_7) {
        operation3372().operation1080(new RecoveredType27(floatValue0_7, floatValue1_9, floatValue2_10, floatValue3_10, floatValue4_10, intValue5_7));
    }

    public static void operation3298(String text0_4, String text1_2, float floatValue2_11, float floatValue3_11, float floatValue4_11, int intValue5_8) {
        String text6 = operation3283(text0_4);
        operation3421().setField4940(true);
        float floatValue7_37 = floatValue2_11;
        int intValue8_21 = 0;
        while (intValue8_21 < text1_2.length()) {
            int intValue9_13 = text1_2.codePointAt(intValue8_21);
            intValue8_21 += Character.charCount(intValue9_13);
            if (!Character.isWhitespace(intValue9_13)) {
                String text10_2 = String.valueOf(text6.charAt((int) (((System.currentTimeMillis() / field9891 + intValue8_21 * field9892) * field9893 >>> 10) % text6.length())));
                operation3380(text0_4, text10_2, floatValue7_37 + (operation3344(text0_4, new String(Character.toChars(intValue9_13)), floatValue4_11) - operation3344(text0_4, text10_2, floatValue4_11)) / 2.0F, floatValue3_11, floatValue4_11, intValue5_8);
            }
            floatValue7_37 += operation3344(text0_4, new String(Character.toChars(intValue9_13)), floatValue4_11);
        }
        operation3421().setField4940(false);
    }

    private static RecoveredType20 operation3299() {
        return RecoveredType20.operation728();
    }

    public static void operation3300(float floatValue0_8, float floatValue1_10, float floatValue2_12, float floatValue3_12, float floatValue4_12, float floatValue5_4, int intValue6_3, int intValue7_4, int intValue8_4, int intValue9_3) {
        operation3369(floatValue0_8, floatValue1_10, floatValue2_12, floatValue3_12, floatValue4_12, floatValue4_12, floatValue4_12, floatValue4_12, floatValue5_4, intValue6_3, intValue7_4, intValue8_4, intValue9_3);
    }

    public static void operation3301(String text0_5, String text1_3, float floatValue2_13, float floatValue3_13, float floatValue4_13, int intValue5_9, int intValue6_4, int intValue7_5, int intValue8_5) {
        operation3305();
        text1_3 = NameProtect.getInstance().operation4582(text1_3);
        String text9 = operation3353(text0_5);
        if (text9 != null) {
            operation3421().operation1942(new RecoveredType90(text9, text1_3, floatValue2_13, floatValue3_13, floatValue4_13, operation3373(intValue5_9), operation3373(intValue6_4), operation3373(intValue7_5), operation3373(intValue8_5)));
        } else {
            operation3383().operation3896(new RecoveredType254(text0_5, text1_3, floatValue2_13, floatValue3_13, floatValue4_13, intValue5_9, intValue6_4, intValue7_5, intValue8_5));
        }
    }

    public static void operation3302(RegistryEntry<StatusEffect> entry0, float floatValue1_11, float floatValue2_14, float floatValue3_14) {
        operation3306().operation4863(new RecoveredType1(entry0, floatValue1_11, floatValue2_14, floatValue3_14, operation3396(-1)));
    }

    public static void operation3303(String text0_6, float floatValue1_12, float floatValue2_15, float floatValue3_15, float floatValue4_14, float floatValue5_5, float floatValue6_6, float floatValue7_4, float floatValue8_2, float floatValue9_3, int intValue10_2) {
        if (!(floatValue3_15 <= 0.0F) && !(floatValue4_14 <= 0.0F)) {
            operation3307().operation3956(new RecoveredType264(text0_6, floatValue1_12, floatValue2_15, floatValue3_15, floatValue4_14, floatValue5_5, operation3396(intValue10_2)).withUv(floatValue6_6, floatValue7_4, floatValue8_2, floatValue9_3));
        }
    }

    private static RecoveredType153 operation3304() {
        return RecoveredType153.operation3827();
    }

    private static void operation3305() {
        RecoveredType169.operation3963().operation3966();
        RecoveredType279.operation4867().operation4859();
    }

    private static RecoveredType279 operation3306() {
        return RecoveredType279.operation4867();
    }

    private static RecoveredType169 operation3307() {
        return RecoveredType169.operation3963();
    }

    public static void operation3308(String text0_7, String text1_4, float floatValue2_16, float floatValue3_16, float floatValue4_15, int intValue5_10, float floatValue6_7, float floatValue7_5, float floatValue8_3, float floatValue9_4, float floatValue10_3) {
        operation3305();
        text1_4 = NameProtect.getInstance().operation4582(text1_4);
        if (text1_4 != null && text1_4.indexOf(167) >= 0) {
            StringBuilder text16 = new StringBuilder();
            for (RecoveredType337.NestedType625 value13 : RecoveredType337.operation3055(text1_4, intValue5_10)) {
                String text14 = value13.text().indexOf(167) >= 0 ? RecoveredType337.operation3056(value13.text()) : value13.text();
                if (!text14.isEmpty()) {
                    if (value13.obfuscated()) {
                        operation3298(text0_7, text14, floatValue2_16 + operation3344(text0_7, text16.toString(), floatValue4_15), floatValue3_16, floatValue4_15, value13.color() & field9894 | intValue5_10 & field9895);
                    } else {
                        operation3308(text0_7, text14, floatValue2_16 + operation3344(text0_7, text16.toString(), floatValue4_15), floatValue3_16, floatValue4_15, value13.color() & field9896 | intValue5_10 & field9897, floatValue6_7, floatValue7_5, floatValue8_3, floatValue9_4, floatValue10_3);
                    }
                    text16.append(text14);
                }
            }
        } else {
            String text11_2 = operation3353(text0_7);
            if (text11_2 != null) {
                operation3421().operation1942(new RecoveredType90(text11_2, text1_4, floatValue2_16, floatValue3_16, floatValue4_15, operation3373(intValue5_10)).withHorizontalFade(floatValue6_7, floatValue7_5, floatValue8_3, floatValue9_4, floatValue10_3));
            } else {
                operation3383().operation3896(new RecoveredType254(text0_7, text1_4, floatValue2_16, floatValue3_16, floatValue4_15, intValue5_10).withHorizontalFade(floatValue6_7, floatValue7_5, floatValue8_3, floatValue9_4, floatValue10_3));
            }
        }
    }

    private static RecoveredType287 operation3309() {
        return RecoveredType287.operation2678();
    }

    public static void operation3310(StatusEffectInstance value0_2, float floatValue1_13, float floatValue2_17, float floatValue3_17) {
        if (value0_2 != null && value0_2.shouldShowIcon()) {
            operation3306().operation4863(new RecoveredType1(value0_2, floatValue1_13, floatValue2_17, floatValue3_17, operation3396(-1)));
        }
    }

    public static void operation3311(DrawContext drawContext0_2) {
        RecoveredType324.operation2918();
        if (drawContext0_2 != null) {
            drawContext0_2.disableScissor();
        }
    }

    public static void operation3312(float floatValue0_9, float floatValue1_14, float floatValue2_18, float floatValue3_18, float floatValue4_16, int intValue5_11, int intValue6_5, int intValue7_6, int intValue8_6) {
        operation3389(floatValue0_9, floatValue1_14, floatValue2_18, floatValue3_18, floatValue4_16, floatValue4_16, floatValue4_16, floatValue4_16, intValue5_11, intValue6_5, intValue7_6, intValue8_6);
    }

    public static void operation3313(float floatValue0_10, float floatValue1_15, float floatValue2_19, float floatValue3_19, float floatValue4_17, int intValue5_12, float floatValue6_8, float floatValue7_6, int intValue8_7, float floatValue9_5, float floatValue10_4) {
        float floatValue11_7 = floatValue2_19 - floatValue0_10;
        float floatValue12_9 = floatValue3_19 - floatValue1_15;
        float floatValue13_6 = (float) Math.sqrt(floatValue11_7 * floatValue11_7 + floatValue12_9 * floatValue12_9);
        if (!(floatValue13_6 < field9905) && intValue5_12 >>> 24 != 0 && !(floatValue4_17 <= 0.0F)) {
            float floatValue14_7 = floatValue11_7 / floatValue13_6;
            float floatValue15_4 = floatValue12_9 / floatValue13_6;
            float floatValue16_3 = Math.max(field9906, floatValue6_8 + floatValue7_6);
            int intValue17 = (int) Math.ceil(floatValue13_6 / floatValue16_3);
            if (intValue8_7 > 0 && intValue17 > intValue8_7) {
                intValue17 = intValue8_7;
            }
            for (int index18 = 0; index18 < intValue17; index18++) {
                float floatValue19_2 = index18 * floatValue16_3;
                float floatValue20 = Math.min(floatValue19_2 + floatValue6_8, floatValue13_6);
                if (!(floatValue20 <= floatValue19_2)) {
                    float floatValue21 = operation3345(floatValue19_2 / floatValue13_6, floatValue9_5, floatValue10_4);
                    float floatValue22 = operation3345(floatValue20 / floatValue13_6, floatValue9_5, floatValue10_4);
                    operation3293(floatValue0_10 + floatValue14_7 * floatValue19_2, floatValue1_15 + floatValue15_4 * floatValue19_2, floatValue0_10 + floatValue14_7 * floatValue20, floatValue1_15 + floatValue15_4 * floatValue20, floatValue4_17, intValue5_12, floatValue21, floatValue22);
                }
            }
        }
    }

    public static void operation3314(DrawContext drawContext0_3) {
        if (drawContext0_3 != null) {
            ((RecoveredType182) ((DrawContextAccessor) drawContext0_3).getGuiRenderState()).bumpLayerSerial();
        }
    }

    public static void operation3315(float floatValue0_11, float floatValue1_16, float floatValue2_20, float floatValue3_20, float floatValue4_18, int intValue5_13, float floatValue6_9) {
        operation3328(new RecoveredType212(floatValue0_11, floatValue1_16, floatValue2_20, floatValue3_20, floatValue4_18, intValue5_13, floatValue6_9));
    }

    public static void operation3316(float floatValue0_12, float floatValue1_17, float floatValue2_21, float floatValue3_21, int intValue4) {
        operation3305();
        operation3332().operation1578(new RecoveredType163(floatValue0_12, floatValue1_17, floatValue2_21, operation3396(intValue4)).withThickness(floatValue3_21));
    }

    public static void operation3317(RecoveredType181 value0_3) {
        operation3305();
        operation3299().operation737(value0_3);
    }

    private static String operation3318(String text0_8) {
        if (text0_8 != null && !text0_8.isBlank()) {
            String text1_22 = text0_8.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
            return switch(text1_22) {
                case TEXT_MONTSERRAT, TEXT_MONTSERRAT_REGULAR ->
                    TEXT_MONTSERRAT_REGULAR_2;
                case TEXT_MONTSERRAT_MEDIUM ->
                    TEXT_MONTSERRAT_MEDIUM_2;
                case TEXT_MONTSERRAT_SEMIBOLD, TEXT_MONTSERRAT_SEMI_BOLD ->
                    TEXT_MONTSERRAT_SEMIBOLD_2;
                case TEXT_MONTSERRAT_BOLD ->
                    TEXT_MONTSERRAT_BOLD_2;
                case TEXT_MONTSERRAT_EXTRABOLD, TEXT_MONTSERRAT_EXTRA_BOLD ->
                    TEXT_MONTSERRAT_EXTRABOLD_2;
                case TEXT_MONTSERRAT_BLACK ->
                    TEXT_MONTSERRAT_BLACK_2;
                case TEXT_MONTSERRAT_LIGHT ->
                    TEXT_MONTSERRAT_LIGHT_2;
                case TEXT_MONTSERRAT_EXTRALIGHT, TEXT_MONTSERRAT_EXTRA_LIGHT ->
                    TEXT_MONTSERRAT_EXTRALIGHT_2;
                case TEXT_MONTSERRAT_THIN ->
                    TEXT_MONTSERRAT_THIN_2;
                case field9912, TEXT_SF_REGULAR ->
                    TEXT_SF_REGULAR_2;
                case TEXT_SF_MEDIUM ->
                    TEXT_SF_MEDIUM_2;
                case TEXT_SF_BOLD ->
                    TEXT_SF_BOLD_2;
                case TEXT_KIMIKO ->
                    TEXT_KIMIKO_2;
                case TEXT_EVENT_ICONS, TEXT_EVENTS_ICONS, TEXT_EVENTICONS ->
                    TEXT_EVENT_ICONS_2;
                case TEXT_ICONS, TEXT_ICON ->
                    TEXT_ICONS_2;
                case TEXT_TEST, TEXT_SEMIBOLD ->
                    TEXT_TEST_2;
                case TEXT_THIN ->
                    TEXT_THIN_2;
                case TEXT_MINI, TEXT_LIGHT ->
                    TEXT_MINI_2;
                case TEXT_SEMI, TEXT_MEDIUM ->
                    TEXT_SEMI_2;
                case TEXT_SEMI_BOLD, TEXT_SEMI_BOLD_2 ->
                    TEXT_SEMI_BOLD_3;
                case TEXT_BOLD ->
                    TEXT_BOLD_2;
                default ->
                    null;
            };
        } else {
            return null;
        }
    }

    public static void operation3319(float floatValue0_13, float floatValue1_18, float floatValue2_22, float floatValue3_22, float floatValue4_19, float floatValue5_6, float floatValue6_10, float floatValue7_7, float floatValue8_4, int intValue9_4, List<RecoveredType180> list10) {
        operation3305();
        intValue9_4 = operation3396(intValue9_4);
        list10 = operation3349(list10);
        operation3309().operation2691(new RecoveredType278(floatValue0_13, floatValue1_18, floatValue2_22, floatValue3_22, floatValue4_19, floatValue5_6, floatValue6_10, floatValue7_7, floatValue8_4, intValue9_4, list10));
    }

    private static RecoveredType248 operation3320() {
        return RecoveredType248.operation4706();
    }

    public static void operation3321(RecoveredType342 value0_4) {
        operation3305();
        operation3408().operation3725(value0_4);
    }

    private static RecoveredType320 operation3322() {
        return RecoveredType320.operation2836();
    }

    public static void operation3323(float floatValue0_14, float floatValue1_19, float floatValue2_23, float floatValue3_23, float floatValue4_20, float floatValue5_7) {
        operation3423(floatValue0_14, floatValue1_19, floatValue2_23, floatValue3_23, floatValue4_20, floatValue5_7, 1.0F, -1);
    }

    public static void operation3324(String text0_9, float floatValue1_20, float floatValue2_24, float floatValue3_24, float floatValue4_21, float floatValue5_8, int intValue6_6) {
        operation3307().operation3956(new RecoveredType264(text0_9, floatValue1_20, floatValue2_24, floatValue3_24, floatValue4_21, floatValue5_8, operation3396(intValue6_6)));
    }

    public static void operation3325(float floatValue0_15, float floatValue1_21, float floatValue2_25, float floatValue3_25, int intValue4_2, float floatValue5_9) {
        operation3305();
        operation3416().operation2079(RecoveredType276.alpha(floatValue0_15, floatValue1_21, floatValue2_25, floatValue3_25, intValue4_2, floatValue5_9 * field9868));
    }

    public static void operation3326(String text0_10, float floatValue1_22, float floatValue2_26, float floatValue3_26, float floatValue4_22, float floatValue5_10, float floatValue6_11, float floatValue7_8, int intValue8_8) {
        int intValue9_14 = operation3396(intValue8_8);
        operation3307().operation3956(new RecoveredType264(text0_10, floatValue1_22, floatValue2_26, floatValue3_26, floatValue4_22, floatValue5_10, floatValue6_11, floatValue7_8, intValue9_14, intValue9_14, intValue9_14, intValue9_14));
    }

    public static void operation3327(float floatValue0_16, float floatValue1_23, float floatValue2_27, float floatValue3_27, int intValue4_3) {
        operation3371(floatValue0_16, floatValue1_23, floatValue2_27, floatValue3_27, 0.0F, intValue4_3);
    }

    public static void operation3328(RecoveredType212 value0_5) {
        if (value0_5 != null) {
            operation3305();
            operation3289().operation3862(value0_5);
        }
    }

    public static void operation3329(float floatValue0_17, float floatValue1_24, float floatValue2_28, float floatValue3_28, float floatValue4_23, float floatValue5_11, float floatValue6_12, float floatValue7_9, int intValue8_9, int intValue9_5) {
        operation3401(floatValue0_17, floatValue1_24, floatValue2_28, floatValue3_28, floatValue4_23, field9898, floatValue5_11, floatValue6_12, floatValue7_9, field9899, intValue8_9, intValue9_5);
    }

    public static void operation3330(float floatValue0_18, float floatValue1_25, float floatValue2_29, float floatValue3_29, float floatValue4_24, float floatValue5_12, float floatValue6_13, int intValue7_7) {
        operation3377().operation1771(new RecoveredType315(floatValue0_18, floatValue1_25, floatValue2_29, floatValue3_29, floatValue4_24, floatValue5_12, floatValue6_13, intValue7_7));
    }

    public static void operation3331(float floatValue0_19, float floatValue1_26, float floatValue2_30, float floatValue3_30, float floatValue4_25, float floatValue5_13, float floatValue6_14, float floatValue7_10, float floatValue8_5, int intValue9_6, RecoveredType180... value10) {
        operation3305();
        operation3319(floatValue0_19, floatValue1_26, floatValue2_30, floatValue3_30, floatValue4_25, floatValue5_13, floatValue6_14, floatValue7_10, floatValue8_5, intValue9_6, Arrays.asList(value10));
    }

    private static RecoveredType93 operation3332() {
        return RecoveredType93.operation1591();
    }

    public static void operation3333(float floatValue0_20, float floatValue1_27, float floatValue2_31, float floatValue3_31, float floatValue4_26, int intValue5_14, int intValue6_7) {
        operation3305();
        operation3357().operation3513(new RecoveredType31(floatValue0_20, floatValue1_27, floatValue2_31, floatValue3_31, floatValue4_26, intValue5_14, operation3396(intValue6_7)));
    }

    public static void operation3334(String text0_11, String text1_5, float floatValue2_32, float floatValue3_32, float floatValue4_27, int intValue5_15, int intValue6_8, int intValue7_8, int intValue8_10) {
        operation3305();
        operation3421().operation1942(new RecoveredType90(text0_11, text1_5, floatValue2_32, floatValue3_32, floatValue4_27, operation3373(intValue5_15), operation3373(intValue6_8), operation3373(intValue7_8), operation3373(intValue8_10)));
    }

    public static void operation3335(RecoveredType90 value0_6) {
        operation3305();
        if (value0_6 != null) {
            operation3421().operation1942(new RecoveredType90(value0_6.fontName(), value0_6.text(), value0_6.field9855(), value0_6.field9856(), value0_6.size(), operation3373(value0_6.colorTopLeft()), operation3373(value0_6.colorTopRight()), operation3373(value0_6.colorBottomRight()), operation3373(value0_6.colorBottomLeft()), value0_6.rotationDegrees(), value0_6.rotationOriginX(), value0_6.rotationOriginY()).withHorizontalFade(value0_6.fadeLeftX(), value0_6.fadeRightX(), value0_6.fadeWidth(), value0_6.fadeLeftStrength(), value0_6.fadeRightStrength()));
        }
    }

    private static void operation3336(String text0_12, String text1_6, float floatValue2_33, float floatValue3_33, float floatValue4_28, int intValue5_16) {
        String text6_2 = operation3353(text0_12);
        if (text6_2 != null) {
            operation3421().operation1942(new RecoveredType90(text6_2, text1_6, floatValue2_33, floatValue3_33, floatValue4_28, operation3373(intValue5_16)));
        } else {
            operation3383().operation3896(new RecoveredType254(text0_12, text1_6, floatValue2_33, floatValue3_33, floatValue4_28, intValue5_16));
        }
    }

    private static RecoveredType256 operation3337() {
        return RecoveredType256.operation2552();
    }

    private static RecoveredType259 operation3338() {
        return RecoveredType259.operation4764();
    }

    public static void operation3339(float floatValue0_21) {
        field9867.push(field9868);
        field9868 = field9868 * Math.max(0.0F, Math.min(1.0F, floatValue0_21));
    }

    private static RecoveredType113 operation3340() {
        return RecoveredType113.operation1720();
    }

    public static float operation3341(String text0_13, String text1_7, float floatValue2_34) {
        return operation3421().operation1946(text0_13, text1_7, floatValue2_34);
    }

    public static void operation3342(float floatValue0_22, float floatValue1_28, float floatValue2_35, float floatValue3_34, float floatValue4_29, float floatValue5_14, float floatValue6_15, int intValue7_9) {
        operation3340().operation1722(new RecoveredType23(floatValue0_22, floatValue1_28, floatValue2_35, floatValue3_34, floatValue4_29, floatValue5_14, floatValue6_15, intValue7_9));
    }

    public static void operation3343(DrawContext drawContext0_4, float floatValue1_29, float floatValue2_36, float floatValue3_35, float floatValue4_30, float floatValue5_15, int intValue6_9) {
        operation3352(drawContext0_4);
        operation3371(floatValue1_29, floatValue2_36, floatValue3_35, floatValue4_30, floatValue5_15, intValue6_9);
        operation3413();
    }

    public static float operation3344(String text0_14, String text1_8, float floatValue2_37) {
        if (text1_8 != null && text1_8.indexOf(167) >= 0) {
            text1_8 = RecoveredType337.operation3056(text1_8);
        }
        text1_8 = NameProtect.getInstance().operation4582(text1_8);
        String text3_2 = operation3353(text0_14);
        if (text3_2 != null) {
            if (text1_8 != null && !text1_8.isEmpty()) {
                RecoveredType94.NestedType489 value4 = new RecoveredType94.NestedType489(text3_2, text1_8, floatValue2_37);
                Float value5 = field9864.get(value4);
                if (value5 != null) {
                    return value5;
                } else {
                    float floatValue6_45 = operation3421().operation1946(text3_2, text1_8, floatValue2_37);
                    if (floatValue6_45 > 0.0F) {
                        if (field9864.size() > 8192) {
                            field9864.clear();
                        }
                        field9864.put(value4, floatValue6_45);
                    }
                    return floatValue6_45;
                }
            } else {
                return operation3421().operation1946(text3_2, text1_8, floatValue2_37);
            }
        } else {
            return operation3383().operation3901(text0_14, text1_8, floatValue2_37);
        }
    }

    private static float operation3345(float floatValue0_23, float floatValue1_30, float floatValue2_38) {
        floatValue0_23 = Math.max(0.0F, Math.min(1.0F, floatValue0_23));
        float floatValue3_84 = floatValue0_23 < field9907 ? floatValue1_30 : floatValue2_38;
        float floatValue4_76 = 1.0F - Math.abs(floatValue0_23 - field9908) * 2.0F;
        return floatValue3_84 + (1.0F - floatValue3_84) * floatValue4_76;
    }

    public static void operation3346(String text0_15, String text1_9, float floatValue2_39, float floatValue3_36, float floatValue4_31, int intValue5_17, float floatValue6_16, float floatValue7_11, float floatValue8_6, float floatValue9_6) {
        operation3305();
        operation3421().operation1962(new RecoveredType90(text0_15, text1_9, floatValue2_39, floatValue3_36, floatValue4_31, intValue5_17), floatValue6_16, floatValue7_11, floatValue8_6, floatValue9_6);
    }

    public static void operation3347(float floatValue0_24, float floatValue1_31, int intValue2, float floatValue3_37, float floatValue4_32) {
        operation3328(new RecoveredType212(floatValue0_24, floatValue1_31, 0.0F, 0.0F, 0.0F, intValue2, floatValue3_37).withIntensity(floatValue4_32));
    }

    public static void operation3348(float floatValue0_25, float floatValue1_32, float floatValue2_40, float floatValue3_38, float floatValue4_33, float floatValue5_16, float floatValue6_17, float floatValue7_12, int intValue8_11, int intValue9_7) {
        operation3376().operation2513(new RecoveredType105(floatValue0_25, floatValue1_32, floatValue2_40, floatValue3_38, floatValue4_33, floatValue4_33, floatValue4_33, floatValue4_33, field9900, floatValue5_16, floatValue6_17, floatValue7_12, field9901, intValue8_11, intValue9_7, true));
    }

    private static List<RecoveredType180> operation3349(List<RecoveredType180> list0) {
        if (!(field9868 >= field9915) && list0 != null && !list0.isEmpty()) {
            ArrayList list1 = new ArrayList(list0.size());
            for (RecoveredType180 value3 : list0) {
                list1.add(new RecoveredType180(value3.startDegrees(), value3.endDegrees(), operation3396(value3.color())));
            }
            return list1;
        } else {
            return list0;
        }
    }

    public static void operation3350(StatusEffectInstance value0_7, float floatValue1_33, float floatValue2_41, float floatValue3_39, int intValue4_4) {
        if (value0_7 != null && value0_7.shouldShowIcon()) {
            operation3306().operation4863(new RecoveredType1(value0_7, floatValue1_33, floatValue2_41, floatValue3_39, operation3396(intValue4_4)));
        }
    }

    public static void operation3351(String text0_16, float floatValue1_34, float floatValue2_42, float floatValue3_40, float floatValue4_34, float floatValue5_17, float floatValue6_18, float floatValue7_13, int intValue8_12) {
        operation3307().operation3956(new RecoveredType264(text0_16, floatValue1_34, floatValue2_42, floatValue3_40, floatValue4_34, operation3396(intValue8_12)).withRotation(floatValue5_17, floatValue6_18, floatValue7_13).withGlow());
    }

    public static void operation3352(DrawContext drawContext0_5) {
        if (!field9860) {
            field9860 = true;
            field9868 = 1.0F;
            field9867.clear();
            RecoveredType324.operation2917();
            RecoveredType195.operation4260();
            operation3337().setField7199(drawContext0_5);
            operation3299().setField744(drawContext0_5);
            operation3408().setField11020(drawContext0_5);
            operation3338().setField16132(drawContext0_5);
            operation3332().setField3922(drawContext0_5);
            operation3357().setField10338(drawContext0_5);
            operation3285().setField11149(drawContext0_5);
            operation3398().setField10997(drawContext0_5);
            operation3416().setField5173(drawContext0_5);
            operation3320().setField16021(drawContext0_5);
            operation3427().operation1544(drawContext0_5);
            operation3419().setField12703(drawContext0_5);
            operation3309().setField7614(drawContext0_5);
            operation3383().operation3900(drawContext0_5);
            operation3421().operation1932(drawContext0_5);
            operation3377().operation1769(drawContext0_5);
            operation3340().operation1717(drawContext0_5);
            operation3304().operation3837(drawContext0_5);
            operation3322().setField8046(drawContext0_5);
            operation3307().operation3951(drawContext0_5);
            operation3372().setField1907(drawContext0_5);
            operation3306().operation4866(drawContext0_5);
            operation3376().setField7141(drawContext0_5);
            operation3290().setField4111(drawContext0_5);
            operation3289().setField11331(drawContext0_5);
            RecoveredType86.operation1557(drawContext0_5);
        }
    }

    private static String operation3353(String text0_17) {
        if (text0_17 == null) {
            return null;
        } else {
            String text1_23 = field9865.get(text0_17);
            if (text1_23 == null) {
                text1_23 = operation3318(text0_17);
                if (text1_23 == null) {
                    text1_23 = field9866;
                }
                field9865.put(text0_17, text1_23);
            }
            return text1_23 == field9866 ? null : text1_23;
        }
    }

    public static void operation3354(float floatValue0_26, float floatValue1_35, float floatValue2_43, float floatValue3_41, float floatValue4_35) {
        operation3305();
        operation3337().operation2567(new RecoveredType210(floatValue0_26, floatValue1_35, floatValue2_43, floatValue3_41, floatValue4_35, 1.0F, field9871).withColor(operation3396(-1)));
    }

    public static void operation3355(String text0_18, String text1_10, float floatValue2_44, float floatValue3_42, float floatValue4_36, int intValue5_18, float floatValue6_19, float floatValue7_14, float floatValue8_7, boolean flag9, boolean flag10) {
        operation3308(text0_18, text1_10, floatValue2_44, floatValue3_42, floatValue4_36, intValue5_18, floatValue6_19, floatValue7_14, floatValue8_7, flag9 ? 1.0F : 0.0F, flag10 ? 1.0F : 0.0F);
    }

    public static RecoveredType328 operation3356() {
        return new RecoveredType328();
    }

    private static RecoveredType96 operation3357() {
        return RecoveredType96.operation3516();
    }

    public static void operation3358(float floatValue0_27, float floatValue1_36, float floatValue2_45, float floatValue3_43, float floatValue4_37, float floatValue5_18, int intValue6_10, List<RecoveredType180> list7) {
        operation3305();
        operation3309().operation2691(new RecoveredType278(floatValue0_27, floatValue1_36, floatValue2_45, floatValue3_43, floatValue4_37, floatValue5_18, operation3396(intValue6_10), operation3349(list7)));
    }

    public static void operation3359(DrawContext drawContext0_6, String text1_11, String text2, float floatValue3_44, float floatValue4_38, float floatValue5_19, int intValue6_11) {
        operation3352(drawContext0_6);
        operation3380(text1_11, text2, floatValue3_44, floatValue4_38, floatValue5_19, intValue6_11);
        operation3413();
    }

    public static void operation3360(RecoveredType91 value0_8) {
        operation3305();
        if (value0_8 != null && value0_8.backgroundVisible()) {
            operation3389(value0_8.field9857(), value0_8.field9858(), value0_8.width(), value0_8.height(), value0_8.radiusTopLeft(), value0_8.radiusTopRight(), value0_8.radiusBottomRight(), value0_8.radiusBottomLeft(), value0_8.colorTopLeft(), value0_8.colorTopRight(), value0_8.colorBottomRight(), value0_8.colorBottomLeft());
        }
        if (value0_8 != null && value0_8.iconsVisible()) {
            operation3427().operation1522(value0_8);
        }
    }

    public static void operation3361(float floatValue0_28, float floatValue1_37, float floatValue2_46, float floatValue3_45, float floatValue4_39, int intValue5_19, float floatValue6_20, float floatValue7_15) {
        operation3328(new RecoveredType212(floatValue0_28, floatValue1_37, floatValue2_46, floatValue3_45, floatValue4_39, intValue5_19, floatValue6_20).withIntensity(floatValue7_15));
    }

    public static void operation3362(float floatValue0_29, float floatValue1_38, float floatValue2_47, float floatValue3_46, float floatValue4_40, float floatValue5_20, int intValue6_12, RecoveredType180... value7) {
        operation3305();
        operation3358(floatValue0_29, floatValue1_38, floatValue2_47, floatValue3_46, floatValue4_40, floatValue5_20, intValue6_12, Arrays.asList(value7));
    }

    public static void operation3363(String text0_19, String text1_12, float floatValue2_48, float floatValue3_47, float floatValue4_41, int intValue5_20, float floatValue6_21, float floatValue7_16, float floatValue8_8) {
        operation3305();
        operation3421().operation1942(new RecoveredType90(text0_19, text1_12, floatValue2_48, floatValue3_47, floatValue4_41, operation3373(intValue5_20), floatValue6_21, floatValue7_16, floatValue8_8));
    }

    public static void operation3364(RecoveredType210 value0_9) {
        operation3305();
        operation3337().operation2580(value0_9);
    }

    public static void operation3365(String text0_20, String text1_13, float floatValue2_49, float floatValue3_48, float floatValue4_42, int intValue5_21) {
        operation3305();
        operation3421().operation1942(new RecoveredType90(text0_20, text1_13, floatValue2_49, floatValue3_48, floatValue4_42, operation3373(intValue5_21)));
    }

    public static void operation3366(float floatValue0_30, float floatValue1_39, float floatValue2_50, float floatValue3_49, float[] floatValue4_43, int intValue5_22, float floatValue6_22, float floatValue7_17, int intValue8_13, float floatValue9_7, boolean flag10_2, float floatValue11_3, float floatValue12_2, float floatValue13, float floatValue14) {
        operation3305();
        operation3299().operation737(new RecoveredType181(floatValue0_30, floatValue1_39, floatValue2_50, floatValue3_49, floatValue4_43, intValue5_22, floatValue6_22, floatValue7_17, intValue8_13, floatValue9_7, flag10_2, floatValue11_3, floatValue12_2, floatValue13, floatValue14));
    }

    public static void operation3367(int intValue0) {
        RecoveredType256.operation2583(intValue0);
    }

    public static void operation3368() {
        RecoveredType256.operation2534();
        RecoveredType20.operation744();
        RecoveredType136.operation3738();
        RecoveredType259.operation4771();
        RecoveredType93.operation1592();
        RecoveredType96.operation3528();
        RecoveredType141.operation3776();
        RecoveredType131.operation3709();
        RecoveredType198.operation2065();
        RecoveredType248.operation4705();
        RecoveredType84.operation1541();
        RecoveredType187.operation4217();
        RecoveredType287.operation2682();
        RecoveredType161.operation3895();
        RecoveredType155.operation1934();
        RecoveredType125.operation1776();
        RecoveredType113.operation1725();
        RecoveredType153.operation3830();
        RecoveredType320.operation2834();
        RecoveredType169.operation3962();
        RecoveredType50.operation1070();
        RecoveredType279.operation4865();
        RecoveredType258.operation2518();
        RecoveredType115.operation1620();
        RecoveredType150.operation3864();
        RecoveredType133.operation1822();
        DeluxeClient.logger().info(field9910);
    }

    public static void operation3369(float floatValue0_31, float floatValue1_40, float floatValue2_51, float floatValue3_50, float floatValue4_44, float floatValue5_21, float floatValue6_23, float floatValue7_18, float floatValue8_9, int intValue9_8, int intValue10_3, int intValue11, int intValue12) {
        operation3305();
        operation3419().operation4221(new RecoveredType59(floatValue0_31, floatValue1_40, floatValue2_51, floatValue3_50, floatValue4_44, floatValue5_21, floatValue6_23, floatValue7_18, floatValue8_9, operation3396(intValue9_8), operation3396(intValue10_3), operation3396(intValue11), operation3396(intValue12), field9886, null));
    }

    public static void operation3370(RecoveredType254 value0_10) {
        operation3305();
        if (value0_10 != null && !value0_10.hasHorizontalFade() && Math.abs(value0_10.rotationDegrees()) < field9902) {
            String text1_24 = operation3353(value0_10.fontName());
            if (text1_24 != null) {
                operation3421().operation1942(new RecoveredType90(text1_24, value0_10.text(), value0_10.field16042(), value0_10.field16043(), value0_10.size(), operation3373(value0_10.colorTopLeft()), operation3373(value0_10.colorTopRight()), operation3373(value0_10.colorBottomRight()), operation3373(value0_10.colorBottomLeft())));
                return;
            }
        }
        operation3383().operation3896(value0_10);
    }

    public static void operation3371(float floatValue0_32, float floatValue1_41, float floatValue2_52, float floatValue3_51, float floatValue4_45, int intValue5_23) {
        operation3305();
        operation3320().operation4714(new RecoveredType245(floatValue0_32, floatValue1_41, floatValue2_52, floatValue3_51, floatValue4_45, operation3396(intValue5_23)));
    }

    private static RecoveredType50 operation3372() {
        return RecoveredType50.operation1073();
    }

    private static int operation3373(int intValue0_2) {
        return operation3396(intValue0_2);
    }

    public static void operation3374(float floatValue0_33, float floatValue1_42, float floatValue2_53, float floatValue3_52, float floatValue4_46, float floatValue5_22, float floatValue6_24, float floatValue7_19) {
        operation3305();
        operation3337().operation2567(new RecoveredType210(floatValue0_33, floatValue1_42, floatValue2_53, floatValue3_52, floatValue4_46, floatValue5_22, floatValue6_24, floatValue7_19, 1.0F, field9873, operation3396(-1)));
    }

    public static void operation3375(String text0_21, float floatValue1_43, float floatValue2_54, float floatValue3_53, float floatValue4_47, float floatValue5_23, float floatValue6_25, float floatValue7_20, float floatValue8_10, float floatValue9_8, float floatValue10_5, int intValue11_2) {
        if (!(floatValue3_53 <= 0.0F) && !(floatValue4_47 <= 0.0F)) {
            operation3307().operation3956(new RecoveredType264(text0_21, floatValue1_43, floatValue2_54, floatValue3_53, floatValue4_47, floatValue5_23, operation3396(intValue11_2)).withSmoothness(floatValue6_25).withUv(floatValue7_20, floatValue8_10, floatValue9_8, floatValue10_5).withNearest());
        }
    }

    private static RecoveredType258 operation3376() {
        return RecoveredType258.operation2516();
    }

    private static RecoveredType125 operation3377() {
        return RecoveredType125.operation1774();
    }

    public static void operation3378() {
        RecoveredType169.operation3963().operation3949();
        RecoveredType155.operation1938().operation1949();
        RecoveredType279.operation4867().operation4861();
        RecoveredType128.operation3682();
        field9864.clear();
        DeluxeClient.logger().info(field9909);
    }

    public static void operation3379(float floatValue0_34, float floatValue1_44, float floatValue2_55, float floatValue3_54, float floatValue4_48, float floatValue5_24, float floatValue6_26, float floatValue7_21, float floatValue8_11, int intValue9_9) {
        operation3305();
        operation3419().operation4221(new RecoveredType59(floatValue0_34, floatValue1_44, floatValue2_55, floatValue3_54, floatValue4_48, floatValue5_24, floatValue6_26, floatValue7_21, floatValue8_11, operation3396(intValue9_9)));
    }

    public static void operation3380(String text0_22, String text1_14, float floatValue2_56, float floatValue3_55, float floatValue4_49, int intValue5_24) {
        operation3305();
        if (text1_14 != null && text1_14.indexOf(167) >= 0) {
            StringBuilder text6_3 = new StringBuilder();
            for (RecoveredType337.NestedType625 value8 : RecoveredType337.operation3055(text1_14, intValue5_24)) {
                String text9_2 = value8.text().indexOf(167) >= 0 ? RecoveredType337.operation3056(value8.text()) : value8.text();
                if (!text9_2.isEmpty()) {
                    if (value8.obfuscated()) {
                        operation3298(text0_22, text9_2, floatValue2_56 + operation3344(text0_22, text6_3.toString(), floatValue4_49), floatValue3_55, floatValue4_49, value8.color() & field9887 | intValue5_24 & field9888);
                    } else {
                        operation3404(text0_22, text9_2, floatValue2_56 + operation3344(text0_22, text6_3.toString(), floatValue4_49), floatValue3_55, floatValue4_49, value8.color() & field9889 | intValue5_24 & field9890);
                    }
                    text6_3.append(text9_2);
                }
            }
        } else {
            operation3404(text0_22, text1_14, floatValue2_56, floatValue3_55, floatValue4_49, intValue5_24);
        }
    }

    public static void operation3381(RecoveredType59 value0_11) {
        operation3305();
        operation3419().operation4221(value0_11);
    }

    public static RecoveredType180 operation3382(float floatValue0_35, float floatValue1_45, int intValue2_2) {
        return RecoveredType180.operation2006(floatValue0_35, floatValue1_45, intValue2_2);
    }

    private static RecoveredType161 operation3383() {
        return RecoveredType161.operation3898();
    }

    public static void operation3384(DrawContext drawContext0_7, float floatValue1_46, float floatValue2_57, float floatValue3_56, float floatValue4_50, float floatValue5_25, float floatValue6_27) {
        operation3352(drawContext0_7);
        operation3323(floatValue1_46, floatValue2_57, floatValue3_56, floatValue4_50, floatValue5_25, floatValue6_27);
        operation3413();
    }

    public static float[] operation3385(String text0_23, String text1_15, float floatValue2_58) {
        return operation3421().operation1944(text0_23, text1_15, floatValue2_58);
    }

    public static void operation3386(float floatValue0_36, float floatValue1_47, float floatValue2_59, float floatValue3_57, int intValue4_5) {
        operation3305();
        operation3332().operation1578(new RecoveredType163(floatValue0_36, floatValue1_47, floatValue2_59, operation3396(intValue4_5)).withSmoothness(floatValue3_57));
    }

    public static void operation3387(String text0_24, String text1_16, float floatValue2_60, float floatValue3_58, float floatValue4_51, int intValue5_25, float floatValue6_28, float floatValue7_22, float floatValue8_12, float floatValue9_9, float floatValue10_6) {
        operation3305();
        operation3421().operation1942(new RecoveredType90(text0_24, text1_16, floatValue2_60, floatValue3_58, floatValue4_51, operation3373(intValue5_25)).withHorizontalFade(floatValue6_28, floatValue7_22, floatValue8_12, floatValue9_9, floatValue10_6));
    }

    public static void operation3388(String text0_25, String text1_17, float floatValue2_61, float floatValue3_59, float floatValue4_52, float floatValue5_26, float floatValue6_29, float floatValue7_23, float floatValue8_13) {
        operation3305();
        operation3421().operation1962(new RecoveredType90(text0_25, text1_17, floatValue2_61, floatValue3_59, floatValue4_52, -1), floatValue5_26, floatValue6_29, floatValue7_23, floatValue8_13);
    }

    public static void operation3389(float floatValue0_37, float floatValue1_48, float floatValue2_62, float floatValue3_60, float floatValue4_53, float floatValue5_27, float floatValue6_30, float floatValue7_24, int intValue8_14, int intValue9_10, int intValue10_4, int intValue11_3) {
        operation3305();
        operation3320().operation4714(new RecoveredType245(floatValue0_37, floatValue1_48, floatValue2_62, floatValue3_60, floatValue4_53, floatValue5_27, floatValue6_30, floatValue7_24, operation3396(intValue8_14), operation3396(intValue9_10), operation3396(intValue10_4), operation3396(intValue11_3), field9884));
    }

    public static void operation3390(String text0_26, float floatValue1_49, float floatValue2_63, float floatValue3_61, float floatValue4_54) {
        operation3307().operation3956(new RecoveredType264(text0_26, floatValue1_49, floatValue2_63, floatValue3_61, floatValue4_54));
    }

    public static void operation3391(float floatValue0_38, float floatValue1_50, float floatValue2_64, float floatValue3_62, float floatValue4_55, float floatValue5_28, float floatValue6_31, float floatValue7_25, int intValue8_15) {
        operation3305();
        operation3320().operation4714(new RecoveredType245(floatValue0_38, floatValue1_50, floatValue2_64, floatValue3_62, floatValue4_55, floatValue5_28, floatValue6_31, floatValue7_25, operation3396(intValue8_15)));
    }

    public static void operation3392(float floatValue0_39, float floatValue1_51, float floatValue2_65, float floatValue3_63, float floatValue4_56, float floatValue5_29, float floatValue6_32, float floatValue7_26, int intValue8_16) {
        operation3424(floatValue0_39, floatValue1_51, floatValue2_65, floatValue3_63, new float[] { floatValue6_32 * floatValue4_56 / 2.0F, floatValue6_32 * floatValue4_56 / 2.0F, floatValue6_32 * floatValue4_56 / 2.0F, floatValue6_32 * floatValue4_56 / 2.0F }, floatValue7_26, intValue8_16, (intValue8_16 >>> 24 & 0xFF) / field9879, floatValue3_63 == field9880 ? field9881 : field9882, intValue8_16 | field9883, 1.0F, true, 0.0F, floatValue5_29, floatValue4_56, 0.0F);
    }

    public static void operation3393(String text0_27, String text1_18, float floatValue2_66, float floatValue3_64, float floatValue4_57, int intValue5_26, float floatValue6_33, float floatValue7_27, float floatValue8_14) {
        operation3305();
        text1_18 = NameProtect.getInstance().operation4582(text1_18);
        String text9_3 = operation3353(text0_27);
        if (text9_3 != null) {
            operation3421().operation1942(new RecoveredType90(text9_3, text1_18, floatValue2_66, floatValue3_64, floatValue4_57, operation3373(intValue5_26), floatValue6_33, floatValue7_27, floatValue8_14));
        } else {
            operation3383().operation3896(new RecoveredType254(text0_27, text1_18, floatValue2_66, floatValue3_64, floatValue4_57, intValue5_26, intValue5_26, intValue5_26, intValue5_26, floatValue6_33, floatValue7_27, floatValue8_14, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, true));
        }
    }

    public static void operation3395(String text0_28, float floatValue1_52, float floatValue2_67, float floatValue3_65, float floatValue4_58, float floatValue5_30, float floatValue6_34, float floatValue7_28, int intValue8_17) {
        operation3307().operation3956(new RecoveredType264(text0_28, floatValue1_52, floatValue2_67, floatValue3_65, floatValue4_58, operation3396(intValue8_17)).withRotation(floatValue5_30, floatValue6_34, floatValue7_28));
    }

    public static int operation3396(int intValue0_3) {
        if (field9868 >= field9913) {
            return intValue0_3;
        } else {
            int intValue1 = Math.round((intValue0_3 >>> 24 & 0xFF) * field9868);
            return intValue1 << 24 | intValue0_3 & field9914;
        }
    }

    public static void operation3397(float floatValue0_40, float floatValue1_53, float floatValue2_68, float floatValue3_66, float floatValue4_59, float floatValue5_31, int intValue6_13) {
        operation3305();
        operation3419().operation4221(new RecoveredType59(floatValue0_40, floatValue1_53, floatValue2_68, floatValue3_66, floatValue4_59, floatValue5_31, operation3396(intValue6_13)));
    }

    private static RecoveredType131 operation3398() {
        return RecoveredType131.operation3715();
    }

    public static void operation3399(float floatValue0_41, float floatValue1_54, float floatValue2_69, float floatValue3_67, float floatValue4_60, float floatValue5_32, float floatValue6_35, float floatValue7_29, float floatValue8_15, float floatValue9_10, float floatValue10_7, float floatValue11_4, float floatValue12_3, int intValue13) {
        operation3305();
        operation3285().operation3787(new RecoveredType208(floatValue0_41, floatValue1_54, floatValue2_69, floatValue3_67, floatValue4_60, floatValue5_32, floatValue6_35, floatValue7_29, floatValue8_15, field9885, floatValue9_10, floatValue10_7, floatValue11_4, floatValue12_3, operation3396(intValue13)));
    }

    public static void operation3400(float floatValue0_42, float floatValue1_55, float floatValue2_70, float floatValue3_68, float floatValue4_61, int intValue5_27) {
        operation3305();
        operation3337().operation2567(new RecoveredType210(floatValue0_42, floatValue1_55, floatValue2_70, floatValue3_68, floatValue4_61, 1.0F, field9872).withColor(operation3396(intValue5_27)));
    }

    public static void operation3401(float floatValue0_43, float floatValue1_56, float floatValue2_71, float floatValue3_69, float floatValue4_62, float floatValue5_33, float floatValue6_36, float floatValue7_30, float floatValue8_16, float floatValue9_11, int intValue10_5, int intValue11_4) {
        operation3376().operation2513(new RecoveredType105(floatValue0_43, floatValue1_56, floatValue2_71, floatValue3_69, floatValue4_62, floatValue4_62, floatValue4_62, floatValue4_62, floatValue5_33, floatValue6_36, floatValue7_30, floatValue8_16, floatValue9_11, intValue10_5, intValue11_4, false));
    }

    public static boolean operation3402(String text0_29) {
        return operation3307().operation3970(text0_29);
    }

    public static void operation3403(String text0_30, String text1_19, float floatValue2_72, float floatValue3_70, float floatValue4_63, float floatValue5_34, float floatValue6_37, float floatValue7_31, float floatValue8_17, float floatValue9_12, int intValue10_6) {
        BitmapFont value11 = RecoveredType128.operation3683(text0_30);
        if (value11 != null) {
            float[] floatValue12_10 = value11.operation3645(text1_19, floatValue4_63);
            for (byte byteValue13 = 0; byteValue13 < floatValue12_10.length; byteValue13 += 8) {
                floatValue12_10[byteValue13] += floatValue5_34;
                floatValue12_10[byteValue13 + 1] = floatValue12_10[byteValue13 + 1] + floatValue5_34;
                floatValue12_10[byteValue13 + 2] = floatValue12_10[byteValue13 + 2] + floatValue5_34;
                floatValue12_10[byteValue13 + 3] = floatValue12_10[byteValue13 + 3] + floatValue5_34;
            }
            operation3322().operation2823(new RecoveredType6(floatValue2_72 - floatValue5_34, floatValue3_70 - floatValue5_34, value11.operation3652(text1_19, floatValue4_63) + floatValue5_34 * 2.0F, value11.operation3643(floatValue4_63) + floatValue5_34 * 2.0F, floatValue12_10, floatValue6_37 - floatValue2_72 + floatValue5_34, floatValue7_31 - floatValue3_70 + floatValue5_34, floatValue8_17, floatValue9_12, value11.getField10722(), value11.getField10719(), operation3396(intValue10_6)));
        }
    }

    private static void operation3404(String text0_31, String text1_20, float floatValue2_73, float floatValue3_71, float floatValue4_64, int intValue5_28) {
        if (text1_20 != null && !NameProtect.getInstance().operation4582(text1_20).equals(text1_20)) {
            String text6_4 = NameProtect.getInstance().operation4582(text1_20);
            String text7_2 = NameProtect.getInstance().field15508.getValue();
            float floatValue8_19 = floatValue2_73;
            int intValue9_15 = 0;
            while (intValue9_15 < text6_4.length()) {
                int intValue10_7 = text6_4.indexOf(text7_2, intValue9_15);
                if (intValue10_7 < 0) {
                    operation3336(text0_31, text6_4.substring(intValue9_15), floatValue8_19, floatValue3_71, floatValue4_64, intValue5_28);
                    return;
                }
                if (intValue10_7 > intValue9_15) {
                    operation3336(text0_31, text6_4.substring(intValue9_15, intValue10_7), floatValue8_19, floatValue3_71, floatValue4_64, intValue5_28);
                    floatValue8_19 += operation3344(text0_31, text6_4.substring(intValue9_15, intValue10_7), floatValue4_64);
                }
                for (int index11 = 0; index11 < text7_2.length(); index11++) {
                    operation3336(text0_31, String.valueOf(text7_2.charAt(index11)), floatValue8_19, floatValue3_71, floatValue4_64, NameProtect.getInstance().operation4580(index11, intValue5_28));
                    floatValue8_19 += operation3344(text0_31, String.valueOf(text7_2.charAt(index11)), floatValue4_64);
                }
                intValue9_15 = intValue10_7 + text7_2.length();
            }
        } else {
            operation3336(text0_31, text1_20, floatValue2_73, floatValue3_71, floatValue4_64, intValue5_28);
        }
    }

    public static void operation3405(float floatValue0_44, float floatValue1_57, float floatValue2_74, float floatValue3_72, float floatValue4_65, float floatValue5_35, float floatValue6_38, int intValue7_10) {
        operation3305();
        operation3337().operation2582(new RecoveredType210(floatValue0_44, floatValue1_57, floatValue2_74, floatValue3_72, floatValue4_65, floatValue6_38, floatValue5_35).withColor(operation3396(intValue7_10)));
    }

    public static void operation3406(RecoveredType278 value0_12) {
        operation3305();
        operation3309().operation2691(value0_12);
    }

    public static void operation3407(float floatValue0_45, float floatValue1_58, float floatValue2_75, float floatValue3_73, float floatValue4_66, float floatValue5_36, float floatValue6_39, int intValue7_11) {
        operation3366(floatValue0_45, floatValue1_58, floatValue2_75, floatValue3_73, new float[] { floatValue6_39 * floatValue4_66 / 2.0F, floatValue6_39 * floatValue4_66 / 2.0F, floatValue6_39 * floatValue4_66 / 2.0F, floatValue6_39 * floatValue4_66 / 2.0F }, intValue7_11, (intValue7_11 >>> 24 & 0xFF) / field9874, floatValue3_73 == field9875 ? field9876 : field9877, intValue7_11 | field9878, 1.0F, true, 0.0F, floatValue5_36, floatValue4_66, 0.0F);
    }

    private RecoveredType94() {
    }

    private static RecoveredType136 operation3408() {
        return RecoveredType136.operation3723();
    }

    public static void operation3409(RecoveredType266 value0_13) {
        if (value0_13 != null) {
            operation3290().operation1617(value0_13);
        }
    }

    public static void operation3410(float floatValue0_46, float floatValue1_59, float floatValue2_76, float floatValue3_74, float floatValue4_67, int intValue5_29, float floatValue6_40, float floatValue7_32, int intValue8_18, float floatValue9_13, boolean flag10_3, float floatValue11_5, float floatValue12_4, float floatValue13_2, float floatValue14_2) {
        operation3426(floatValue0_46, floatValue1_59, floatValue2_76, floatValue3_74, floatValue4_67, floatValue4_67, floatValue4_67, floatValue4_67, intValue5_29, floatValue6_40, floatValue7_32, intValue8_18, floatValue9_13, flag10_3, floatValue11_5, floatValue12_4, floatValue13_2, floatValue14_2);
    }

    public static void operation3411() {
        operation3417();
        DeluxeClient.logger().info(field9869);
    }

    public static void operation3412(float floatValue0_47, float floatValue1_60, float floatValue2_77, float floatValue3_75, float floatValue4_68, int intValue5_30, float floatValue6_41, float floatValue7_33) {
        operation3328(new RecoveredType212(floatValue0_47, floatValue1_60, floatValue2_77, floatValue3_75, floatValue4_68, intValue5_30, floatValue6_41).withIntensity(floatValue7_33).asRing());
    }

    public static void operation3413() {
        if (field9860) {
            field9860 = false;
            operation3337().operation2562();
            operation3299().operation743();
            operation3408().operation3729();
            operation3338().operation4780();
            operation3332().operation1583();
            operation3357().operation3529();
            operation3285().operation3778();
            operation3398().operation3713();
            operation3416().operation2073();
            operation3320().operation4711();
            operation3427().operation1542();
            operation3419().operation4216();
            operation3309().operation2675();
            operation3383().operation3893();
            operation3421().operation1952();
            operation3377().operation1762();
            operation3340().operation1724();
            operation3304().operation3833();
            operation3322().operation2822();
            operation3307().operation3950();
            operation3372().operation1079();
            operation3306().operation4858();
            operation3376().operation2512();
            operation3290().operation1639();
            operation3289().operation3860();
            RecoveredType86.operation1560();
        }
    }

    public static void operation3414(DrawContext drawContext0_8, float floatValue1_61, float floatValue2_78, float floatValue3_76, float floatValue4_69) {
        if (drawContext0_8 == null) {
            RecoveredType324.operation2919(floatValue1_61, floatValue2_78, floatValue3_76, floatValue4_69);
        } else {
            RecoveredType324.operation2916(RecoveredType70.operation3204(drawContext0_8), floatValue1_61, floatValue2_78, floatValue3_76, floatValue4_69);
            drawContext0_8.enableScissor(RecoveredType70.operation3206(floatValue1_61), RecoveredType70.operation3206(floatValue2_78), RecoveredType70.operation3206(floatValue1_61 + floatValue3_76), RecoveredType70.operation3206(floatValue2_78 + floatValue4_69));
        }
    }

    public static void operation3415() {
        field9868 = field9867.isEmpty() ? 1.0F : field9867.pop();
    }

    private static RecoveredType198 operation3416() {
        return RecoveredType198.operation2072();
    }

    private static void operation3417() {
        if (!field9859) {
            Identifier value0_15 = Identifier.of(TEXT_DELUXE, TEXT_RENDER2D_MSDF_CACHE);
            ResourceLoader.get(ResourceType.CLIENT_RESOURCES).registerReloader(value0_15, (SynchronousResourceReloader) value0x -> {
                RecoveredType155.operation1936();
                field9864.clear();
            });
            field9859 = true;
        }
    }

    public static void operation3418(float floatValue0_48, float floatValue1_62, float floatValue2_79, float floatValue3_77, float floatValue4_70) {
        operation3423(floatValue0_48, floatValue1_62, floatValue2_79, floatValue3_77, floatValue4_70, field9870, 1.0F, -1);
    }

    private static RecoveredType187 operation3419() {
        return RecoveredType187.operation4226();
    }

    public static void operation3420(float floatValue0_49, float floatValue1_63, float floatValue2_80, float floatValue3_78, float floatValue4_71, float floatValue5_37, float floatValue6_42, float floatValue7_34, int intValue8_19, int intValue9_11, String text10, String text11, float floatValue12_5, float floatValue13_3, float floatValue14_3, float floatValue15, float floatValue16, float floatValue17, float floatValue18, float floatValue19, long longValue20) {
        operation3360(new RecoveredType91(floatValue0_49, floatValue1_63, floatValue2_80, floatValue3_78, floatValue4_71, floatValue5_37, floatValue6_42, floatValue7_34, intValue8_19, intValue8_19, intValue8_19, intValue8_19, 0.0F, text10, text11, floatValue12_5, intValue9_11, floatValue13_3, floatValue14_3, floatValue15, floatValue16, floatValue17, floatValue18, floatValue19, longValue20));
    }

    private static RecoveredType155 operation3421() {
        return RecoveredType155.operation1938();
    }

    public static void operation3422(float floatValue0_50, float floatValue1_64, float floatValue2_81, int intValue3) {
        operation3305();
        operation3332().operation1578(new RecoveredType163(floatValue0_50, floatValue1_64, floatValue2_81, operation3396(intValue3)));
    }

    public static void operation3423(float floatValue0_51, float floatValue1_65, float floatValue2_82, float floatValue3_79, float floatValue4_72, float floatValue5_38, float floatValue6_43, int intValue7_12) {
        operation3305();
        operation3337().operation2580(new RecoveredType210(floatValue0_51, floatValue1_65, floatValue2_82, floatValue3_79, floatValue4_72, floatValue6_43, floatValue5_38).withColor(intValue7_12));
    }

    public static void operation3424(float floatValue0_52, float floatValue1_66, float floatValue2_83, float floatValue3_80, float[] floatValue4_73, float floatValue5_39, int intValue6_14, float floatValue7_35, float floatValue8_18, int intValue9_12, float floatValue10_8, boolean flag11, float floatValue12_6, float floatValue13_4, float floatValue14_4, float floatValue15_2) {
        operation3305();
        operation3338().operation4775(new RecoveredType156(floatValue0_52, floatValue1_66, floatValue2_83, floatValue3_80, floatValue4_73, floatValue5_39, intValue6_14, floatValue7_35, floatValue8_18, intValue9_12, floatValue10_8, flag11, floatValue12_6, floatValue13_4, floatValue14_4, floatValue15_2));
    }

    public static void operation3425(float floatValue0_53, float floatValue1_67, float floatValue2_84, float floatValue3_81, float floatValue4_74) {
        operation3305();
        operation3416().operation2079(RecoveredType276.hue(floatValue0_53, floatValue1_67, floatValue2_84, floatValue3_81, floatValue4_74 * field9868));
    }

    public static void operation3426(float floatValue0_54, float floatValue1_68, float floatValue2_85, float floatValue3_82, float floatValue4_75, float floatValue5_40, float floatValue6_44, float floatValue7_36, int intValue8_20, float floatValue9_14, float floatValue10_9, int intValue11_5, float floatValue12_7, boolean flag13, float floatValue14_5, float floatValue15_3, float floatValue16_2, float floatValue17_2) {
        operation3305();
        operation3299().operation737(new RecoveredType181(floatValue0_54, floatValue1_68, floatValue2_85, floatValue3_82, floatValue4_75, floatValue5_40, floatValue6_44, floatValue7_36, intValue8_20, floatValue9_14, floatValue10_9, intValue11_5, floatValue12_7, flag13, floatValue14_5, floatValue15_3, floatValue16_2, floatValue17_2));
    }

    private static RecoveredType84 operation3427() {
        return RecoveredType84.operation1537();
    }

    public static void operation3428(RecoveredType156 value0_14) {
        operation3305();
        operation3338().operation4775(value0_14);
    }

    public static void operation3429(RegistryEntry<StatusEffect> entry0_2, float floatValue1_69, float floatValue2_86, float floatValue3_83, int intValue4_6) {
        operation3306().operation4863(new RecoveredType1(entry0_2, floatValue1_69, floatValue2_86, floatValue3_83, operation3396(intValue4_6)));
    }

    private record NestedType489(String fontName, String text, float size) {
    }
}
