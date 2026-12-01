package client.modules.render;

import client.events.RecoveredType145;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.player.UseTracker;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.ColorSetting;
import client.settings.TextSetting;
import client.utils.EventListener;
import client.utils.RecoveredType166;
import client.utils.RecoveredType24;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvent;

@ModuleInfo(name = "Interface", description = "Какие элементы худа показывать.", category = Category.RENDER)
public final class Interface extends Module {

    private static Interface field11092;

    public ColorSetting field11093;

    public RecoveredType197 field11094;

    public RecoveredType2 field11095;

    public BooleanSetting field11096;

    public RecoveredType197 field11097;

    public TextSetting field11098;

    public BooleanSetting field11099;

    public BooleanSetting field11100;

    public BooleanSetting field11101;

    public RecoveredType2 field11102;

    private int field11103;

    private final EventListener<RecoveredType145> field11104 = value1 -> {
        if (value1.operation1880() && value1.getField4685() instanceof PlaySoundS2CPacket packet2) {
            DELUXE_CLIENT.execute(() -> {
                if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && this.isEnabled()) {
                    RecoveredType166.operation1921(DELUXE_CLIENT.player, packet2.getX(), packet2.getY(), packet2.getZ(), ((SoundEvent) packet2.getSound().value()).id().toString());
                }
            });
        }
    };

    private static final String field11105 = "Тема";

    private static final String field11106 = "Акцентный цвет всего клиента.";

    private static final int field11107 = -12092417;

    private static final String field11108 = "Элементы";

    private static final String field11109 = "Какие элементы худа рисовать.";

    private static final String TEXT_WATERMARK = "watermark";

    private static final String TEXT_KEYBINDS = "keybinds";

    private static final String TEXT_SERVERBINDS = "serverbinds";

    private static final String TEXT_POTIONS = "potions";

    private static final String TEXT_COOLDOWNS = "cooldowns";

    private static final String TEXT_STAFFS = "staffs";

    private static final String TEXT_TARGET = "target";

    private static final String TEXT_INVENTORY = "inventory";

    private static final String TEXT_NOTIFY = "notify";

    private static final String TEXT_WATERMARK_2 = "watermark";

    private static final String TEXT_KEYBINDS_2 = "keybinds";

    private static final String TEXT_SERVERBINDS_2 = "serverbinds";

    private static final String TEXT_POTIONS_2 = "potions";

    private static final String TEXT_COOLDOWNS_2 = "cooldowns";

    private static final String TEXT_STAFFS_2 = "staffs";

    private static final String TEXT_TARGET_2 = "target";

    private static final String TEXT_NOTIFY_2 = "notify";

    private static final String field11110 = "Затемнение слота кд";

    private static final String field11111 = "Насколько затемнять слот хотбара под цифрой кулдауна.";

    private static final double field11112 = 25.0;

    private static final double field11113 = 100.0;

    private static final String field11114 = "Отцентрировать";

    private static final String field11115 = "Держать ватермарку по центру сверху и уступать боссбару.";

    private static final String field11116 = "Компоненты";

    private static final String field11117 = "Что показывать в ватермарке.";

    private static final String field11118 = "Аватарка";

    private static final String field11119 = "Логин";

    private static final String field11120 = "ФПС";

    private static final String field11121 = "Пинг";

    private static final String field11122 = "Координаты";

    private static final String field11123 = "Время";

    private static final String field11124 = "Аватарка";

    private static final String field11125 = "Логин";

    private static final String field11126 = "ФПС";

    private static final String field11127 = "Время";

    private static final String field11128 = "Порядок ватермарки";

    private static final String field11129 = "Порядок компонентов ватермарки.";

    private static final String field11130 = "Показывать донатные зелья";

    private static final String field11131 = "Показывать в зельях донатные зелья FunTime и SpookyTime вместо их эффектов.";

    private static final String field11132 = "Партиклы из головы при ударе";

    private static final String field11133 = "При ударе по цели из её головы в TargetHud вылетают светящиеся частицы.";

    private static final String field11134 = "Звуки модулей";

    private static final String field11135 = "Проигрывать звук при включении и выключении модуля.";

    private static final String field11136 = "Громкость звуков";

    private static final String field11137 = "Громкость звуков модулей в процентах.";

    private static final double field11138 = 12.0;

    private static final double field11139 = 100.0;

    private static final String TEXT_ARROWS = "arrows";

    private static final int field11140 = -16777216;

    private static final int field11141 = 16777215;

    private static final String TEXT_COOLDOWNS_3 = "cooldowns";

    private Interface() {
        this.field11093 = this.addSetting(new ColorSetting(field11105, field11106).operation5030(field11107));
        this.field11094 = this.addSetting(new RecoveredType197(field11108, field11109, new String[] { TEXT_WATERMARK, TEXT_KEYBINDS, TEXT_SERVERBINDS, TEXT_POTIONS, TEXT_COOLDOWNS, TEXT_STAFFS, TEXT_TARGET, TEXT_INVENTORY, TEXT_NOTIFY }, TEXT_WATERMARK_2, TEXT_KEYBINDS_2, TEXT_SERVERBINDS_2, TEXT_POTIONS_2, TEXT_COOLDOWNS_2, TEXT_STAFFS_2, TEXT_TARGET_2, TEXT_NOTIFY_2));
        this.field11095 = this.addSetting(new RecoveredType2(field11110, field11111, field11112, 0.0, field11113, 1.0));
        this.field11095.operation3277(() -> this.field11094.operation3993(TEXT_COOLDOWNS_3));
        this.field11096 = this.addSetting(new BooleanSetting(field11114, field11115, false));
        this.field11096.operation3277(() -> false);
        this.field11097 = this.addSetting(new RecoveredType197(field11116, field11117, new String[] { field11118, field11119, field11120, field11121, field11122, field11123 }, field11124, field11125, field11126, field11127));
        this.field11097.operation3277(() -> false);
        this.field11098 = this.addSetting(new TextSetting(field11128, field11129));
        this.field11098.operation3277(() -> false);
        this.field11099 = this.addSetting(new BooleanSetting(field11130, field11131, true));
        this.field11099.operation3277(() -> false);
        this.field11100 = this.addSetting(new BooleanSetting(field11132, field11133, true));
        this.field11100.operation3277(() -> false);
        this.field11101 = this.addSetting(new BooleanSetting(field11134, field11135, true));
        this.field11102 = this.addSetting(new RecoveredType2(field11136, field11137, field11138, 0.0, field11139, 1.0));
        this.field11102.operation3277(() -> this.field11101.isValueRestored1601());
    }

    public boolean operation3762(String text1) {
        return text1.equals(TEXT_ARROWS) ? UseTracker.getInstance().isEnabled() && UseTracker.getInstance().field11170.isValueRestored1601() : this.isEnabled() && this.field11094.operation3993(text1);
    }

    public boolean operation3764() {
        return this.isEnabled() && this.field11096.isValueRestored1601();
    }

    public void operation3767() {
        int intValue1 = field11140 | this.field11093.getArgbRestored5027() & field11141;
        if (intValue1 != this.field11103) {
            this.field11103 = intValue1;
            RecoveredType24.operation868(intValue1);
        }
    }

    public static Interface getInstance() {
        if (field11092 == null) {
            field11092 = new Interface();
        }
        return field11092;
    }
}
