package client.utils;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;

public final class RecoveredType250 {

    private static PlayerEntityModel field6832;

    private static PlayerEntityModel field6833;

    private static final ConcurrentHashMap<String, Supplier<SkinTextures>> field6834 = new ConcurrentHashMap<>();

    private static final ConcurrentHashMap<String, Boolean> field6835 = new ConcurrentHashMap<>();

    private static final HttpClient HTTP = HttpClient.newHttpClient();

    private static final Pattern field6836 = Pattern.compile(RecoveredType250.field6859);

    private static final Pattern field6837 = Pattern.compile(RecoveredType250.field6860);

    private static int field6838;

    private static final float field6839 = -10.0F;

    private static final float field6840 = 20.0F;

    private static final float field6841 = -40.0F;

    private static final float field6842 = 0.8F;

    private static final float field6843 = 0.8F;

    private static final float field6844 = 0.8F;

    private static final float field6845 = 0.8F;

    private static final float field6846 = 0.05F;

    private static final String TEXT_JEB_ = "jeb_";

    private static final String TEXT_JEB__2 = "jeb_";

    private static final float field6847 = 0.125F;

    private static final float field6848 = 0.125F;

    private static final float field6849 = 0.25F;

    private static final float field6850 = 0.25F;

    private static final float field6851 = 24.0F;

    private static final float field6852 = -10.0F;

    private static final float field6853 = 20.0F;

    private static final float field6854 = -40.0F;

    private static final String field6855 = "[A-Za-z0-9_]{1,16}";

    private static final String TEXT_ACCEPT = "Accept";

    private static final String field6856 = "application/json";

    private static final String field6857 = "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})";

    private static final String field6858 = "$1-$2-$3-$4-$5";

    private static final String TEXT_TEXTURES = "textures";

    private static final String TEXT_TEXTURES_2 = "textures";

    private static final String TEXT_TEXTURES_3 = "textures";

    private static final String field6859 = "\"id\"\\s*:\\s*\"([0-9a-fA-F]{32})\"";

    private static final String field6860 = "\\{[^{}]*?\"name\"\\s*:\\s*\"textures\"[^{}]*?\"value\"\\s*:\\s*\"([^\"]+)\"(?:[^{}]*?\"signature\"\\s*:\\s*\"([^\"]+)\")?[^{}]*?\\}";

    private static void operation2467(MinecraftClient client0) {
        if (field6832 == null) {
            field6832 = new PlayerEntityModel(client0.getLoadedEntityModels().getModelPart(EntityModelLayers.PLAYER), false);
            field6833 = new PlayerEntityModel(client0.getLoadedEntityModels().getModelPart(client.mixins.EntityModelLayersAccessor.deluxe$getSlimPlayerLayer()), true);
        }
    }

    private static void operation2468(PlayerEntityModel player0) {
        float floatValue1 = field6846;
        player0.leftArm.pitch = floatValue1;
        player0.rightArm.pitch = -floatValue1;
        player0.leftLeg.pitch = -floatValue1;
        player0.rightLeg.pitch = floatValue1;
        player0.leftSleeve.pitch = floatValue1;
        player0.rightSleeve.pitch = -floatValue1;
        player0.leftPants.pitch = -floatValue1;
        player0.rightPants.pitch = floatValue1;
        player0.head.pitch = 0.0F;
        player0.hat.pitch = 0.0F;
    }

    public static SkinTextures operation2469(String text0, UUID value1) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        Supplier value3 = field6834.get(text0);
        if (value3 == null) {
            value3 = client2.getSkinProvider().supplySkinTextures(new GameProfile(value1, text0), false);
            field6834.put(text0, value3);
            operation2470(client2, text0);
        }
        return (SkinTextures) value3.get();
    }

    private static void operation2470(MinecraftClient client0_2, String text1) {
        if (text1.matches(field6855)) {
            if (field6835.putIfAbsent(text1, Boolean.TRUE) == null) {
                Thread value2 = new Thread(() -> {
                    try {
                        Matcher value2x = field6836.matcher(operation2473("https://api.mojang.com/users/profiles/minecraft/" + text1));
                        if (!value2x.find()) {
                            return;
                        }
                        Matcher value3_2 = field6837.matcher(operation2473("https://sessionserver.mojang.com/session/minecraft/profile/" + value2x.group(1) + "?unsigned=false"));
                        if (!value3_2.find()) {
                            return;
                        }
                        GameProfile value4 = new GameProfile(UUID.fromString(value2x.group(1).replaceFirst(field6857, field6858)), text1);
                        value4.properties().put(TEXT_TEXTURES, value3_2.group(2) != null ? new Property(TEXT_TEXTURES_2, value3_2.group(1), value3_2.group(2)) : new Property(TEXT_TEXTURES_3, value3_2.group(1)));
                        client0_2.execute(() -> field6834.put(text1, client0_2.getSkinProvider().supplySkinTextures(value4, false)));
                    } catch (Exception exception5) {
                    }
                }, "deluxe-skin-" + text1);
                value2.setDaemon(true);
                value2.start();
            }
        }
    }

    public static void operation2472(DrawContext drawContext0, ArrayList<Account> list1) {
        MinecraftClient client2_2 = MinecraftClient.getInstance();
        if (client2_2 != null) {
            try {
                operation2467(client2_2);
            } catch (RuntimeException exception7) {
                return;
            }
            SkinTextures value3_3 = operation2469(TEXT_JEB_, Account.operation4295(TEXT_JEB__2));
            RecoveredType94.operation3375(value3_3.body().texturePath().toString(), 0.0F, 0.0F, 2.0F, 2.0F, 0.0F, 1.0F, field6847, field6848, field6849, field6850, -1);
            if (!list1.isEmpty()) {
                value3_3 = operation2469(((Account) list1.get(Math.floorMod(field6838, list1.size()))).getField12935(), ((Account) list1.get(Math.floorMod(field6838++, list1.size()))).getField12936());
            }
            PlayerEntityModel player4 = value3_3.model() == PlayerSkinType.SLIM ? field6833 : field6832;
            operation2468(player4);
            try {
                drawContext0.addPlayerSkin(player4, value3_3.body().texturePath(), field6851, field6852, field6853, field6854, 0, 0, 24, 24);
            } catch (RuntimeException exception6) {
            }
        }
    }

    private static String operation2473(String text0_2) throws Exception {
        HttpResponse value1_3 = HTTP.send(HttpRequest.newBuilder(URI.create(text0_2)).header(TEXT_ACCEPT, field6856).GET().build(), BodyHandlers.ofInputStream());
        if (value1_3.statusCode() != 200) {
            return "";
        } else {
            String text3;
            try (InputStream value2_2 = (InputStream) value1_3.body()) {
                text3 = new String(value2_2.readAllBytes(), StandardCharsets.UTF_8);
            }
            return text3;
        }
    }

    public static void operation2475(DrawContext drawContext0_2, Account value1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
        MinecraftClient client6 = MinecraftClient.getInstance();
        if (client6 != null) {
            try {
                operation2467(client6);
            } catch (RuntimeException exception9) {
                return;
            }
            SkinTextures value7 = operation2469(value1_2.getField12935(), value1_2.getField12936());
            PlayerEntityModel player8 = value7.model() == PlayerSkinType.SLIM ? field6833 : field6832;
            operation2468(player8);
            drawContext0_2.addPlayerSkin(player8, value7.body().texturePath(), Math.round(floatValue5 / floatValue2), field6839, field6840, field6841, Math.round(floatValue3 / floatValue2) - Math.round(Math.round(floatValue5 / floatValue2) * field6842), Math.round(floatValue4 / floatValue2) - Math.round(Math.round(floatValue5 / floatValue2) * field6843), Math.round(floatValue3 / floatValue2) + Math.round(Math.round(floatValue5 / floatValue2) * field6844), Math.round(floatValue4 / floatValue2) + Math.round(Math.round(floatValue5 / floatValue2) * field6845));
        }
    }

    private RecoveredType250() {
    }
}
