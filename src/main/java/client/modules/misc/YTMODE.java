package client.modules.misc;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import client.utils.ChatUtils;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.entity.boss.BossBar.Color;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;

@ModuleInfo(name = "YTMODE", description = "Прячет фортуну, маскирует боссбар под дуэль и рисует невидимкам 1000 хп.", category = Category.MISC)
public final class YTMODE extends Module {

    private static YTMODE field11066;

    public RecoveredType311 field11067;

    private long field11068;

    private ServerInfo field11069;

    private final EventListener<RecoveredType290> field11070 = value1 -> {
        if (this.field11068 != 0L && System.currentTimeMillis() >= this.field11068 && this.field11069 != null && DELUXE_CLIENT.world != null) {
            this.field11068 = 0L;
            ServerInfo value2 = this.field11069;
            DELUXE_CLIENT.send(() -> {
                if (DELUXE_CLIENT.world != null) {
                    DELUXE_CLIENT.world.disconnect(Text.literal(field11091));
                    DELUXE_CLIENT.disconnectWithProgressScreen();
                    ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), DELUXE_CLIENT, ServerAddress.parse(value2.address), value2, false, null);
                }
            });
        }
    };

    private static final String field11071 = "Режим";

    private static final String field11072 = "Подо что маскируется картинка.";

    private static final String field11073 = "1x1";

    private static final String field11074 = "1x1";

    private static final String TEXT_RTP = "Rtp";

    private static final String field11075 = "2x2";

    private static final String TEXT_SKIN_S_FUNTIME_1 = "skin s_FunTime_1";

    private static final long field11076 = 1000L;

    private static final String TEXT_RTP_2 = "Rtp";

    private static final String field11077 = "2x2";

    private static final String field11078 = "Командная дуэль";

    private static final int field11079 = 47084;

    private static final int field11080 = 3047398;

    private static final String field11081 = "Обычная дуэль";

    private static final int field11082 = 47084;

    private static final int field11083 = 3047398;

    private static final String field11084 = "фортун";

    private static final String field11085 = "\n";

    private static final String TEXT_SPOOKYTIME = "spookytime";

    private static final String field11086 = "(?i)§[0-9a-fk-or]";

    private static final String field11087 = "**";

    private static final String field11088 = "(?i)§[0-9a-fk-or]";

    private static final String field11089 = "╔╠╚";

    private static final String field11090 = "(?i)§[0-9a-fk-or]";

    private static final String field11091 = "YTMODE: смена скина";

    @Override
    protected void onDisable() {
        this.field11068 = 0L;
        this.field11069 = null;
    }

    public boolean operation3753(String text1) {
        return !text1.contains(field11085) || !text1.toLowerCase().contains(TEXT_SPOOKYTIME) && !text1.replaceAll(field11086, "").strip().startsWith(field11087) ? !text1.replaceAll(field11088, "").strip().isEmpty() && field11089.indexOf(text1.replaceAll(field11090, "").strip().charAt(0)) >= 0 : true;
    }

    public Color operation3755() {
        return Color.BLUE;
    }

    private YTMODE() {
        this.field11067 = this.addSetting(new RecoveredType311(field11071, field11072, field11073, field11074, TEXT_RTP, field11075));
    }

    public boolean operation3757() {
        return this.isEnabled() && !this.field11067.operation5067(TEXT_RTP_2);
    }

    public boolean operation3758(ScoreboardEntry entry1) {
        return DELUXE_CLIENT.world == null ? false : Team.decorateName(DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(entry1.owner()), entry1.name()).getString().toLowerCase().contains(field11084);
    }

    @Override
    protected void onEnable() {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.getNetworkHandler() != null && !DELUXE_CLIENT.isConnectedToLocalServer()) {
            DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_SKIN_S_FUNTIME_1);
            this.field11069 = DELUXE_CLIENT.getCurrentServerEntry();
            this.field11068 = System.currentTimeMillis() + field11076;
        }
    }

    public Text operation3759() {
        return this.field11067.operation5067(field11077) ? ChatUtils.operation2027(field11078, field11079, field11080) : ChatUtils.operation2027(field11081, field11082, field11083);
    }

    public static YTMODE getInstance() {
        if (field11066 == null) {
            field11066 = new YTMODE();
        }
        return field11066;
    }
}
