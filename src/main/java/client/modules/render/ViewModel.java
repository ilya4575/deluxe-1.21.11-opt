package client.modules.render;

import client.events.RecoveredType97;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AttackAura;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.SeparatorSetting;
import client.utils.EventListener;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.util.Arm;

@ModuleInfo(name = "ViewModel", description = "Позиция рук в кадре и поведение вьюмодели.", category = Category.RENDER)
public final class ViewModel extends Module {

    private static ViewModel field17706;

    public RecoveredType2 field17707;

    public RecoveredType2 field17708;

    public RecoveredType2 field17709;

    public RecoveredType2 field17710;

    public RecoveredType2 field17711;

    public RecoveredType2 field17712;

    public BooleanSetting field17713;

    public BooleanSetting field17714;

    public BooleanSetting field17715;

    private final EventListener<RecoveredType97> field17716 = value1 -> {
        if (this.operation5098() && !value1.getField3951().isEmpty() && !value1.getField3951().contains(DataComponentTypes.MAP_ID)) {
            this.operation5099(value1.getField3950(), value1.getField3953());
        }
    };

    private static final String field17717 = "Правая рука";

    private static final String field17718 = "Правая X";

    private static final String field17719 = "Смещение правой руки по X.";

    private static final double field17720 = -1.0;

    private static final double field17721 = 0.05;

    private static final String field17722 = "Правая Y";

    private static final String field17723 = "Смещение правой руки по Y.";

    private static final double field17724 = -1.0;

    private static final double field17725 = 0.05;

    private static final String field17726 = "Правая Z";

    private static final String field17727 = "Смещение правой руки по Z.";

    private static final double field17728 = -1.0;

    private static final double field17729 = 0.05;

    private static final String field17730 = "Левая рука";

    private static final String field17731 = "Левая X";

    private static final String field17732 = "Смещение левой руки по X.";

    private static final double field17733 = -1.0;

    private static final double field17734 = 0.05;

    private static final String field17735 = "Левая Y";

    private static final String field17736 = "Смещение левой руки по Y.";

    private static final double field17737 = -1.0;

    private static final double field17738 = 0.05;

    private static final String field17739 = "Левая Z";

    private static final String field17740 = "Смещение левой руки по Z.";

    private static final double field17741 = -1.0;

    private static final double field17742 = 0.05;

    private static final String field17743 = "Убрать анимацию юза";

    private static final String field17744 = "Убирает тряску предмета при еде и питье.";

    private static final String field17745 = "Не двигать руки";

    private static final String field17746 = "Отключает отставание рук при повороте камеры.";

    private static final String field17747 = "Только с киллаурой";

    private static final String field17748 = "Смещения рук работают только при включённой AttackAura.";

    public boolean operation5098() {
        return !this.field17715.isValueRestored1601() || AttackAura.getInstance().isEnabled();
    }

    private ViewModel() {
        this.addSetting(new SeparatorSetting(field17717));
        this.field17707 = this.addSetting(new RecoveredType2(field17718, field17719, 0.0, field17720, 1.0, field17721));
        this.field17708 = this.addSetting(new RecoveredType2(field17722, field17723, 0.0, field17724, 1.0, field17725));
        this.field17709 = this.addSetting(new RecoveredType2(field17726, field17727, 0.0, field17728, 1.0, field17729));
        this.addSetting(new SeparatorSetting(field17730));
        this.field17710 = this.addSetting(new RecoveredType2(field17731, field17732, 0.0, field17733, 1.0, field17734));
        this.field17711 = this.addSetting(new RecoveredType2(field17735, field17736, 0.0, field17737, 1.0, field17738));
        this.field17712 = this.addSetting(new RecoveredType2(field17739, field17740, 0.0, field17741, 1.0, field17742));
        this.field17713 = this.addSetting(new BooleanSetting(field17743, field17744, false));
        this.field17714 = this.addSetting(new BooleanSetting(field17745, field17746, false));
        this.field17715 = this.addSetting(new BooleanSetting(field17747, field17748, false));
    }

    public void operation5099(MatrixStack matrices1, Arm value2) {
        if (value2 == Arm.RIGHT) {
            matrices1.translate(this.field17707.getValueRestored2128(), this.field17708.getValueRestored2128(), this.field17709.getValueRestored2128());
        } else {
            matrices1.translate(-this.field17710.getValueRestored2128(), this.field17711.getValueRestored2128(), this.field17712.getValueRestored2128());
        }
    }

    public boolean operation5101() {
        return this.isEnabled() && this.field17713.isValueRestored1601();
    }

    public boolean operation5102() {
        return this.isEnabled() && this.field17714.isValueRestored1601();
    }

    public static ViewModel getInstance() {
        if (field17706 == null) {
            field17706 = new ViewModel();
        }
        return field17706;
    }
}
