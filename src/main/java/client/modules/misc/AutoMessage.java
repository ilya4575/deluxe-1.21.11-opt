package client.modules.misc;

import client.events.RecoveredType145;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType213;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "AutoMessage", description = "Автоматически отправляет сообщение в личку убитому игроку.", category = Category.MISC)
public final class AutoMessage extends Module {

    private static AutoMessage field5203;

    private static final Pattern field5204 = Pattern.compile(AutoMessage.field5218);

    private static final Pattern field5205 = Pattern.compile(AutoMessage.field5219);

    public RecoveredType311 field5206;

    public RecoveredType213 field5207;

    private final EventListener<RecoveredType145> field5208 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && value1.operation1880() && value1.getField4685() instanceof GameMessageS2CPacket packet2) {
            if (!this.field5206.operation5067(field5217)) {
                Matcher value4 = field5204.matcher(Formatting.strip(packet2.content().getString()));
                if (value4.find()) {
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand("m " + value4.group(1).trim() + " " + this.field5207.getValueRestored5059().trim());
                }
            } else if (field5205.matcher(Formatting.strip(packet2.content().getString())).find() && Formatting.strip(packet2.content().getString()).contains(DELUXE_CLIENT.getSession().getUsername())) {
                if (!this.operation2086(packet2.content()).isEmpty() && !this.operation2086(packet2.content()).equals(DELUXE_CLIENT.getSession().getUsername())) {
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand("m " + this.operation2086(packet2.content()) + " " + this.field5207.getValueRestored5059().trim());
                }
            }
        }
    };

    private static final String field5209 = "Режим";

    private static final String field5210 = "РТП ловит подбор денег, Дуэль — сообщение о смерти в дуэли.";

    private static final String field5211 = "РТП";

    private static final String field5212 = "РТП";

    private static final String field5213 = "Дуэль";

    private static final String field5214 = "Текст сообщения";

    private static final String field5215 = "Что написать убитому.";

    private static final String field5216 = "ez";

    private static final String field5217 = "Дуэль";

    private static final String field5218 = "\\[\\$] Вы подобрали \\$\\d+ игрока (.+)";

    private static final String field5219 = "Игрок .+ был уби.+ игроком .+";

    private AutoMessage() {
        this.field5206 = this.addSetting(new RecoveredType311(field5209, field5210, field5211, field5212, field5213));
        this.field5207 = this.addSetting(new RecoveredType213(field5214, field5215, field5216, 256));
    }

    private String operation2086(Text value1_2) {
        StringBuilder text2 = new StringBuilder();
        value1_2.visit((value1x, value2x) -> {
            if (value1x.getColor() != null && (value1x.getColor().getRgb() >> 16 & 0xFF) > 200 && (value1x.getColor().getRgb() >> 8 & 0xFF) > 200 && (value1x.getColor().getRgb() & 0xFF) < 128) {
                text2.append(value2x);
            }
            return Optional.empty();
        }, Style.EMPTY);
        return text2.toString().trim();
    }

    public static AutoMessage getInstance() {
        if (field5203 == null) {
            field5203 = new AutoMessage();
        }
        return field5203;
    }
}
