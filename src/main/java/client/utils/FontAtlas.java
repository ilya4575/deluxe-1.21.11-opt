package client.utils;

import client.DeluxeClient;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.resource.Resource;
import org.joml.Matrix3x2f;

final class FontAtlas implements AutoCloseable {

    static final float field282 = 20.0F;

    static final int field283 = 4;

    private static final int field284 = 1024;

    private static final int field285 = 16;

    private static final int field286 = 4;

    private static final int field287 = 3;

    private static final double field288 = 0.72;

    private static final int field289 = 2;

    private static final FontAtlas.NestedType449 field290 = new FontAtlas.NestedType449(null, 0.0F, 0.0F, 0.0F, 0.0F, 0, 0, 0, 0);

    private static final FontRenderContext field291 = new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);

    private static final Font field292 = new Font(FontAtlas.TEXT_SANSSERIF, 0, 32);

    private static final long field293 = 2000000L;

    private static final ExecutorService field294 = Executors.newSingleThreadExecutor(value0 -> {
        Thread value1_11 = new Thread(value0, FontAtlas.TEXT_DELUXE_MSDF_FACE_LOADER);
        value1_11.setDaemon(true);
        return value1_11;
    });

    private static final Map<Integer, Float> field295 = new ConcurrentHashMap<>();

    private final Map<BitmapFont, Optional<FontAtlas.NestedType451>> field296 = new ConcurrentHashMap<>();

    private final Map<BitmapFont, Optional<Font>> field297 = new ConcurrentHashMap<>();

    private final Set<BitmapFont> field298 = ConcurrentHashMap.newKeySet();

    private final Map<BitmapFont, Long2ObjectOpenHashMap<FontAtlas.NestedType449>> field299 = new HashMap<>();

    private final Long2ObjectOpenHashMap<FontAtlas.NestedType449> field300 = new Long2ObjectOpenHashMap();

    private final List<FontAtlas.NestedType450> field301 = new ArrayList<>();

    private boolean field302;

    private long field303;

    private long field304;

    private static final long field305 = 2000000L;

    private static final float field306 = 1.0E-4F;

    private static final float field307 = 1.0E-4F;

    private static final float field308 = 0.001F;

    private static final float field309 = 0.001F;

    private static final float field310 = 0.5F;

    private static final float field311 = 4.0F;

    private static final float field312 = 4.0F;

    private static final String field313 = "[MSDF] Inter OTF not found for small-text bake: {}";

    private static final String field314 = "[MSDF] Failed to load Inter OTF {}";

    private static final String field315 = ".png";

    private static final String field316 = "/assets/deluxe/fonts/inter/";

    private static final String TEXT_THIN = "thin";

    private static final String TEXT_MINI = "mini";

    private static final String TEXT_SEMI = "semi";

    private static final String TEXT_SEMI_BOLD = "semi_bold";

    private static final String TEXT_BOLD = "bold";

    private static final long field317 = 2000000L;

    private static final float field318 = 4.0F;

    private static final float field319 = 4.0F;

    private static final float field320 = 4.0F;

    private static final float field321 = 4.0F;

    private static final float field322 = 4.0F;

    private static final float field323 = 4.0F;

    private static final float field324 = 4.0F;

    private static final float field325 = 4.0F;

    private static final float field326 = 9.765625E-4F;

    private static final float field327 = 255.0F;

    private static final long field328 = 255L;

    private static final double field329 = 0.72;

    private static final double field330 = 255.0;

    private static final float field331 = 0.5F;

    private static final float field332 = 4.0F;

    private static final float field333 = 0.5F;

    private static final float field334 = 0.5F;

    private static final float field335 = 4.0F;

    private static final float field336 = 0.5F;

    private static final float field337 = 0.5F;

    private static final float field338 = 0.5F;

    private static final float field339 = 4.0F;

    private static final float field340 = 0.5F;

    private static final float field341 = 16.0F;

    private static final float field342 = 255.0F;

    private static final float field343 = 9.765625E-4F;

    private static final float field344 = 0.5F;

    private static final float field345 = 0.5F;

    private static final float field346 = 0.5F;

    private static final float field347 = 0.5F;

    private static final float field348 = 0.5F;

    private static final float field349 = -0.01F;

    private static final String field350 = "[MSDF] Small-text atlas overflow ({} pages), reset scheduled";

    private static final float field351 = 32.0F;

    private static final String TEXT_DELUXE_MSDF_FACE_LOADER = "deluxe-msdf-face-loader";

    private static final String TEXT_SANSSERIF = "SansSerif";

    static float operation551(float floatValue0) {
        return Math.max(field310, Math.round(floatValue0 * field311) / field312);
    }

    private void operation553() {
        for (FontAtlas.NestedType450 value2_3 : this.field301) {
            value2_3.close();
        }
        this.field301.clear();
        this.field299.clear();
        this.field300.clear();
    }

    FontAtlas.NestedType449 operation554(int intValue1, float floatValue2, int intValue3) {
        long longValue4 = (long) intValue1 << 16 | (long) Math.round(floatValue2 * field324) << 2 | intValue3;
        FontAtlas.NestedType449 value6 = (FontAtlas.NestedType449) this.field300.get(longValue4);
        if (value6 == null) {
            long longValue7 = System.nanoTime();
            value6 = this.operation576(field292, intValue1, floatValue2, intValue3 / field325);
            this.field304 = this.field304 - (System.nanoTime() - longValue7);
            this.field300.put(longValue4, value6);
        }
        if (value6.page() != null) {
            value6.page().field373 = this.field303;
        }
        return value6;
    }

    static boolean operation555(int intValue0) {
        return intValue0 > 32 && !Character.isWhitespace(intValue0) && Character.isDefined(intValue0) && field292.canDisplay(intValue0);
    }

    static boolean operation556(Matrix3x2f value0_2) {
        float floatValue1_3 = RecoveredType70.operation3203();
        int intValue2_11 = RecoveredType70.operation3202();
        return Math.abs(value0_2.m01()) < field306 && Math.abs(value0_2.m10()) < field307 && Math.abs(value0_2.m00() * intValue2_11 - floatValue1_3) < field308 && Math.abs(value0_2.m11() * intValue2_11 - floatValue1_3) < field309;
    }

    private static float operation557(FontAtlas.NestedType451 value0_3, BitmapFont value1, BitmapGlyph value2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9) {
        float floatValue10 = value2.planeRight() - value2.planeLeft();
        float floatValue11 = value2.planeTop() - value2.planeBottom();
        float floatValue12 = floatValue3 + (floatValue7 - value2.planeLeft()) / floatValue10 * (floatValue4 - floatValue3);
        float floatValue13 = floatValue5 + (value2.planeTop() - floatValue8) / floatValue11 * (floatValue6 - floatValue5);
        boolean flag14 = floatValue7 < value2.planeLeft() + floatValue9 || floatValue7 > value2.planeRight() - floatValue9 || floatValue8 < value2.planeBottom() + floatValue9 || floatValue8 > value2.planeTop() - floatValue9;
        floatValue12 = operation570(floatValue12, floatValue3 + field344, floatValue4 - field345);
        floatValue13 = operation570(floatValue13, floatValue5 + field346, floatValue6 - field347);
        float floatValue15 = value0_3.operation588(floatValue12, floatValue13);
        float floatValue16 = (floatValue15 - field348) * value1.getField10722();
        return flag14 ? Math.min(floatValue16, field349) : floatValue16;
    }

    void operation558() {
        this.field304 = field317;
        this.field303++;
    }

    boolean operation559() {
        return this.field304 > 0L;
    }

    boolean operation560(BitmapFont value1_2) {
        Optional value2_4 = this.field297.get(value1_2);
        Optional value3_4 = this.field296.get(value1_2);
        if (value2_4 != null && value3_4 != null) {
            return value2_4.isPresent() || value3_4.isPresent();
        } else {
            this.operation571(value1_2);
            return false;
        }
    }

    FontAtlas() {
        this.field304 = field305;
    }

    private static float operation562(float floatValue0_2) {
        return Math.max(0.0F, Math.min(1.0F, floatValue0_2));
    }

    FontAtlas.NestedType449 operation563(BitmapFont value1_3, int intValue2, BitmapGlyph value3, float floatValue4_2, int intValue5) {
        Long2ObjectOpenHashMap map6 = this.field299.computeIfAbsent(value1_3, value0_4 -> new Long2ObjectOpenHashMap());
        long longValue7_2 = (long) intValue2 << 16 | (long) Math.round(floatValue4_2 * field318) << 2 | intValue5;
        FontAtlas.NestedType449 value9 = (FontAtlas.NestedType449) map6.get(longValue7_2);
        if (value9 == null) {
            long longValue10 = System.nanoTime();
            value9 = this.operation572(value1_3, intValue2, value3, floatValue4_2, intValue5 / field319);
            this.field304 = this.field304 - (System.nanoTime() - longValue10);
            map6.put(longValue7_2, value9);
        }
        if (value9.page() != null) {
            value9.page().field373 = this.field303;
        }
        return value9;
    }

    boolean operation566(BitmapFont value1_4, int intValue2_2, BitmapGlyph value3_2, float floatValue4_3, int intValue5_2) {
        Long2ObjectOpenHashMap map6_2 = this.field299.computeIfAbsent(value1_4, value0_5 -> new Long2ObjectOpenHashMap());
        long longValue7_3 = (long) intValue2_2 << 16 | (long) Math.round(floatValue4_3 * field320) << 2 | intValue5_2;
        if (map6_2.containsKey(longValue7_3)) {
            return true;
        } else if (this.field304 <= 0L) {
            return false;
        } else {
            long longValue9 = System.nanoTime();
            map6_2.put(longValue7_3, this.operation572(value1_4, intValue2_2, value3_2, floatValue4_3, intValue5_2 / field321));
            this.field304 = this.field304 - (System.nanoTime() - longValue9);
            return true;
        }
    }

    private Font operation567(BitmapFont value1_5) {
        Optional value2_5 = this.field297.get(value1_5);
        return value2_5 == null ? null : (Font) value2_5.orElse(null);
    }

    void operation568() {
        for (FontAtlas.NestedType450 value2_6 : this.field301) {
            value2_6.operation599();
        }
    }

    private static float operation570(float floatValue0_3, float floatValue1, float floatValue2_2) {
        return Math.max(floatValue1, Math.min(floatValue2_2, floatValue0_3));
    }

    private void operation571(BitmapFont value1_6) {
        if (this.field298.add(value1_6)) {
            field294.submit(() -> {
                try {
                    field292.canDisplay('A');
                    if (MinecraftClient.getInstance() == null) {
                        this.field298.remove(value1_6);
                        return;
                    }
                    Optional value2_7 = Optional.ofNullable(operation577(value1_6));
                    this.field296.put(value1_6, value2_7.isPresent() ? Optional.empty() : Optional.ofNullable(FontAtlas.NestedType451.operation590(value1_6)));
                    this.field297.put(value1_6, value2_7);
                } catch (Throwable exception3) {
                    this.field296.putIfAbsent(value1_6, Optional.empty());
                    this.field297.putIfAbsent(value1_6, Optional.empty());
                }
            });
        }
    }

    private FontAtlas.NestedType449 operation572(BitmapFont value1_7, int intValue2_3, BitmapGlyph value3_3, float floatValue4_4, float floatValue5_2) {
        Font value6_2 = this.operation567(value1_7);
        if (value6_2 != null) {
            FontAtlas.NestedType449 value7 = this.operation576(value6_2, intValue2_3, floatValue4_4, floatValue5_2);
            if (value7 != null) {
                return value7;
            }
        }
        return this.operation584(value1_7, value3_3, floatValue4_4, floatValue5_2);
    }

    boolean operation574(int intValue1_2, float floatValue2_3, int intValue3_2) {
        long longValue4_2 = (long) intValue1_2 << 16 | (long) Math.round(floatValue2_3 * field322) << 2 | intValue3_2;
        if (this.field300.containsKey(longValue4_2)) {
            return true;
        } else if (this.field304 <= 0L) {
            return false;
        } else {
            long longValue6 = System.nanoTime();
            this.field300.put(longValue4_2, this.operation576(field292, intValue1_2, floatValue2_3, intValue3_2 / field323));
            this.field304 = this.field304 - (System.nanoTime() - longValue6);
            return true;
        }
    }

    private FontAtlas.NestedType451 operation575(BitmapFont value1_8) {
        Optional value2_8 = this.field296.get(value1_8);
        return value2_8 == null ? null : (FontAtlas.NestedType451) value2_8.orElse(null);
    }

    private FontAtlas.NestedType449 operation576(Font value1_9, int intValue2_4, float floatValue3_2, float floatValue4_5) {
        float floatValue5_3 = floatValue3_2 * RecoveredType70.operation3203();
        byte byteValue6 = 3;
        Font value7_2 = value1_9.deriveFont(0, floatValue5_3 * byteValue6);
        GlyphVector value8 = value7_2.createGlyphVector(field291, new String(Character.toChars(intValue2_4)));
        if (value8.getNumGlyphs() == 0) {
            return field290;
        } else {
            float floatValue9_2 = floatValue4_5 * byteValue6;
            Rectangle value10 = value8.getPixelBounds(field291, floatValue9_2, 0.0F);
            if (value10.width > 0 && value10.height > 0) {
                int intValue11 = Math.floorDiv(value10.x, byteValue6);
                int intValue12 = Math.floorDiv(value10.y, byteValue6);
                int intValue13 = -Math.floorDiv(-(value10.x + value10.width), byteValue6);
                int intValue14 = -Math.floorDiv(-(value10.y + value10.height), byteValue6);
                int intValue15 = intValue13 - intValue11 + 4;
                int intValue16 = intValue14 - intValue12 + 4;
                if (intValue15 <= 1024 && intValue16 <= 1024) {
                    int intValue17 = intValue15 * byteValue6;
                    int intValue18 = intValue16 * byteValue6;
                    BufferedImage buffer19 = new BufferedImage(intValue17, intValue18, 2);
                    Graphics2D value20 = buffer19.createGraphics();
                    value20.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    value20.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    value20.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
                    value20.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                    value20.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_NORMALIZE);
                    value20.setColor(Color.WHITE);
                    value20.drawGlyphVector(value8, (2 - intValue11) * byteValue6 + floatValue9_2, (2 - intValue12) * byteValue6);
                    value20.dispose();
                    int[] intValue21 = buffer19.getRGB(0, 0, intValue17, intValue18, null, 0, intValue17);
                    int[] intValue22 = new int[intValue15 * intValue16];
                    int intValue23 = byteValue6 * byteValue6;
                    for (int index24 = 0; index24 < intValue16; index24++) {
                        for (int index25 = 0; index25 < intValue15; index25++) {
                            int index26 = 0;
                            int index27 = index24 * byteValue6 * intValue17 + index25 * byteValue6;
                            for (int index28 = 0; index28 < byteValue6; index28++) {
                                int index29 = index27 + index28 * intValue17;
                                for (int index30 = 0; index30 < byteValue6; index30++) {
                                    index26 += intValue21[index29 + index30] >>> 24 & 0xFF;
                                }
                            }
                            intValue22[index24 * intValue15 + index25] = operation582((float) index26 / intValue23);
                        }
                    }
                    FontAtlas.NestedType452 value31 = this.operation581(intValue15, intValue16);
                    if (value31 == null) {
                        return field290;
                    } else {
                        value31.page.operation597(intValue22, intValue15, intValue16, value31.x, value31.y);
                        float floatValue32 = field326;
                        return new FontAtlas.NestedType449(value31.page, value31.x * floatValue32, value31.y * floatValue32, (value31.x + intValue15) * floatValue32, (value31.y + intValue16) * floatValue32, intValue11 - 2, -intValue12 + 2, intValue15, intValue16);
                    }
                } else {
                    return field290;
                }
            } else {
                return field290;
            }
        }
    }

    private static Font operation577(BitmapFont value0_6) {
        String text1 = operation586(value0_6);
        if (text1 == null) {
            return null;
        } else {
            try {
                Font value3_5;
                try (InputStream value2_9 = FontAtlas.class.getResourceAsStream(text1)) {
                    if (value2_9 == null) {
                        DeluxeClient.logger().warn(field313, text1);
                        return null;
                    }
                    value3_5 = Font.createFont(0, value2_9).deriveFont(0, 1.0F);
                }
                return value3_5;
            } catch (Exception exception7) {
                DeluxeClient.logger().warn(field314, text1, exception7);
                return null;
            }
        }
    }

    void operation578() {
        this.operation553();
        this.field296.clear();
        this.field297.clear();
        this.field298.clear();
        this.field302 = false;
    }

    void operation580() {
        if (this.field302) {
            this.field302 = false;
            this.operation553();
        }
    }

    private FontAtlas.NestedType452 operation581(int intValue1_3, int intValue2_5) {
        for (FontAtlas.NestedType450 value4 : this.field301) {
            FontAtlas.NestedType452 value5 = value4.operation600(intValue1_3, intValue2_5);
            if (value5 != null) {
                return value5;
            }
        }
        if (this.field301.size() >= 16) {
            FontAtlas.NestedType450 value7_3 = this.operation585();
            if (value7_3 == null) {
                this.field302 = true;
                DeluxeClient.logger().warn(field350, this.field301.size() + 1);
                return null;
            } else {
                return value7_3.operation600(intValue1_3, intValue2_5);
            }
        } else {
            FontAtlas.NestedType450 value6_3 = new FontAtlas.NestedType450();
            this.field301.add(value6_3);
            return value6_3.operation600(intValue1_3, intValue2_5);
        }
    }

    private static int operation582(float floatValue0_4) {
        double doubleValue1 = operation562(floatValue0_4 / field327);
        return (int) Math.min(field328, Math.round(Math.pow(doubleValue1, field329) * field330));
    }

    static float operation583(int intValue0_2) {
        return field295.computeIfAbsent(intValue0_2, value0x -> field292.createGlyphVector(field291, new String(Character.toChars(value0x))).getGlyphMetrics(0).getAdvance() / field351);
    }

    @Override
    public void close() {
        this.operation578();
    }

    private FontAtlas.NestedType449 operation584(BitmapFont value1_10, BitmapGlyph value2_2, float floatValue3_3, float floatValue4_6) {
        FontAtlas.NestedType451 value5_2 = this.operation575(value1_10);
        if (value5_2 == null) {
            return field290;
        } else {
            float floatValue6_2 = value2_2.planeRight() - value2_2.planeLeft();
            float floatValue7_2 = value2_2.planeTop() - value2_2.planeBottom();
            if (!(floatValue6_2 <= 0.0F) && !(floatValue7_2 <= 0.0F)) {
                float floatValue8_2 = value2_2.field14639() * value5_2.field352;
                float floatValue9_3 = value2_2.field14641() * value5_2.field352;
                float floatValue10_2 = value2_2.field14640() * value5_2.field353;
                float floatValue11_2 = value2_2.field14642() * value5_2.field353;
                float floatValue12_2 = (floatValue9_3 - floatValue8_2) / floatValue6_2;
                if (floatValue12_2 <= 0.0F) {
                    return field290;
                } else {
                    float floatValue13_2 = floatValue3_3 * RecoveredType70.operation3203();
                    int intValue14_2 = Math.round(value2_2.planeLeft() * floatValue13_2 + floatValue4_6) - 2;
                    int intValue15_2 = Math.round(value2_2.planeTop() * floatValue13_2) + 2;
                    int intValue16_2 = (int) Math.ceil(floatValue6_2 * floatValue13_2) + 4 + 2;
                    int intValue17_2 = (int) Math.ceil(floatValue7_2 * floatValue13_2) + 4 + 1;
                    if (intValue16_2 <= 1024 && intValue17_2 <= 1024) {
                        float floatValue18 = floatValue13_2 / floatValue12_2;
                        float floatValue19 = 1.0F / floatValue12_2;
                        int[] intValue20 = new int[intValue16_2 * intValue17_2];
                        for (int index21 = 0; index21 < intValue17_2; index21++) {
                            for (int index22 = 0; index22 < intValue16_2; index22++) {
                                float floatValue23 = 0.0F;
                                for (int index24_2 = 0; index24_2 < 4; index24_2++) {
                                    for (int index25_2 = 0; index25_2 < 4; index25_2++) {
                                        float floatValue26 = (index25_2 + field331) / field332 - field333;
                                        float floatValue27 = (index24_2 + field334) / field335 - field336;
                                        float floatValue28 = (intValue14_2 + index22 + field337 + floatValue26 - floatValue4_6) / floatValue13_2;
                                        float floatValue29 = (intValue15_2 - index21 - field338 - floatValue27) / floatValue13_2;
                                        float floatValue30 = operation557(value5_2, value1_10, value2_2, floatValue8_2, floatValue9_3, floatValue10_2, floatValue11_2, floatValue28, floatValue29, floatValue19);
                                        float floatValue31 = floatValue30 * floatValue18;
                                        floatValue23 += operation562(floatValue31 * field339 + field340);
                                    }
                                }
                                intValue20[index21 * intValue16_2 + index22] = operation582(floatValue23 / field341 * field342);
                            }
                        }
                        FontAtlas.NestedType452 value32 = this.operation581(intValue16_2, intValue17_2);
                        if (value32 == null) {
                            return field290;
                        } else {
                            value32.page.operation597(intValue20, intValue16_2, intValue17_2, value32.x, value32.y);
                            float floatValue33 = field343;
                            return new FontAtlas.NestedType449(value32.page, value32.x * floatValue33, value32.y * floatValue33, (value32.x + intValue16_2) * floatValue33, (value32.y + intValue17_2) * floatValue33, intValue14_2, intValue15_2, intValue16_2, intValue17_2);
                        }
                    } else {
                        return field290;
                    }
                }
            } else {
                return field290;
            }
        }
    }

    private FontAtlas.NestedType450 operation585() {
        FontAtlas.NestedType450 value1_12 = null;
        for (FontAtlas.NestedType450 value3_6 : this.field301) {
            if (value3_6.field373 != this.field303 && (value1_12 == null || value3_6.field373 < value1_12.field373)) {
                value1_12 = value3_6;
            }
        }
        if (value1_12 == null) {
            return null;
        } else {
            FontAtlas.NestedType450 value5_3 = value1_12;
            for (Long2ObjectOpenHashMap<FontAtlas.NestedType449> map4 : this.field299.values()) {
                map4.values().removeIf(value1x -> value1x.page() == value5_3);
            }
            this.field300.values().removeIf(value1x_2 -> value1x_2.page() == value5_3);
            value5_3.operation602();
            return value5_3;
        }
    }

    private static String operation586(BitmapFont value0_7) {
        String text1_2 = value0_7.getField10719().getPath();
        String text2 = text1_2.substring(text1_2.lastIndexOf(47) + 1);
        if (text2.endsWith(field315)) {
            text2 = text2.substring(0, text2.length() - 4);
        }
        String text3 = field316;
        String text4 = text2.toLowerCase(Locale.ROOT);
        return switch(text4) {
            case TEXT_THIN ->
                text3 + "Inter-Thin.otf";
            case TEXT_MINI ->
                text3 + "Inter-Light.otf";
            case TEXT_SEMI ->
                text3 + "Inter-Medium.otf";
            case TEXT_SEMI_BOLD ->
                text3 + "Inter-SemiBold.otf";
            case TEXT_BOLD ->
                text3 + "Inter-Bold.otf";
            default ->
                null;
        };
    }

    record NestedType449(FontAtlas.NestedType450 page, float field362, float field363, float field364, float field365, int offsetX, int offsetY, int width, int height) {

        boolean drawable() {
            return this.page != null && this.width > 0 && this.height > 0;
        }
    }

    static final class NestedType450 implements AutoCloseable {

        private static int field366;

        private final NativeImage field367;

        private final NativeImageBackedTexture field368;

        private final TextureSetup field369;

        private int field370 = 1;

        private int field371 = 1;

        private int field372;

        private long field373;

        private int field374;

        private int field375;

        private int field376;

        private int field377;

        private static final int field378 = Integer.MAX_VALUE;

        private static final int field379 = Integer.MAX_VALUE;

        private static final int field380 = Integer.MIN_VALUE;

        private static final int field381 = Integer.MIN_VALUE;

        private static final int field382 = 16777215;

        private static final int field383 = Integer.MAX_VALUE;

        private static final int field384 = Integer.MAX_VALUE;

        private static final int field385 = Integer.MIN_VALUE;

        private static final int field386 = Integer.MIN_VALUE;

        private void operation597(int[] intValue1_4, int intValue2_6, int intValue3_3, int intValue4, int intValue5_3) {
            for (int index6 = 0; index6 < intValue3_3; index6++) {
                for (int index7 = 0; index7 < intValue2_6; index7++) {
                    int index8 = intValue1_4[index6 * intValue2_6 + index7];
                    this.field367.setColor(intValue4 + index7, intValue5_3 + index6, index8 << 24 | field382);
                }
            }
            this.field374 = Math.min(this.field374, intValue4);
            this.field375 = Math.min(this.field375, intValue5_3);
            this.field376 = Math.max(this.field376, intValue4 + intValue2_6);
            this.field377 = Math.max(this.field377, intValue5_3 + intValue3_3);
        }

        NestedType450() {
            this.field374 = field378;
            this.field375 = field379;
            this.field376 = field380;
            this.field377 = field381;
            this.field367 = new NativeImage(1024, 1024, true);
            this.field368 = new NativeImageBackedTexture(() -> "deluxe_msdf_small_atlas_" + field366++, this.field367);
            this.field369 = TextureSetup.of(this.field368.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
        }

        private void operation599() {
            if (this.field376 > this.field374 && this.field377 > this.field375) {
                if (this.field368.getGlTexture() != null) {
                    int intValue1_9 = Math.max(0, this.field374);
                    int intValue2_12 = Math.max(0, this.field375);
                    int intValue3_6 = Math.min(1024, this.field376) - intValue1_9;
                    int intValue4_2 = Math.min(1024, this.field377) - intValue2_12;
                    if (intValue3_6 > 0 && intValue4_2 > 0) {
                        RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.field368.getGlTexture(), this.field367, 0, 0, intValue1_9, intValue2_12, intValue3_6, intValue4_2, intValue1_9, intValue2_12);
                    }
                    this.field374 = field383;
                    this.field375 = field384;
                    this.field376 = field385;
                    this.field377 = field386;
                }
            }
        }

        private FontAtlas.NestedType452 operation600(int intValue1_5, int intValue2_7) {
            int intValue3_7 = intValue1_5 + 1;
            int intValue4_3 = intValue2_7 + 1;
            if (this.field370 + intValue3_7 > 1024) {
                this.field370 = 1;
                this.field371 = this.field371 + this.field372;
                this.field372 = 0;
            }
            if (this.field371 + intValue4_3 <= 1024 && intValue3_7 <= 1024) {
                int intValue5_5 = this.field370;
                int intValue6 = this.field371;
                this.field370 += intValue3_7;
                this.field372 = Math.max(this.field372, intValue4_3);
                return new FontAtlas.NestedType452(this, intValue5_5, intValue6);
            } else {
                return null;
            }
        }

        TextureSetup getField369() {
            return this.field369;
        }

        @Override
        public void close() {
            this.field368.close();
        }

        private void operation602() {
            this.field367.fillRect(0, 0, 1024, 1024, 0);
            this.field370 = 1;
            this.field371 = 1;
            this.field372 = 0;
            this.field374 = 0;
            this.field375 = 0;
            this.field376 = 1024;
            this.field377 = 1024;
        }
    }

    private static final class NestedType451 {

        final int field352;

        final int field353;

        private final int[] field354;

        private static final String field355 = "[MSDF] Atlas PNG not readable for small-text bake: {}";

        private static final String field356 = "[MSDF] Failed to load atlas PNG for small-text bake: {}";

        private static final float field357 = 0.5F;

        private static final float field358 = 0.5F;

        private static final float field359 = 255.0F;

        private float operation587(int intValue1_6, int intValue2_8, int intValue3_4) {
            intValue1_6 = Math.max(0, Math.min(this.field352 - 1, intValue1_6));
            intValue2_8 = Math.max(0, Math.min(this.field353 - 1, intValue2_8));
            return (this.field354[intValue2_8 * this.field352 + intValue1_6] >>> intValue3_4 & 0xFF) / field359;
        }

        private NestedType451(int intValue1_7, int intValue2_9, int[] intValue3_5) {
            this.field352 = intValue1_7;
            this.field353 = intValue2_9;
            this.field354 = intValue3_5;
        }

        float operation588(float floatValue1_2, float floatValue2_4) {
            floatValue1_2 -= field357;
            floatValue2_4 -= field358;
            int intValue3_8 = (int) Math.floor(floatValue1_2);
            int intValue4_4 = (int) Math.floor(floatValue2_4);
            float floatValue5_4 = floatValue1_2 - intValue3_8;
            float floatValue6_3 = floatValue2_4 - intValue4_4;
            float floatValue7_3 = this.operation589(intValue3_8, intValue4_4, floatValue5_4, floatValue6_3, 16);
            float floatValue8_3 = this.operation589(intValue3_8, intValue4_4, floatValue5_4, floatValue6_3, 8);
            float floatValue9_4 = this.operation589(intValue3_8, intValue4_4, floatValue5_4, floatValue6_3, 0);
            return Math.max(Math.min(floatValue7_3, floatValue8_3), Math.min(Math.max(floatValue7_3, floatValue8_3), floatValue9_4));
        }

        private float operation589(int intValue1_8, int intValue2_10, float floatValue3_4, float floatValue4_7, int intValue5_4) {
            float floatValue6_4 = this.operation587(intValue1_8, intValue2_10, intValue5_4);
            float floatValue7_4 = this.operation587(intValue1_8 + 1, intValue2_10, intValue5_4);
            float floatValue8_4 = this.operation587(intValue1_8, intValue2_10 + 1, intValue5_4);
            float floatValue9_5 = this.operation587(intValue1_8 + 1, intValue2_10 + 1, intValue5_4);
            float floatValue10_3 = floatValue6_4 + (floatValue7_4 - floatValue6_4) * floatValue3_4;
            float floatValue11_3 = floatValue8_4 + (floatValue9_5 - floatValue8_4) * floatValue3_4;
            return floatValue10_3 + (floatValue11_3 - floatValue10_3) * floatValue4_7;
        }

        static FontAtlas.NestedType451 operation590(BitmapFont value0_8) {
            MinecraftClient client1 = MinecraftClient.getInstance();
            if (client1 == null) {
                return null;
            } else {
                Optional value2_10 = client1.getResourceManager().getResource(value0_8.getField10719());
                if (value2_10.isEmpty()) {
                    DeluxeClient.logger().warn(field355, value0_8.getField10719());
                    return null;
                } else {
                    try {
                        FontAtlas.NestedType451 value7_4;
                        try (InputStream value3_7 = ((Resource) value2_10.get()).getInputStream()) {
                            BufferedImage buffer4 = ImageIO.read(value3_7);
                            if (buffer4 == null) {
                                return null;
                            }
                            int intValue5_6 = buffer4.getWidth();
                            int intValue6_2 = buffer4.getHeight();
                            value7_4 = new FontAtlas.NestedType451(intValue5_6, intValue6_2, buffer4.getRGB(0, 0, intValue5_6, intValue6_2, null, 0, intValue5_6));
                        }
                        return value7_4;
                    } catch (Exception exception10) {
                        DeluxeClient.logger().warn(field356, value0_8.getField10719(), exception10);
                        return null;
                    }
                }
            }
        }
    }

    private record NestedType452(FontAtlas.NestedType450 page, int x, int y) {

        public int field360() {
            return this.x;
        }

        public int field361() {
            return this.y;
        }
    }
}
