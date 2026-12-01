package client.utils;

import client.modules.Category;
import java.awt.Color;

public final class RecoveredType24 {

    public static int field1243 = new Color(71, 123, 255, 255).getRGB();

    public static int field1244 = new Color(9, 16, 32, 194).getRGB();

    public static int field1245 = new Color(71, 123, 255, 15).getRGB();

    public static int field1246 = new Color(255, 255, 255, 128).getRGB();

    public static int field1247 = new Color(71, 123, 255, 13).getRGB();

    public static int field1248 = new Color(255, 255, 255, 5).getRGB();

    public static int field1249 = new Color(255, 255, 255, 89).getRGB();

    public static int field1250 = new Color(255, 255, 255, 26).getRGB();

    public static int field1251 = new Color(71, 123, 255, 51).getRGB();

    public static int field1252 = new Color(255, 255, 255, 77).getRGB();

    public static int field1253 = new Color(71, 123, 255, 128).getRGB();

    public static int field1254 = new Color(255, 255, 255, 153).getRGB();

    public static int field1255 = new Color(255, 255, 255, 51).getRGB();

    public static int field1256 = new Color(71, 123, 255, 51).getRGB();

    public static int field1257 = new Color(255, 255, 255, 26).getRGB();

    public static int field1258 = new Color(255, 255, 255, 51).getRGB();

    public static int field1259 = new Color(71, 123, 255, 26).getRGB();

    public static int field1260 = new Color(255, 255, 255, 15).getRGB();

    public static int field1261 = new Color(255, 255, 255, 20).getRGB();

    public static int field1262 = new Color(71, 123, 255, 26).getRGB();

    public static int field1263 = new Color(71, 123, 255, 41).getRGB();

    public static int field1264 = new Color(255, 255, 255, 38).getRGB();

    public static int field1265 = new Color(255, 255, 255, 38).getRGB();

    public static int field1266 = new Color(255, 255, 255, 20).getRGB();

    public static int field1267 = new Color(255, 255, 255, 15).getRGB();

    public static int field1268 = new Color(255, 255, 255, 5).getRGB();

    public static int field1269 = new Color(255, 255, 255, 153).getRGB();

    public static int field1270 = new Color(255, 255, 255, 51).getRGB();

    public static int field1271 = new Color(255, 255, 255, 26).getRGB();

    public static int field1272 = new Color(255, 255, 255, 153).getRGB();

    public static int field1273 = new Color(71, 123, 255, 26).getRGB();

    public static int field1274 = new Color(255, 255, 255, 5).getRGB();

    public static int field1275 = new Color(255, 255, 255, 5).getRGB();

    public static int field1276 = new Color(255, 255, 255, 38).getRGB();

    public static int field1277 = new Color(255, 255, 255, 20).getRGB();

    public static int field1278 = new Color(255, 255, 255, 15).getRGB();

    public static int field1279 = new Color(255, 255, 255, 5).getRGB();

    public static int field1280 = new Color(0, 0, 0, 33).getRGB();

    public static int field1281 = new Color(0, 0, 0, 26).getRGB();

    public static int field1282 = new Color(188, 188, 188, 255).getRGB();

    public static int field1283 = new Color(15, 14, 17, 96).getRGB();

    public static int field1284 = new Color(15, 14, 17, 245).getRGB();

    public static int field1285 = new Color(15, 14, 17, 80).getRGB();

    public static int field1286 = new Color(255, 255, 255, 3).getRGB();

    public static int field1287 = new Color(15, 14, 17, 110).getRGB();

    public static int field1288 = new Color(16, 15, 19, 204).getRGB();

    public static int field1289 = new Color(255, 255, 255, 3).getRGB();

    public static int field1290 = new Color(255, 255, 255, 5).getRGB();

    public static int field1291 = new Color(71, 123, 255, 20).getRGB();

    public static final String field1292 = "assets/deluxe/textures/gui/clickgui/search.png";

    public static final String field1293 = "assets/deluxe/textures/gui/clickgui/chev.png";

    public static final String field1294 = "assets/deluxe/textures/gui/clickgui/chevright.png";

    public static final String field1295 = "assets/deluxe/textures/gui/clickgui/check.png";

    public static final String field1296 = "assets/deluxe/textures/gui/clickgui/picker.png";

    public static final String field1297 = "assets/deluxe/textures/gui/clickgui/bindkey.png";

    public static final String field1298 = "assets/deluxe/textures/gui/clickgui/crown.png";

    private static final int field1299 = -16777216;

    private static final int field1300 = 16777215;

    private static final int field1301 = -16777216;

    private static final float field1302 = 0.126F;

    private static final float field1303 = 0.14F;

    private static final float field1304 = 0.28F;

    private static final float field1305 = 0.17F;

    private static final int field1306 = 16777215;

    private static final String field1307 = "assets/deluxe/textures/gui/clickgui/cat_combat.png";

    private static final String field1308 = "assets/deluxe/textures/gui/clickgui/cat_movement.png";

    private static final String field1309 = "assets/deluxe/textures/gui/clickgui/cat_visuals.png";

    private static final String field1310 = "assets/deluxe/textures/gui/clickgui/cat_player.png";

    private static final String field1311 = "assets/deluxe/textures/gui/clickgui/cat_misc.png";

    public static String operation866(Category value0) {
        return switch(value0) {
            case COMBAT ->
                field1307;
            case MOVEMENT ->
                field1308;
            case RENDER ->
                field1309;
            case PLAYER ->
                field1310;
            case MISC ->
                field1311;
        };
    }

    private static int operation867(int intValue0, int intValue1) {
        return intValue1 << 24 | intValue0 & field1306;
    }

    private RecoveredType24() {
    }

    public static void operation868(int intValue0_2) {
        int intValue1_2 = field1299 | intValue0_2 & field1300;
        field1243 = intValue1_2;
        field1244 = operation867(RecoveredType293.operation4911(field1301, intValue1_2, field1302), 194);
        field1245 = operation867(intValue1_2, 15);
        field1247 = operation867(intValue1_2, 13);
        field1251 = operation867(intValue1_2, 51);
        field1253 = operation867(intValue1_2, 128);
        field1256 = operation867(intValue1_2, 51);
        field1259 = operation867(intValue1_2, 26);
        field1262 = operation867(intValue1_2, 26);
        field1263 = operation867(intValue1_2, 41);
        field1273 = operation867(intValue1_2, 26);
        field1291 = operation867(intValue1_2, 20);
        RecoveredType293.field16524 = intValue1_2;
        RecoveredType293.field16526 = RecoveredType293.operation4911(intValue1_2, -1, field1303);
        RecoveredType293.field16525 = RecoveredType293.operation4911(intValue1_2, -1, field1304);
        RecoveredType293.field16551 = RecoveredType293.operation4911(intValue1_2, -1, field1305);
        RecoveredType293.field16533 = operation867(intValue1_2, 20);
        RecoveredType7.field403 = intValue1_2;
    }
}
