package client.utils;

import client.events.RecoveredType290;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;

public final class RecoveredType340 implements MinecraftAccess {

    private static RecoveredType340 field9353;

    private static final String field9354 = "http://deluxegaymarket.fun/irc/irc.php";

    private static final String TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S = "dlx_7Qm2vX9pK4tR8wZ1nB6s";

    private static final Style field9355 = Style.EMPTY.withFont(new Font(Identifier.of(RecoveredType340.TEXT_DELUXE_2, RecoveredType340.TEXT_IRC))).withColor(RecoveredType340.field9404).withoutShadow();

    private static final DateTimeFormatter field9356 = DateTimeFormatter.ofPattern(RecoveredType340.field9405).withZone(ZoneId.systemDefault());

    private final HttpClient field9357;

    private Path field9358;

    private boolean field9359;

    private volatile boolean field9360;

    private long field9361;

    private HashMap<String, String> field9362;

    private final EventListener<RecoveredType290> field9363;

    private static final long field9364 = 5L;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_IRC_JSON = "irc.json";

    private static final String TEXT_ENABLED = "enabled";

    private static final String TEXT_LEAVE = "leave";

    private static final String TEXT_ENABLED_2 = "enabled";

    private static final String TEXT_SEND = "send";

    private static final String field9365 = "^([\\p{L}\\p{N}_.\\-]{1,24}),\\s*(.+)$";

    private static final String TEXT_TEXT = "text";

    private static final String TEXT_REPLYTO = "replyTo";

    private static final String TEXT_REPLYTONICK = "replyToNick";

    private static final String TEXT_ONLINE = "online";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_TEXT_2 = "text";

    private static final String TEXT_NICK = "nick";

    private static final String TEXT_REPLYTO_2 = "replyTo";

    private static final String TEXT_REPLYTO_3 = "replyTo";

    private static final String TEXT_REPLYTONICK_2 = "replyToNick";

    private static final String TEXT_REPLYTONICK_3 = "replyToNick";

    private static final String TEXT_ROLE = "role";

    private static final String TEXT_NICK_2 = "nick";

    private static final String field9366 = "—";

    private static final String TEXT_NICK_3 = "nick";

    private static final String TEXT_TIME = "time";

    private static final String field9367 = "\ue000";

    private static final int field9368 = 16763709;

    private static final int field9369 = 16777215;

    private static final String field9370 = " ";

    private static final int field9371 = 57600;

    private static final String TEXT_EMOJI = "emoji";

    private static final String field9372 = " ";

    private static final int field9373 = 57360;

    private static final String field9374 = " ";

    private static final String field9375 = " ";

    private static final String field9376 = "\ue014";

    private static final String field9377 = " → ";

    private static final int field9378 = 10134445;

    private static final String field9379 = " » ";

    private static final int field9380 = 16765788;

    private static final int field9381 = 16769902;

    private static final int field9382 = 15593459;

    private static final String field9383 = " ";

    private static final String field9384 = "\ue001";

    private static final int field9385 = 9279397;

    private static final String TEXT_IRC_MENTION = "irc_mention";

    private static final String field9386 = "\ue014";

    private static final String field9387 = " » ";

    private static final int field9388 = 16765788;

    private static final String TEXT_BETA = "BETA";

    private static final String TEXT_YOUTUBE = "YOUTUBE";

    private static final String TEXT_ADMIN = "ADMIN";

    private static final int field9389 = 11832575;

    private static final int field9390 = 16734826;

    private static final int field9391 = 16757575;

    private static final int field9392 = 13226457;

    private static final String TEXT_ACTION = "action";

    private static final String TEXT_NAME_2 = "name";

    private static final String TEXT_ROLE_2 = "role";

    private static final String TEXT_NICK_4 = "nick";

    private static final String field9393 = "http://deluxegaymarket.fun/irc/irc.php";

    private static final long field9394 = 6L;

    private static final String TEXT_CONTENT_TYPE = "Content-Type";

    private static final String field9395 = "application/json";

    private static final String TEXT_X_DELUXE_KEY = "X-Deluxe-Key";

    private static final String TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S_2 = "dlx_7Qm2vX9pK4tR8wZ1nB6s";

    private static final long field9396 = 2000L;

    private static final String TEXT_POLL = "poll";

    private static final String TEXT_MESSAGES = "messages";

    private static final String TEXT_MESSAGES_2 = "messages";

    private static final String TEXT_ONLINE_2 = "online";

    private static final String field9397 = "&cIRC сейчас недоступен, попробуй позже.";

    private static final String TEXT_ONLINE_3 = "online";

    private static final String TEXT_ONLINE_4 = "online";

    private static final String field9398 = ", ";

    private static final String TEXT_ROLE_3 = "role";

    private static final int field9399 = 57360;

    private static final String field9400 = " ";

    private static final String TEXT_NAME_3 = "name";

    private static final String field9401 = "&cIRC сейчас недоступен, попробуй позже.";

    private static final String field9402 = "ok";

    private static final String TEXT_MESSAGE = "message";

    private static final String TEXT_MESSAGE_2 = "message";

    private static final String field9403 = "Сообщение не отправлено.";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_IRC = "irc";

    private static final int field9404 = 16777215;

    private static final String field9405 = "HH:mm:ss";

    private void operation3129(JsonObject value1) {
        String text2 = value1.get(TEXT_NAME).getAsString();
        String text3 = value1.get(TEXT_TEXT_2).getAsString();
        String text4 = value1.get(TEXT_NICK).getAsString();
        String text5 = ProfileAPI.get().getModel().getName();
        String text6 = DELUXE_CLIENT.getSession().getUsername();
        String text7 = value1.has(TEXT_REPLYTO_2) ? value1.get(TEXT_REPLYTO_3).getAsString() : "";
        String text8 = value1.has(TEXT_REPLYTONICK_2) ? value1.get(TEXT_REPLYTONICK_3).getAsString() : "";
        RoleObject value9 = this.operation3139(value1.get(TEXT_ROLE).getAsString());
        boolean flag10 = text2.equalsIgnoreCase(text5) && text4.equalsIgnoreCase(text6);
        boolean flag11 = !flag10 && text7.equalsIgnoreCase(text5) && (text8.isEmpty() || text8.equalsIgnoreCase(text6));
        boolean flag12 = flag11 || !flag10 && text3.toLowerCase(Locale.ROOT).contains("@" + text5.toLowerCase(Locale.ROOT));
        if (!flag10) {
            this.field9362.put(text2.toLowerCase(Locale.ROOT), text4);
        }
        MutableText value13 = Text.literal(value9.toString()).setStyle(Style.EMPTY.withColor(this.operation3133(value9))).append(Text.literal("\nНик в игре: " + (value1.get(TEXT_NICK_2).getAsString().isEmpty() ? field9366 : value1.get(TEXT_NICK_3).getAsString())).formatted(Formatting.GRAY)).append(Text.literal("\nОтправлено: " + field9356.format(Instant.ofEpochSecond(value1.get(TEXT_TIME).getAsLong()))).formatted(Formatting.GRAY));
        SuggestCommand value14 = new SuggestCommand("@" + text2 + ", ");
        MutableText value15 = Text.empty();
        value15.append(Text.literal(field9367).setStyle(field9355.withColor(flag11 ? field9368 : RecoveredType293.field16524 & field9369)));
        value15.append(Text.literal(field9370));
        value15.append(Text.literal(String.valueOf((char) (field9371 + Math.floorMod(value1.get(TEXT_EMOJI).getAsInt(), 20)))).setStyle(field9355));
        value15.append(Text.literal(field9372));
        ShowText value16 = ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.ADMIN) ? new ShowText(value13) : null;
        value15.append(Text.literal(String.valueOf((char) (field9373 + value9.ordinal()))).setStyle(field9355.withHoverEvent(value16)));
        value15.append(Text.literal(field9374));
        value15.append(Text.literal(text2).setStyle(Style.EMPTY.withColor(this.operation3133(value9)).withHoverEvent(value16).withClickEvent(value14)));
        if (flag11) {
            value15.append(Text.literal(field9375)).append(Text.literal(field9376).setStyle(field9355.withHoverEvent(new ShowText(Text.literal(text2 + " ответил тебе")))));
        } else if (!text7.isEmpty()) {
            value15.append(Text.literal(field9377).formatted(Formatting.DARK_GRAY)).append(Text.literal(text7).setStyle(Style.EMPTY.withColor(field9378)));
        }
        value15.append(Text.literal(field9379).formatted(Formatting.DARK_GRAY));
        value15.append(Text.literal(text3).setStyle(Style.EMPTY.withColor(flag11 ? field9380 : (flag12 ? field9381 : field9382))));
        value15.append(Text.literal(field9383));
        value15.append(Text.literal(field9384).setStyle(field9355.withColor(field9385).withHoverEvent(new ShowText(Text.literal("Ответить " + text2))).withClickEvent(value14)));
        ChatUtils.operation2028(value15);
        if (flag12) {
            RecoveredType60.operation1334(TEXT_IRC_MENTION);
            if (flag11) {
                DELUXE_CLIENT.inGameHud.setOverlayMessage(Text.empty().append(Text.literal(field9386).setStyle(field9355)).append(Text.literal(" " + text2).setStyle(Style.EMPTY.withColor(this.operation3133(value9)))).append(Text.literal(field9387).formatted(Formatting.DARK_GRAY)).append(Text.literal(text3.length() > 60 ? text3.substring(0, 60) + "…" : text3).setStyle(Style.EMPTY.withColor(field9388))), false);
            }
        }
    }

    private int operation3133(RoleObject value1_2) {
        String text2_2 = value1_2.name();
        return switch(text2_2) {
            case TEXT_BETA ->
                field9389;
            case TEXT_YOUTUBE ->
                field9390;
            case TEXT_ADMIN ->
                field9391;
            default ->
                field9392;
        };
    }

    private JsonObject operation3135(String text1) {
        JsonObject value2 = new JsonObject();
        value2.addProperty(TEXT_ACTION, text1);
        value2.addProperty(TEXT_NAME_2, ProfileAPI.get().getModel().getName());
        value2.addProperty(TEXT_ROLE_2, ProfileAPI.get().getModel().getRole().name());
        value2.addProperty(TEXT_NICK_4, DELUXE_CLIENT.getSession().getUsername());
        return value2;
    }

    private CompletableFuture<JsonObject> operation3136(JsonObject value1_3) {
        return this.field9357.sendAsync(HttpRequest.newBuilder(URI.create(field9393)).timeout(Duration.ofSeconds(field9394)).header(TEXT_CONTENT_TYPE, field9395).header(TEXT_X_DELUXE_KEY, TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S_2).POST(BodyPublishers.ofString(value1_3.toString(), StandardCharsets.UTF_8)).build(), BodyHandlers.ofString(StandardCharsets.UTF_8)).thenApply(value0 -> value0.statusCode() == 200 ? JsonParser.parseString(value0.body()).getAsJsonObject() : null).exceptionally(value0_2 -> null);
    }

    public void operation3137() {
        this.operation3136(this.operation3135(TEXT_ONLINE)).thenAccept(value1_4 -> {
            if (value1_4 != null && value1_4.has(TEXT_ONLINE_2)) {
                MutableText value2_2 = Text.literal("В IRC сейчас " + value1_4.getAsJsonArray(TEXT_ONLINE_3).size() + ": ");
                boolean flag3 = true;
                for (JsonElement value5 : value1_4.getAsJsonArray(TEXT_ONLINE_4)) {
                    if (!flag3) {
                        value2_2.append(Text.literal(field9398).formatted(Formatting.DARK_GRAY));
                    }
                    flag3 = false;
                    RoleObject value6 = this.operation3139(value5.getAsJsonObject().get(TEXT_ROLE_3).getAsString());
                    value2_2.append(Text.literal(String.valueOf((char) (field9399 + value6.ordinal()))).setStyle(field9355)).append(field9400);
                    value2_2.append(Text.literal(value5.getAsJsonObject().get(TEXT_NAME_3).getAsString()).setStyle(Style.EMPTY.withColor(this.operation3133(value6))));
                }
                ChatUtils.operation2024(value2_2);
            } else {
                ChatUtils.operation2021(field9397);
            }
        });
    }

    private RecoveredType340() {
        this.field9357 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(field9364)).build();
        this.field9362 = new HashMap<>();
        this.field9363 = value1_5 -> {
            if (this.field9359 && !this.field9360 && System.currentTimeMillis() - this.field9361 >= field9396) {
                this.field9360 = true;
                this.field9361 = System.currentTimeMillis();
                this.operation3136(this.operation3135(TEXT_POLL)).whenComplete((value1x, value2x) -> {
                    this.field9360 = false;
                    if (value1x != null && value1x.has(TEXT_MESSAGES)) {
                        for (JsonElement value4 : value1x.getAsJsonArray(TEXT_MESSAGES_2)) {
                            DELUXE_CLIENT.execute(() -> this.operation3129(value4.getAsJsonObject()));
                        }
                    }
                });
            }
        };
        this.field9358 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_IRC_JSON);
        try {
            if (Files.exists(this.field9358)) {
                this.field9359 = JsonParser.parseString(Files.readString(this.field9358, StandardCharsets.UTF_8)).getAsJsonObject().get(TEXT_ENABLED).getAsBoolean();
            }
        } catch (Exception exception2) {
        }
    }

    private RoleObject operation3139(String text1_2) {
        try {
            return RoleObject.valueOf(text1_2);
        } catch (Exception exception3) {
            return RoleObject.DEFAULT;
        }
    }

    @Generated
    public boolean isField9359() {
        return this.field9359;
    }

    public void operation3141(String text1_3) {
        if (!text1_3.isBlank()) {
            JsonObject value2_3 = this.operation3135(TEXT_SEND);
            Matcher value3 = Pattern.compile(field9365).matcher(text1_3);
            boolean flag4 = value3.matches() && this.field9362.containsKey(value3.group(1).toLowerCase(Locale.ROOT));
            value2_3.addProperty(TEXT_TEXT, flag4 ? value3.group(2) : text1_3);
            if (flag4) {
                value2_3.addProperty(TEXT_REPLYTO, value3.group(1));
                value2_3.addProperty(TEXT_REPLYTONICK, this.field9362.get(value3.group(1).toLowerCase(Locale.ROOT)));
            }
            this.operation3136(value2_3).thenAccept(value1x_2 -> {
                if (value1x_2 == null) {
                    ChatUtils.operation2021(field9401);
                } else if (!value1x_2.get(field9402).getAsBoolean()) {
                    ChatUtils.operation2021("&c" + (value1x_2.has(TEXT_MESSAGE) ? value1x_2.get(TEXT_MESSAGE_2).getAsString() : field9403));
                } else {
                    this.field9361 = 0L;
                }
            });
        }
    }

    public static RecoveredType340 getInstance() {
        if (field9353 == null) {
            field9353 = new RecoveredType340();
        }
        return field9353;
    }

    public void operation3143(boolean flag1) {
        this.field9359 = flag1;
        this.field9361 = 0L;
        if (!flag1) {
            this.operation3136(this.operation3135(TEXT_LEAVE));
        }
        try {
            Files.createDirectories(this.field9358.getParent());
            JsonObject value2_4 = new JsonObject();
            value2_4.addProperty(TEXT_ENABLED_2, flag1);
            Files.writeString(this.field9358, value2_4.toString(), StandardCharsets.UTF_8);
        } catch (Exception exception3_2) {
        }
    }
}
