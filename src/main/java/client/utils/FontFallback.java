package client.utils;

import java.awt.Font;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntFunction;
import java.util.function.Supplier;

final class FontFallback {

    private static final FontRenderContext field11271 = new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);

    private final String field11272;

    private final Supplier<Font> field11273;

    private final List<Supplier<Font>> field11274;

    private final List<Font> field11275;

    private final IntFunction<List<Font>> field11276;

    private final Map<Integer, Font> field11277 = new HashMap<>();

    private Font field11278;

    private static final String TEXT_MISSING = "missing";

    static String operation3807(Font value0) {
        return value0 == null ? TEXT_MISSING : value0.getPSName() + "/" + value0.getFontName(Locale.ROOT);
    }

    private Font operation3808(int intValue1) {
        if (!Character.isValidCodePoint(intValue1)) {
            return this.operation3811();
        } else {
            Font value2_2 = this.operation3811();
            if (operation3812(value2_2, intValue1)) {
                return value2_2;
            } else {
                for (int index3 = 0; index3 < this.field11274.size(); index3++) {
                    Font value4_2 = this.field11275.get(index3);
                    if (value4_2 == null) {
                        value4_2 = this.field11274.get(index3).get();
                        this.field11275.set(index3, value4_2);
                    }
                    if (operation3812(value4_2, intValue1)) {
                        return value4_2;
                    }
                }
                if (this.field11276 != null) {
                    for (Font value6 : this.field11276.apply(intValue1)) {
                        if (operation3812(value6, intValue1)) {
                            return value6;
                        }
                    }
                }
                return value2_2;
            }
        }
    }

    String getField11272() {
        return this.field11272;
    }

    FontFallback(String text1, Supplier<Font> value2, List<Supplier<Font>> list3, IntFunction<List<Font>> value4) {
        this.field11272 = text1;
        this.field11273 = value2;
        this.field11274 = new ArrayList<>(list3);
        this.field11275 = new ArrayList<>(list3.size());
        for (int index5 = 0; index5 < list3.size(); index5++) {
            this.field11275.add(null);
        }
        this.field11276 = value4;
    }

    Font operation3810(int intValue1_2) {
        return this.field11277.computeIfAbsent(intValue1_2, this::operation3808);
    }

    Font operation3811() {
        if (this.field11278 == null) {
            this.field11278 = this.field11273.get();
        }
        return this.field11278;
    }

    private static boolean operation3812(Font value0_2, int intValue1_3) {
        try {
            if (value0_2 != null && value0_2.canDisplay(intValue1_3)) {
                GlyphVector value2_3 = value0_2.createGlyphVector(field11271, new String(Character.toChars(intValue1_3)));
                return value2_3.getNumGlyphs() > 0 && value2_3.getGlyphCode(0) != value0_2.getMissingGlyphCode();
            } else {
                return false;
            }
        } catch (IllegalArgumentException exception3) {
            return false;
        }
    }
}
