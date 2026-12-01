package client.modules.render;

import client.events.RecoveredType202;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import client.utils.RecoveredType267;
import client.utils.RecoveredType282;
import client.utils.RecoveredType60;
import client.utils.RecoveredType70;
import client.utils.RecoveredType95;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;

@ModuleInfo(name = "ArmorBar", description = "Броня на уровне хотбара или над голодом ванильными текстурами.", category = Category.RENDER)
public final class ArmorBar extends Module {

    private static ArmorBar field10928;

    private static final EquipmentSlot[] field10929 = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    private static final Identifier[] field10930 = new Identifier[] { PlayerScreenHandler.EMPTY_HELMET_SLOT_TEXTURE, PlayerScreenHandler.EMPTY_CHESTPLATE_SLOT_TEXTURE, PlayerScreenHandler.EMPTY_LEGGINGS_SLOT_TEXTURE, PlayerScreenHandler.EMPTY_BOOTS_SLOT_TEXTURE };

    private static final String[] field10931 = new String[] { ArmorBar.field10985, ArmorBar.field10986, ArmorBar.field10987, ArmorBar.field10988 };

    public RecoveredType311 field10932;

    public BooleanSetting field10933;

    private final boolean[] field10934 = new boolean[4];

    private final EventListener<RecoveredType202> field10935 = value1 -> {
        if (DELUXE_CLIENT.player != null && !DELUXE_CLIENT.options.hudHidden) {
            for (int index2 = 0; index2 < 4; index2++) {
                if (this.field10932.operation5067(field10970)) {
                    this.operation3690(DELUXE_CLIENT.player.getEquippedStack(field10929[index2]), (DELUXE_CLIENT.player.getMainArm() == Arm.LEFT ? value1.getField5233() / 2.0F - field10971 - field10972 - field10973 : value1.getField5233() / 2.0F + field10974 + field10975) + field10976 + index2 * field10977, value1.getField5234() - field10978 + field10979);
                } else {
                    this.operation3690(DELUXE_CLIENT.player.getEquippedStack(field10929[index2]), value1.getField5233() / 2.0F + field10980 - field10981 + index2 * field10982, value1.getField5234() - field10983 - (Math.round(DELUXE_CLIENT.player.getHungerManager().getSaturationLevel()) > 0 ? field10984 : 0.0F));
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field10936 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && this.field10933.isValueRestored1601()) {
            for (int index2_2 = 0; index2_2 < 4; index2_2++) {
                ItemStack itemStack3 = DELUXE_CLIENT.player.getEquippedStack(field10929[index2_2]);
                if (!itemStack3.isEmpty() && itemStack3.isDamageable()) {
                    if (1.0F - (float) itemStack3.getDamage() / itemStack3.getMaxDamage() > field10968) {
                        this.field10934[index2_2] = false;
                    } else if (!this.field10934[index2_2]) {
                        this.field10934[index2_2] = true;
                        RecoveredType282.operation4872(this.category.getIcon(), field10931[index2_2], "прочность " + Math.round(field10969 * (1.0F - (float) itemStack3.getDamage() / itemStack3.getMaxDamage())) + "%, скоро сломается", true);
                        RecoveredType60.operation1334(TEXT_NOTIFY_TYPE1_ENABLED);
                    }
                } else {
                    this.field10934[index2_2] = false;
                }
            }
        }
    };

    private static final String field10937 = "Тип";

    private static final String field10938 = "Панель сбоку от хотбара.";

    private static final String field10939 = "Тип 1";

    private static final String field10940 = "Тип 1";

    private static final String field10941 = "Уведомлять о прочности";

    private static final String field10942 = "Уведомление, когда прочность элемента брони падает ниже 30%.";

    private static final String field10943 = "Тип 1";

    private static final float field10944 = 91.0F;

    private static final float field10945 = 4.0F;

    private static final float field10946 = 82.0F;

    private static final float field10947 = 91.0F;

    private static final float field10948 = 4.0F;

    private static final float field10949 = 22.0F;

    private static final String field10950 = "hud/hotbar";

    private static final String field10951 = "hud/hotbar";

    private static final float field10952 = 100.0F;

    private static final float field10953 = 5.0F;

    private static final float field10954 = 0.7F;

    private static final float field10955 = 2.5F;

    private static final float field10956 = 100.0F;

    private static final int field10957 = -12517568;

    private static final float field10958 = 100.0F;

    private static final int field10959 = -50384;

    private static final int field10960 = -16777216;

    private static final int field10961 = -16777216;

    private static final int field10962 = -16777216;

    private static final int field10963 = -16777216;

    private static final float field10964 = 91.0F;

    private static final float field10965 = 70.0F;

    private static final float field10966 = 57.0F;

    private static final float field10967 = 10.0F;

    private static final float field10968 = 0.3F;

    private static final float field10969 = 100.0F;

    private static final String TEXT_NOTIFY_TYPE1_ENABLED = "notify_type1_enabled";

    private static final String field10970 = "Тип 1";

    private static final float field10971 = 91.0F;

    private static final float field10972 = 4.0F;

    private static final float field10973 = 82.0F;

    private static final float field10974 = 91.0F;

    private static final float field10975 = 4.0F;

    private static final float field10976 = 3.0F;

    private static final float field10977 = 20.0F;

    private static final float field10978 = 22.0F;

    private static final float field10979 = 3.0F;

    private static final float field10980 = 91.0F;

    private static final float field10981 = 70.0F;

    private static final float field10982 = 18.0F;

    private static final float field10983 = 57.0F;

    private static final float field10984 = 10.0F;

    private static final String field10985 = "Шлем";

    private static final String field10986 = "Нагрудник";

    private static final String field10987 = "Поножи";

    private static final String field10988 = "Ботинки";

    private void operation3690(ItemStack itemStack1, float floatValue2, float floatValue3) {
        if (!itemStack1.isEmpty() && itemStack1.isDamageable()) {
            float floatValue4 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
            String text5 = Math.round(field10952 * (1.0F - (float) itemStack1.getDamage() / itemStack1.getMaxDamage())) + "%";
            float floatValue6 = field10953 * floatValue4;
            float floatValue7 = field10954 * floatValue4;
            float floatValue8 = (floatValue2 + 1.0F) * floatValue4;
            float floatValue9 = (floatValue3 + field10955) * floatValue4 - floatValue6 / 2.0F;
            int intValue10 = Math.round(field10956 * (1.0F - (float) itemStack1.getDamage() / itemStack1.getMaxDamage())) > 50 ? field10957 : (Math.round(field10958 * (1.0F - (float) itemStack1.getDamage() / itemStack1.getMaxDamage())) > 30 ? -20440 : field10959);
            RecoveredType267.operation4839(RecoveredType95.BOLD, text5, floatValue8 - floatValue7, floatValue9, floatValue6, field10960);
            RecoveredType267.operation4839(RecoveredType95.BOLD, text5, floatValue8 + floatValue7, floatValue9, floatValue6, field10961);
            RecoveredType267.operation4839(RecoveredType95.BOLD, text5, floatValue8, floatValue9 - floatValue7, floatValue6, field10962);
            RecoveredType267.operation4839(RecoveredType95.BOLD, text5, floatValue8, floatValue9 + floatValue7, floatValue6, field10963);
            RecoveredType267.operation4839(RecoveredType95.BOLD, text5, floatValue8, floatValue9, floatValue6, intValue10);
        }
    }

    public void operation3691(DrawContext drawContext1, RenderTickCounter value2) {
        if (DELUXE_CLIENT.player != null) {
            if (this.field10932.operation5067(field10943)) {
                this.operation3694(drawContext1);
            } else {
                this.operation3696(drawContext1);
            }
        }
    }

    private ArmorBar() {
        this.field10932 = this.addSetting(new RecoveredType311(field10937, field10938, field10939, field10940));
        this.field10932.operation3277(() -> false);
        this.field10933 = this.addSetting(new BooleanSetting(field10941, field10942, true));
    }

    private void operation3694(DrawContext drawContext1_2) {
        float floatValue2_2 = DELUXE_CLIENT.player.getMainArm() == Arm.LEFT ? drawContext1_2.getScaledWindowWidth() / 2.0F - field10944 - field10945 - field10946 : drawContext1_2.getScaledWindowWidth() / 2.0F + field10947 + field10948;
        float floatValue3_2 = drawContext1_2.getScaledWindowHeight() - field10949;
        drawContext1_2.drawGuiTexture(RenderPipelines.GUI_TEXTURED, Identifier.ofVanilla(field10950), 182, 22, 0, 0, (int) floatValue2_2, (int) floatValue3_2, 81, 22);
        drawContext1_2.drawGuiTexture(RenderPipelines.GUI_TEXTURED, Identifier.ofVanilla(field10951), 182, 22, 181, 0, (int) floatValue2_2 + 81, (int) floatValue3_2, 1, 22);
        for (int index4 = 0; index4 < 4; index4++) {
            drawContext1_2.drawItem(DELUXE_CLIENT.player.getEquippedStack(field10929[index4]), (int) floatValue2_2 + 3 + index4 * 20, (int) floatValue3_2 + 3);
            if (!DELUXE_CLIENT.player.getEquippedStack(field10929[index4]).isEmpty()) {
                drawContext1_2.drawStackOverlay(DELUXE_CLIENT.textRenderer, DELUXE_CLIENT.player.getEquippedStack(field10929[index4]), (int) floatValue2_2 + 3 + index4 * 20, (int) floatValue3_2 + 3);
            }
        }
    }

    public static ArmorBar getInstance() {
        if (field10928 == null) {
            field10928 = new ArmorBar();
        }
        return field10928;
    }

    private void operation3696(DrawContext drawContext1_3) {
        float floatValue2_3 = drawContext1_3.getScaledWindowWidth() / 2.0F + field10964 - field10965;
        float floatValue3_3 = drawContext1_3.getScaledWindowHeight() - field10966 - (Math.round(DELUXE_CLIENT.player.getHungerManager().getSaturationLevel()) > 0 ? field10967 : 0.0F);
        for (int index4_2 = 0; index4_2 < 4; index4_2++) {
            if (DELUXE_CLIENT.player.getEquippedStack(field10929[index4_2]).isEmpty()) {
                drawContext1_3.drawGuiTexture(RenderPipelines.GUI_TEXTURED, field10930[index4_2], (int) floatValue2_3 + index4_2 * 18, (int) floatValue3_3, 16, 16);
            } else {
                drawContext1_3.drawItem(DELUXE_CLIENT.player.getEquippedStack(field10929[index4_2]), (int) floatValue2_3 + index4_2 * 18, (int) floatValue3_3);
                drawContext1_3.drawStackOverlay(DELUXE_CLIENT.textRenderer, DELUXE_CLIENT.player.getEquippedStack(field10929[index4_2]), (int) floatValue2_3 + index4_2 * 18, (int) floatValue3_3);
            }
        }
    }
}
