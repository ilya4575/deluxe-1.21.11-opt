package client.utils;

import client.DeluxeClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class RecoveredType288 {

    private static final String field16377 = "http://deluxegaymarket.fun/cosmetics/";

    private static final Path field16378 = FabricLoader.getInstance().getConfigDir().resolve(RecoveredType288.TEXT_DELUXE_2).resolve(RecoveredType288.TEXT_COSMETICS_CACHE);

    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(RecoveredType288.field16399)).followRedirects(Redirect.NORMAL).build();

    private static final Set<Identifier> field16379 = ConcurrentHashMap.newKeySet();

    private static final Set<Identifier> field16380 = ConcurrentHashMap.newKeySet();

    private static final Map<Integer, RecoveredType288.NestedType602> field16381 = new ConcurrentHashMap<>();

    private static Map<String, String> field16382;

    private static long field16383;

    private static long field16384;

    private static final long field16385 = 1000L;

    private static final String field16386 = "previews/atlas/index.json";

    private static final String TEXT_CELL = "cell";

    private static final String TEXT_ATLASES = "atlases";

    private static final String TEXT_FILE = "file";

    private static final String TEXT_WIDTH = "width";

    private static final String TEXT_HEIGHT = "height";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_CELLS = "cells";

    private static final float field16387 = 0.5F;

    private static final float field16388 = 0.5F;

    private static final float field16389 = 0.5F;

    private static final float field16390 = 0.5F;

    private static final String field16391 = "[Cosmetics] preview atlases not loaded: {}";

    private static final long field16392 = 120L;

    private static final String field16393 = "[Cosmetics] texture {} not loaded: {}";

    private static final long field16394 = 20L;

    private static final long field16395 = 30000L;

    private static final String field16396 = "http://deluxegaymarket.fun/cosmetics/manifest.php";

    private static final long field16397 = 8L;

    private static final String TEXT_FILES = "files";

    private static final String field16398 = "[Cosmetics] manifest not loaded: {}";

    private static final String TEXT_MD5 = "MD5";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_COSMETICS_CACHE = "cosmetics-cache";

    private static final long field16399 = 6L;

    private static Map<String, String> operation4850() {
        if (field16382 != null) {
            return field16382;
        } else if (System.currentTimeMillis() - field16383 < field16395) {
            return null;
        } else {
            try {
                HttpResponse value0_4 = HTTP.send(HttpRequest.newBuilder(URI.create(field16396)).timeout(Duration.ofSeconds(field16397)).GET().build(), BodyHandlers.ofString(StandardCharsets.UTF_8));
                if (value0_4.statusCode() != 200) {
                    throw new IOException("HTTP " + value0_4.statusCode());
                } else {
                    JsonObject value1 = JsonParser.parseString((String) value0_4.body()).getAsJsonObject().getAsJsonObject(TEXT_FILES);
                    HashMap map2 = new HashMap();
                    for (Entry entry4 : value1.entrySet()) {
                        map2.put((String) entry4.getKey(), ((JsonElement) entry4.getValue()).getAsString());
                    }
                    if (!map2.isEmpty() && Files.isDirectory(field16378)) {
                        try (Stream value12 = Files.walk(field16378)) {
                            for (Path path5 : (Iterable<Path>) (Iterable<?>) (value12.sorted(Comparator.reverseOrder()).toList())) {
                                if (!path5.equals(field16378) && !map2.containsKey(field16378.relativize(path5).toString().replace('\\', '/'))) {
                                    try {
                                        Files.delete(path5);
                                    } catch (IOException exception8) {
                                    }
                                }
                            }
                        } catch (IOException exception10) {
                        }
                    }
                    field16382 = map2;
                    return field16382;
                }
            } catch (Exception exception11) {
                if (exception11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                field16383 = System.currentTimeMillis();
                DeluxeClient.logger().warn(field16398, exception11.toString());
                return null;
            }
        }
    }

    public static RecoveredType288.NestedType602 operation4851(RecoveredType271 value0) {
        if (value0 == null) {
            return null;
        } else {
            RecoveredType288.NestedType602 value1_2 = field16381.get(value0.field16361());
            if (value1_2 != null && field16379.contains(value1_2.atlasId())) {
                return value1_2;
            } else {
                if (System.currentTimeMillis() - field16384 >= field16385) {
                    field16384 = System.currentTimeMillis();
                    RecoveredType134.operation1797();
                }
                return null;
            }
        }
    }

    private static String operation4852(byte[] byteValue0) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance(TEXT_MD5).digest(byteValue0));
        } catch (Exception exception2) {
            throw new IllegalStateException(exception2);
        }
    }

    public static boolean operation4853(Identifier value0_2, String text1, Runnable value2) {
        if (field16380.contains(value0_2)) {
            if (value2 != null) {
                MinecraftClient.getInstance().execute(value2);
            }
            return true;
        } else {
            try {
                NativeImage value3 = NativeImage.read(operation4854(text1));
                field16380.add(value0_2);
                MinecraftClient.getInstance().execute(() -> {
                    NativeImageBackedTexture value3x = new NativeImageBackedTexture(value0_2::toString, value3);
                    value3x.setImage(null);
                    MinecraftClient.getInstance().getTextureManager().registerTexture(value0_2, value3x);
                    field16379.add(value0_2);
                    if (value2 != null) {
                        value2.run();
                    }
                });
                return true;
            } catch (Exception exception4) {
                DeluxeClient.logger().warn(field16393, text1, exception4.toString());
                return false;
            }
        }
    }

    private RecoveredType288() {
    }

    public static synchronized byte[] operation4854(String text0) throws IOException {
        Path path1 = field16378.resolve(text0);
        Map map2_2 = operation4850();
        if (map2_2 == null) {
            if (Files.isRegularFile(path1)) {
                return Files.readAllBytes(path1);
            } else {
                throw new IOException("hosting unreachable and no cache for " + text0);
            }
        } else {
            String text3 = (String) map2_2.get(text0);
            if (text3 == null) {
                throw new FileNotFoundException(text0 + " missing on hosting");
            } else {
                if (Files.isRegularFile(path1)) {
                    byte[] byteValue4 = Files.readAllBytes(path1);
                    if (operation4852(byteValue4).equals(text3)) {
                        return byteValue4;
                    }
                }
                HttpResponse value8;
                try {
                    value8 = HTTP.send(HttpRequest.newBuilder(URI.create("http://deluxegaymarket.fun/cosmetics/" + text0 + "?v=" + text3)).timeout(Duration.ofSeconds(field16394)).GET().build(), BodyHandlers.ofByteArray());
                } catch (InterruptedException exception7) {
                    Thread.currentThread().interrupt();
                    throw new IOException(exception7);
                }
                if (value8.statusCode() != 200) {
                    throw new IOException("HTTP " + value8.statusCode() + " for " + text0);
                } else {
                    byte[] byteValue5 = (byte[]) value8.body();
                    if (!operation4852(byteValue5).equals(text3)) {
                        throw new IOException("broken download " + text0);
                    } else {
                        Files.createDirectories(path1.getParent());
                        Path path6 = path1.resolveSibling(path1.getFileName() + ".part");
                        Files.write(path6, byteValue5);
                        Files.move(path6, path1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                        return byteValue5;
                    }
                }
            }
        }
    }

    public static boolean operation4855(Identifier value0_3, String text1_2) {
        boolean flag2 = operation4853(value0_3, text1_2, null);
        try {
            Thread.sleep(field16392);
        } catch (InterruptedException exception4_2) {
            Thread.currentThread().interrupt();
        }
        return flag2;
    }

    public static boolean operation4856() {
        try {
            JsonObject value0_5 = JsonParser.parseString(new String(operation4854(field16386), StandardCharsets.UTF_8)).getAsJsonObject();
            float floatValue1 = value0_5.get(TEXT_CELL).getAsFloat();
            for (Entry entry3 : value0_5.getAsJsonObject(TEXT_ATLASES).entrySet()) {
                JsonObject value4 = ((JsonElement) entry3.getValue()).getAsJsonObject();
                String text5 = value4.get(TEXT_FILE).getAsString();
                float floatValue6 = value4.get(TEXT_WIDTH).getAsFloat();
                float floatValue7 = value4.get(TEXT_HEIGHT).getAsFloat();
                Identifier value8_2 = Identifier.of(TEXT_DELUXE, "cosmetics/" + text5);
                for (Entry entry10 : value4.getAsJsonObject(TEXT_CELLS).entrySet()) {
                    float floatValue11 = ((JsonElement) entry10.getValue()).getAsJsonArray().get(0).getAsFloat();
                    float floatValue12 = ((JsonElement) entry10.getValue()).getAsJsonArray().get(1).getAsFloat();
                    field16381.put(Integer.parseInt((String) entry10.getKey()), new RecoveredType288.NestedType602(value8_2, value8_2.toString(), (floatValue11 + field16387) / floatValue6, (floatValue12 + field16388) / floatValue7, (floatValue11 + floatValue1 - field16389) / floatValue6, (floatValue12 + floatValue1 - field16390) / floatValue7));
                }
                RecoveredType134.operation1796(value8_2, text5);
            }
            return true;
        } catch (Exception exception13) {
            DeluxeClient.logger().warn(field16391, exception13.toString());
            return false;
        }
    }

    public record NestedType602(Identifier atlasId, String atlasTexture, float field16400, float field16401, float field16402, float field16403) {
    }
}
