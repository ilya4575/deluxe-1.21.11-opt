package client.modules.misc;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType213;
import client.utils.RecoveredType293;
import client.utils.RecoveredType323;
import net.minecraft.text.CharacterVisitor;

@ModuleInfo(name = "NameProtect", description = "Заменяет твой ник во всём интерфейсе.", category = Category.MISC)
public final class NameProtect extends Module {

    private static NameProtect field15507;

    public RecoveredType213 field15508;

    private static final String field15509 = "Ник";

    private static final String TEXT_DELUXE = "cracked by t.me/readysrs";

    private static final float field15510 = 1.1F;

    private static final int field15511 = 16777215;

    private static final int field15512 = -16777216;

    private static final float field15513 = 1.1F;

    private static final int field15514 = 16777215;

    public static NameProtect getInstance() {
        if (field15507 == null) {
            field15507 = new NameProtect();
        }
        return field15507;
    }

    private NameProtect() {
        this.field15508 = this.addSetting(new RecoveredType213(field15509, "", TEXT_DELUXE, 24));
    }

    public CharacterVisitor operation4579(String text1, CharacterVisitor value2) {
        return !this.field15508.getValue().isEmpty() && text1.contains(this.field15508.getValue()) ? (value3, value4, value5) -> {
            int intValue6 = text1.lastIndexOf(this.field15508.getValue(), value3);
            return intValue6 >= 0 && value3 < intValue6 + this.field15508.getValue().length() ? value2.accept(value3, value4.withColor(RecoveredType323.operation2924(RecoveredType293.field16524, RecoveredType293.field16526, Math.min(1.0F, (value3 - intValue6) * field15513 / this.field15508.getValue().length())) & field15514).withBold(true), value5) : value2.accept(value3, value4, value5);
        } : value2;
    }

    public int operation4580(int intValue1, int intValue2) {
        return RecoveredType323.operation2924(RecoveredType293.field16524, RecoveredType293.field16526, Math.min(1.0F, intValue1 * field15510 / this.field15508.getValue().length())) & field15511 | intValue2 & field15512;
    }

    public String operation4582(String text1_2) {
        return this.isEnabled() && text1_2 != null && DELUXE_CLIENT.player != null && !this.field15508.getValue().isEmpty() && text1_2.contains(DELUXE_CLIENT.player.getNameForScoreboard()) ? text1_2.replace(DELUXE_CLIENT.player.getNameForScoreboard(), this.field15508.getValue()) : text1_2;
    }
}
