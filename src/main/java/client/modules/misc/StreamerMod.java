package client.modules.misc;

import client.events.RecoveredType145;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.utils.EventListener;
import client.utils.ChatUtils;
import java.util.Arrays;
import net.minecraft.item.map.MapState.UpdateData;
import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "StreamerMod", description = "Что.", category = Category.MISC)
public final class StreamerMod extends Module {

    private static StreamerMod field5023;

    public final EventListener<RecoveredType145> field5024 = value0 -> {
        if (value0.operation1880() && value0.getField4685() instanceof MapUpdateS2CPacket packet1 && !packet1.updateData().isEmpty()) {
            int intValue3 = packet1.mapId().id();
            if (intValue3 >= 8000 && intValue3 < 8044) {
                Arrays.fill(((UpdateData) packet1.updateData().get()).colors(), (byte) 25);
            }
        }
    };

    private static final String field5025 = "Дуэли #4";

    private static final String field5026 = "Обычная дуэль";

    private static final int field5027 = 47084;

    private static final int field5028 = 3047398;

    private static final String field5029 = "фортун";

    private static final String field5030 = "\n";

    private static final String TEXT_SPOOKYTIME = "spookytime";

    private static final String field5031 = "(?i)§[0-9a-fk-or]";

    private static final String field5032 = "**";

    private static final String field5033 = "(?i)§[0-9a-fk-or]";

    private static final String field5034 = "╔╠╚";

    private static final String field5035 = "(?i)§[0-9a-fk-or]";

    public boolean operation2000(String text1) {
        return !text1.contains(field5030) || !text1.toLowerCase().contains(TEXT_SPOOKYTIME) && !text1.replaceAll(field5031, "").strip().startsWith(field5032) ? !text1.replaceAll(field5033, "").strip().isEmpty() && field5034.indexOf(text1.replaceAll(field5035, "").strip().charAt(0)) >= 0 : true;
    }

    public boolean operation2001(ScoreboardEntry entry1) {
        return DELUXE_CLIENT.world == null ? false : Team.decorateName(DELUXE_CLIENT.world.getScoreboard().getScoreHolderTeam(entry1.owner()), entry1.name()).getString().toLowerCase().contains(field5029);
    }

    public Text operation2002(Text value1) {
        return Text.literal(value1.getString().isEmpty() ? "" : value1.getString().charAt(0) + " ").formatted(Formatting.GOLD).append(Text.literal(field5025).formatted(new Formatting[] { Formatting.RED, Formatting.BOLD }));
    }

    public static StreamerMod getInstance() {
        if (field5023 == null) {
            field5023 = new StreamerMod();
        }
        return field5023;
    }

    public Text operation2004() {
        return ChatUtils.operation2027(field5026, field5027, field5028);
    }
}
