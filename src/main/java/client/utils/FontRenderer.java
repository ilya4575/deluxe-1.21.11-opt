package client.utils;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;
import java.awt.font.LineMetrics;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class FontRenderer implements AutoCloseable {

    private final FontFallback field7754;

    private final float field7755;

    private final int field7756;

    private final int field7757;

    private final FontRenderContext field7758;

    private final Map<FontRenderer.NestedType613, FontGlyph> field7759 = new HashMap<>();

    private final Map<Font, Font> field7760 = new HashMap<>();

    private final Map<String, RecoveredType253> field7761;

    private final Map<String, Float> field7762;

    private final List<FontAtlasPage> field7763;

    private final float field7764;

    private final float field7765;

    private final float field7766;

    private static final float field7767 = 0.75F;

    private static final float field7768 = 0.75F;

    private static final String field7769 = "Mg";

    private static final String field7770 = " ";

    private static final float field7771 = 0.25F;

    private static final float field7772 = 4.0F;

    private static final float field7773 = 4.0F;

    FontRenderer(FontFallback value1, float floatValue2) {
        this.field7761 = new LinkedHashMap<String, RecoveredType253>(256, field7767, true) {

            @Override
            protected boolean removeEldestEntry(Entry<String, RecoveredType253> entry1) {
                return this.size() > 1024;
            }
        };
        this.field7762 = new LinkedHashMap<String, Float>(256, field7768, true) {

            @Override
            protected boolean removeEldestEntry(Entry<String, Float> entry1_2) {
                return this.size() > 1024;
            }
        };
        this.field7763 = new ArrayList<>();
        this.field7754 = value1;
        this.field7755 = floatValue2;
        this.field7756 = RecoveredType296.operation2725(floatValue2);
        this.field7757 = RecoveredType296.operation2727(this.field7756);
        this.field7758 = new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
        Font value3 = value1.operation3811().deriveFont(0, floatValue2 * this.field7756);
        LineMetrics value4 = value3.getLineMetrics(field7769, this.field7758);
        this.field7764 = (float) Math.round(value4.getAscent()) / this.field7756;
        this.field7765 = (float) Math.round(Math.max(floatValue2 * this.field7756, value4.getHeight())) / this.field7756;
        this.field7766 = Math.max(value3.createGlyphVector(this.field7758, field7770).getGlyphMetrics(0).getAdvance() / this.field7756, floatValue2 * field7771);
    }

    float getField7765() {
        return this.field7765;
    }

    private float operation2754(Font value1_2, String text2) {
        if (text2 != null && !text2.isEmpty()) {
            Font value3_2 = this.operation2764(value1_2);
            char[] character4 = text2.toCharArray();
            int intValue5 = Bidi.requiresBidi(character4, 0, character4.length) && new Bidi(text2, -2).isRightToLeft() ? 1 : 0;
            GlyphVector value6 = value3_2.layoutGlyphVector(this.field7758, character4, 0, character4.length, intValue5);
            int intValue7 = value6.getNumGlyphs();
            if (intValue7 == 0) {
                return 0.0F;
            } else {
                float floatValue8 = Math.abs((float) value6.getGlyphPosition(intValue7).getX() / this.field7756);
                return floatValue8 > 0.0F ? floatValue8 : (float) value3_2.getStringBounds(text2, this.field7758).getWidth() / this.field7756;
            }
        } else {
            return 0.0F;
        }
    }

    void operation2755() {
        for (FontAtlasPage value2 : this.field7763) {
            value2.operation1901();
        }
    }

    Font operation2756(int intValue1) {
        return this.field7754.operation3810(intValue1);
    }

    private float operation2757(String text1) {
        float floatValue2_2 = 0.0F;
        float floatValue3_3 = 0.0F;
        int intValue4 = 0;
        while (intValue4 < text1.length()) {
            int intValue5_2 = text1.codePointAt(intValue4);
            if (intValue5_2 == 10) {
                intValue4 += Character.charCount(intValue5_2);
                floatValue3_3 = Math.max(floatValue3_3, floatValue2_2);
                floatValue2_2 = 0.0F;
            } else if (intValue5_2 == 9) {
                intValue4 += Character.charCount(intValue5_2);
                floatValue2_2 += this.field7766 * field7773;
            } else if (Character.isISOControl(intValue5_2)) {
                intValue4 += Character.charCount(intValue5_2);
            } else {
                Font value6_2 = this.operation2756(intValue5_2);
                int intValue7_2 = intValue4;
                intValue4 += Character.charCount(intValue5_2);
                while (true) {
                    if (intValue4 < text1.length()) {
                        int intValue8 = text1.codePointAt(intValue4);
                        if (intValue8 != 10 && intValue8 != 9 && !Character.isISOControl(intValue8)) {
                            Font value9 = this.operation2756(intValue8);
                            if (FontFallback.operation3807(value6_2).equals(FontFallback.operation3807(value9))) {
                                intValue4 += Character.charCount(intValue8);
                                continue;
                            }
                        }
                    }
                    floatValue2_2 += this.operation2754(value6_2, text1.substring(intValue7_2, intValue4));
                    break;
                }
            }
        }
        return Math.max(floatValue3_3, floatValue2_2);
    }

    private FontAtlasPage.NestedType519 operation2758(int intValue1_2, int intValue2) {
        for (FontAtlasPage value4_2 : this.field7763) {
            FontAtlasPage.NestedType519 value5 = value4_2.operation1902(intValue1_2, intValue2);
            if (value5 != null) {
                return value5;
            }
        }
        FontAtlasPage value6_3 = new FontAtlasPage(512);
        this.field7763.add(value6_3);
        return value6_3.operation1902(intValue1_2, intValue2);
    }

    private FontGlyph operation2759(Font value1_3, int intValue2_2, float floatValue3) {
        Font value4_3 = this.operation2764(value1_3);
        GlyphVector value5_2 = value4_3.createGlyphVector(this.field7758, new int[] { intValue2_2 });
        GlyphMetrics value6_4 = value5_2.getGlyphMetrics(0);
        float floatValue7 = Math.max(floatValue3 > 0.0F ? floatValue3 : value6_4.getAdvance() / this.field7756, 0.0F);
        Rectangle value8 = value5_2.getPixelBounds(this.field7758, 0.0F, 0.0F);
        if (value8.width > 0 && value8.height > 0) {
            int intValue9 = value8.width + this.field7757 * 2;
            int intValue10 = value8.height + this.field7757 * 2;
            if (intValue9 > 0 && intValue10 > 0 && intValue9 <= 512 && intValue10 <= 512) {
                BufferedImage buffer11 = new BufferedImage(intValue9, intValue10, 2);
                Graphics2D value12 = buffer11.createGraphics();
                value12.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                value12.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
                value12.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                value12.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
                value12.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
                value12.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_NORMALIZE);
                value12.setColor(Color.WHITE);
                value12.drawGlyphVector(value5_2, this.field7757 - value8.x, this.field7757 - value8.y);
                value12.dispose();
                FontAtlasPage.NestedType519 value13 = this.operation2758(intValue9, intValue10);
                if (value13 == null) {
                    return FontGlyph.empty(floatValue7);
                } else {
                    value13.page().operation1898(buffer11, value13.field4799(), value13.field4800());
                    float floatValue14 = (float) (value8.x - this.field7757) / this.field7756;
                    float floatValue15 = (float) (value8.y - this.field7757) / this.field7756;
                    float floatValue16 = (float) intValue9 / this.field7756;
                    float floatValue17 = (float) intValue10 / this.field7756;
                    return new FontGlyph(value13.page(), value13.field4801(), value13.field4802(), value13.field4803(), value13.field4804(), floatValue14, floatValue15, floatValue16, floatValue17, floatValue7);
                }
            } else {
                return FontGlyph.empty(floatValue7);
            }
        } else {
            return FontGlyph.empty(floatValue7);
        }
    }

    RecoveredType253 operation2760(String text1_2) {
        return text1_2 != null && !text1_2.isEmpty() ? this.field7761.computeIfAbsent(text1_2, this::operation2765) : RecoveredType253.field7129;
    }

    @Override
    public void close() {
        this.field7759.clear();
        this.field7760.clear();
        this.field7761.clear();
        this.field7762.clear();
        for (FontAtlasPage value2_2 : this.field7763) {
            value2_2.close();
        }
        this.field7763.clear();
    }

    private FontGlyph operation2762(Font value1_4, int intValue2_3, float floatValue3_2) {
        FontRenderer.NestedType613 value4_4 = new FontRenderer.NestedType613(FontFallback.operation3807(value1_4), intValue2_3);
        return this.field7759.computeIfAbsent(value4_4, value4x -> this.operation2759(value1_4, intValue2_3, floatValue3_2));
    }

    FontGlyph operation2763(int intValue1_3) {
        if (intValue1_3 == 9) {
            FontGlyph value7 = this.operation2763(32);
            return value7.withAdvance(value7.advance() * field7772);
        } else {
            Font value2_3 = this.field7754.operation3810(intValue1_3);
            Font value3_3 = this.operation2764(value2_3);
            GlyphVector value4_5 = value3_3.createGlyphVector(this.field7758, new String(Character.toChars(intValue1_3)));
            int intValue5_3 = value4_5.getGlyphCode(0);
            float floatValue6 = value4_5.getGlyphMetrics(0).getAdvance() / this.field7756;
            return this.operation2762(value2_3, intValue5_3, floatValue6);
        }
    }

    private Font operation2764(Font value1_5) {
        return this.field7760.computeIfAbsent(value1_5, value1x -> value1x.deriveFont(0, this.field7755 * this.field7756));
    }

    private RecoveredType253 operation2765(String text1_3) {
        LinkedHashMap<FontAtlasPage, ArrayList<GlyphQuad>> map2 = new LinkedHashMap<>();
        float floatValue3_4 = 0.0F;
        float floatValue4 = 0.0F;
        float floatValue5 = 0.0F;
        float floatValue6_2 = this.field7764;
        int intValue7_3 = 0;
        while (intValue7_3 < text1_3.length()) {
            int intValue8_2 = text1_3.codePointAt(intValue7_3);
            if (intValue8_2 == 10) {
                intValue7_3 += Character.charCount(intValue8_2);
                floatValue5 = Math.max(floatValue5, floatValue3_4);
                floatValue3_4 = 0.0F;
                floatValue4 += this.field7765;
            } else if (intValue8_2 == 9) {
                intValue7_3 += Character.charCount(intValue8_2);
                floatValue3_4 += this.operation2763(9).advance();
            } else if (Character.isISOControl(intValue8_2)) {
                intValue7_3 += Character.charCount(intValue8_2);
            } else {
                Font value9_2 = this.operation2756(intValue8_2);
                int intValue10_2 = intValue7_3;
                intValue7_3 += Character.charCount(intValue8_2);
                while (intValue7_3 < text1_3.length()) {
                    int intValue11 = text1_3.codePointAt(intValue7_3);
                    if (intValue11 == 10 || intValue11 == 9 || Character.isISOControl(intValue11)) {
                        break;
                    }
                    Font value12_2 = this.operation2756(intValue11);
                    if (!FontFallback.operation3807(value9_2).equals(FontFallback.operation3807(value12_2))) {
                        break;
                    }
                    intValue7_3 += Character.charCount(intValue11);
                }
                FontRenderer.NestedType609 value23 = this.operation2769(value9_2, text1_3.substring(intValue10_2, intValue7_3));
                for (FontRenderer.NestedType612 value13_2 : value23.glyphs()) {
                    FontGlyph value14 = value13_2.glyph();
                    if (value14.drawable()) {
                        float floatValue15_2 = floatValue3_4 + value13_2.field7775() + value14.xOffset();
                        float floatValue16_2 = floatValue6_2 + floatValue4 + value13_2.field7776() + value14.yOffset();
                        float floatValue17_2 = floatValue15_2 + value14.width();
                        float floatValue18 = floatValue16_2 + value14.height();
                        map2.computeIfAbsent(value14.page(), value0 -> new ArrayList<>()).add(new GlyphQuad(value14.page(), floatValue15_2, floatValue16_2, floatValue17_2, floatValue18, value14.field4188(), value14.field4189(), value14.field4190(), value14.field4191()));
                    }
                }
                floatValue3_4 += value23.advance();
            }
        }
        floatValue5 = Math.max(floatValue5, floatValue3_4);
        ArrayList list20 = new ArrayList(map2.size());
        for (Entry entry22 : (Iterable<Entry>) (Iterable<?>) (map2.entrySet())) {
            list20.add(new RecoveredType253.NestedType587((FontAtlasPage) entry22.getKey(), (List<GlyphQuad>) entry22.getValue()));
        }
        return new RecoveredType253(list20, floatValue5, floatValue4 + this.field7765);
    }

    float operation2766(String text1_4) {
        return text1_4 != null && !text1_4.isEmpty() ? this.field7762.computeIfAbsent(text1_4, this::operation2757) : 0.0F;
    }

    float getField7764() {
        return this.field7764;
    }

    FontRenderer.NestedType609 operation2769(Font value1_6, String text2_2) {
        if (text2_2 != null && !text2_2.isEmpty()) {
            Font value3_4 = this.operation2764(value1_6);
            char[] character4_2 = text2_2.toCharArray();
            int intValue5_4 = Bidi.requiresBidi(character4_2, 0, character4_2.length) && new Bidi(text2_2, -2).isRightToLeft() ? 1 : 0;
            GlyphVector value6_5 = value3_4.layoutGlyphVector(this.field7758, character4_2, 0, character4_2.length, intValue5_4);
            int intValue7_4 = value6_5.getNumGlyphs();
            if (intValue7_4 == 0) {
                return FontRenderer.NestedType609.EMPTY;
            } else {
                ArrayList list8 = new ArrayList(intValue7_4);
                float floatValue9 = 0.0F;
                float floatValue10 = 0.0F;
                for (int index11 = 0; index11 < intValue7_4; index11++) {
                    Point2D value12_3 = value6_5.getGlyphPosition(index11);
                    Point2D value13_3 = value6_5.getGlyphPosition(index11 + 1);
                    float floatValue14_2 = (float) value12_3.getX() / this.field7756;
                    float floatValue15_3 = (float) value12_3.getY() / this.field7756;
                    float floatValue16_3 = Math.abs((float) (value13_3.getX() - value12_3.getX()) / this.field7756);
                    FontGlyph value17 = this.operation2762(value1_6, value6_5.getGlyphCode(index11), floatValue16_3);
                    if (value17.drawable()) {
                        floatValue9 = Math.min(floatValue9, floatValue14_2 + value17.xOffset());
                        floatValue10 = Math.max(floatValue10, floatValue14_2 + value17.xOffset() + value17.width());
                    } else {
                        floatValue10 = Math.max(floatValue10, floatValue14_2 + value17.advance());
                    }
                    list8.add(new FontRenderer.NestedType612(value17, floatValue14_2, floatValue15_3));
                }
                float floatValue18_2 = Math.max(Math.abs((float) value6_5.getGlyphPosition(intValue7_4).getX() / this.field7756), floatValue10 - floatValue9);
                float floatValue19 = floatValue9 < 0.0F ? -floatValue9 : 0.0F;
                if (floatValue19 > 0.0F) {
                    ArrayList list20_2 = new ArrayList(list8.size());
                    for (FontRenderer.NestedType612 value22 : (Iterable<FontRenderer.NestedType612>) (Iterable<?>) (list8)) {
                        list20_2.add(new FontRenderer.NestedType612(value22.glyph(), value22.field7775() + floatValue19, value22.field7776()));
                    }
                    list8 = list20_2;
                    floatValue18_2 += floatValue19;
                }
                return new FontRenderer.NestedType609(list8, floatValue18_2);
            }
        } else {
            return FontRenderer.NestedType609.EMPTY;
        }
    }

    record NestedType609(List<FontRenderer.NestedType612> glyphs, float advance) {

        static final FontRenderer.NestedType609 EMPTY = new FontRenderer.NestedType609(List.of(), 0.0F);
    }

    record NestedType612(FontGlyph glyph, float x, float y) {

        public float field7775() {
            return this.x;
        }

        public float field7776() {
            return this.y;
        }
    }

    private record NestedType613(String fontKey, int glyphCode) {
    }
}
