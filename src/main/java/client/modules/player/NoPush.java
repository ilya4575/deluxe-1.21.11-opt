package client.modules.player;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;

@ModuleInfo(name = "NoPush", description = "Не даёт выбранным источникам толкать игрока.", category = Category.PLAYER)
public final class NoPush extends Module {

    private static NoPush field11854;

    public final RecoveredType197 field11855;

    private static final String field11856 = "Толчки от";

    private static final String field11857 = "Что не может толкать игрока.";

    private static final String field11858 = "Вода";

    private static final String field11859 = "Лава";

    private static final String field11860 = "Блоки";

    private static final String field11861 = "Сущности";

    private static final String field11862 = "Граница мира";

    private static final String field11863 = "Вода";

    private static final String field11864 = "Сущности";

    public boolean operation3942(String text1) {
        return this.isEnabled() && this.field11855.operation3993(text1);
    }

    private NoPush() {
        this.field11855 = this.addSetting(new RecoveredType197(field11856, field11857, new String[] { field11858, field11859, field11860, field11861, field11862 }, field11863, field11864));
    }

    public static NoPush getInstance() {
        if (field11854 == null) {
            field11854 = new NoPush();
        }
        return field11854;
    }
}
