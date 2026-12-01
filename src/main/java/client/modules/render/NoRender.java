package client.modules.render;

import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;
import client.settings.SeparatorSetting;
import client.utils.EventListener;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.sound.SoundCategory;

@ModuleInfo(name = "NoRender", description = "Отключение назойливых визуальных эффектов и звуков.", category = Category.RENDER)
public final class NoRender extends Module {

    private static NoRender field9167;

    public RecoveredType197 field9168;

    public RecoveredType197 field9169;

    private final EventListener<RecoveredType290> field9170 = value1 -> {
        if (DELUXE_CLIENT.player != null && this.operation3085(field9213)) {
            DELUXE_CLIENT.player.removeStatusEffect(StatusEffects.DARKNESS);
        }
    };

    private static final String field9171 = "Отключение оверлея";

    private static final String field9172 = "Оверлеи";

    private static final String field9173 = "Какие эффекты отключать.";

    private static final String field9174 = "Темнота";

    private static final String field9175 = "Туман слепоты";

    private static final String field9176 = "Тряска экрана";

    private static final String field9177 = "Камера при уроне";

    private static final String field9178 = "Эффекты FOV";

    private static final String field9179 = "Оверлей лавы";

    private static final String field9180 = "Оверлей огня";

    private static final String field9181 = "Оверлей воды";

    private static final String field9182 = "Тыква на голове";

    private static final String field9183 = "Затемнение блоков";

    private static final String field9184 = "Иссушающие сердца";

    private static final String field9185 = "Эффекты вардена";

    private static final String field9186 = "Индикатор атаки";

    private static final String field9187 = "Скорборд";

    private static final String field9188 = "Анимация тотема";

    private static final String field9189 = "Темнота";

    private static final String field9190 = "Тряска экрана";

    private static final String field9191 = "Отключение звуков";

    private static final String field9192 = "Звуки";

    private static final String field9193 = "Какие звуки заглушать.";

    private static final String field9194 = "Опыт";

    private static final String field9195 = "Пластинки";

    private static final String field9196 = "Портал";

    private static final String field9197 = "Иссушитель";

    private static final String field9198 = "Шипы";

    private static final String field9199 = "Копание";

    private static final String field9200 = "Варден";

    private static final String field9201 = "Опыт";

    private static final String field9202 = "Портал";

    private static final String field9203 = "Пластинки";

    private static final String field9204 = "Портал";

    private static final String TEXT_BLOCK_PORTAL_ = "block.portal.";

    private static final String field9205 = "Иссушитель";

    private static final String TEXT_ENTITY_WITHER_ = "entity.wither.";

    private static final String field9206 = "Варден";

    private static final String TEXT_ENTITY_WARDEN_ = "entity.warden.";

    private static final String field9207 = "Шипы";

    private static final String TEXT_ENCHANT_THORNS_HIT = "enchant.thorns.hit";

    private static final String field9208 = "Опыт";

    private static final String TEXT_ENTITY_EXPERIENCE_ORB_PICKUP = "entity.experience_orb.pickup";

    private static final double field9209 = 4.0;

    private static final String field9210 = "Копание";

    private static final String TEXT_BLOCK_ = "block.";

    private static final String field9211 = ".hit";

    private static final String field9212 = ".break";

    private static final String field9213 = "Эффекты вардена";

    public boolean operation3085(String text1) {
        return this.isEnabled() && this.field9168.operation3993(text1);
    }

    public static NoRender getInstance() {
        if (field9167 == null) {
            field9167 = new NoRender();
        }
        return field9167;
    }

    public boolean operation3087(SoundInstance value1_2) {
        if (!this.isEnabled()) {
            return false;
        } else {
            String text2 = value1_2.getId().getPath();
            if (this.field9169.operation3993(field9203) && value1_2.getCategory() == SoundCategory.RECORDS) {
                return true;
            } else if (this.field9169.operation3993(field9204) && text2.startsWith(TEXT_BLOCK_PORTAL_)) {
                return true;
            } else if (this.field9169.operation3993(field9205) && text2.startsWith(TEXT_ENTITY_WITHER_)) {
                return true;
            } else if (this.field9169.operation3993(field9206) && text2.startsWith(TEXT_ENTITY_WARDEN_)) {
                return true;
            } else if (this.field9169.operation3993(field9207) && text2.equals(TEXT_ENCHANT_THORNS_HIT)) {
                return true;
            } else {
                return !this.field9169.operation3993(field9208) || !text2.equals(TEXT_ENTITY_EXPERIENCE_ORB_PICKUP) || DELUXE_CLIENT.player != null && !((value1_2.getX() - DELUXE_CLIENT.player.getX()) * (value1_2.getX() - DELUXE_CLIENT.player.getX()) + (value1_2.getY() - DELUXE_CLIENT.player.getY()) * (value1_2.getY() - DELUXE_CLIENT.player.getY()) + (value1_2.getZ() - DELUXE_CLIENT.player.getZ()) * (value1_2.getZ() - DELUXE_CLIENT.player.getZ()) > field9209) ? this.field9169.operation3993(field9210) && text2.startsWith(TEXT_BLOCK_) && (text2.endsWith(field9211) || text2.endsWith(field9212)) : true;
            }
        }
    }

    private NoRender() {
        this.addSetting(new SeparatorSetting(field9171));
        this.field9168 = this.addSetting(new RecoveredType197(field9172, field9173, new String[] { field9174, field9175, field9176, field9177, field9178, field9179, field9180, field9181, field9182, field9183, field9184, field9185, field9186, field9187, field9188 }, field9189, field9190));
        this.addSetting(new SeparatorSetting(field9191));
        this.field9169 = this.addSetting(new RecoveredType197(field9192, field9193, new String[] { field9194, field9195, field9196, field9197, field9198, field9199, field9200 }, field9201, field9202));
    }
}
