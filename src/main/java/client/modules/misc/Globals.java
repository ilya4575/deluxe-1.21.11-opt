package client.modules.misc;

import client.events.ClientTickEvent;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.KeybindSetting;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import client.utils.RecoveredType191;
import client.utils.RecoveredType271;
import client.utils.RecoveredType283;
import client.utils.RecoveredType32;
import client.utils.RecoveredType331;
import client.utils.RecoveredType34;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.server.integrated.IntegratedServer;

@ModuleInfo(name = "Globals", description = "Синхронизирует косметику с игроками, у которых тоже включён Globals.", category = Category.MISC)
public final class Globals extends Module {

    private static Globals field12870;

    private static final String field12871 = "http://deluxegaymarket.fun/cosmetics/sync.php";

    private static final String TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S = "dlx_7Qm2vX9pK4tR8wZ1nB6s";

    public BooleanSetting field12872;

    public RecoveredType311 field12873;

    public KeybindSetting field12874;

    private final HttpClient field12875;

    private final ExecutorService field12876;

    private final AtomicBoolean field12877;

    private volatile String field12878;

    private volatile Globals.NestedType553 field12879;

    private static final Pattern field12880 = Pattern.compile(Globals.field12911);

    private static final Pattern field12881 = Pattern.compile(Globals.field12912);

    private String field12882;

    private String field12883;

    private String field12884;

    private String field12885;

    private String field12886;

    private long field12887;

    private boolean field12888;

    public final EventListener<ClientTickEvent> field12889;

    private static final long field12890 = 5L;

    private static final String field12891 = "Синхронизация моделей";

    private static final String field12892 = "Игроки с включённым Globals видят твою косметику, а ты их.";

    private static final String field12893 = "С кем";

    private static final String field12894 = "Только друзья - обмен косметикой только с друзьями из .friend, Все с Globals - с любым игроком, у кого включён Globals.";

    private static final String field12895 = "Только друзья";

    private static final String field12896 = "Только друзья";

    private static final String field12897 = "Все с Globals";

    private static final String field12898 = "Меню косметики";

    private static final String field12899 = "Открывает меню косметики прямо в игре.";

    private static final long field12900 = 12000L;

    private static final String field12901 = "Только друзья";

    private static final String TEXT_ACTION = "action";

    private static final String TEXT_LEAVE = "leave";

    private static final String TEXT_NICK = "nick";

    private static final String TEXT_SESSION = "session";

    private static final String field12902 = "http://deluxegaymarket.fun/cosmetics/sync.php";

    private static final long field12903 = 6L;

    private static final String TEXT_CONTENT_TYPE = "Content-Type";

    private static final String field12904 = "application/json";

    private static final String TEXT_X_DELUXE_KEY = "X-Deluxe-Key";

    private static final String TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S_2 = "dlx_7Qm2vX9pK4tR8wZ1nB6s";

    private static final long field12905 = 1000L;

    private static final String TEXT_ACTION_2 = "action";

    private static final String TEXT_BEAT = "beat";

    private static final String TEXT_NICK_2 = "nick";

    private static final String TEXT_SESSION_2 = "session";

    private static final String TEXT_HOST = "host";

    private static final String field12906 = "ip";

    private static final String TEXT_SELECTIONS = "selections";

    private static final String TEXT_FRIENDS = "friends";

    private static final String TEXT_AUDIENCE = "audience";

    private static final String field12907 = "Все с Globals";

    private static final String TEXT_ALL = "all";

    private static final String TEXT_FRIENDS_2 = "friends";

    private static final String TEXT_NEARBY = "nearby";

    private static final long field12908 = 3000L;

    private static final long field12909 = 1000L;

    private static final String TEXT_PLAYERS = "players";

    private static final long field12910 = 1500L;

    private static final String TEXT_DELUXE_GLOBALS_SYNC = "deluxe-globals-sync";

    private static final String field12911 = ":25565$";

    private static final String field12912 = "\\.$";

    private Globals() {
        this.field12875 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(field12890)).build();
        this.field12876 = Executors.newSingleThreadExecutor(value0 -> {
            Thread value1_3 = new Thread(value0, TEXT_DELUXE_GLOBALS_SYNC);
            value1_3.setDaemon(true);
            return value1_3;
        });
        this.field12877 = new AtomicBoolean();
        this.field12889 = value1 -> {
            if (value1.operation1701()) {
                boolean flag2 = this.field12874.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (flag2 && !this.field12888 && DELUXE_CLIENT.currentScreen == null && DELUXE_CLIENT.player != null) {
                    DELUXE_CLIENT.setScreen(new RecoveredType331());
                }
                this.field12888 = flag2;
                ServerInfo value3 = DELUXE_CLIENT.getCurrentServerEntry();
                IntegratedServer value4 = DELUXE_CLIENT.getServer();
                boolean flag5 = value4 != null && value4.isRemote();
                boolean flag6 = this.field12872.isValueRestored1601() && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.getNetworkHandler() != null && (value3 != null || flag5);
                InetSocketAddress value7 = flag6 && DELUXE_CLIENT.getNetworkHandler().getConnection().getAddress() instanceof InetSocketAddress value8 && value8.getAddress() != null ? value8 : null;
                String text18 = flag6 ? DELUXE_CLIENT.player.getGameProfile().name().toLowerCase(Locale.ROOT) : null;
                if (flag6 && value3 != null && !value3.address.equals(this.field12884)) {
                    this.field12884 = value3.address;
                    this.field12885 = field12881.matcher(field12880.matcher(value3.address.trim().toLowerCase(Locale.ROOT)).replaceFirst("")).replaceFirst("");
                }
                String text19 = !flag6 ? null : (flag5 ? "lan:" + value4.getServerPort() : (value7 == null || !value7.getAddress().isLoopbackAddress() && !value7.getAddress().isSiteLocalAddress() ? this.field12885 : "lan:" + value7.getPort()));
                if (!Objects.equals(text18, this.field12882) || !Objects.equals(text19, this.field12883)) {
                    this.operation4273();
                    if (text18 == null) {
                        return;
                    }
                    this.field12882 = text18;
                    this.field12883 = text19;
                    this.field12878 = UUID.randomUUID().toString();
                }
                if (text18 != null && System.currentTimeMillis() - this.field12887 >= field12905) {
                    JsonObject value10 = new JsonObject();
                    value10.addProperty(TEXT_ACTION_2, TEXT_BEAT);
                    value10.addProperty(TEXT_NICK_2, text18);
                    value10.addProperty(TEXT_SESSION_2, this.field12878);
                    value10.addProperty(TEXT_HOST, text19);
                    value10.addProperty(field12906, value7 != null ? value7.getAddress().getHostAddress() + ":" + value7.getPort() : "");
                    JsonObject value11 = new JsonObject();
                    for (RecoveredType34 value15 : RecoveredType34.values()) {
                        RecoveredType271 value16 = RecoveredType32.operation953(value15);
                        value11.addProperty(value15.name().toLowerCase(Locale.ROOT), value16 == null ? -1 : value16.field16361());
                    }
                    value10.add(TEXT_SELECTIONS, value11);
                    JsonArray value20 = new JsonArray();
                    for (String text23 : RecoveredType191.operation2037()) {
                        value20.add(text23.toLowerCase(Locale.ROOT));
                    }
                    value10.add(TEXT_FRIENDS, value20);
                    value10.addProperty(TEXT_AUDIENCE, this.field12873.operation5067(field12907) ? TEXT_ALL : TEXT_FRIENDS_2);
                    LinkedHashSet set22 = new LinkedHashSet();
                    for (AbstractClientPlayerEntity player26 : DELUXE_CLIENT.world.getPlayers()) {
                        if (player26 != DELUXE_CLIENT.player) {
                            set22.add(player26.getGameProfile().name().toLowerCase(Locale.ROOT));
                        }
                    }
                    TreeSet set25 = new TreeSet();
                    for (PlayerListEntry list29 : DELUXE_CLIENT.getNetworkHandler().getPlayerList()) {
                        set25.add(list29.getProfile().name().toLowerCase(Locale.ROOT));
                    }
                    set25.remove(text18);
                    set22.addAll(set25);
                    JsonArray value28 = new JsonArray();
                    for (String text17 : (Iterable<String>) (Iterable<?>) (set22)) {
                        if (value28.size() >= 300) {
                            break;
                        }
                        value28.add(text17);
                    }
                    value10.add(TEXT_NEARBY, value28);
                    String text31 = value10.toString();
                    if (System.currentTimeMillis() - this.field12887 >= (text31.equals(this.field12886) ? field12908 : field12909)) {
                        if (this.field12877.compareAndSet(false, true)) {
                            this.field12887 = System.currentTimeMillis();
                            this.field12886 = text31;
                            String text32 = this.field12878;
                            this.field12876.execute(() -> {
                                try {
                                    JsonObject value3x = JsonParser.parseString(this.operation4272(text31)).getAsJsonObject().getAsJsonObject(TEXT_PLAYERS);
                                    HashMap map4x = new HashMap();
                                    for (Entry entry6x : value3x.entrySet()) {
                                        EnumMap map7x = new EnumMap<>(RecoveredType34.class);
                                        for (RecoveredType34 value11x : RecoveredType34.values()) {
                                            JsonElement value12 = ((JsonElement) entry6x.getValue()).getAsJsonObject().get(value11x.name().toLowerCase(Locale.ROOT));
                                            if (value12 != null && value12.isJsonPrimitive()) {
                                                map7x.put(value11x, value12.getAsInt());
                                            }
                                        }
                                        map4x.put((String) entry6x.getKey(), map7x);
                                    }
                                    this.field12879 = new Globals.NestedType553(text32, map4x, System.currentTimeMillis());
                                } catch (Exception exception16x) {
                                } finally {
                                    this.field12877.set(false);
                                }
                            });
                        }
                    }
                }
            }
        };
        this.field12872 = this.addSetting(new BooleanSetting(field12891, field12892, true));
        this.field12873 = this.addSetting(new RecoveredType311(field12893, field12894, field12895, field12896, field12897));
        this.field12873.operation3277(() -> this.field12872.isValueRestored1601());
        this.field12874 = this.addSetting(new KeybindSetting(field12898, field12899));
        ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping) value1_2 -> {
            Future value2_2 = this.operation4273();
            if (value2_2 != null) {
                try {
                    value2_2.get(field12910, TimeUnit.MILLISECONDS);
                } catch (Exception exception4) {
                }
            }
        });
    }

    public RecoveredType271 operation4264(String text1, RecoveredType34 value2) {
        Globals.NestedType553 value3_2 = this.field12879;
        if (value3_2 == null || text1 == null || !value3_2.sessionId().equals(this.field12878) || System.currentTimeMillis() - value3_2.receivedAtMs() > field12900) {
            return null;
        } else if (this.field12873.operation5067(field12901) && !RecoveredType191.operation2041(text1)) {
            return null;
        } else {
            EnumMap<RecoveredType34, Integer> map4 = value3_2.selectionsByNick().get(text1.toLowerCase(Locale.ROOT));
            RecoveredType271 value5 = map4 == null ? null : RecoveredType283.operation2704(map4.getOrDefault(value2, -1));
            return value5 != null && value5.category() == value2 ? value5 : null;
        }
    }

    public static Globals getInstance() {
        if (field12870 == null) {
            field12870 = new Globals();
        }
        return field12870;
    }

    public boolean operation4270() {
        return this.field12879 != null;
    }

    private String operation4272(String text1_2) throws InterruptedException, IOException {
        HttpResponse value2_3 = this.field12875.send(HttpRequest.newBuilder(URI.create(field12902)).timeout(Duration.ofSeconds(field12903)).header(TEXT_CONTENT_TYPE, field12904).header(TEXT_X_DELUXE_KEY, TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S_2).POST(BodyPublishers.ofString(text1_2, StandardCharsets.UTF_8)).build(), BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (value2_3.statusCode() != 200) {
            throw new IOException("sync HTTP " + value2_3.statusCode());
        } else {
            return (String) value2_3.body();
        }
    }

    private Future<?> operation4273() {
        String text1_3 = this.field12878;
        String text2 = this.field12882;
        this.field12878 = null;
        this.field12882 = null;
        this.field12883 = null;
        this.field12879 = null;
        this.field12886 = null;
        this.field12887 = 0L;
        if (text1_3 == null) {
            return null;
        } else {
            JsonObject value3_3 = new JsonObject();
            value3_3.addProperty(TEXT_ACTION, TEXT_LEAVE);
            value3_3.addProperty(TEXT_NICK, text2);
            value3_3.addProperty(TEXT_SESSION, text1_3);
            return this.field12876.submit(() -> {
                try {
                    this.operation4272(value3_3.toString());
                } catch (Exception exception3x) {
                }
            });
        }
    }

    @Override
    protected void onDisable() {
        this.operation4273();
    }

    private record NestedType553(String sessionId, HashMap<String, EnumMap<RecoveredType34, Integer>> selectionsByNick, long receivedAtMs) {
    }
}
