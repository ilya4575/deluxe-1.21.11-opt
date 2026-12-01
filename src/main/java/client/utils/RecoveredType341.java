package client.utils;

import client.DeluxeClient;
import java.awt.Font;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;

final class RecoveredType341 implements AutoCloseable {

    private static final int field9406 = 160;

    private static final String field9407 = "/assets/client/fonts/";

    private static final String TEXT_DEFAULT = "default";

    private final Map<String, FontFallback> field9408 = new LinkedHashMap<>();

    private final List<Supplier<Font>> field9409 = new ArrayList<>();

    private final Map<String, Font> field9410 = new HashMap<>();

    private final ArrayList<FontRenderer> field9411 = new ArrayList<>();

    private final Map<RecoveredType341.NestedType627, FontRenderer> field9412;

    private final Font field9413;

    private Supplier<Font> field9414;

    private static final float field9415 = 0.75F;

    private static final String TEXT_SANSSERIF = "SansSerif";

    private static final String TEXT_DEFAULT_2 = "default";

    private static final String TEXT_SEGOEPRODISPLAY_SEMIBOLD_TTF = "SegoeProDisplay-Semibold.ttf";

    private static final String TEXT_SEMI_BOLD_OTF = "semi_bold.otf";

    private static final String TEXT_OPEN_SANS_BOLD_TTF = "open-sans.bold.ttf";

    private static final String TEXT_OPEN_SANS_SEMIBOLD_TTF = "open-sans.semibold.ttf";

    private static final String TEXT_BOLD_OTF = "bold.otf";

    private static final String TEXT_MEDIUM_OTF = "medium.otf";

    private static final String TEXT_ZENTERSPDEMO_BLACK_OTF = "ZenterSPDemo-Black.otf";

    private static final String TEXT_ICONS_TTF = "icons.ttf";

    private static final String TEXT_NOTOSANS_REGULAR_TTF = "NotoSans-Regular.ttf";

    private static final String TEXT_NOTOSANSSYMBOLS_REGULAR_TTF = "NotoSansSymbols-Regular.ttf";

    private static final String TEXT_NOTOSANSSYMBOLS2_REGULAR_TTF = "NotoSansSymbols2-Regular.ttf";

    private static final String TEXT_NOTONASKHARABIC_REGULAR_TTF = "NotoNaskhArabic-Regular.ttf";

    private static final String TEXT_DEFAULT_3 = "default";

    private static final String TEXT_SEGOE = "segoe";

    private static final String TEXT_SEGOE_SEMIBOLD = "segoe_semibold";

    private static final String TEXT_SEMI_BOLD = "semi_bold";

    private static final String TEXT_SEMIBOLD = "semibold";

    private static final String TEXT_OPEN_SANS_BOLD = "open_sans_bold";

    private static final String TEXT_OPENSANS_BOLD = "opensans_bold";

    private static final String TEXT_OPEN_SANS_SEMIBOLD = "open_sans_semibold";

    private static final String TEXT_OPENSANS_SEMIBOLD = "opensans_semibold";

    private static final String TEXT_OPEN_SANS = "open_sans";

    private static final String TEXT_OPENSANS = "opensans";

    private static final String TEXT_BOLD = "bold";

    private static final String TEXT_BOLD_OTF_2 = "bold_otf";

    private static final String TEXT_MEDIUM = "medium";

    private static final String TEXT_MEDIUM_OTF_2 = "medium_otf";

    private static final String TEXT_ZENTER = "zenter";

    private static final String TEXT_ZENTER_BLACK = "zenter_black";

    private static final String TEXT_NOTO = "noto";

    private static final String TEXT_NOTO_SANS = "noto_sans";

    private static final String TEXT_NOTO_SYMBOLS = "noto_symbols";

    private static final String TEXT_NOTO_SYMBOLS_1 = "noto_symbols_1";

    private static final String TEXT_NOTO_SYMBOLS_2 = "noto_symbols_2";

    private static final String TEXT_NOTO_SYMBOLS2 = "noto_symbols2";

    private static final String TEXT_NOTO_ARABIC = "noto_arabic";

    private static final String TEXT_ARABIC = "arabic";

    private static final String TEXT_NOTO_CJK_SC = "noto_cjk_sc";

    private static final String TEXT_NOTO_CHINESE = "noto_chinese";

    private static final String TEXT_CHINESE = "chinese";

    private static final String TEXT_NOTO_CJK_KR = "noto_cjk_kr";

    private static final String TEXT_NOTO_KOREAN = "noto_korean";

    private static final String TEXT_KOREAN = "korean";

    private static final String TEXT_NOTO_CJK_JP = "noto_cjk_jp";

    private static final String TEXT_NOTO_JAPANESE = "noto_japanese";

    private static final String TEXT_JAPANESE = "japanese";

    private static final String TEXT_ICONS = "icons";

    private static final String TEXT_ICON = "icon";

    private static final String field9416 = "[FontRenderer] Font asset is missing: {}";

    private static final String field9417 = "[FontRenderer] Failed to load font asset: {}";

    private static final String TEXT_NOTOSANSCJKKR_REGULAR_OTF = "NotoSansCJKkr-Regular.otf";

    private static final String TEXT_NOTOSANSCJKJP_REGULAR_OTF = "NotoSansCJKjp-Regular.otf";

    private static final String TEXT_NOTOSANSCJKSC_REGULAR_OTF = "NotoSansCJKsc-Regular.otf";

    private static final float field9418 = 512.0F;

    private static final float field9419 = 4.0F;

    private static final float field9420 = 4.0F;

    private static final String TEXT_DEFAULT_4 = "default";

    private static final int field9421 = 43360;

    private static final int field9422 = 43391;

    private static final int field9423 = 44032;

    private static final int field9424 = 55215;

    private static final int field9425 = 40959;

    private static final int field9426 = 63744;

    private static final int field9427 = 64255;

    private static final int field9428 = 131072;

    private static final int field9429 = 195103;

    private Font operation3145(String text1) {
        return this.operation3147(text1, () -> this.field9414 != null ? this.field9414.get() : this.field9413);
    }

    private void operation3146(Supplier<Font> value1) {
        if (value1 != null) {
            this.field9409.add(value1);
        }
    }

    private synchronized Font operation3147(String text1_2, Supplier<Font> value2) {
        Font value3 = this.field9410.get(text1_2);
        if (value3 != null) {
            return value3;
        } else {
            Font value4 = this.operation3155(text1_2, (Font) value2.get());
            this.field9410.put(text1_2, value4);
            return value4;
        }
    }

    private void operation3148() {
        Supplier value1_3 = this.operation3150(TEXT_SEGOEPRODISPLAY_SEMIBOLD_TTF, () -> this.field9413);
        Supplier value2_5 = this.operation3150(TEXT_SEMI_BOLD_OTF, value1_3);
        Supplier value3_2 = this.operation3150(TEXT_OPEN_SANS_BOLD_TTF, value1_3);
        Supplier value4_2 = this.operation3150(TEXT_OPEN_SANS_SEMIBOLD_TTF, value3_2);
        Supplier value5 = this.operation3150(TEXT_BOLD_OTF, value3_2);
        Supplier value6 = this.operation3150(TEXT_MEDIUM_OTF, value2_5);
        Supplier value7 = this.operation3150(TEXT_ZENTERSPDEMO_BLACK_OTF, value1_3);
        Supplier value8 = this.operation3150(TEXT_ICONS_TTF, value1_3);
        Supplier value9 = this.operation3150(TEXT_NOTOSANS_REGULAR_TTF, value1_3);
        Supplier value10 = this.operation3150(TEXT_NOTOSANSSYMBOLS_REGULAR_TTF, value1_3);
        Supplier value11 = this.operation3150(TEXT_NOTOSANSSYMBOLS2_REGULAR_TTF, value1_3);
        Supplier value12 = this.operation3150(TEXT_NOTONASKHARABIC_REGULAR_TTF, value1_3);
        this.field9414 = value9;
        this.operation3162(value8, value10, value11, value12, value1_3, value9);
        this.operation3149(TEXT_DEFAULT_3, value1_3);
        this.operation3149(TEXT_SEGOE, value1_3);
        this.operation3149(TEXT_SEGOE_SEMIBOLD, value1_3);
        this.operation3149(TEXT_SEMI_BOLD, value2_5);
        this.operation3149(TEXT_SEMIBOLD, value2_5);
        this.operation3149(TEXT_OPEN_SANS_BOLD, value3_2);
        this.operation3149(TEXT_OPENSANS_BOLD, value3_2);
        this.operation3149(TEXT_OPEN_SANS_SEMIBOLD, value4_2);
        this.operation3149(TEXT_OPENSANS_SEMIBOLD, value4_2);
        this.operation3149(TEXT_OPEN_SANS, value4_2);
        this.operation3149(TEXT_OPENSANS, value4_2);
        this.operation3149(TEXT_BOLD, value5);
        this.operation3149(TEXT_BOLD_OTF_2, value5);
        this.operation3149(TEXT_MEDIUM, value6);
        this.operation3149(TEXT_MEDIUM_OTF_2, value6);
        this.operation3149(TEXT_ZENTER, value7);
        this.operation3149(TEXT_ZENTER_BLACK, value7);
        this.operation3149(TEXT_NOTO, value9);
        this.operation3149(TEXT_NOTO_SANS, value9);
        this.operation3149(TEXT_NOTO_SYMBOLS, value10);
        this.operation3149(TEXT_NOTO_SYMBOLS_1, value10);
        this.operation3149(TEXT_NOTO_SYMBOLS_2, value11);
        this.operation3149(TEXT_NOTO_SYMBOLS2, value11);
        this.operation3149(TEXT_NOTO_ARABIC, value12);
        this.operation3149(TEXT_ARABIC, value12);
        this.operation3149(TEXT_NOTO_CJK_SC, value9);
        this.operation3149(TEXT_NOTO_CHINESE, value9);
        this.operation3149(TEXT_CHINESE, value9);
        this.operation3149(TEXT_NOTO_CJK_KR, value9);
        this.operation3149(TEXT_NOTO_KOREAN, value9);
        this.operation3149(TEXT_KOREAN, value9);
        this.operation3149(TEXT_NOTO_CJK_JP, value9);
        this.operation3149(TEXT_NOTO_JAPANESE, value9);
        this.operation3149(TEXT_JAPANESE, value9);
        this.operation3149(TEXT_ICONS, value8);
        this.operation3149(TEXT_ICON, value8);
    }

    private void operation3149(String text1_3, Supplier<Font> value2_2) {
        this.field9408.put(operation3164(text1_3), new FontFallback(operation3164(text1_3), value2_2, this.field9409, this::operation3163));
    }

    private Supplier<Font> operation3150(String text1_4, Supplier<Font> value2_3) {
        return () -> this.operation3147(text1_4, value2_3);
    }

    RecoveredType341() {
        this.field9412 = new LinkedHashMap<RecoveredType341.NestedType627, FontRenderer>(64, field9415, true) {

            @Override
            protected boolean removeEldestEntry(Entry<RecoveredType341.NestedType627, FontRenderer> entry1) {
                if (this.size() <= 160) {
                    return false;
                } else {
                    RecoveredType341.this.field9411.add((FontRenderer) entry1.getValue());
                    return true;
                }
            }
        };
        this.field9413 = new Font(TEXT_SANSSERIF, 0, 1);
        this.operation3148();
    }

    FontFallback operation3151(String text1_5) {
        FontFallback value2_6 = this.field9408.get(operation3164(text1_5));
        return value2_6 != null ? value2_6 : this.field9408.get(TEXT_DEFAULT_2);
    }

    private static boolean operation3153(int intValue0) {
        return intValue0 >= 4352 && intValue0 <= 4607 || intValue0 >= 12592 && intValue0 <= 12687 || intValue0 >= field9421 && intValue0 <= field9422 || intValue0 >= field9423 && intValue0 <= field9424;
    }

    @Override
    public void close() {
        for (FontRenderer value2_7 : this.field9412.values()) {
            value2_7.close();
        }
        this.field9412.clear();
        this.field9408.clear();
        this.field9409.clear();
        this.field9410.clear();
    }

    private Font operation3155(String text1_6, Font value2_4) {
        try {
            Font value4_3;
            try (InputStream value3_3 = RecoveredType341.class.getResourceAsStream("/assets/client/fonts/" + text1_6)) {
                if (value3_3 == null) {
                    DeluxeClient.logger().warn(field9416, text1_6);
                    return value2_4;
                }
                value4_3 = Font.createFont(0, value3_3).deriveFont(0, 1.0F);
            }
            return value4_3;
        } catch (Exception exception8) {
            DeluxeClient.logger().warn(field9417, text1_6, exception8);
            return value2_4;
        }
    }

    void operation3156() {
        for (FontRenderer value2_8 : this.field9411) {
            value2_8.close();
        }
        this.field9411.clear();
    }

    private static boolean operation3158(int intValue0_2) {
        return intValue0_2 >= 12352 && intValue0_2 <= 12543 || intValue0_2 >= 12784 && intValue0_2 <= 12799;
    }

    FontRenderer operation3159(String text1_7, float floatValue2) {
        String text3 = operation3164(text1_7);
        FontFallback value4_4 = this.operation3151(text3);
        float floatValue5 = operation3161(floatValue2);
        RecoveredType341.NestedType627 value6_2 = new RecoveredType341.NestedType627(value4_4.getField11272(), floatValue5);
        return this.field9412.computeIfAbsent(value6_2, value2x -> new FontRenderer(value4_4, floatValue5));
    }

    private static float operation3161(float floatValue0) {
        return Math.max(1.0F, Math.min(field9418, Math.round(floatValue0 * field9419) / field9420));
    }

    @SafeVarargs
    private void operation3162(Supplier<Font>... value1_2) {
        this.field9409.clear();
        for (Supplier value5_2 : value1_2) {
            this.operation3146(value5_2);
        }
        this.operation3146(() -> this.field9413);
    }

    private List<Font> operation3163(int intValue1) {
        if (operation3153(intValue1)) {
            return Collections.singletonList(this.operation3145(TEXT_NOTOSANSCJKKR_REGULAR_OTF));
        } else if (operation3158(intValue1)) {
            return Collections.singletonList(this.operation3145(TEXT_NOTOSANSCJKJP_REGULAR_OTF));
        } else {
            return operation3165(intValue1) ? Collections.singletonList(this.operation3145(TEXT_NOTOSANSCJKSC_REGULAR_OTF)) : List.of();
        }
    }

    private static String operation3164(String text0) {
        return text0 != null && !text0.isBlank() ? text0.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_') : TEXT_DEFAULT_4;
    }

    private static boolean operation3165(int intValue0_3) {
        return intValue0_3 >= 13312 && intValue0_3 <= 19903 || intValue0_3 >= 19968 && intValue0_3 <= field9425 || intValue0_3 >= field9426 && intValue0_3 <= field9427 || intValue0_3 >= field9428 && intValue0_3 <= field9429;
    }

    private record NestedType627(String name, float size) {
    }
}
