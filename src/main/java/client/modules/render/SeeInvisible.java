package client.modules.render;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;

@ModuleInfo(name = "SeeInvisible", description = "Показывает невидимых игроков и мобов с настраиваемой прозрачностью.", category = Category.RENDER)
public final class SeeInvisible extends Module {

    private static SeeInvisible field16989;

    public RecoveredType2 field16990;

    private static final String field16991 = "Прозрачность";

    private static final String field16992 = "Насколько плотно рисовать невидимых.";

    private static final double field16993 = 0.55;

    private static final double field16994 = 0.05;

    private static final double field16995 = 0.05;

    private SeeInvisible() {
        this.field16990 = this.addSetting(new RecoveredType2(field16991, field16992, field16993, field16994, 1.0, field16995));
    }

    public static SeeInvisible getInstance() {
        if (field16989 == null) {
            field16989 = new SeeInvisible();
        }
        return field16989;
    }
}
