package client.modules.misc;

import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.KeybindSetting;
import client.utils.EventListener;
import client.utils.ChatUtils;
import client.utils.RecoveredType243;
import client.utils.RecoveredType267;
import client.utils.RecoveredType282;
import client.utils.RecoveredType292;
import client.utils.RecoveredType305;
import client.utils.RecoveredType44;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType95;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;

@ModuleInfo(name = "Party", description = "Пати с друзьями: видно участников на любом расстоянии и общие метки. Управление через .party", category = Category.MISC)
public final class Party extends Module {

    private static Party field15795;

    public KeybindSetting field15796;

    public KeybindSetting field15797;

    private final HttpClient field15798;

    private final ExecutorService field15799;

    private final String field15800;

    private final AtomicBoolean field15801;

    private final HashMap<String, Vec3d> field15802;

    private final HashSet<String> field15803;

    private volatile Party.NestedType581 field15804;

    private String field15805;

    private long field15806;

    private long field15807;

    private boolean field15808;

    private boolean field15809;

    private final EventListener<RecoveredType290> field15810;

    private final EventListener<RecoveredType202> field15811;

    private static final long field15812 = 5L;

    private static final String field15813 = "Метка";

    private static final String field15814 = "Ставит метку туда, куда смотришь. Видят все в пати.";

    private static final String field15815 = "Метка на игрока";

    private static final String field15816 = "Отмечает игрока, на которого смотришь. Видят все в пати.";

    private static final String TEXT_CREATE = "create";

    private static final String TEXT_JOIN = "join";

    private static final String TEXT_CODE = "code";

    private static final String field15817 = "Ты не в пати.";

    private static final String TEXT_LEAVE = "leave";

    private static final String TEXT_LOCK = "lock";

    private static final String TEXT_LOCKED = "locked";

    private static final String TEXT_KICK = "kick";

    private static final String TEXT_TARGET = "target";

    private static final String field15818 = "Ты не в пати. &7.party create&r или &7.party join <код>";

    private static final String field15819 = "&r, ";

    private static final String field15820 = "&e";

    private static final String field15821 = "&7";

    private static final String field15822 = "&c(закрыто)";

    private static final String field15823 = "&a(открыто)";

    private static final String field15824 = "ok";

    private static final String TEXT_ERROR = "error";

    private static final String TEXT_NOT_MEMBER = "not_member";

    private static final String TEXT_NOT_FOUND = "not_found";

    private static final String TEXT_NOT_FOUND_2 = "not_found";

    private static final double field15825 = 256.0;

    private static final String field15826 = "Метка";

    private static final String field15827 = "Слишком далеко";

    private static final double field15828 = 0.5;

    private static final String TEXT_POINT = "point";

    private static final double field15829 = 4.0;

    private static final double field15830 = -1.0;

    private static final String field15831 = "Метка";

    private static final String field15832 = "Наведись на игрока";

    private static final String TEXT_PLAYER = "player";

    private static final String TEXT_MARK = "mark";

    private static final String TEXT_TYPE = "type";

    private static final String TEXT_TARGET_2 = "target";

    private static final String field15833 = "x";

    private static final String field15834 = "y";

    private static final String field15835 = "z";

    private static final String TEXT_MEMBERS = "members";

    private static final String TEXT_NICK = "nick";

    private static final String TEXT_HOST = "host";

    private static final String TEXT_DIM = "dim";

    private static final String field15836 = "x";

    private static final String field15837 = "y";

    private static final String field15838 = "z";

    private static final String field15839 = "hp";

    private static final String TEXT_MARKS = "marks";

    private static final String field15840 = "id";

    private static final String field15841 = "by";

    private static final String TEXT_TYPE_2 = "type";

    private static final String TEXT_TARGET_3 = "target";

    private static final String TEXT_HOST_2 = "host";

    private static final String TEXT_DIM_2 = "dim";

    private static final String field15842 = "x";

    private static final String field15843 = "y";

    private static final String field15844 = "z";

    private static final String TEXT_CODE_2 = "code";

    private static final String TEXT_OWNER = "owner";

    private static final String TEXT_LOCKED_2 = "locked";

    private static final String TEXT_PLAYER_2 = "player";

    private static final String field15845 = "поставил метку";

    private static final String field15846 = "Ты не в пати. &7.party create&r или &7.party join <код>";

    private static final String field15847 = "%.0fм";

    private static final float field15848 = 6.0F;

    private static final float field15849 = 6.0F;

    private static final float field15850 = 6.0F;

    private static final float field15851 = 4.0F;

    private static final float field15852 = 3.0F;

    private static final float field15853 = 3.0F;

    private static final float field15854 = 4.0F;

    private static final float field15855 = 6.5F;

    private static final double field15856 = 0.6;

    private static final double field15857 = 1.1;

    private static final double field15858 = 200.0;

    private static final float field15859 = 13.0F;

    private static final float field15860 = 4.5F;

    private static final float field15861 = 6.5F;

    private static final float field15862 = 3.5F;

    private static final float field15863 = 4.0F;

    private static final float field15864 = 6.0F;

    private static final float field15865 = 4.0F;

    private static final float field15866 = 3.0F;

    private static final float field15867 = 6.0F;

    private static final float field15868 = 4.0F;

    private static final float field15869 = 3.0F;

    private static final float field15870 = 3.0F;

    private static final float field15871 = 6.0F;

    private static final String TEXT_ACTION = "action";

    private static final String TEXT_NICK_2 = "nick";

    private static final String TEXT_SESSION = "session";

    private static final String TEXT_CODE_3 = "code";

    private static final String TEXT_HOST_3 = "host";

    private static final String TEXT_DIM_3 = "dim";

    private static final String field15872 = ":25565$";

    private static final String field15873 = "\\.$";

    private static final String field15874 = "http://deluxegaymarket.fun/party/party.php";

    private static final long field15875 = 6L;

    private static final String TEXT_CONTENT_TYPE = "Content-Type";

    private static final String field15876 = "application/json";

    private static final String TEXT_X_DELUXE_KEY = "X-Deluxe-Key";

    private static final String TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S = "dlx_7Qm2vX9pK4tR8wZ1nB6s";

    private static final String TEXT_NOT_FOUND_3 = "not_found";

    private static final String TEXT_LOCKED_3 = "locked";

    private static final String TEXT_FULL = "full";

    private static final String TEXT_NOT_OWNER = "not_owner";

    private static final String TEXT_NOT_MEMBER_2 = "not_member";

    private static final String field15877 = "пати с таким кодом нет";

    private static final String field15878 = "пати закрыто";

    private static final String field15879 = "пати заполнено";

    private static final String field15880 = "это может только создатель пати";

    private static final String field15881 = "ты не в этом пати";

    private static final String field15882 = "&cПати: сервер недоступен";

    private static final String field15883 = "ok";

    private static final String TEXT_ERROR_2 = "error";

    private static final float field15884 = 1000.0F;

    private static final float field15885 = 8.0F;

    private static final double field15886 = 2.3;

    private static final float field15887 = -1.0F;

    private static final String TEXT_PLAYER_3 = "player";

    private static final double field15888 = 2.9;

    private static final int field15889 = -43691;

    private static final float field15890 = 0.3F;

    private static final float field15891 = 0.008F;

    private static final String field15892 = "Метка";

    private static final float field15893 = -1.0F;

    private static final String field15894 = "Метка";

    private static final String TEXT_PLAYER_4 = "player";

    private static final String field15895 = "Метка поставлена";

    private static final long field15896 = 500L;

    private static final String TEXT_BEAT = "beat";

    private static final String field15897 = "x";

    private static final String field15898 = "y";

    private static final String field15899 = "z";

    private static final String field15900 = "hp";

    private static final String field15901 = "Пати &cзакрыто&r, новые игроки не зайдут.";

    private static final String field15902 = "Пати &aоткрыто&r для входа.";

    private static final String field15903 = "Ты вышел из пати.";

    private static final String TEXT_OWNER_2 = "owner";

    private static final String TEXT_DELUXE_PARTY = "deluxe-party";

    private String operation4617() {
        IntegratedServer value1_8 = DELUXE_CLIENT.getServer();
        if (value1_8 != null) {
            return "lan:" + (value1_8.isRemote() ? value1_8.getServerPort() : 0);
        } else if (DELUXE_CLIENT.getNetworkHandler() == null || !(DELUXE_CLIENT.getNetworkHandler().getConnection().getAddress() instanceof InetSocketAddress value2_11 && value2_11.getAddress() != null && (value2_11.getAddress().isLoopbackAddress() || value2_11.getAddress().isSiteLocalAddress()))) {
            ServerInfo value4 = DELUXE_CLIENT.getCurrentServerEntry();
            return value4 == null ? "" : value4.address.trim().toLowerCase(Locale.ROOT).replaceFirst(field15872, "").replaceFirst(field15873, "");
        } else {
            return "lan:" + value2_11.getPort();
        }
    }

    public void operation4618(String text1) {
        if (DELUXE_CLIENT.player != null) {
            if (!this.isEnabled()) {
                this.setEnabledWithCallbacks(true);
            }
            if (this.field15805 != null) {
                this.operation4651();
            }
            JsonObject value2_2 = this.operation4628(TEXT_JOIN);
            value2_2.addProperty(TEXT_CODE, text1.toUpperCase(Locale.ROOT));
            this.operation4629(value2_2, value1x -> {
                this.operation4660(value1x);
                ChatUtils.operation2021("Ты в пати &a" + this.field15805 + "&r, владелец: &7" + value1x.get(TEXT_OWNER_2).getAsString());
            });
        }
    }

    private void operation4619(RecoveredType202 value1, Vec3d position2, String text3, String text4, int intValue5, float floatValue6) {
        Vec3d position7 = RecoveredType305.operation2806(position2, value1.getField5233(), value1.getField5234());
        if (position7 != null) {
            float floatValue8 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
            float floatValue9 = (float) position7.x * floatValue8;
            float floatValue10 = (float) position7.y * floatValue8;
            float floatValue11 = (float) DELUXE_CLIENT.player.getEntityPos().distanceTo(position2);
            String text12 = String.format(Locale.US, field15847, floatValue11);
            float floatValue13 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text3, field15848);
            float floatValue14 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text4, field15849);
            float floatValue15 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text12, field15850);
            float floatValue16 = field15851 + floatValue13 + field15852 + floatValue14 + field15853 + floatValue15 + field15854;
            float floatValue17 = Math.round((floatValue9 - floatValue16 / 2.0F) * 2.0F) / 2.0F;
            float floatValue18 = Math.round((floatValue10 - field15855) * 2.0F) / 2.0F;
            RecoveredType44.operation1129(floatValue9, floatValue10, floatValue6 > 0.0F ? floatValue6 : (float) Math.max(field15856, field15857 - floatValue11 / field15858));
            RecoveredType243.operation2437(floatValue17, floatValue18, floatValue16, field15859, 1.0F, field15860, RecoveredType292.NestedType603.LOW);
            float floatValue19 = floatValue18 + field15861 - field15862;
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text3, floatValue17 + field15863, floatValue19, field15864, intValue5);
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text4, floatValue17 + field15865 + floatValue13 + field15866, floatValue19, field15867, RecoveredType243.operation2429(1.0F));
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text12, floatValue17 + field15868 + floatValue13 + field15869 + floatValue14 + field15870, floatValue19, field15871, RecoveredType243.operation2429(1.0F));
            RecoveredType44.operation1134();
        }
    }

    private void operation4620() {
        if (this.operation4632()) {
            AbstractClientPlayerEntity player1 = null;
            double doubleValue2 = field15829;
            Vec3d position4 = DELUXE_CLIENT.player.getEyePos();
            Vec3d position5 = DELUXE_CLIENT.player.getRotationVec(1.0F);
            for (AbstractClientPlayerEntity player7 : DELUXE_CLIENT.world.getPlayers()) {
                if (player7 != DELUXE_CLIENT.player) {
                    Vec3d position8 = player7.getBoundingBox().getCenter().subtract(position4);
                    double doubleValue9 = Math.toDegrees(Math.acos(Math.max(field15830, Math.min(1.0, position8.normalize().dotProduct(position5)))));
                    if (doubleValue9 < doubleValue2) {
                        doubleValue2 = doubleValue9;
                        player1 = player7;
                    }
                }
            }
            if (player1 == null) {
                RecoveredType282.operation4872(this.category.getIcon(), field15831, field15832, true);
            } else {
                this.operation4643(TEXT_PLAYER, player1.getGameProfile().name(), player1.getEntityPos());
            }
        }
    }

    private String operation4622() {
        return DELUXE_CLIENT.world == null ? "" : DELUXE_CLIENT.world.getRegistryKey().getValue().getPath();
    }

    @Override
    protected void onDisable() {
        if (this.field15805 != null) {
            this.operation4651();
        }
    }

    private void operation4625() {
        this.field15805 = null;
        this.field15804 = null;
        this.field15802.clear();
        this.field15803.clear();
    }

    private void operation4627() {
        if (this.operation4632()) {
            HitResult value1_9 = DELUXE_CLIENT.player.raycast(field15825, 1.0F, false);
            if (value1_9 instanceof BlockHitResult value2_12 && value1_9.getType() == Type.BLOCK) {
                Vec3d position3_2 = value2_12.getBlockPos().toCenterPos().add(0.0, field15828, 0.0);
                this.operation4643(TEXT_POINT, "", position3_2);
            } else {
                RecoveredType282.operation4872(this.category.getIcon(), field15826, field15827, true);
            }
        }
    }

    private JsonObject operation4628(String text1_2) {
        JsonObject value2_3 = new JsonObject();
        value2_3.addProperty(TEXT_ACTION, text1_2);
        value2_3.addProperty(TEXT_NICK_2, DELUXE_CLIENT.player == null ? "" : DELUXE_CLIENT.player.getGameProfile().name());
        value2_3.addProperty(TEXT_SESSION, this.field15800);
        return value2_3;
    }

    private void operation4629(JsonObject value1_2, Consumer<JsonObject> value2) {
        this.field15799.execute(() -> {
            try {
                JsonObject value3 = this.operation4644(value1_2);
                DELUXE_CLIENT.execute(() -> {
                    if (value3.get(field15883).getAsBoolean()) {
                        value2.accept(value3);
                    } else {
                        ChatUtils.operation2021("&cПати: " + this.operation4659(value3.get(TEXT_ERROR_2).getAsString()));
                    }
                });
            } catch (Exception exception4) {
                DELUXE_CLIENT.execute(() -> ChatUtils.operation2021(field15882));
            }
        });
    }

    private void operation4631(JsonObject value1_3) {
        if (this.field15805 != null) {
            if (value1_3.get(field15824).getAsBoolean()) {
                this.operation4660(value1_3);
            } else {
                String text2_2 = value1_3.get(TEXT_ERROR).getAsString();
                if (text2_2.equals(TEXT_NOT_MEMBER) || text2_2.equals(TEXT_NOT_FOUND)) {
                    String text3_2 = this.field15805;
                    this.operation4625();
                    ChatUtils.operation2021(text2_2.equals(TEXT_NOT_FOUND_2) ? "Пати &7" + text3_2 + "&r распущено." : "Тебя больше нет в пати &7" + text3_2 + "&r.");
                }
            }
        }
    }

    private boolean operation4632() {
        if (this.field15805 != null) {
            return true;
        } else {
            ChatUtils.operation2021(field15846);
            return false;
        }
    }

    public void operation4635(boolean flag1) {
        if (this.operation4632()) {
            JsonObject value2_4 = this.operation4658(TEXT_LOCK);
            value2_4.addProperty(TEXT_LOCKED, flag1);
            this.operation4629(value2_4, value2x -> {
                this.operation4660(value2x);
                ChatUtils.operation2021(flag1 ? field15901 : field15902);
            });
        }
    }

    private AbstractClientPlayerEntity operation4636(String text1_3) {
        for (AbstractClientPlayerEntity player3 : DELUXE_CLIENT.world.getPlayers()) {
            if (player3.getGameProfile().name().equalsIgnoreCase(text1_3)) {
                return player3;
            }
        }
        return null;
    }

    public boolean operation4637(String text1_4) {
        Party.NestedType581 value2_5 = this.field15804;
        if (value2_5 != null && text1_4 != null) {
            for (Party.NestedType580 value4_2 : value2_5.members()) {
                if (value4_2.nick().equalsIgnoreCase(text1_4)) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    public static Party getInstance() {
        if (field15795 == null) {
            field15795 = new Party();
        }
        return field15795;
    }

    public void operation4642() {
        Party.NestedType581 value1_10 = this.field15804;
        if (value1_10 == null) {
            ChatUtils.operation2021(field15818);
        } else {
            StringBuilder text2_3 = new StringBuilder();
            for (Party.NestedType580 value4_3 : value1_10.members()) {
                text2_3.append(text2_3.isEmpty() ? "" : field15819).append(value4_3.nick().equals(value1_10.owner()) ? field15820 : field15821).append(value4_3.nick());
            }
            ChatUtils.operation2021("Пати &a" + value1_10.code() + "&r " + (value1_10.locked() ? field15822 : field15823) + "&r: " + text2_3);
        }
    }

    private void operation4643(String text1_5, String text2, Vec3d position3) {
        JsonObject value4_4 = this.operation4658(TEXT_MARK);
        value4_4.addProperty(TEXT_TYPE, text1_5);
        value4_4.addProperty(TEXT_TARGET_2, text2);
        value4_4.addProperty(field15833, position3.x);
        value4_4.addProperty(field15834, position3.y);
        value4_4.addProperty(field15835, position3.z);
        this.operation4629(value4_4, value3x -> {
            this.operation4660(value3x);
            RecoveredType282.operation4872(this.category.getIcon(), field15894, text1_5.equals(TEXT_PLAYER_4) ? "Отмечен " + text2 : field15895, true);
        });
    }

    private JsonObject operation4644(JsonObject value1_4) throws Exception {
        HttpResponse value2_6 = this.field15798.send(HttpRequest.newBuilder(URI.create(field15874)).timeout(Duration.ofSeconds(field15875)).header(TEXT_CONTENT_TYPE, field15876).header(TEXT_X_DELUXE_KEY, TEXT_DLX_7QM2VX9PK4TR8WZ1NB6S).POST(BodyPublishers.ofString(value1_4.toString(), StandardCharsets.UTF_8)).build(), BodyHandlers.ofString(StandardCharsets.UTF_8));
        return JsonParser.parseString((String) value2_6.body()).getAsJsonObject();
    }

    private Party() {
        this.field15798 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(field15812)).build();
        this.field15799 = Executors.newSingleThreadExecutor(value0 -> {
            Thread value1_11 = new Thread(value0, TEXT_DELUXE_PARTY);
            value1_11.setDaemon(true);
            return value1_11;
        });
        this.field15800 = UUID.randomUUID().toString();
        this.field15801 = new AtomicBoolean();
        this.field15802 = new HashMap<>();
        this.field15803 = new HashSet<>();
        this.field15810 = value1_5 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                boolean flag2 = this.field15796.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (flag2 && !this.field15808 && DELUXE_CLIENT.currentScreen == null) {
                    this.operation4627();
                }
                this.field15808 = flag2;
                boolean flag3 = this.field15797.getField4981().operation4009(DELUXE_CLIENT.getWindow().getHandle());
                if (flag3 && !this.field15809 && DELUXE_CLIENT.currentScreen == null) {
                    this.operation4620();
                }
                this.field15809 = flag3;
                if (this.field15805 != null && System.currentTimeMillis() - this.field15806 >= field15896 && this.field15801.compareAndSet(false, true)) {
                    this.field15806 = System.currentTimeMillis();
                    JsonObject value4_5 = this.operation4658(TEXT_BEAT);
                    value4_5.addProperty(field15897, DELUXE_CLIENT.player.getX());
                    value4_5.addProperty(field15898, DELUXE_CLIENT.player.getY());
                    value4_5.addProperty(field15899, DELUXE_CLIENT.player.getZ());
                    value4_5.addProperty(field15900, DELUXE_CLIENT.player.getHealth() + DELUXE_CLIENT.player.getAbsorptionAmount());
                    this.field15799.execute(() -> {
                        try {
                            JsonObject value2x_3 = this.operation4644(value4_5);
                            DELUXE_CLIENT.execute(() -> this.operation4631(value2x_3));
                        } catch (Exception exception6) {
                        } finally {
                            this.field15801.set(false);
                        }
                    });
                }
            }
        };
        this.field15811 = value1_6 -> {
        if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt
            Party.NestedType581 value2_7 = this.field15804;
            if (value2_7 != null && DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                long timestamp3 = System.currentTimeMillis();
                float floatValue5 = Math.min(1.0F, (float) (timestamp3 - this.field15807) / field15884 * field15885);
                this.field15807 = timestamp3;
                RecoveredType44.setField2083(value1_6.getField5231());
                String text6 = this.operation4617();
                String text7 = this.operation4622();
                String text8 = DELUXE_CLIENT.player.getGameProfile().name();
                for (Party.NestedType580 value10 : value2_7.members()) {
                    if (!value10.nick().equals(text8) && value10.host().equals(text6) && value10.dim().equals(text7)) {
                        AbstractClientPlayerEntity player11 = this.operation4636(value10.nick());
                        Vec3d position12 = player11 != null ? player11.getLerpedPos(value1_6.getField5232()) : value10.position();
                        Vec3d position13 = this.field15802.get(value10.nick());
                        position13 = position13 != null && player11 == null ? position13.lerp(position12, floatValue5) : position12;
                        this.field15802.put(value10.nick(), position13);
                        String text14 = (int) Math.ceil(player11 != null ? player11.getHealth() + player11.getAbsorptionAmount() : value10.health()) + "hp";
                        this.operation4619(value1_6, position13.add(0.0, field15886, 0.0), value10.nick(), text14, RecoveredType243.operation2427(1.0F), field15887);
                    }
                }
                this.field15802.keySet().removeIf(value1x_2 -> value2_7.members().stream().noneMatch(value1xx -> value1xx.nick().equals(value1x_2)));
                for (Party.NestedType582 value16 : value2_7.marks()) {
                    if (value16.host().equals(text6) && value16.dim().equals(text7)) {
                        if (value16.type().equals(TEXT_PLAYER_3)) {
                            AbstractClientPlayerEntity player17 = this.operation4636(value16.target());
                            Vec3d position18 = player17 != null ? player17.getLerpedPos(value1_6.getField5232()) : value16.position();
                            float floatValue20 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(position18);
                            this.operation4619(value1_6, position18.add(0.0, field15888, 0.0), "Цель " + value16.target(), value16.field15905(), field15889, Math.max(field15890, 1.0F - floatValue20 * field15891));
                        } else {
                            this.operation4619(value1_6, value16.position(), field15892, value16.field15905(), RecoveredType7.field403, field15893);
                        }
                    }
                }
            }
        };
        this.field15796 = this.addSetting(new KeybindSetting(field15813, field15814));
        this.field15797 = this.addSetting(new KeybindSetting(field15815, field15816));
    }

    public void operation4647(String text1_6) {
        if (this.operation4632()) {
            JsonObject value2_8 = this.operation4658(TEXT_KICK);
            value2_8.addProperty(TEXT_TARGET, text1_6);
            this.operation4629(value2_8, value2x_2 -> {
                this.operation4660(value2x_2);
                ChatUtils.operation2021("&7" + text1_6 + "&r исключён из пати.");
            });
        }
    }

    public void operation4651() {
        if (this.field15805 == null) {
            ChatUtils.operation2021(field15817);
        } else {
            JsonObject value1_12 = this.operation4658(TEXT_LEAVE);
            this.operation4625();
            this.operation4629(value1_12, value0_2 -> ChatUtils.operation2021(field15903));
        }
    }

    public void operation4652() {
        if (DELUXE_CLIENT.player != null) {
            if (!this.isEnabled()) {
                this.setEnabledWithCallbacks(true);
            }
            if (this.field15805 != null) {
                this.operation4651();
            }
            JsonObject value1_13 = this.operation4628(TEXT_CREATE);
            this.operation4629(value1_13, value1x_3 -> {
                this.operation4660(value1x_3);
                ChatUtils.operation2021("Пати создано, код: &a" + this.field15805 + "&r. Друзья заходят через &7.party join " + this.field15805);
            });
        }
    }

    private JsonObject operation4658(String text1_7) {
        JsonObject value2_9 = this.operation4628(text1_7);
        value2_9.addProperty(TEXT_CODE_3, this.field15805);
        value2_9.addProperty(TEXT_HOST_3, this.operation4617());
        value2_9.addProperty(TEXT_DIM_3, this.operation4622());
        return value2_9;
    }

    private String operation4659(String text1_8) {
        return switch(text1_8) {
            case TEXT_NOT_FOUND_3 ->
                field15877;
            case TEXT_LOCKED_3 ->
                field15878;
            case TEXT_FULL ->
                field15879;
            case TEXT_NOT_OWNER ->
                field15880;
            case TEXT_NOT_MEMBER_2 ->
                field15881;
            default ->
                text1_8;
        };
    }

    private void operation4660(JsonObject value1_7) {
        Party.NestedType581 value2_10 = this.field15804;
        ArrayList<Party.NestedType580> list3 = new ArrayList<>();
        for (JsonElement value5 : value1_7.getAsJsonArray(TEXT_MEMBERS)) {
            JsonObject value6 = value5.getAsJsonObject();
            list3.add(new Party.NestedType580(value6.get(TEXT_NICK).getAsString(), value6.get(TEXT_HOST).getAsString(), value6.get(TEXT_DIM).getAsString(), new Vec3d(value6.get(field15836).getAsDouble(), value6.get(field15837).getAsDouble(), value6.get(field15838).getAsDouble()), value6.get(field15839).getAsFloat()));
        }
        ArrayList<Party.NestedType582> list9 = new ArrayList<>();
        for (JsonElement value12 : value1_7.getAsJsonArray(TEXT_MARKS)) {
            JsonObject value7 = value12.getAsJsonObject();
            list9.add(new Party.NestedType582(value7.get(field15840).getAsString(), value7.get(field15841).getAsString(), value7.get(TEXT_TYPE_2).getAsString(), value7.get(TEXT_TARGET_3).getAsString(), value7.get(TEXT_HOST_2).getAsString(), value7.get(TEXT_DIM_2).getAsString(), new Vec3d(value7.get(field15842).getAsDouble(), value7.get(field15843).getAsDouble(), value7.get(field15844).getAsDouble())));
        }
        Party.NestedType581 value11 = new Party.NestedType581(value1_7.get(TEXT_CODE_2).getAsString(), value1_7.get(TEXT_OWNER).getAsString(), value1_7.get(TEXT_LOCKED_2).getAsBoolean(), list3, list9);
        this.field15805 = value11.code();
        this.field15804 = value11;
        if (value2_10 != null) {
            String text14_2 = DELUXE_CLIENT.player == null ? "" : DELUXE_CLIENT.player.getGameProfile().name();
            for (Party.NestedType580 value8 : (Iterable<Party.NestedType580>) (Iterable<?>) (list3)) {
                if (value2_10.members().stream().noneMatch(value1x_4 -> value1x_4.nick().equals(value8.nick()))) {
                    ChatUtils.operation2021("&a+ &7" + value8.nick() + "&r зашёл в пати.");
                }
            }
            for (Party.NestedType580 value19 : value2_10.members()) {
                if (list3.stream().noneMatch(value1x_5 -> value1x_5.nick().equals(value19.nick()))) {
                    ChatUtils.operation2021("&c- &7" + value19.nick() + "&r вышел из пати.");
                }
            }
            for (Party.NestedType582 value20 : (Iterable<Party.NestedType582>) (Iterable<?>) (list9)) {
                if (this.field15803.add(value20.field15904()) && !value20.field15905().equals(text14_2)) {
                    RecoveredType282.operation4872(this.category.getIcon(), value20.field15905(), value20.type().equals(TEXT_PLAYER_2) ? "отметил " + value20.target() : field15845, true);
                }
            }
            this.field15803.removeIf(value1x_6 -> list9.stream().noneMatch(value1xx_2 -> value1xx_2.field15904().equals(value1x_6)));
        } else {
            for (Party.NestedType582 value15 : (Iterable<Party.NestedType582>) (Iterable<?>) (list9)) {
                this.field15803.add(value15.field15904());
            }
        }
    }

    private record NestedType580(String nick, String host, String dim, Vec3d position, float health) {
    }

    private record NestedType581(String code, String owner, boolean locked, ArrayList<Party.NestedType580> members, ArrayList<Party.NestedType582> marks) {
    }

    private record NestedType582(String field15904, String field15905, String type, String target, String host, String dim, Vec3d position) {
    }
}
