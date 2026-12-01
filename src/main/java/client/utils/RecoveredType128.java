package client.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class RecoveredType128 {

    public static final String TEXT_MONTSERRAT = "montserrat";

    private static final Map<String, String> field10844 = new HashMap<>();

    private static final Map<String, BitmapFont> field10845 = new HashMap<>();

    private static final Map<String, Boolean> field10846 = new HashMap<>();

    private static final String[] field10847 = new String[] { RecoveredType128.TEXT_SEMI, RecoveredType128.TEXT_SEMI_BOLD, RecoveredType128.TEXT_BOLD, RecoveredType128.TEXT_MINI, RecoveredType128.TEXT_THIN, RecoveredType128.TEXT_ICONS, RecoveredType128.TEXT_NAMETAGICON };

    private static int field10848;

    private static final String TEXT_MONTSERRAT_2 = "montserrat";

    private static final String TEXT_MONTSERRAT_3 = "montserrat";

    private static final String TEXT_MONTSERRAT_4 = "montserrat";

    private static final String TEXT_MONTSERRAT_5 = "montserrat";

    private static final String TEXT_MONTSERRAT_6 = "montserrat";

    private static final String TEXT_MONTSERRAT_7 = "montserrat";

    private static final String TEXT_MONTSERRAT_8 = "montserrat";

    private static final String TEXT_SEMI = "semi";

    private static final String TEXT_SEMI_BOLD = "semi_bold";

    private static final String TEXT_BOLD = "bold";

    private static final String TEXT_MINI = "mini";

    private static final String TEXT_THIN = "thin";

    private static final String TEXT_ICONS = "icons";

    private static final String TEXT_NAMETAGICON = "nametagicon";

    private static final String TEXT_MONTSERRAT_9 = "montserrat";

    private static final String field10849 = "fonts/monsterat/montserrat-regular";

    private static final String TEXT_MONTSERRAT_REGULAR = "montserrat-regular";

    private static final String field10850 = "fonts/monsterat/montserrat-regular";

    private static final String TEXT_MONTSERRAT_MEDIUM = "montserrat-medium";

    private static final String field10851 = "fonts/monsterat/montserrat-medium";

    private static final String TEXT_MONTSERRAT_SEMIBOLD = "montserrat-semibold";

    private static final String field10852 = "fonts/monsterat/montserrat-semibold";

    private static final String TEXT_MONTSERRAT_BOLD = "montserrat-bold";

    private static final String field10853 = "fonts/monsterat/montserrat-bold";

    private static final String TEXT_MONTSERRAT_EXTRABOLD = "montserrat-extrabold";

    private static final String field10854 = "fonts/monsterat/montserrat-extrabold";

    private static final String TEXT_MONTSERRAT_BLACK = "montserrat-black";

    private static final String field10855 = "fonts/monsterat/montserrat-black";

    private static final String TEXT_MONTSERRAT_LIGHT = "montserrat-light";

    private static final String field10856 = "fonts/monsterat/montserrat-light";

    private static final String TEXT_MONTSERRAT_EXTRALIGHT = "montserrat-extralight";

    private static final String field10857 = "fonts/monsterat/montserrat-extralight";

    private static final String TEXT_MONTSERRAT_THIN = "montserrat-thin";

    private static final String field10858 = "fonts/monsterat/montserrat-thin";

    private static final String TEXT_ICONS_2 = "icons";

    private static final String field10859 = "msdf/icons";

    private static final String TEXT_NAMETAGICON_2 = "nametagicon";

    private static final String field10860 = "msdf/nametagicon";

    private static final String TEXT_TEST = "test";

    private static final String field10861 = "msdf/test";

    private static final String TEXT_THIN_2 = "thin";

    private static final String field10862 = "msdf/thin";

    private static final String TEXT_MINI_2 = "mini";

    private static final String field10863 = "msdf/mini";

    private static final String TEXT_SEMI_2 = "semi";

    private static final String field10864 = "msdf/semi";

    private static final String TEXT_SEMI_BOLD_2 = "semi_bold";

    private static final String field10865 = "msdf/semi_bold";

    private static final String TEXT_SEMI_BOLD_3 = "semi-bold";

    private static final String field10866 = "msdf/semi_bold";

    private static final String TEXT_BOLD_2 = "bold";

    private static final String field10867 = "msdf/bold";

    private static final String TEXT_KIMIKO = "kimiko";

    private static final String field10868 = "fonts/kimiko/kimiko";

    private static final String TEXT_EVENT_ICONS = "event-icons";

    private static final String field10869 = "fonts/event-icons/event-icons";

    private static final String TEXT_HEART = "heart";

    private static final String field10870 = "fonts/heart/heart";

    private static final String field10871 = "sf";

    private static final String field10872 = "fonts/sf-pro/sf-pro-regular";

    private static final String TEXT_SF_REGULAR = "sf-regular";

    private static final String field10873 = "fonts/sf-pro/sf-pro-regular";

    private static final String TEXT_SF_MEDIUM = "sf-medium";

    private static final String field10874 = "fonts/sf-pro/sf-pro-medium";

    private static final String TEXT_SF_BOLD = "sf-bold";

    private static final String field10875 = "fonts/sf-pro/sf-pro-bold";

    private static final String TEXT_SMALL_PIXEL = "small-pixel";

    private static final String field10876 = "fonts/smallpixel/small-pixel";

    private static void operation3680(String text0, String text1) {
        field10844.put(text0.toLowerCase(Locale.ROOT), text1);
    }

    private RecoveredType128() {
    }

    public static boolean operation3681() {
        if (field10848 >= field10847.length) {
            return false;
        } else {
            operation3683(field10847[field10848++]);
            return true;
        }
    }

    public static void operation3682() {
        field10845.clear();
        field10846.clear();
        field10848 = 0;
    }

    public static BitmapFont operation3683(String text0_2) {
        String text1_2 = text0_2 != null && !text0_2.isBlank() ? text0_2.toLowerCase(Locale.ROOT) : TEXT_MONTSERRAT_2;
        BitmapFont value2 = field10845.get(text1_2);
        if (value2 != null) {
            return value2;
        } else if (Boolean.TRUE.equals(field10846.get(text1_2))) {
            return text1_2.equals(TEXT_MONTSERRAT_3) ? null : operation3683(TEXT_MONTSERRAT_4);
        } else {
            String text3 = field10844.get(text1_2);
            if (text3 == null) {
                field10846.put(text1_2, true);
                return text1_2.equals(TEXT_MONTSERRAT_5) ? null : operation3683(TEXT_MONTSERRAT_6);
            } else {
                BitmapFont value4 = RecoveredType35.operation993(text3);
                if (value4 == null) {
                    field10846.put(text1_2, true);
                    return text1_2.equals(TEXT_MONTSERRAT_7) ? null : operation3683(TEXT_MONTSERRAT_8);
                } else {
                    field10845.put(text1_2, value4);
                    return value4;
                }
            }
        }
    }

    public static String[] getField10847() {
        return field10847;
    }

    static {
        operation3680(TEXT_MONTSERRAT_9, field10849);
        operation3680(TEXT_MONTSERRAT_REGULAR, field10850);
        operation3680(TEXT_MONTSERRAT_MEDIUM, field10851);
        operation3680(TEXT_MONTSERRAT_SEMIBOLD, field10852);
        operation3680(TEXT_MONTSERRAT_BOLD, field10853);
        operation3680(TEXT_MONTSERRAT_EXTRABOLD, field10854);
        operation3680(TEXT_MONTSERRAT_BLACK, field10855);
        operation3680(TEXT_MONTSERRAT_LIGHT, field10856);
        operation3680(TEXT_MONTSERRAT_EXTRALIGHT, field10857);
        operation3680(TEXT_MONTSERRAT_THIN, field10858);
        operation3680(TEXT_ICONS_2, field10859);
        operation3680(TEXT_NAMETAGICON_2, field10860);
        operation3680(TEXT_TEST, field10861);
        operation3680(TEXT_THIN_2, field10862);
        operation3680(TEXT_MINI_2, field10863);
        operation3680(TEXT_SEMI_2, field10864);
        operation3680(TEXT_SEMI_BOLD_2, field10865);
        operation3680(TEXT_SEMI_BOLD_3, field10866);
        operation3680(TEXT_BOLD_2, field10867);
        operation3680(TEXT_KIMIKO, field10868);
        operation3680(TEXT_EVENT_ICONS, field10869);
        operation3680(TEXT_HEART, field10870);
        operation3680(field10871, field10872);
        operation3680(TEXT_SF_REGULAR, field10873);
        operation3680(TEXT_SF_MEDIUM, field10874);
        operation3680(TEXT_SF_BOLD, field10875);
        operation3680(TEXT_SMALL_PIXEL, field10876);
    }
}
