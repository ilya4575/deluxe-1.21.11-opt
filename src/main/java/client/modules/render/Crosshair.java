package client.modules.render;

import client.events.RecoveredType202;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.ColorSetting;
import client.utils.EventListener;
import client.utils.RecoveredType323;
import client.utils.RecoveredType70;
import client.utils.RecoveredType94;
import net.minecraft.util.hit.HitResult.Type;

@ModuleInfo(name = "Crosshair", description = "Свой прицел вместо ванильного: крест с плавным кулдауном удара и краснением по цели.", category = Category.RENDER)
public final class Crosshair extends Module {

    private static Crosshair field10877;

    public ColorSetting field10878;

    public RecoveredType2 field10879;

    public RecoveredType2 field10880;

    public RecoveredType2 field10881;

    public BooleanSetting field10882;

    public RecoveredType2 field10883;

    public BooleanSetting field10884;

    public BooleanSetting field10885;

    public BooleanSetting field10886;

    public RecoveredType2 field10887;

    private float field10888;

    private float field10889;

    private final EventListener<RecoveredType202> field10890 = value1 -> {
        if (DELUXE_CLIENT.options.hudHidden) { return; } // Deluxe-Opt: HUD скрыт (F1)
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.options.getPerspective().isFirstPerson() && !CameraFeature.getInstance().operation1783()) {
            float floatValue2_2 = value1.getField5233() / 2.0F * RecoveredType70.operation3202() / RecoveredType70.operation3203();
            float floatValue3_2 = value1.getField5234() / 2.0F * RecoveredType70.operation3202() / RecoveredType70.operation3203();
            this.field10888 = this.field10888 + ((this.field10882.isValueRestored1601() ? 1.0F - DELUXE_CLIENT.player.getAttackCooldownProgress(value1.getField5232()) : 0.0F) - this.field10888) * field10925;
            this.field10889 = this.field10889 + ((DELUXE_CLIENT.crosshairTarget != null && DELUXE_CLIENT.crosshairTarget.getType() == Type.ENTITY ? 1.0F : 0.0F) - this.field10889) * field10926;
            int intValue4 = RecoveredType323.operation2924(this.field10878.getArgbRestored5027(), field10927, this.field10889);
            float floatValue5 = this.field10879.getValueRestored2128() + this.field10883.getValueRestored2128() * this.field10888;
            if (!this.field10885.isValueRestored1601()) {
                this.operation3687(floatValue2_2 - this.field10881.getValueRestored2128() / 2.0F, floatValue3_2 - floatValue5 - this.field10880.getValueRestored2128(), this.field10881.getValueRestored2128(), this.field10880.getValueRestored2128(), intValue4);
            }
            this.operation3687(floatValue2_2 - this.field10881.getValueRestored2128() / 2.0F, floatValue3_2 + floatValue5, this.field10881.getValueRestored2128(), this.field10880.getValueRestored2128(), intValue4);
            this.operation3687(floatValue2_2 - floatValue5 - this.field10880.getValueRestored2128(), floatValue3_2 - this.field10881.getValueRestored2128() / 2.0F, this.field10880.getValueRestored2128(), this.field10881.getValueRestored2128(), intValue4);
            this.operation3687(floatValue2_2 + floatValue5, floatValue3_2 - this.field10881.getValueRestored2128() / 2.0F, this.field10880.getValueRestored2128(), this.field10881.getValueRestored2128(), intValue4);
            if (this.field10886.isValueRestored1601()) {
                this.operation3687(floatValue2_2 - this.field10887.getValueRestored2128() / 2.0F, floatValue3_2 - this.field10887.getValueRestored2128() / 2.0F, this.field10887.getValueRestored2128(), this.field10887.getValueRestored2128(), intValue4);
            }
        }
    };

    private static final String field10891 = "Цвет";

    private static final String field10892 = "Цвет прицела, при наведении на энтити краснеет.";

    private static final String field10893 = "Отступ";

    private static final String field10894 = "Просвет от центра до линий.";

    private static final double field10895 = 2.0;

    private static final double field10896 = 20.0;

    private static final String field10897 = "Длина";

    private static final String field10898 = "Длина линий креста.";

    private static final double field10899 = 5.0;

    private static final double field10900 = 20.0;

    private static final String field10901 = "Толщина";

    private static final String field10902 = "Толщина линий.";

    private static final double field10903 = 2.0;

    private static final double field10904 = 5.0;

    private static final String field10905 = "Кулдаун";

    private static final String field10906 = "Показывать перезарядку удара: крест плавно расходится и сходится.";

    private static final String field10907 = "Сила кулдауна";

    private static final String field10908 = "Насколько крест расходится во время перезарядки.";

    private static final double field10909 = 8.0;

    private static final double field10910 = 20.0;

    private static final String field10911 = "Обводка";

    private static final String field10912 = "Тёмная обводка вокруг линий.";

    private static final String field10913 = "T-режим";

    private static final String field10914 = "Не рисовать верхнюю линию.";

    private static final String field10915 = "Точка в центре";

    private static final String field10916 = "Точка в центре прицела.";

    private static final String field10917 = "Размер точки";

    private static final String field10918 = "Размер центральной точки.";

    private static final double field10919 = 2.0;

    private static final double field10920 = 10.0;

    private static final double field10921 = 0.5;

    private static final float field10922 = 0.5F;

    private static final float field10923 = 0.5F;

    private static final int field10924 = -1275068416;

    private static final float field10925 = 0.3F;

    private static final float field10926 = 0.3F;

    private static final int field10927 = -51401;

    public static Crosshair getInstance() {
        if (field10877 == null) {
            field10877 = new Crosshair();
        }
        return field10877;
    }

    private void operation3687(float floatValue1, float floatValue2, float floatValue3, float floatValue4, int intValue5) {
        if (this.field10884.isValueRestored1601()) {
            RecoveredType94.operation3327(floatValue1 - field10922, floatValue2 - field10923, floatValue3 + 1.0F, floatValue4 + 1.0F, field10924);
        }
        RecoveredType94.operation3327(floatValue1, floatValue2, floatValue3, floatValue4, intValue5);
    }

    private Crosshair() {
        this.field10878 = this.addSetting(new ColorSetting(field10891, field10892));
        this.field10879 = this.addSetting(new RecoveredType2(field10893, field10894, field10895, 0.0, field10896, 1.0));
        this.field10880 = this.addSetting(new RecoveredType2(field10897, field10898, field10899, 1.0, field10900, 1.0));
        this.field10881 = this.addSetting(new RecoveredType2(field10901, field10902, field10903, 1.0, field10904, 1.0));
        this.field10882 = this.addSetting(new BooleanSetting(field10905, field10906, true));
        this.field10883 = this.addSetting(new RecoveredType2(field10907, field10908, field10909, 1.0, field10910, 1.0));
        this.field10883.operation3277(() -> this.field10882.isValueRestored1601());
        this.field10884 = this.addSetting(new BooleanSetting(field10911, field10912, true));
        this.field10885 = this.addSetting(new BooleanSetting(field10913, field10914, false));
        this.field10886 = this.addSetting(new BooleanSetting(field10915, field10916, false));
        this.field10887 = this.addSetting(new RecoveredType2(field10917, field10918, field10919, 1.0, field10920, field10921));
        this.field10887.operation3277(() -> this.field10886.isValueRestored1601());
    }
}
