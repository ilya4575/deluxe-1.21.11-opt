package client.utils;

import client.DeluxeClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.ResourceTexture;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;

final class RecoveredType35 {

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String field1517 = "[MSDF] Failed to register atlas texture {}";

    private static final String field1518 = "[MSDF] Layout JSON not found: {}";

    private static final String TEXT_ATLAS = "atlas";

    private static final String TEXT_WIDTH = "width";

    private static final String TEXT_HEIGHT = "height";

    private static final String TEXT_DISTANCERANGE = "distanceRange";

    private static final String TEXT_DISTANCERANGE_2 = "distanceRange";

    private static final float field1519 = 4.0F;

    private static final String TEXT_METRICS = "metrics";

    private static final String TEXT_LINEHEIGHT = "lineHeight";

    private static final String TEXT_ASCENDER = "ascender";

    private static final String TEXT_DESCENDER = "descender";

    private static final String TEXT_GLYPHS = "glyphs";

    private static final String TEXT_UNICODE = "unicode";

    private static final String TEXT_ADVANCE = "advance";

    private static final String TEXT_ADVANCE_2 = "advance";

    private static final String TEXT_PLANEBOUNDS = "planeBounds";

    private static final String TEXT_ATLASBOUNDS = "atlasBounds";

    private static final String TEXT_PLANEBOUNDS_2 = "planeBounds";

    private static final String TEXT_ATLASBOUNDS_2 = "atlasBounds";

    private static final String TEXT_LEFT = "left";

    private static final String TEXT_BOTTOM = "bottom";

    private static final String TEXT_RIGHT = "right";

    private static final String TEXT_TOP = "top";

    private static final String TEXT_LEFT_2 = "left";

    private static final String TEXT_BOTTOM_2 = "bottom";

    private static final String TEXT_RIGHT_2 = "right";

    private static final String TEXT_TOP_2 = "top";

    private static final float field1520 = 0.5F;

    private static final float field1521 = 0.5F;

    private static final float field1522 = 0.5F;

    private static final float field1523 = 0.5F;

    private static final float field1524 = 0.5F;

    private static final float field1525 = 0.5F;

    private static final String TEXT_KERNING = "kerning";

    private static final String TEXT_KERNING_2 = "kerning";

    private static final String TEXT_UNICODE1 = "unicode1";

    private static final String TEXT_UNICODE2 = "unicode2";

    private static final String TEXT_ADVANCE_3 = "advance";

    private static final long field1526 = 4294967295L;

    private static final String field1527 = "[MSDF] Loaded font {} ({} glyphs, {}x{} atlas, pxRange {})";

    private static final String field1528 = "[MSDF] Failed to parse layout {}";

    static BitmapFont operation993(String text0) {
        Identifier value1 = Identifier.of(TEXT_DELUXE, text0 + ".json");
        Identifier value2 = Identifier.of(TEXT_DELUXE_2, text0 + ".png");
        MinecraftClient client3 = MinecraftClient.getInstance();
        try {
            client3.getTextureManager().registerTexture(value2, new ResourceTexture(value2));
        } catch (Throwable exception36) {
            DeluxeClient.logger().warn(field1517, value2, exception36);
            return null;
        }
        Optional value4 = client3.getResourceManager().getResource(value1);
        if (value4.isEmpty()) {
            DeluxeClient.logger().warn(field1518, value1);
            return null;
        } else {
            try {
                BitmapFont value41;
                try (BufferedReader buffer5 = ((Resource) value4.get()).getReader()) {
                    JsonObject value6 = JsonParser.parseReader(buffer5).getAsJsonObject();
                    JsonObject value7 = value6.getAsJsonObject(TEXT_ATLAS);
                    int intValue8 = value7.get(TEXT_WIDTH).getAsInt();
                    int intValue9 = value7.get(TEXT_HEIGHT).getAsInt();
                    float floatValue10 = value7.has(TEXT_DISTANCERANGE) ? value7.get(TEXT_DISTANCERANGE_2).getAsFloat() : field1519;
                    JsonObject value11 = value6.getAsJsonObject(TEXT_METRICS);
                    float floatValue12 = value11.get(TEXT_LINEHEIGHT).getAsFloat();
                    float floatValue13 = value11.get(TEXT_ASCENDER).getAsFloat();
                    float floatValue14 = value11.get(TEXT_DESCENDER).getAsFloat();
                    HashMap map15 = new HashMap(512);
                    for (JsonElement value17 : value6.getAsJsonArray(TEXT_GLYPHS)) {
                        JsonObject value18 = value17.getAsJsonObject();
                        int index19 = value18.get(TEXT_UNICODE).getAsInt();
                        float floatValue20 = value18.has(TEXT_ADVANCE) ? value18.get(TEXT_ADVANCE_2).getAsFloat() : 0.0F;
                        if (value18.has(TEXT_PLANEBOUNDS) && value18.has(TEXT_ATLASBOUNDS)) {
                            JsonObject value21 = value18.getAsJsonObject(TEXT_PLANEBOUNDS_2);
                            JsonObject value22 = value18.getAsJsonObject(TEXT_ATLASBOUNDS_2);
                            float floatValue23 = value21.get(TEXT_LEFT).getAsFloat();
                            float floatValue24 = value21.get(TEXT_BOTTOM).getAsFloat();
                            float floatValue25 = value21.get(TEXT_RIGHT).getAsFloat();
                            float floatValue26 = value21.get(TEXT_TOP).getAsFloat();
                            float floatValue27 = value22.get(TEXT_LEFT_2).getAsFloat();
                            float floatValue28 = value22.get(TEXT_BOTTOM_2).getAsFloat();
                            float floatValue29 = value22.get(TEXT_RIGHT_2).getAsFloat();
                            float floatValue30 = value22.get(TEXT_TOP_2).getAsFloat();
                            if (floatValue29 - floatValue27 > 1.0F && floatValue30 - floatValue28 > 1.0F) {
                                float floatValue31 = (floatValue25 - floatValue23) * field1520 / (floatValue29 - floatValue27);
                                float floatValue32 = (floatValue26 - floatValue24) * field1521 / (floatValue30 - floatValue28);
                                floatValue23 += floatValue31;
                                floatValue25 -= floatValue31;
                                floatValue24 += floatValue32;
                                floatValue26 -= floatValue32;
                                floatValue27 += field1522;
                                floatValue29 -= field1523;
                                floatValue28 += field1524;
                                floatValue30 -= field1525;
                            }
                            float floatValue48 = floatValue27 / intValue8;
                            float floatValue49 = floatValue29 / intValue8;
                            float floatValue33 = (intValue9 - floatValue30) / intValue9;
                            float floatValue34 = (intValue9 - floatValue28) / intValue9;
                            map15.put(index19, new BitmapGlyph(true, floatValue20, floatValue23, floatValue26, floatValue25, floatValue24, floatValue48, floatValue33, floatValue49, floatValue34));
                        } else {
                            map15.put(index19, BitmapGlyph.nonDrawable(floatValue20));
                        }
                    }
                    HashMap map39 = new HashMap();
                    if (value6.has(TEXT_KERNING)) {
                        for (JsonElement value43 : value6.getAsJsonArray(TEXT_KERNING_2)) {
                            JsonObject value44 = value43.getAsJsonObject();
                            int index45 = value44.get(TEXT_UNICODE1).getAsInt();
                            int index46 = value44.get(TEXT_UNICODE2).getAsInt();
                            float floatValue47 = value44.get(TEXT_ADVANCE_3).getAsFloat();
                            if (floatValue47 != 0.0F) {
                                map39.put((long) index45 << 32 | index46 & field1526, floatValue47);
                            }
                        }
                    }
                    DeluxeClient.logger().info(field1527, new Object[] { text0, map15.size(), intValue8, intValue9, floatValue10 });
                    value41 = new BitmapFont(value2, intValue8, intValue9, floatValue10, floatValue12, floatValue13, floatValue14, map15, map39);
                }
                return value41;
            } catch (Throwable exception38) {
                DeluxeClient.logger().warn(field1528, value1, exception38);
                return null;
            }
        }
    }

    private RecoveredType35() {
    }
}
