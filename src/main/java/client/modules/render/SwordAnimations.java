package client.modules.render;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AttackAura;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType293;
import client.utils.RecoveredType45;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

@ModuleInfo(name = "SwordAnimations", description = "Позволяет изменять анимацию удара.", category = Category.RENDER)
public final class SwordAnimations extends Module {

    private static SwordAnimations field763;

    public RecoveredType311 field764;

    public RecoveredType2 field765;

    public RecoveredType2 field766;

    public RecoveredType2 field767;

    public RecoveredType2 field768;

    public RecoveredType2 field769;

    public BooleanSetting field770;

    public BooleanSetting field771;

    public RecoveredType2 field772;

    public RecoveredType2 field773;

    public RecoveredType2 field774;

    public BooleanSetting field775;

    public ColorSetting field776;

    private static final String field777 = "Тип";

    private static final String field778 = "Вариант анимации удара.";

    private static final String field779 = "Мод 1";

    private static final String field780 = "Нету";

    private static final String field781 = "Мод 1";

    private static final String field782 = "Мод 2";

    private static final String field783 = "Мод 3";

    private static final String field784 = "Мод 4";

    private static final String field785 = "Мод 5";

    private static final String field786 = "Мод 6";

    private static final String field787 = "Мод 7";

    private static final String field788 = "Мод 8";

    private static final String field789 = "Размер правой руки";

    private static final String field790 = "Масштаб предмета в правой руке.";

    private static final double field791 = 0.5;

    private static final double field792 = 1.5;

    private static final double field793 = 0.05;

    private static final String field794 = "Размер левой руки";

    private static final String field795 = "Масштаб предмета в левой руке.";

    private static final double field796 = 0.5;

    private static final double field797 = 1.5;

    private static final double field798 = 0.05;

    private static final String field799 = "Сила наклона";

    private static final String field800 = "Амплитуда наклона предмета при ударе.";

    private static final double field801 = 3.0;

    private static final double field802 = 10.0;

    private static final String field803 = "Сила";

    private static final String field804 = "Амплитуда провала руки вниз.";

    private static final double field805 = 15.0;

    private static final double field806 = 15.0;

    private static final double field807 = 0.05;

    private static final String field808 = "Скорость удара";

    private static final String field809 = "Длительность взмаха руки в тиках.";

    private static final double field810 = 6.0;

    private static final double field811 = 3.0;

    private static final double field812 = 10.0;

    private static final String field813 = "Только с аурой";

    private static final String field814 = "Анимация работает только при включённой AttackAura.";

    private static final String field815 = "Применить шейдер";

    private static final String field816 = "Применить шейдер";

    private static final String field817 = "Обводка и тень вокруг предмета в руке.";

    private static final String field818 = "Оутлайн";

    private static final String field819 = "Сила обводки.";

    private static final double field820 = 0.8;

    private static final double field821 = 0.05;

    private static final String field822 = "Заливка";

    private static final String field823 = "Заливка предмета цветом.";

    private static final double field824 = 0.05;

    private static final String field825 = "Подсветка";

    private static final String field826 = "Сила свечения вокруг предмета.";

    private static final double field827 = 0.55;

    private static final double field828 = 3.0;

    private static final double field829 = 0.05;

    private static final String field830 = "Кастомный цвет";

    private static final String field831 = "Свой цвет вместо акцента темы.";

    private static final String field832 = "Цвет";

    private static final String field833 = "Цвет обводки и тени.";

    private static final String field834 = "Нету";

    private static final float field835 = 10.0F;

    private static final float field836 = (float) Math.PI;

    private static final float field837 = 10.0F;

    private static final float field838 = 10.0F;

    private static final float field839 = 40.0F;

    private static final String field840 = "Мод 1";

    private static final String field841 = "Мод 2";

    private static final String field842 = "Мод 3";

    private static final String field843 = "Мод 4";

    private static final String field844 = "Мод 5";

    private static final String field845 = "Мод 6";

    private static final String field846 = "Мод 7";

    private static final String field847 = "Мод 8";

    private static final float field848 = 0.1F;

    private static final float field849 = -0.2F;

    private static final float field850 = 0.5F;

    private static final float field851 = -0.4F;

    private static final float field852 = -0.82F;

    private static final float field853 = 90.0F;

    private static final float field854 = -60.0F;

    private static final float field855 = -80.0F;

    private static final float field856 = 0.56F;

    private static final float field857 = -0.52F;

    private static final float field858 = -0.72F;

    private static final float field859 = 45.0F;

    private static final float field860 = (float) Math.PI;

    private static final float field861 = 4.0F;

    private static final float field862 = -20.0F;

    private static final float field863 = (float) Math.PI;

    private static final float field864 = -20.0F;

    private static final float field865 = -45.0F;

    private static final float field866 = 0.1F;

    private static final float field867 = -0.2F;

    private static final float field868 = 0.5F;

    private static final float field869 = -0.4F;

    private static final float field870 = -0.82F;

    private static final float field871 = -120.0F;

    private static final float field872 = 30.0F;

    private static final float field873 = 90.0F;

    private static final float field874 = 0.1F;

    private static final float field875 = -0.2F;

    private static final float field876 = 0.5F;

    private static final float field877 = -0.4F;

    private static final float field878 = -0.82F;

    private static final float field879 = -120.0F;

    private static final float field880 = 90.0F;

    private static final float field881 = 0.3F;

    private static final float field882 = -0.3F;

    private static final float field883 = 0.6F;

    private static final float field884 = -0.6F;

    private static final float field885 = -0.9F;

    private static final float field886 = 45.0F;

    private static final float field887 = -0.5F;

    private static final float field888 = 0.2F;

    private static final float field889 = 30.0F;

    private static final float field890 = -80.0F;

    private static final float field891 = 60.0F;

    private static final float field892 = 0.3F;

    private static final float field893 = -0.3F;

    private static final float field894 = 0.6F;

    private static final float field895 = -0.6F;

    private static final float field896 = -0.9F;

    private static final float field897 = 45.0F;

    private static final float field898 = -0.5F;

    private static final float field899 = 0.2F;

    private static final float field900 = 30.0F;

    private static final float field901 = -80.0F;

    private static final float field902 = 60.0F;

    private static final float field903 = 0.56F;

    private static final float field904 = -0.52F;

    private static final float field905 = -0.72F;

    private static final float field906 = -0.8F;

    private static final float field907 = 14.0F;

    private static final float field908 = 0.72F;

    private static final float field909 = -0.5F;

    private static final float field910 = -1.0F;

    private static final float field911 = 20.0F;

    private static final float field912 = -90.0F;

    private static final float field913 = 60.0F;

    private static final float field914 = 30.0F;

    private static final float field915 = 0.3F;

    private static final String field916 = "Мод 7";

    private static final String field917 = "Мод 7";

    public float operation749(Arm value1) {
        return !this.isEnabled() ? 1.0F : (value1 == Arm.RIGHT ? this.field765 : this.field766).getValueRestored2128();
    }

    public int operation750() {
        return this.field775.isValueRestored1601() ? this.field776.getArgbRestored5027() : RecoveredType293.field16524;
    }

    public boolean operation751() {
        return !this.field770.isValueRestored1601() || AttackAura.getInstance().isEnabled();
    }

    public boolean operation752() {
        return this.isEnabled() && this.field771.isValueRestored1601();
    }

    @Override
    protected void onDisable() {
        RecoveredType45.getInstance().operation1048();
    }

    public boolean operation755(Arm value1_2) {
        return this.isEnabled() && !this.operation766() && this.operation751() && DELUXE_CLIENT.player != null && value1_2 == DELUXE_CLIENT.player.getMainArm();
    }

    public static SwordAnimations getInstance() {
        if (field763 == null) {
            field763 = new SwordAnimations();
        }
        return field763;
    }

    public int operation758() {
        int intValue1_3 = (int) this.field769.getValueRestored2128();
        if (DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.HASTE)) {
            return intValue1_3 - (1 + DELUXE_CLIENT.player.getStatusEffect(StatusEffects.HASTE).getAmplifier());
        } else {
            return DELUXE_CLIENT.player.hasStatusEffect(StatusEffects.MINING_FATIGUE) ? intValue1_3 + (1 + DELUXE_CLIENT.player.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2 : intValue1_3;
        }
    }

    public void operation759(MatrixStack matrices1, int intValue2, float floatValue3) {
        float floatValue4 = this.field767.getValueRestored2128() * field835;
        float floatValue5 = MathHelper.sin(floatValue3 * field836);
        float floatValue6 = floatValue4 / field837 / field838 * field839;
        String text7 = this.field764.operation5073();
        switch(text7) {
            case field840:
                matrices1.translate(intValue2 * field848, 0.0F, field849);
                matrices1.translate(intValue2 * field850, field851, field852);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field853));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * field854));
                matrices1.multiply(this.operation768(intValue2).rotationDegrees(intValue2 * (field855 - floatValue4 * floatValue5)));
                break;
            case field841:
                matrices1.translate(intValue2 * field856, field857, field858);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * (field859 + MathHelper.sin(floatValue3 * floatValue3 * field860) / field861 * field862)));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * MathHelper.sin(MathHelper.sqrt(floatValue3) * field863) * field864));
                matrices1.multiply(this.operation767(intValue2, intValue2 * floatValue5 * -floatValue4));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field865));
                break;
            case field842:
                matrices1.translate(intValue2 * field866, 0.0F, field867);
                matrices1.translate(intValue2 * field868, field869, field870);
                matrices1.multiply(this.operation767(intValue2, intValue2 * field871));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * (-floatValue5 * floatValue4 + field872)));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * field873));
                break;
            case field843:
                matrices1.translate(intValue2 * field874, 0.0F, field875);
                matrices1.translate(intValue2 * field876, field877, field878);
                matrices1.multiply(this.operation767(intValue2, intValue2 * field879));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * -floatValue5 * floatValue4));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * field880));
                break;
            case field844:
                matrices1.translate(intValue2 * field881, 0.0F, field882);
                matrices1.translate(intValue2 * field883, field884, field885);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field886));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * floatValue5 * -(floatValue6 / 2.0F)));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * floatValue5 * -(floatValue6 / 2.0F)));
                matrices1.multiply(this.operation767(intValue2, intValue2 * floatValue5 * -floatValue6));
                matrices1.translate(intValue2 * field887, field888, 0.0F);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field889));
                matrices1.multiply(this.operation767(intValue2, intValue2 * field890));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field891));
                break;
            case field845:
                matrices1.translate(intValue2 * field892, 0.0F, field893);
                matrices1.translate(intValue2 * field894, field895, field896);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field897));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * floatValue5 * floatValue6));
                matrices1.multiply(this.operation767(intValue2, intValue2 * floatValue5 * -floatValue6));
                matrices1.translate(intValue2 * field898, field899, 0.0F);
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field900));
                matrices1.multiply(this.operation767(intValue2, intValue2 * field901));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field902));
                break;
            case field846:
                matrices1.translate(intValue2 * field903, field904, field905);
                matrices1.translate(0.0F, MathHelper.lerp(floatValue5, 0.0F, field906) * MathHelper.clamp((this.field768.getValueRestored2128() - 1.0F) / field907, 0.0F, 1.0F), 0.0F);
                break;
            case field847:
                matrices1.translate(intValue2 * field908, field909, field910);
                matrices1.multiply(this.operation767(intValue2, intValue2 * field911));
                matrices1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * field912));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * field913));
                matrices1.multiply(this.operation767(intValue2, intValue2 * field914));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * floatValue4 * field915));
                matrices1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * floatValue4 * floatValue5));
        }
    }

    public boolean operation761() {
        return this.isEnabled() && !this.operation766();
    }

    public boolean operation766() {
        return this.field764.operation5067(field834);
    }

    private Quaternionf operation767(int intValue1, float floatValue2) {
        return this.operation768(intValue1).rotationDegrees(floatValue2);
    }

    private RotationAxis operation768(int intValue1_2) {
        return intValue1_2 == -1 ? RotationAxis.NEGATIVE_X : RotationAxis.POSITIVE_X;
    }

    private SwordAnimations() {
        this.field764 = this.addSetting(new RecoveredType311(field777, field778, field779, field780, field781, field782, field783, field784, field785, field786, field787, field788));
        this.field765 = this.addSetting(new RecoveredType2(field789, field790, 1.0, field791, field792, field793));
        this.field766 = this.addSetting(new RecoveredType2(field794, field795, 1.0, field796, field797, field798));
        this.field767 = this.addSetting(new RecoveredType2(field799, field800, field801, 1.0, field802, 1.0));
        this.field768 = this.addSetting(new RecoveredType2(field803, field804, field805, 1.0, field806, field807));
        this.field769 = this.addSetting(new RecoveredType2(field808, field809, field810, field811, field812, 1.0));
        this.field770 = this.addSetting(new BooleanSetting(field813, field814, false));
        this.addSetting(new SeparatorSetting(field815));
        this.field771 = this.addSetting(new BooleanSetting(field816, field817, false));
        this.field772 = this.addSetting(new RecoveredType2(field818, field819, field820, 0.0, 1.0, field821));
        this.field773 = this.addSetting(new RecoveredType2(field822, field823, 0.0, 0.0, 1.0, field824));
        this.field774 = this.addSetting(new RecoveredType2(field825, field826, field827, 0.0, field828, field829));
        this.field775 = this.addSetting(new BooleanSetting(field830, field831, false));
        this.field776 = this.addSetting(new ColorSetting(field832, field833));
        this.field767.operation3277(() -> !this.field764.operation5067(field917) && !this.operation766());
        this.field769.operation3277(() -> !this.operation766());
        this.field768.operation3277(() -> this.field764.operation5067(field916));
        this.field772.operation3277(() -> this.field771.isValueRestored1601());
        this.field773.operation3277(() -> this.field771.isValueRestored1601());
        this.field774.operation3277(() -> this.field771.isValueRestored1601());
        this.field775.operation3277(() -> this.field771.isValueRestored1601());
        this.field776.operation3277(() -> this.field771.isValueRestored1601() && this.field775.isValueRestored1601());
    }
}
