package client.modules.combat;

import client.events.RecoveredType11;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.NumberSetting;
import client.utils.EventListener;

@ModuleInfo(name = "HitBoxes", description = "Раздувает хитбоксы сущностей, по которым попадают удары.", category = Category.COMBAT)
public final class HitBoxes extends Module {

    private static HitBoxes field16800;

    public NumberSetting field16801;

    public BooleanSetting field16802;

    public boolean field16803;

    public final EventListener<RecoveredType11> field16804 = value1 -> {
        if (!this.field16803 || this.field16802.isValueRestored1601()) {
            if (value1.getField393() < this.field16801.getValueRestored2131()) {
                value1.setField393(this.field16801.getValueRestored2131());
            }
        }
    };

    private static final String field16805 = "Установите размер бокса";

    private static final String field16806 = "На сколько блоков раздуть бокс по горизонтали.";

    private static final float field16807 = 5.0F;

    private static final float field16808 = 0.1F;

    private static final float field16809 = 0.3F;

    private static final String field16810 = "Отображать в F3+B";

    private static final String field16811 = "Рисовать раздутый бокс в дебаг-рендере хитбоксов.";

    public static HitBoxes getInstance() {
        if (field16800 == null) {
            field16800 = new HitBoxes();
        }
        return field16800;
    }

    private HitBoxes() {
        this.field16801 = this.addSetting(new NumberSetting(field16805, field16806).operation2122(0.0F, field16807).operation2121(field16808).operation2114(field16809));
        this.field16802 = this.addSetting(new BooleanSetting(field16810, field16811, true));
    }
}
