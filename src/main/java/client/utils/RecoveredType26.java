package client.utils;

import client.DeluxeClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class RecoveredType26 {

    private static final Map<Integer, RecoveredType26> field1315 = new ConcurrentHashMap<>();

    private static final String[] field1316 = new String[] { RecoveredType26.TEXT_NORTH, RecoveredType26.TEXT_SOUTH, RecoveredType26.TEXT_EAST, RecoveredType26.TEXT_WEST, RecoveredType26.field1407, RecoveredType26.TEXT_DOWN };

    private static final float[] field1317 = new float[] { 0.0F, 0.0F, 0.0F };

    private static final float[] field1318 = new float[] { 1.0F, 1.0F, 1.0F };

    private final ArrayList<RecoveredType26.NestedType467> field1319;

    private final ArrayList<RecoveredType26.NestedType464> field1320;

    private final RecoveredType26.NestedType465 field1321;

    private final RecoveredType26.NestedType465 field1322;

    private final float[] field1323;

    private final HashMap<String, Transformation> field1324;

    private final float[] field1325;

    private final Vector3fc[] field1326;

    private final boolean field1327;

    private static final MatrixStack field1328 = new MatrixStack();

    private static final Quaternionf field1329 = new Quaternionf();

    private final RecoveredType26.NestedType464[] field1330;

    private final RecoveredType26.NestedType466[][][] field1331;

    private final RecoveredType26.NestedType466[][][] field1332;

    private final float[] field1333;

    private final float[][] field1334;

    private final float[][] field1335;

    private final Quaternionf field1336;

    private float field1337;

    private float field1338;

    private boolean field1339;

    private int field1340;

    private int field1341;

    private static int field1342 = RecoveredType26.field1408;

    private static long field1343;

    private static final float field1344 = Float.MAX_VALUE;

    private static final float field1345 = Float.MAX_VALUE;

    private static final float field1346 = Float.MAX_VALUE;

    private static final float field1347 = -Float.MAX_VALUE;

    private static final float field1348 = -Float.MAX_VALUE;

    private static final float field1349 = -Float.MAX_VALUE;

    private static final float field1350 = (float) (Math.PI / 180.0);

    private static final float field1351 = (float) (Math.PI / 180.0);

    private static final float field1352 = (float) (Math.PI / 180.0);

    private static final float field1353 = Float.MAX_VALUE;

    private static final float field1354 = 16.0F;

    private static final float field1355 = 16.0F;

    private static final float field1356 = 16.0F;

    private static final float field1357 = 16.0F;

    private static final float field1358 = 16.0F;

    private static final float field1359 = 16.0F;

    private static final float field1360 = 18.0F;

    private static final float field1361 = 22.0F;

    private static final float field1362 = -1.5F;

    private static final float field1363 = 1.5F;

    private static final float field1364 = 16.0F;

    private static final float field1365 = 1.5F;

    private static final float field1366 = 16.0F;

    private static final float field1367 = -0.125F;

    private static final float field1368 = 90.0F;

    private static final float field1369 = -90.0F;

    private static final float field1370 = -8.0F;

    private static final float field1371 = 8.0F;

    private static final float field1372 = 32.0F;

    private static final float field1373 = 32.0F;

    private static final float field1374 = 32.0F;

    private static final long field1375 = 1000L;

    private static final String TEXT_TEXTURES = "textures";

    private static final String TEXT_FILE = "file";

    private static final String TEXT_ANIMATION = "animation";

    private static final String TEXT_ANIMATION_2 = "animation";

    private static final String TEXT_FRAMES = "frames";

    private static final String TEXT_COLUMNS = "columns";

    private static final String TEXT_ROWS = "rows";

    private static final String TEXT_IMAGEWIDTH = "imageWidth";

    private static final String TEXT_IMAGEHEIGHT = "imageHeight";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_UVWIDTH = "uvWidth";

    private static final String TEXT_UVHEIGHT = "uvHeight";

    private static final String TEXT_BONES = "bones";

    private static final String TEXT_ANIMATIONS = "animations";

    private static final String TEXT_ANIMATIONS_2 = "animations";

    private static final String TEXT_DISPLAY = "display";

    private static final String TEXT_DISPLAY_2 = "display";

    private static final String TEXT_IDLE = "idle";

    private static final String TEXT_IDLE_2 = "idle";

    private static final String TEXT_WALK = "walk";

    private static final String TEXT_WALK_2 = "walk";

    private static final String TEXT_DISPLAYHEAD = "displayHead";

    private static final String TEXT_DISPLAYHEAD_2 = "displayHead";

    private static final String field1376 = "[Cosmetics] model {} not loaded: {}";

    private static final float field1377 = -0.5F;

    private static final float field1378 = -0.5F;

    private static final float field1379 = -0.5F;

    private static final float field1380 = 20.0F;

    private static final float field1381 = 16.0F;

    private static final float field1382 = 0.5F;

    private static final float field1383 = 0.5F;

    private static final float field1384 = (float) (Math.PI / 180.0);

    private static final float field1385 = (float) (Math.PI / 180.0);

    private static final float field1386 = (float) (Math.PI / 180.0);

    private static final String TEXT_ORIGIN = "origin";

    private static final String TEXT_CUBES = "cubes";

    private static final String TEXT_FROM = "from";

    private static final String field1387 = "to";

    private static final String TEXT_ORIGIN_2 = "origin";

    private static final String TEXT_ROTATION = "rotation";

    private static final float field1388 = 16.0F;

    private static final float field1389 = 16.0F;

    private static final float field1390 = 16.0F;

    private static final float field1391 = 16.0F;

    private static final float field1392 = 16.0F;

    private static final float field1393 = 16.0F;

    private static final float field1394 = 5.0E-4F;

    private static final float field1395 = 5.0E-4F;

    private static final float field1396 = 5.0E-4F;

    private static final String TEXT_FACES = "faces";

    private static final String field1397 = "uv";

    private static final String TEXT_DIR = "dir";

    private static final String TEXT_TEXTURE = "texture";

    private static final float field1398 = -1.0F;

    private static final float field1399 = -1.0F;

    private static final float field1400 = -1.0F;

    private static final String TEXT_ROTATION_2 = "rotation";

    private static final float field1401 = (float) (Math.PI / 180.0);

    private static final float field1402 = (float) (Math.PI / 180.0);

    private static final float field1403 = (float) (Math.PI / 180.0);

    private static final float field1404 = 16.0F;

    private static final float field1405 = 16.0F;

    private static final float field1406 = 16.0F;

    private static final String TEXT_CHILDREN = "children";

    private static final String TEXT_UUID = "uuid";

    private static final String TEXT_ROTATION_3 = "rotation";

    private static final String TEXT_TRACKS = "tracks";

    private static final String TEXT_TIME = "time";

    private static final String TEXT_VALUE = "value";

    private static final String TEXT_STEP = "step";

    private static final String TEXT_CHANNEL = "channel";

    private static final String TEXT_POSITION = "position";

    private static final String TEXT_SCALE = "scale";

    private static final String TEXT_LENGTH = "length";

    private static final String TEXT_NORTH = "north";

    private static final String TEXT_SOUTH = "south";

    private static final String TEXT_EAST = "east";

    private static final String TEXT_WEST = "west";

    private static final String field1407 = "up";

    private static final String TEXT_DOWN = "down";

    private static final int field1408 = Integer.MIN_VALUE;

    private static float[] operation869(JsonArray value0, int intValue1) {
        float[] floatValue2_5 = new float[intValue1];
        for (int index3 = 0; index3 < Math.min(intValue1, value0.size()); index3++) {
            floatValue2_5[index3] = value0.get(index3).getAsFloat();
        }
        return floatValue2_5;
    }

    private static void operation870(RecoveredType26.NestedType464 value0_2, ArrayList<RecoveredType26.NestedType464> list1) {
        list1.add(value0_2);
        for (RecoveredType26.NestedType464 value3_4 : value0_2.children()) {
            operation870(value3_4, list1);
        }
    }

    public static RecoveredType26 operation872(RecoveredType271 value0_3) {
        RecoveredType26 value1_5 = field1315.get(value0_3.field16361());
        if (value1_5 == null && (value0_3.field16361() != field1342 || System.currentTimeMillis() - field1343 >= field1375)) {
            field1342 = value0_3.field16361();
            field1343 = System.currentTimeMillis();
            RecoveredType134.operation1795(value0_3);
        }
        return value1_5;
    }

    public static boolean operation873(RecoveredType271 value0_4) {
        if (field1315.containsKey(value0_4.field16361())) {
            return true;
        } else {
            try {
                JsonObject value1_6 = JsonParser.parseString(new String(RecoveredType288.operation4854(value0_4.modelResource()), StandardCharsets.UTF_8)).getAsJsonObject();
                ArrayList list2_3 = new ArrayList();
                for (JsonElement value4_2 : value1_6.getAsJsonArray(TEXT_TEXTURES)) {
                    JsonObject value5_3 = value4_2.getAsJsonObject();
                    String text6 = value5_3.get(TEXT_FILE).getAsString();
                    RecoveredType26.NestedType462 value7 = null;
                    if (value5_3.has(TEXT_ANIMATION)) {
                        JsonObject value8 = value5_3.getAsJsonObject(TEXT_ANIMATION_2);
                        JsonArray value9 = value8.getAsJsonArray(TEXT_FRAMES);
                        int[] index10 = new int[value9.size()];
                        int[] index11 = new int[value9.size()];
                        int index12 = 0;
                        for (int index13 = 0; index13 < value9.size(); index13++) {
                            index10[index13] = value9.get(index13).getAsJsonArray().get(0).getAsInt();
                            index11[index13] = Math.max(1, value9.get(index13).getAsJsonArray().get(1).getAsInt());
                            index12 += index11[index13];
                        }
                        value7 = new RecoveredType26.NestedType462(value8.get(TEXT_COLUMNS).getAsInt(), value8.get(TEXT_ROWS).getAsInt(), value8.get(TEXT_IMAGEWIDTH).getAsInt(), value8.get(TEXT_IMAGEHEIGHT).getAsInt(), index10, index11, index12);
                    }
                    list2_3.add(new RecoveredType26.NestedType467(Identifier.of(TEXT_DELUXE, "cosmetics/" + text6), text6, value5_3.get(TEXT_UVWIDTH).getAsFloat(), value5_3.get(TEXT_UVHEIGHT).getAsFloat(), value7));
                }
                ArrayList list15 = new ArrayList();
                int[] intValue16 = new int[] { 0 };
                for (JsonElement value19 : value1_6.getAsJsonArray(TEXT_BONES)) {
                    list15.add(operation893(value19.getAsJsonObject(), field1317, list2_3, intValue16));
                }
                JsonObject value18 = value1_6.has(TEXT_ANIMATIONS) ? value1_6.getAsJsonObject(TEXT_ANIMATIONS_2) : new JsonObject();
                HashMap map20 = new HashMap();
                if (value1_6.has(TEXT_DISPLAY)) {
                    for (Entry entry23 : value1_6.getAsJsonObject(TEXT_DISPLAY_2).entrySet()) {
                        float[] floatValue25 = operation869(((JsonElement) entry23.getValue()).getAsJsonArray(), 9);
                        map20.put((String) entry23.getKey(), new Transformation(new Vector3f(floatValue25[0], floatValue25[1], floatValue25[2]), new Vector3f(floatValue25[3], floatValue25[4], floatValue25[5]), new Vector3f(floatValue25[6], floatValue25[7], floatValue25[8])));
                    }
                }
                RecoveredType26 value22 = new RecoveredType26(list2_3, list15, value18.has(TEXT_IDLE) ? operation886(value18.getAsJsonObject(TEXT_IDLE_2)) : null, value18.has(TEXT_WALK) ? operation886(value18.getAsJsonObject(TEXT_WALK_2)) : null, value1_6.has(TEXT_DISPLAYHEAD) ? operation869(value1_6.getAsJsonArray(TEXT_DISPLAYHEAD_2), 9) : null, map20);
                for (int index24 = 0; index24 < list2_3.size(); index24++) {
                    if (!RecoveredType288.operation4853(((RecoveredType26.NestedType467) list2_3.get(index24)).field1416(), ((RecoveredType26.NestedType467) list2_3.get(index24)).file(), index24 == list2_3.size() - 1 ? () -> field1315.put(value0_4.field16361(), value22) : null)) {
                        return false;
                    }
                }
                return !list2_3.isEmpty();
            } catch (Exception exception14) {
                DeluxeClient.logger().warn(field1376, value0_4.modelResource(), exception14.toString());
                return false;
            }
        }
    }

    private void operation875(MatrixStack matrices1, VertexConsumer value2, int intValue3, float floatValue4, float floatValue5, int intValue6) {
        this.operation889(floatValue4, floatValue5);
        RecoveredType26.NestedType462 value7_2 = this.field1319.get(intValue6).animation();
        if (value7_2 != null) {
            int intValue8 = value7_2.frameAt((int) (floatValue4 * field1380));
            this.field1340 = intValue8 % value7_2.columns();
            this.field1341 = intValue8 / value7_2.columns();
        }
        for (RecoveredType26.NestedType464 value9_2 : this.field1320) {
            this.operation890(value9_2, matrices1, value2, intValue3, value7_2, intValue6);
        }
    }

    public void operation876(MatrixStack matrices1_2, OrderedRenderCommandQueue value2_2, int intValue3_2, float floatValue4_2, float floatValue5_2) {
        for (int index6 = 0; index6 < this.field1319.size(); index6++) {
            int index7 = index6;
            value2_2.submitCustom(matrices1_2, RenderLayers.entityCutoutNoCull(this.field1319.get(index6).field1416()), (value5x, value6x) -> {
                MatrixStack matrices7x = field1328;
                matrices7x.peek().getPositionMatrix().set(value5x.getPositionMatrix());
                matrices7x.peek().getNormalMatrix().set(value5x.getNormalMatrix());
                this.operation875(matrices7x, value6x, intValue3_2, floatValue4_2, floatValue5_2, index7);
            });
        }
    }

    private void operation879(RecoveredType26.NestedType468 value1, MatrixStack matrices2, VertexConsumer value3, int intValue4, RecoveredType26.NestedType462 value5, int intValue6_2) {
        if (value1.hasTexture()[intValue6_2]) {
            matrices2.push();
            matrices2.translate(value1.offset()[0], value1.offset()[1], value1.offset()[2]);
            if (value1.rotationQuaternion() != null) {
                matrices2.multiply(value1.rotationQuaternion());
            }
            net.minecraft.client.util.math.MatrixStack.Entry matrices7 = matrices2.peek();
            for (RecoveredType26.NestedType463 value9_3 : value1.faces()) {
                if (value9_3.texture() == intValue6_2 && !value9_3.skip()) {
                    float floatValue10 = value9_3.field1409();
                    float floatValue11 = value9_3.field1410();
                    float floatValue12 = value9_3.field1411();
                    float floatValue13 = value9_3.field1412();
                    if (value5 != null) {
                        floatValue10 = (this.field1340 + floatValue10) / value5.columns();
                        floatValue12 = (this.field1340 + floatValue12) / value5.columns();
                        floatValue11 = (this.field1341 + floatValue11) / value5.rows();
                        floatValue13 = (this.field1341 + floatValue13) / value5.rows();
                        float floatValue14 = field1382 / value5.imageWidth() * Math.signum(floatValue12 - floatValue10);
                        float floatValue15 = field1383 / value5.imageHeight() * Math.signum(floatValue13 - floatValue11);
                        floatValue10 += floatValue14;
                        floatValue12 -= floatValue14;
                        floatValue11 += floatValue15;
                        floatValue13 -= floatValue15;
                    }
                    float[] floatValue23 = value9_3.corners();
                    for (int index24_2 = 0; index24_2 < 4; index24_2++) {
                        int index16 = (index24_2 + value9_3.uvTurns()) % 4;
                        float floatValue17 = index16 <= 1 ? floatValue10 : floatValue12;
                        float floatValue18 = index16 != 0 && index16 != 3 ? floatValue13 : floatValue11;
                        value3.vertex(matrices7, floatValue23[index24_2 * 3], floatValue23[index24_2 * 3 + 1], floatValue23[index24_2 * 3 + 2]).color(255, 255, 255, 255).texture(floatValue17, floatValue18).overlay(OverlayTexture.DEFAULT_UV).light(intValue4).normal(matrices7, value9_3.field1413(), value9_3.field1414(), value9_3.field1415());
                    }
                }
            }
            matrices2.pop();
        }
    }

    private static void operation880(MatrixStack matrices0, float floatValue1, float floatValue2, float floatValue3) {
        if (floatValue3 != 0.0F) {
            matrices0.multiply(field1329.rotationZ(floatValue3 * field1384));
        }
        if (floatValue2 != 0.0F) {
            matrices0.multiply(field1329.rotationY(floatValue2 * field1385));
        }
        if (floatValue1 != 0.0F) {
            matrices0.multiply(field1329.rotationX(floatValue1 * field1386));
        }
    }

    private static void operation881(RecoveredType26.NestedType466[] value0_5, float floatValue1_2, float floatValue2_2, float[] floatValue3_2, float[] floatValue4_3) {
        float[] floatValue5_5 = operation891(value0_5, floatValue1_2, floatValue2_2, floatValue3_2, floatValue4_3);
        if (floatValue5_5 != floatValue4_3) {
            System.arraycopy(floatValue5_5, 0, floatValue4_3, 0, 3);
        }
    }

    public void operation882(MatrixStack matrices1_3) {
        if (this.field1323 != null) {
            matrices1_3.translate(this.field1323[3], this.field1323[4], this.field1323[5]);
            matrices1_3.multiply(this.field1336);
            matrices1_3.scale(this.field1323[6], this.field1323[7], this.field1323[8]);
        }
        matrices1_3.translate(field1377, field1378, field1379);
    }

    private RecoveredType26(ArrayList<RecoveredType26.NestedType467> list1_2, ArrayList<RecoveredType26.NestedType464> list2, RecoveredType26.NestedType465 value3_2, RecoveredType26.NestedType465 value4, float[] floatValue5_3, HashMap<String, Transformation> map6) {
        this.field1325 = new float[] { field1344, field1345, field1346, field1347, field1348, field1349 };
        this.field1334 = new float[3][3];
        this.field1335 = new float[3][3];
        this.field1319 = list1_2;
        this.field1320 = list2;
        this.field1321 = value3_2;
        this.field1322 = value4;
        this.field1323 = floatValue5_3;
        this.field1324 = map6;
        ArrayList list7 = new ArrayList();
        for (RecoveredType26.NestedType464 value9_4 : list2) {
            operation870(value9_4, list7);
        }
        int intValue11 = 0;
        for (RecoveredType26.NestedType464 value10 : (Iterable<RecoveredType26.NestedType464>) (Iterable<?>) (list7)) {
            intValue11 = Math.max(intValue11, value10.index() + 1);
        }
        this.field1330 = new RecoveredType26.NestedType464[intValue11];
        this.field1331 = new RecoveredType26.NestedType466[intValue11][][];
        this.field1332 = new RecoveredType26.NestedType466[intValue11][][];
        for (RecoveredType26.NestedType464 value16 : (Iterable<RecoveredType26.NestedType464>) (Iterable<?>) (list7)) {
            this.field1330[value16.index()] = value16;
            this.field1331[value16.index()] = value3_2 == null ? null : value3_2.tracksByBone().get(value16.uuid());
            this.field1332[value16.index()] = value4 == null ? null : value4.tracksByBone().get(value16.uuid());
        }
        this.field1333 = new float[intValue11 * 9];
        this.field1336 = floatValue5_3 == null ? null : new Quaternionf().rotationXYZ(floatValue5_3[0] * field1350, floatValue5_3[1] * field1351, floatValue5_3[2] * field1352);
        for (RecoveredType26.NestedType464 value17 : list2) {
            this.operation895(value17);
        }
        if (this.field1325[0] == field1353) {
            System.arraycopy(new float[] { 0.0F, 0.0F, 0.0F, field1354, field1355, field1356 }, 0, this.field1325, 0, 6);
        }
        this.field1326 = new Vector3fc[8];
        for (int index15 = 0; index15 < 8; index15++) {
            this.field1326[index15] = new Vector3f(this.field1325[(index15 & 1) == 0 ? 0 : 3] / field1357, this.field1325[(index15 & 2) == 0 ? 1 : 4] / field1358, this.field1325[(index15 & 4) == 0 ? 2 : 5] / field1359);
        }
        this.field1327 = list1_2.stream().anyMatch(value0_6 -> value0_6.animation() != null);
    }

    public void operation885(MatrixStack matrices1_4, VertexConsumerProvider value2_3, int intValue3_3, float floatValue4_4, float floatValue5_4) {
        for (int index6_2 = 0; index6_2 < this.field1319.size(); index6_2++) {
            VertexConsumer value7_3 = value2_3.getBuffer(RenderLayers.entityCutoutNoCull(this.field1319.get(index6_2).field1416()));
            this.operation875(matrices1_4, value7_3, intValue3_3, floatValue4_4, floatValue5_4, index6_2);
        }
    }

    private static RecoveredType26.NestedType465 operation886(JsonObject value0_7) {
        HashMap map1 = new HashMap();
        for (Entry entry3 : value0_7.getAsJsonObject(TEXT_TRACKS).entrySet()) {
            ArrayList list4 = new ArrayList();
            ArrayList list5 = new ArrayList();
            ArrayList list6 = new ArrayList();
            for (JsonElement value8_2 : ((JsonElement) entry3.getValue()).getAsJsonArray()) {
                JsonObject value9_5 = value8_2.getAsJsonObject();
                RecoveredType26.NestedType466 value10_2 = new RecoveredType26.NestedType466(value9_5.get(TEXT_TIME).getAsFloat(), operation869(value9_5.getAsJsonArray(TEXT_VALUE), 3), value9_5.get(TEXT_STEP).getAsBoolean());
                String text11 = value9_5.get(TEXT_CHANNEL).getAsString();
                switch(text11) {
                    case TEXT_POSITION:
                        list4.add(value10_2);
                        break;
                    case TEXT_SCALE:
                        list6.add(value10_2);
                        break;
                    default:
                        list5.add(value10_2);
                }
            }
            map1.put((String) entry3.getKey(), new RecoveredType26.NestedType466[][] { (RecoveredType26.NestedType466[]) (RecoveredType26.NestedType466[]) list4.toArray(RecoveredType26.NestedType466[]::new), (RecoveredType26.NestedType466[]) (RecoveredType26.NestedType466[]) list5.toArray(RecoveredType26.NestedType466[]::new), (RecoveredType26.NestedType466[]) (RecoveredType26.NestedType466[]) list6.toArray(RecoveredType26.NestedType466[]::new) });
        }
        return new RecoveredType26.NestedType465(value0_7.get(TEXT_LENGTH).getAsFloat(), map1);
    }

    public boolean isField1327() {
        return this.field1327;
    }

    public void operation888(MatrixStack matrices1_5, ItemDisplayContext value2_4) {
        float floatValue3_4 = Math.max(1.0F, this.field1325[3] - this.field1325[0]);
        float floatValue4_6 = Math.max(1.0F, this.field1325[4] - this.field1325[1]);
        float floatValue5_6 = Math.min(field1360 / floatValue3_4, field1361 / floatValue4_6);
        matrices1_5.translate((value2_4.isLeftHand() ? field1362 : field1363) / field1364, (value2_4.isFirstPerson() ? field1365 : 0.0F) / field1366, field1367);
        matrices1_5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(value2_4.isLeftHand() ? field1368 : field1369));
        matrices1_5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(value2_4.isLeftHand() ? field1370 : field1371));
        matrices1_5.scale(floatValue5_6, floatValue5_6, floatValue5_6);
        matrices1_5.translate(-(this.field1325[0] + this.field1325[3]) / field1372, -(this.field1325[1] + this.field1325[4]) / field1373, -(this.field1325[2] + this.field1325[5]) / field1374);
    }

    private void operation889(float floatValue1_3, float floatValue2_3) {
        if (!this.field1339 || this.field1337 != floatValue1_3 || this.field1338 != floatValue2_3) {
            float floatValue3_5 = this.field1321 != null && !(this.field1321.length() <= 0.0F) ? floatValue1_3 % this.field1321.length() : 0.0F;
            float floatValue4_7 = this.field1322 != null && !(this.field1322.length() <= 0.0F) ? floatValue1_3 % this.field1322.length() : 0.0F;
            float[] floatValue5_7 = this.field1333;
            float[] floatValue6 = this.field1334[0];
            float[] floatValue7 = this.field1334[1];
            float[] floatValue8 = this.field1334[2];
            float[] floatValue9 = this.field1335[0];
            float[] floatValue10_2 = this.field1335[1];
            float[] floatValue11_2 = this.field1335[2];
            for (int index12_2 = 0; index12_2 < this.field1330.length; index12_2++) {
                RecoveredType26.NestedType464 value13 = this.field1330[index12_2];
                RecoveredType26.NestedType466[][] value14 = this.field1331[index12_2];
                RecoveredType26.NestedType466[][] value15 = this.field1332[index12_2];
                if (value14 != null) {
                    operation881(value14[0], floatValue3_5, this.field1321.length(), field1317, floatValue6);
                    operation881(value14[1], floatValue3_5, this.field1321.length(), field1317, floatValue7);
                    operation881(value14[2], floatValue3_5, this.field1321.length(), field1318, floatValue8);
                } else {
                    System.arraycopy(field1317, 0, floatValue6, 0, 3);
                    System.arraycopy(field1317, 0, floatValue7, 0, 3);
                    System.arraycopy(field1318, 0, floatValue8, 0, 3);
                }
                if (value15 != null) {
                    operation881(value15[0], floatValue4_7, this.field1322.length(), field1317, floatValue9);
                    operation881(value15[1], floatValue4_7, this.field1322.length(), field1317, floatValue10_2);
                    operation881(value15[2], floatValue4_7, this.field1322.length(), field1318, floatValue11_2);
                } else {
                    System.arraycopy(field1317, 0, floatValue9, 0, 3);
                    System.arraycopy(field1317, 0, floatValue10_2, 0, 3);
                    System.arraycopy(field1318, 0, floatValue11_2, 0, 3);
                }
                int index16_2 = index12_2 * 9;
                for (int index17 = 0; index17 < 3; index17++) {
                    floatValue5_7[index16_2 + index17] = (value13.offset()[index17] + MathHelper.lerp(floatValue2_3, floatValue6[index17], floatValue9[index17])) / field1381;
                    floatValue5_7[index16_2 + 3 + index17] = value13.rotation()[index17] + MathHelper.lerp(floatValue2_3, floatValue7[index17], floatValue10_2[index17]);
                    floatValue5_7[index16_2 + 6 + index17] = MathHelper.lerp(floatValue2_3, floatValue8[index17], floatValue11_2[index17]);
                }
            }
            this.field1337 = floatValue1_3;
            this.field1338 = floatValue2_3;
            this.field1339 = true;
        }
    }

    private void operation890(RecoveredType26.NestedType464 value1_2, MatrixStack matrices2_2, VertexConsumer value3_3, int intValue4_2, RecoveredType26.NestedType462 value5_2, int intValue6_3) {
        float[] floatValue7_2 = this.field1333;
        int intValue8_2 = value1_2.index() * 9;
        matrices2_2.push();
        matrices2_2.translate(floatValue7_2[intValue8_2], floatValue7_2[intValue8_2 + 1], floatValue7_2[intValue8_2 + 2]);
        operation880(matrices2_2, floatValue7_2[intValue8_2 + 3], floatValue7_2[intValue8_2 + 4], floatValue7_2[intValue8_2 + 5]);
        matrices2_2.scale(floatValue7_2[intValue8_2 + 6], floatValue7_2[intValue8_2 + 7], floatValue7_2[intValue8_2 + 8]);
        for (RecoveredType26.NestedType468 value10_3 : value1_2.cubes()) {
            this.operation879(value10_3, matrices2_2, value3_3, intValue4_2, value5_2, intValue6_3);
        }
        for (RecoveredType26.NestedType464 value12 : value1_2.children()) {
            this.operation890(value12, matrices2_2, value3_3, intValue4_2, value5_2, intValue6_3);
        }
        matrices2_2.pop();
    }

    private static float[] operation891(RecoveredType26.NestedType466[] value0_8, float floatValue1_4, float floatValue2_4, float[] floatValue3_3, float[] floatValue4_5) {
        if (value0_8.length == 0) {
            return floatValue3_3;
        } else if (value0_8.length == 1) {
            return value0_8[0].value();
        } else {
            RecoveredType26.NestedType466 value5_4 = value0_8[value0_8.length - 1];
            RecoveredType26.NestedType466 value6 = value0_8[0];
            float floatValue7_3 = value5_4.time() - floatValue2_4;
            float floatValue8_2 = value6.time();
            for (int index9 = 0; index9 < value0_8.length - 1; index9++) {
                if (floatValue1_4 >= value0_8[index9].time() && floatValue1_4 <= value0_8[index9 + 1].time()) {
                    value5_4 = value0_8[index9];
                    value6 = value0_8[index9 + 1];
                    floatValue7_3 = value5_4.time();
                    floatValue8_2 = value6.time();
                    break;
                }
            }
            if (floatValue1_4 > value0_8[value0_8.length - 1].time()) {
                value5_4 = value0_8[value0_8.length - 1];
                value6 = value0_8[0];
                floatValue7_3 = value5_4.time();
                floatValue8_2 = value6.time() + floatValue2_4;
            }
            if (value5_4.step()) {
                return value5_4.value();
            } else {
                float floatValue11_3 = floatValue1_4 < floatValue7_3 ? floatValue1_4 + floatValue2_4 : floatValue1_4;
                float floatValue10_3 = floatValue8_2 == floatValue7_3 ? 0.0F : MathHelper.clamp((floatValue11_3 - floatValue7_3) / (floatValue8_2 - floatValue7_3), 0.0F, 1.0F);
                floatValue4_5[0] = MathHelper.lerp(floatValue10_3, value5_4.value()[0], value6.value()[0]);
                floatValue4_5[1] = MathHelper.lerp(floatValue10_3, value5_4.value()[1], value6.value()[1]);
                floatValue4_5[2] = MathHelper.lerp(floatValue10_3, value5_4.value()[2], value6.value()[2]);
                return floatValue4_5;
            }
        }
    }

    public Vector3fc[] getField1326() {
        return this.field1326;
    }

    private static RecoveredType26.NestedType464 operation893(JsonObject value0_9, float[] floatValue1_5, ArrayList<RecoveredType26.NestedType467> list2_2, int[] intValue3_4) {
        Object value4_3 = intValue3_4[0]++;
        float[] floatValue5_8 = operation869(value0_9.getAsJsonArray(TEXT_ORIGIN), 3);
        ArrayList list6_2 = new ArrayList();
        for (JsonElement value8_3 : value0_9.getAsJsonArray(TEXT_CUBES)) {
            JsonObject value9_6 = value8_3.getAsJsonObject();
            float[] floatValue10_4 = operation869(value9_6.getAsJsonArray(TEXT_FROM), 3);
            float[] floatValue11_4 = operation869(value9_6.getAsJsonArray(field1387), 3);
            float[] floatValue12_2 = operation869(value9_6.getAsJsonArray(TEXT_ORIGIN_2), 3);
            float[] floatValue13_2 = operation869(value9_6.getAsJsonArray(TEXT_ROTATION), 3);
            float floatValue14_2 = (Math.min(floatValue10_4[0], floatValue11_4[0]) - floatValue12_2[0]) / field1388;
            float floatValue15_2 = (Math.min(floatValue10_4[1], floatValue11_4[1]) - floatValue12_2[1]) / field1389;
            float floatValue16 = (Math.min(floatValue10_4[2], floatValue11_4[2]) - floatValue12_2[2]) / field1390;
            float floatValue17_2 = (Math.max(floatValue10_4[0], floatValue11_4[0]) - floatValue12_2[0]) / field1391;
            float floatValue18_2 = (Math.max(floatValue10_4[1], floatValue11_4[1]) - floatValue12_2[1]) / field1392;
            float floatValue19 = (Math.max(floatValue10_4[2], floatValue11_4[2]) - floatValue12_2[2]) / field1393;
            boolean flag20 = floatValue17_2 - floatValue14_2 < field1394;
            boolean flag21 = floatValue18_2 - floatValue15_2 < field1395;
            boolean flag22 = floatValue19 - floatValue16 < field1396;
            boolean[] flag23 = new boolean[list2_2.size()];
            ArrayList list24 = new ArrayList();
            for (JsonElement value26 : value9_6.getAsJsonArray(TEXT_FACES)) {
                JsonObject value27 = value26.getAsJsonObject();
                float[] floatValue28 = operation869(value27.getAsJsonArray(field1397), 4);
                int index29 = 0;
                while (index29 < 5 && !field1316[index29].equals(value27.get(TEXT_DIR).getAsString())) {
                    index29++;
                }
                int index30 = value27.get(TEXT_TEXTURE).getAsInt();
                boolean flag31 = index30 >= 0 && index30 < list2_2.size();
                boolean flag32 = !flag31 || (index29 <= 1 ? flag20 || flag21 : (index29 <= 3 ? flag21 || flag22 : flag20 || flag22));
                float floatValue33 = flag31 ? ((RecoveredType26.NestedType467) list2_2.get(index30)).uvWidth() : 1.0F;
                float floatValue34 = flag31 ? ((RecoveredType26.NestedType467) list2_2.get(index30)).uvHeight() : 1.0F;
                float floatValue36 = 0.0F;
                float floatValue37 = 0.0F;
                float floatValue38 = 0.0F;
                float[] floatValue35;
                switch(index29) {
                    case 0:
                        floatValue35 = new float[] { floatValue17_2, floatValue18_2, floatValue16, floatValue17_2, floatValue15_2, floatValue16, floatValue14_2, floatValue15_2, floatValue16, floatValue14_2, floatValue18_2, floatValue16 };
                        floatValue38 = field1398;
                        break;
                    case 1:
                        floatValue35 = new float[] { floatValue14_2, floatValue18_2, floatValue19, floatValue14_2, floatValue15_2, floatValue19, floatValue17_2, floatValue15_2, floatValue19, floatValue17_2, floatValue18_2, floatValue19 };
                        floatValue38 = 1.0F;
                        break;
                    case 2:
                        floatValue35 = new float[] { floatValue17_2, floatValue18_2, floatValue19, floatValue17_2, floatValue15_2, floatValue19, floatValue17_2, floatValue15_2, floatValue16, floatValue17_2, floatValue18_2, floatValue16 };
                        floatValue36 = 1.0F;
                        break;
                    case 3:
                        floatValue35 = new float[] { floatValue14_2, floatValue18_2, floatValue16, floatValue14_2, floatValue15_2, floatValue16, floatValue14_2, floatValue15_2, floatValue19, floatValue14_2, floatValue18_2, floatValue19 };
                        floatValue36 = field1399;
                        break;
                    case 4:
                        floatValue35 = new float[] { floatValue14_2, floatValue18_2, floatValue16, floatValue14_2, floatValue18_2, floatValue19, floatValue17_2, floatValue18_2, floatValue19, floatValue17_2, floatValue18_2, floatValue16 };
                        floatValue37 = 1.0F;
                        break;
                    default:
                        floatValue35 = new float[] { floatValue14_2, floatValue15_2, floatValue19, floatValue14_2, floatValue15_2, floatValue16, floatValue17_2, floatValue15_2, floatValue16, floatValue17_2, floatValue15_2, floatValue19 };
                        floatValue37 = field1400;
                }
                if (!flag32) {
                    flag23[index30] = true;
                }
                list24.add(new RecoveredType26.NestedType463(index29, floatValue28[0] / floatValue33, floatValue28[1] / floatValue34, floatValue28[2] / floatValue33, floatValue28[3] / floatValue34, Math.floorMod(value27.get(TEXT_ROTATION_2).getAsInt() / 90, 4), index30, flag32, floatValue35, floatValue36, floatValue37, floatValue38));
            }
            Quaternionf value43 = floatValue13_2[0] == 0.0F && floatValue13_2[1] == 0.0F && floatValue13_2[2] == 0.0F ? null : new Quaternionf().rotationZ(floatValue13_2[2] * field1401).rotateY(floatValue13_2[1] * field1402).rotateX(floatValue13_2[0] * field1403);
            float[] floatValue44 = new float[] { (floatValue12_2[0] - floatValue5_8[0]) / field1404, (floatValue12_2[1] - floatValue5_8[1]) / field1405, (floatValue12_2[2] - floatValue5_8[2]) / field1406 };
            list6_2.add(new RecoveredType26.NestedType468(floatValue10_4, floatValue11_4, floatValue12_2, floatValue13_2, list24, floatValue44, value43, flag23));
        }
        ArrayList list39 = new ArrayList();
        for (JsonElement value42 : value0_9.getAsJsonArray(TEXT_CHILDREN)) {
            list39.add(operation893(value42.getAsJsonObject(), floatValue5_8, list2_2, intValue3_4));
        }
        float[] floatValue41 = new float[] { floatValue5_8[0] - floatValue1_5[0], floatValue5_8[1] - floatValue1_5[1], floatValue5_8[2] - floatValue1_5[2] };
        return new RecoveredType26.NestedType464((int) value4_3, value0_9.get(TEXT_UUID).getAsString(), floatValue5_8, floatValue41, operation869(value0_9.getAsJsonArray(TEXT_ROTATION_3), 3), list6_2, list39);
    }

    public Transformation operation894(ItemDisplayContext value1_3) {
        return this.field1324.getOrDefault(value1_3.asString(), Transformation.IDENTITY);
    }

    private void operation895(RecoveredType26.NestedType464 value1_4) {
        for (RecoveredType26.NestedType468 value3_5 : value1_4.cubes()) {
            for (int index4 = 0; index4 < 3; index4++) {
                this.field1325[index4] = Math.min(this.field1325[index4], Math.min(value3_5.from()[index4], value3_5.field1417()[index4]));
                this.field1325[index4 + 3] = Math.max(this.field1325[index4 + 3], Math.max(value3_5.from()[index4], value3_5.field1417()[index4]));
            }
        }
        for (RecoveredType26.NestedType464 value6_2 : value1_4.children()) {
            this.operation895(value6_2);
        }
    }

    private record NestedType462(int columns, int rows, int imageWidth, int imageHeight, int[] frameIndexes, int[] frameTicks, int totalTicks) {

        int frameAt(int intValue1_2) {
            int intValue2 = this.totalTicks == 0 ? 0 : Math.floorMod(intValue1_2, this.totalTicks);
            for (int index3_2 = 0; index3_2 < this.frameIndexes.length; index3_2++) {
                if (intValue2 < this.frameTicks[index3_2]) {
                    return this.frameIndexes[index3_2];
                }
                intValue2 -= this.frameTicks[index3_2];
            }
            return this.frameIndexes.length == 0 ? 0 : this.frameIndexes[this.frameIndexes.length - 1];
        }
    }

    private record NestedType463(int direction, float field1409, float field1410, float field1411, float field1412, int uvTurns, int texture, boolean skip, float[] corners, float field1413, float field1414, float field1415) {
    }

    private record NestedType464(int index, String uuid, float[] origin, float[] offset, float[] rotation, ArrayList<RecoveredType26.NestedType468> cubes, ArrayList<RecoveredType26.NestedType464> children) {
    }

    private record NestedType465(float length, HashMap<String, RecoveredType26.NestedType466[][]> tracksByBone) {
    }

    private record NestedType466(float time, float[] value, boolean step) {
    }

    private record NestedType467(Identifier field1416, String file, float uvWidth, float uvHeight, RecoveredType26.NestedType462 animation) {
    }

    private record NestedType468(float[] from, float[] field1417, float[] origin, float[] rotation, ArrayList<RecoveredType26.NestedType463> faces, float[] offset, Quaternionf rotationQuaternion, boolean[] hasTexture) {
    }
}
