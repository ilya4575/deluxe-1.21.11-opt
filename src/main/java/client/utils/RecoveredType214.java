package client.utils;

import client.modules.player.ServerHelper;
import client.settings.KeybindSetting;
import client.settings.TextSetting;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public final class RecoveredType214 {

    static final String field13672 = "assets/deluxe/textures/gui/presets/logo.png";

    static final String field13673 = "assets/deluxe/textures/gui/presets/chip.png";

    static final String field13674 = "assets/deluxe/textures/gui/presets/search.png";

    static final String field13675 = "assets/deluxe/textures/gui/presets/keyboard_dim.png";

    static final String field13676 = "assets/deluxe/textures/gui/presets/keyboard_on.png";

    static final String field13677 = "assets/deluxe/textures/gui/presets/toggle.png";

    static final String field13678 = "assets/deluxe/textures/gui/presets/trash.png";

    static final String field13679 = "assets/deluxe/textures/gui/presets/chip_small.png";

    static final String field13680 = "assets/deluxe/textures/gui/presets/potion_add.png";

    static final String field13681 = "assets/deluxe/textures/gui/presets/search_small.png";

    private static RecoveredType214 field13682;

    private RecoveredType220 field13683;

    private boolean field13684;

    private long field13685;

    private static final long field13686 = 300L;

    private static final float field13687 = 14.0F;

    private static final float field13688 = 14.0F;

    private static final int field13689 = -16777216;

    private static final float field13690 = 255.0F;

    private static final float field13691 = 0.005F;

    private static final float field13692 = 0.6F;

    private static final float field13693 = 0.6F;

    private static final float field13694 = 12.0F;

    private static final float field13695 = 0.35F;

    private static final float field13696 = 0.06F;

    private static final String field13697 = "assets/deluxe/textures/gui/presets/logo.png";

    private static final float field13698 = 8.0F;

    private static final String TEXT_DELUXE_CLIENT = "cracked by t.me/readysrs";

    private static final float field13699 = 3.43F;

    private static final float field13700 = 23.0F;

    private static final float field13701 = 5.33F;

    private static final float field13702 = 4.33F;

    private static final String TEXT_DELUXE_CLIENT_2 = "cracked by t.me/readysrs";

    private static final float field13703 = 8.0F;

    private static final String TEXT_DELUXE_CLIENT_3 = "cracked by t.me/readysrs";

    private static final float field13704 = 3.43F;

    private static final float field13705 = 8.0F;

    private static final float field13706 = 22.7F;

    private static final float field13707 = 3.43F;

    private static final String TEXT_BETA_1_21_11 = "Beta 1.21.11";

    private static final float field13708 = 8.0F;

    private static final String TEXT_DELUXE_CLIENT_4 = "cracked by t.me/readysrs";

    private static final float field13709 = 3.43F;

    private static final float field13710 = 9.0F;

    private static final float field13711 = 17.3F;

    private static final float field13712 = 3.43F;

    private static final float field13713 = 0.4F;

    private static final float field13714 = 8.0F;

    private static final float field13715 = 6.67F;

    private static final float field13716 = 6.33F;

    private static final float field13717 = 4.2F;

    private static final float field13718 = 0.1F;

    private static final float field13719 = 8.0F;

    private static final float field13720 = 6.67F;

    private static final float field13721 = 15.33F;

    private static final float field13722 = 5.33F;

    private static final float field13723 = 23.33F;

    private static final float field13724 = 4.2F;

    private static final float field13725 = 8.0F;

    private static final float field13726 = 6.67F;

    private static final float field13727 = 4.2F;

    private static final float field13728 = 0.35F;

    private static final float field13729 = 5.0F;

    private static final float field13730 = 8.0F;

    private static final float field13731 = 6.67F;

    private static final float field13732 = 40.0F;

    private static final float field13733 = 0.33F;

    private static final float field13734 = 0.03F;

    private static final float field13735 = 0.05F;

    private static final float field13736 = 0.35F;

    private static final float field13737 = 0.06F;

    private static final float field13738 = 0.13F;

    private static final float field13739 = 2.5F;

    private static final float field13740 = 5.5F;

    private static final float field13741 = 3.33F;

    private static final float field13742 = 1.67F;

    private static final float field13743 = 3.33F;

    private static final float field13744 = 0.24F;

    private static final float field13745 = 263.0F;

    private static final float field13746 = 133.33F;

    private static final float field13747 = 166.0F;

    private static final float field13748 = 133.33F;

    private static final float field13749 = 5.7F;

    private static final float field13750 = 172.0F;

    private static final float field13751 = 91.0F;

    private static final float field13752 = 133.33F;

    private static final float field13753 = 5.7F;

    private static final float field13754 = 166.0F;

    private static final float field13755 = 133.33F;

    private static final float field13756 = 172.0F;

    private static final float field13757 = 91.0F;

    private static final float field13758 = 133.33F;

    private static final float field13759 = 166.0F;

    private static final String field13760 = "Создание пресета";

    private static final String TEXT_POTION_COMBINER = "Potion Combiner";

    private static final String field13761 = "Выбрасывает указанные зелья из инвентаря по нажатию указанной вами клавиши";

    private static final float field13762 = 136.0F;

    private static final float field13763 = 151.33F;

    private static final float field13764 = 172.0F;

    private static final float field13765 = 91.0F;

    private static final String field13766 = "Настройки пресетов";

    private static final String field13767 = "Ваши пресеты";

    private static final String field13768 = "Созданные вами ранее пресеты системы Potion Combiner";

    private static final float field13769 = 80.0F;

    private static final float field13770 = 75.0F;

    private static final String field13771 = "Имя пресета";

    private static final float field13772 = 6.67F;

    private static final float field13773 = 46.67F;

    private static final float field13774 = 4.2F;

    private static final String field13775 = "Уникальное имя данного пресета";

    private static final float field13776 = 6.67F;

    private static final float field13777 = 52.33F;

    private static final float field13778 = 4.2F;

    private static final float field13779 = 0.35F;

    private static final float field13780 = 6.67F;

    private static final float field13781 = 60.0F;

    private static final float field13782 = 151.33F;

    private static final float field13783 = 9.0F;

    private static final String field13784 = "pc:name";

    private static final String field13785 = "Горячая клавиша";

    private static final float field13786 = 6.67F;

    private static final float field13787 = 74.33F;

    private static final float field13788 = 4.2F;

    private static final String field13789 = "Зелье выбрасываются при нажатии бинда";

    private static final float field13790 = 6.67F;

    private static final float field13791 = 80.0F;

    private static final float field13792 = 4.2F;

    private static final float field13793 = 0.35F;

    private static final float field13794 = 134.0F;

    private static final float field13795 = 76.0F;

    private static final float field13796 = 30.0F;

    private static final String field13797 = "pc:draftbind";

    private static final float field13798 = 6.67F;

    private static final float field13799 = 22.0F;

    private static final float field13800 = 90.0F;

    private static final float field13801 = 19.67F;

    private static final float field13802 = 19.67F;

    private static final float field13803 = 3.33F;

    private static final float field13804 = 0.05F;

    private static final float field13805 = 19.67F;

    private static final float field13806 = 19.67F;

    private static final float field13807 = 3.33F;

    private static final float field13808 = 0.35F;

    private static final float field13809 = 0.19F;

    private static final float field13810 = 0.06F;

    private static final float field13811 = 0.13F;

    private static final float field13812 = 19.67F;

    private static final float field13813 = 19.67F;

    private static final float field13814 = 4.33F;

    private static final float field13815 = 4.17F;

    private static final float field13816 = 11.0F;

    private static final float field13817 = 19.67F;

    private static final float field13818 = 19.67F;

    private static final float field13819 = 19.67F;

    private static final float field13820 = 19.67F;

    private static final String field13821 = "pc:save";

    private static final float field13822 = 6.67F;

    private static final float field13823 = 116.33F;

    private static final float field13824 = 151.33F;

    private static final float field13825 = 11.0F;

    private static final float field13826 = 6.67F;

    private static final float field13827 = 116.33F;

    private static final float field13828 = 151.33F;

    private static final float field13829 = 11.0F;

    private static final float field13830 = 0.02F;

    private static final float field13831 = 0.03F;

    private static final float field13832 = 6.67F;

    private static final float field13833 = 116.33F;

    private static final float field13834 = 151.33F;

    private static final float field13835 = 11.0F;

    private static final float field13836 = 0.35F;

    private static final float field13837 = 0.06F;

    private static final float field13838 = 0.14F;

    private static final String field13839 = "Сохранить пресет";

    private static final float field13840 = 6.67F;

    private static final float field13841 = 151.33F;

    private static final String field13842 = "Сохранить пресет";

    private static final float field13843 = 4.2F;

    private static final float field13844 = 119.33F;

    private static final float field13845 = 4.2F;

    private static final float field13846 = 0.45F;

    private static final float field13847 = 6.67F;

    private static final float field13848 = 116.33F;

    private static final float field13849 = 151.33F;

    private static final float field13850 = 11.0F;

    private static final float field13851 = 172.0F;

    private static final String field13852 = "pc:dropdown";

    private static final float field13853 = 0.005F;

    private static final float field13854 = 80.0F;

    private static final float field13855 = 27.33F;

    private static final String field13856 = "pc:dropdown";

    private static final String field13857 = "assets/deluxe/textures/gui/presets/keyboard_on.png";

    private static final String field13858 = "assets/deluxe/textures/gui/presets/keyboard_dim.png";

    private static final float field13859 = 3.33F;

    private static final float field13860 = 3.33F;

    private static final float field13861 = 8.0F;

    private static final String field13862 = "...";

    private static final String TEXT_PRESS_KEY = "Press key";

    private static final float field13863 = 5.67F;

    private static final float field13864 = 0.33F;

    private static final float field13865 = 4.0F;

    private static final float field13866 = 0.2F;

    private static final float field13867 = 0.3F;

    private static final float field13868 = 8.0F;

    private static final float field13869 = 8.0F;

    private static final float field13870 = 45.0F;

    private static final float field13871 = 133.33F;

    private static final float field13872 = 47.0F;

    private static final float field13873 = 91.0F;

    private static final float field13874 = 16.0F;

    private static final String field13875 = "Пресетов пока нет";

    private static final float field13876 = 91.0F;

    private static final String field13877 = "Пресетов пока нет";

    private static final float field13878 = 4.0F;

    private static final float field13879 = 8.0F;

    private static final float field13880 = 4.0F;

    private static final float field13881 = 0.2F;

    private static final float field13882 = 89.0F;

    private static final float field13883 = 89.0F;

    private static final float field13884 = 89.0F;

    private static final float field13885 = 16.0F;

    private static final float field13886 = 15.5F;

    private static final float field13887 = 8.0F;

    private static final float field13888 = 3.8F;

    private static final float field13889 = 0.5F;

    private static final float field13890 = 5.5F;

    private static final float field13891 = 8.5F;

    private static final float field13892 = 8.5F;

    private static final float field13893 = 29.0F;

    private static final float field13894 = 8.0F;

    private static final float field13895 = 0.83F;

    private static final float field13896 = 7.0F;

    private static final float field13897 = 0.4F;

    private static final float field13898 = 18.0F;

    private static final float field13899 = 46.0F;

    private static final float field13900 = 64.67F;

    private static final float field13901 = 74.67F;

    private static final float field13902 = 8.67F;

    private static final float field13903 = 8.67F;

    private static final float field13904 = 0.05F;

    private static final float field13905 = 8.67F;

    private static final float field13906 = 8.67F;

    private static final float field13907 = 0.35F;

    private static final float field13908 = 0.06F;

    private static final float field13909 = 0.13F;

    private static final float field13910 = 8.67F;

    private static final float field13911 = 8.67F;

    private static final String field13912 = "O";

    private static final String field13913 = "N";

    private static final float field13914 = 4.33F;

    private static final float field13915 = 4.33F;

    private static final float field13916 = 4.5F;

    private static final float field13917 = 8.67F;

    private static final float field13918 = 8.67F;

    private static final float field13919 = 8.67F;

    private static final float field13920 = 8.67F;

    private static final float field13921 = 0.05F;

    private static final float field13922 = 8.67F;

    private static final float field13923 = 8.67F;

    private static final float field13924 = 0.35F;

    private static final float field13925 = 0.06F;

    private static final float field13926 = 0.13F;

    private static final float field13927 = 8.67F;

    private static final float field13928 = 8.67F;

    private static final String field13929 = "P";

    private static final float field13930 = 4.33F;

    private static final float field13931 = 4.33F;

    private static final float field13932 = 4.5F;

    private static final float field13933 = 8.67F;

    private static final float field13934 = 8.67F;

    private static final float field13935 = 8.67F;

    private static final float field13936 = 8.67F;

    private static final float field13937 = 8.67F;

    private static final float field13938 = 8.67F;

    private static final float field13939 = 0.6F;

    private static final float field13940 = 8.0F;

    private static final float field13941 = 99999.0F;

    private static final float field13942 = 99999.0F;

    private static final float field13943 = 74.0F;

    private static final float field13944 = 78.67F;

    private static final float field13945 = 3.0F;

    private static final float field13946 = 3.0F;

    private static final float field13947 = 0.05F;

    private static final String field13948 = "Ваши зелья";

    private static final float field13949 = 5.5F;

    private static final float field13950 = 5.0F;

    private static final float field13951 = 2.8F;

    private static final float field13952 = 0.1F;

    private static final String field13953 = "Текущие зелья";

    private static final float field13954 = 5.5F;

    private static final float field13955 = 10.0F;

    private static final float field13956 = 4.2F;

    private static final float field13957 = 5.5F;

    private static final float field13958 = 18.33F;

    private static final float field13959 = 63.0F;

    private static final float field13960 = 9.0F;

    private static final String field13961 = "pc:psearch";

    private static final float field13962 = 5.5F;

    private static final float field13963 = 32.33F;

    private static final float field13964 = 63.0F;

    private static final float field13965 = 0.33F;

    private static final float field13966 = 0.03F;

    private static final float field13967 = 36.33F;

    private static final float field13968 = 40.0F;

    private static final float field13969 = 7.33F;

    private static final String field13970 = "Зелий нет";

    private static final float field13971 = 12.0F;

    private static final float field13972 = 3.67F;

    private static final float field13973 = 0.2F;

    private static final float field13974 = 4.0F;

    private static final float field13975 = 4.0F;

    private static final float field13976 = 7.33F;

    private static final float field13977 = 6.0F;

    private static final float field13978 = 3.5F;

    private static final float field13979 = 9.5F;

    private static final float field13980 = 7.33F;

    private static final float field13981 = 0.005F;

    private static final float field13982 = 3.5F;

    private static final float field13983 = 9.5F;

    private static final float field13984 = 7.0F;

    private static final float field13985 = 0.08F;

    private static final float field13986 = 5.5F;

    private static final float field13987 = 4.67F;

    private static final float field13988 = 12.5F;

    private static final float field13989 = 19.5F;

    private static final float field13990 = 7.33F;

    private static final float field13991 = 12.5F;

    private static final float field13992 = 0.33F;

    private static final float field13993 = 3.67F;

    private static final float field13994 = 3.5F;

    private static final float field13995 = 9.5F;

    private static final float field13996 = 7.33F;

    private static final float field13997 = 67.67F;

    private static final float field13998 = 11.0F;

    private static final float field13999 = 0.67F;

    private static final float field14000 = 11.0F;

    private static final float field14001 = 3.0F;

    private static final float field14002 = 0.35F;

    private void operation4403(RecoveredType22 value1, KeybindSetting value2, float floatValue3, float floatValue4, float floatValue5, boolean flag6, String text7) {
        boolean flag8 = value1.field1166 == value2;
        RecoveredType94.operation3324(!value2.operation1984() && !flag8 ? field13858 : field13857, floatValue3, floatValue4, field13859 * value1.field1149, field13860 * value1.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F));
        RecoveredType94.operation3414(value1.field1148, floatValue3, floatValue4 - 2.0F * value1.field1149, floatValue5 * value1.field1149, field13861 * value1.field1149);
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, flag8 ? field13862 : (value2.operation1984() ? value2.operation1981().toUpperCase() : TEXT_PRESS_KEY), floatValue3 + field13863 * value1.field1149, floatValue4 - field13864 * value1.field1149, field13865 * value1.field1149, !flag8 && !value2.operation1984() ? RecoveredType293.operation4922(RecoveredType293.field16518, field13866 + field13867 * value1.operation860(text7, flag6 && RecoveredType293.operation4920(value1.field1150, value1.field1151, floatValue3 - 1.0F * value1.field1149, floatValue4 - 2.0F * value1.field1149, floatValue5 * value1.field1149, field13868 * value1.field1149))) : RecoveredType293.field16524);
        RecoveredType94.operation3311(value1.field1148);
        if (flag6) {
            value1.operation859(floatValue3 - 1.0F * value1.field1149, floatValue4 - 2.0F * value1.field1149, floatValue5 * value1.field1149, field13869 * value1.field1149, null, () -> value1.field1166 = value2, () -> value2.operation1980(-1));
        }
    }

    public void operation4404(RecoveredType22 value1_2, float floatValue2, float floatValue3_2, float floatValue4_2, float floatValue5_2) {
        if (!(floatValue4_2 < field13691)) {
            value1_2.field1161 = value1_2.field1160.size();
            RecoveredType94.operation3371(0.0F, 0.0F, floatValue2, floatValue3_2, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1283, floatValue4_2));
            if (this.field13684 && floatValue4_2 > field13692) {
                value1_2.operation838(0.0F, 0.0F, floatValue2, floatValue3_2, null, () -> this.operation4425());
            }
            RecoveredType94.operation3339(floatValue4_2);
            this.operation4407(value1_2, floatValue2, floatValue3_2, this.field13684 && floatValue4_2 > field13693, floatValue5_2, (1.0F - floatValue4_2) * field13694 * value1_2.field1149);
            RecoveredType94.operation3415();
        }
    }

    public boolean isField13684() {
        return this.field13684;
    }

    public static void operation4406(RecoveredType22 value0, float floatValue1, float floatValue2_2) {
        RecoveredType94.operation3324(field13697, floatValue1 / 2.0F - (field13698 + RecoveredType267.operation4834(RecoveredType95.BOLD, TEXT_DELUXE_CLIENT, field13699 * value0.field1149) / value0.field1149) * value0.field1149 / 2.0F, floatValue2_2 - field13700 * value0.field1149, field13701 * value0.field1149, field13702 * value0.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F));
        RecoveredType267.operation4839(RecoveredType95.BOLD, TEXT_DELUXE_CLIENT_2, floatValue1 / 2.0F - (field13703 + RecoveredType267.operation4834(RecoveredType95.BOLD, TEXT_DELUXE_CLIENT_3, field13704 * value0.field1149) / value0.field1149) * value0.field1149 / 2.0F + field13705 * value0.field1149, floatValue2_2 - field13706 * value0.field1149, field13707 * value0.field1149, RecoveredType293.field16524);
        RecoveredType267.operation4839(RecoveredType95.SEMI, TEXT_BETA_1_21_11, floatValue1 / 2.0F - (field13708 + RecoveredType267.operation4834(RecoveredType95.BOLD, TEXT_DELUXE_CLIENT_4, field13709 * value0.field1149) / value0.field1149) * value0.field1149 / 2.0F + field13710 * value0.field1149, floatValue2_2 - field13711 * value0.field1149, field13712 * value0.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13713));
    }

    private void operation4407(RecoveredType22 value1_3, float floatValue2_3, float floatValue3_3, boolean flag4, float floatValue5_3, float floatValue6) {
        RecoveredType104 value7 = RecoveredType104.getInstance();
        float floatValue8_2 = (floatValue2_3 - field13745 * value1_3.field1149) / 2.0F;
        float floatValue9_2 = (floatValue3_3 - field13746 * value1_3.field1149) / 2.0F + floatValue6;
        long timestamp10 = System.currentTimeMillis();
        operation4415(floatValue8_2, floatValue9_2, field13747 * value1_3.field1149, field13748 * value1_3.field1149, field13749 * value1_3.field1149, value1_3.field1149);
        operation4415(floatValue8_2 + field13750 * value1_3.field1149, floatValue9_2, field13751 * value1_3.field1149, field13752 * value1_3.field1149, field13753 * value1_3.field1149, value1_3.field1149);
        if (flag4) {
            value1_3.operation838(floatValue8_2, floatValue9_2, field13754 * value1_3.field1149, field13755 * value1_3.field1149, null, () -> {
            });
        }
        if (flag4) {
            value1_3.operation838(floatValue8_2 + field13756 * value1_3.field1149, floatValue9_2, field13757 * value1_3.field1149, field13758 * value1_3.field1149, null, () -> {
            });
        }
        operation4421(value1_3, floatValue8_2, floatValue9_2, field13759 * value1_3.field1149, field13760, false, TEXT_POTION_COMBINER, field13761, field13762, field13763);
        operation4421(value1_3, floatValue8_2 + field13764 * value1_3.field1149, floatValue9_2, field13765 * value1_3.field1149, field13766, true, field13767, field13768, field13769, field13770);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field13771, floatValue8_2 + field13772 * value1_3.field1149, floatValue9_2 + field13773 * value1_3.field1149, field13774 * value1_3.field1149, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field13775, floatValue8_2 + field13776 * value1_3.field1149, floatValue9_2 + field13777 * value1_3.field1149, field13778 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13779));
        operation4427(value1_3, value7.field10670, floatValue8_2 + field13780 * value1_3.field1149, floatValue9_2 + field13781 * value1_3.field1149, field13782 * value1_3.field1149, field13783 * value1_3.field1149, flag4, field13784);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field13785, floatValue8_2 + field13786 * value1_3.field1149, floatValue9_2 + field13787 * value1_3.field1149, field13788 * value1_3.field1149, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field13789, floatValue8_2 + field13790 * value1_3.field1149, floatValue9_2 + field13791 * value1_3.field1149, field13792 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13793));
        this.operation4403(value1_3, value7.field10672, floatValue8_2 + field13794 * value1_3.field1149, floatValue9_2 + field13795 * value1_3.field1149, field13796, flag4, field13797);
        for (int index12 = 0; index12 < 7; index12++) {
            float floatValue13 = floatValue8_2 + field13798 * value1_3.field1149 + index12 * field13799 * value1_3.field1149;
            float floatValue14 = floatValue9_2 + field13800 * value1_3.field1149;
            RecoveredType94.operation3371(floatValue13, floatValue14, field13801 * value1_3.field1149, field13802 * value1_3.field1149, field13803 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13804));
            RecoveredType94.operation3397(floatValue13, floatValue14, field13805 * value1_3.field1149, field13806 * value1_3.field1149, field13807 * value1_3.field1149, field13808 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, index12 == 6 ? field13809 : field13810 + field13811 * value1_3.operation860("pc:slot:" + index12, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue13, floatValue14, field13812 * value1_3.field1149, field13813 * value1_3.field1149))));
            if (index12 < 6 && !value7.field10673[index12].isEmpty()) {
                RecoveredType86.operation1554(value7.field10673[index12], floatValue13 + field13814 * value1_3.field1149, floatValue14 + field13815 * value1_3.field1149, field13816 * value1_3.field1149, RecoveredType63.noDecorations(operation4416()));
            }
            if (index12 < 6 && value7.field10674[index12] != null) {
                value1_3.operation852(value7.field10674[index12], floatValue13, floatValue14, field13817 * value1_3.field1149, field13818 * value1_3.field1149);
            }
            int index15 = index12;
            if (flag4) {
                value1_3.operation838(floatValue13, floatValue14, field13819 * value1_3.field1149, field13820 * value1_3.field1149, null, () -> {
                    if (index15 < 6 && !value7.field10673[index15].isEmpty()) {
                        value7.field10673[index15] = ItemStack.EMPTY;
                        value7.field10674[index15] = null;
                    } else {
                        value7.field10675 = index15 < 6 ? index15 : value7.operation3636();
                    }
                });
            }
        }
        float floatValue16 = value1_3.operation860(field13821, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue8_2 + field13822 * value1_3.field1149, floatValue9_2 + field13823 * value1_3.field1149, field13824 * value1_3.field1149, field13825 * value1_3.field1149));
        RecoveredType94.operation3371(floatValue8_2 + field13826 * value1_3.field1149, floatValue9_2 + field13827 * value1_3.field1149, field13828 * value1_3.field1149, field13829 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13830 + field13831 * floatValue16));
        RecoveredType94.operation3397(floatValue8_2 + field13832 * value1_3.field1149, floatValue9_2 + field13833 * value1_3.field1149, field13834 * value1_3.field1149, field13835 * value1_3.field1149, 2.0F * value1_3.field1149, field13836 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13837 + field13838 * floatValue16));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field13839, floatValue8_2 + field13840 * value1_3.field1149 + (field13841 * value1_3.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field13842, field13843 * value1_3.field1149)) / 2.0F, floatValue9_2 + field13844 * value1_3.field1149, field13845 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field13846 * floatValue16));
        if (flag4) {
            value1_3.operation838(floatValue8_2 + field13847 * value1_3.field1149, floatValue9_2 + field13848 * value1_3.field1149, field13849 * value1_3.field1149, field13850 * value1_3.field1149, null, () -> value7.operation3633());
        }
        this.operation4411(value1_3, value7, floatValue8_2 + field13851 * value1_3.field1149, floatValue9_2, flag4, floatValue5_3);
        if (value7.field10675 < 0 && !(value1_3.operation825(field13852, value7.field10675 >= 0) > field13853)) {
            value7.field10679 = null;
        } else {
            this.operation4430(value1_3, value7, floatValue8_2 - field13854 * value1_3.field1149, floatValue9_2 + field13855 * value1_3.field1149, flag4 && value7.field10675 >= 0, floatValue5_3, value1_3.operation825(field13856, value7.field10675 >= 0));
        }
    }

    public static RecoveredType214 getInstance() {
        if (field13682 == null) {
            field13682 = new RecoveredType214();
        }
        return field13682;
    }

    public void operation4409() {
        if (!this.field13684) {
            this.field13684 = true;
            this.field13685 = System.currentTimeMillis();
        }
    }

    public float operation4410() {
        this.field13683.operation4384(this.field13684 ? 1.0 : 0.0);
        return (float) this.field13683.operation4387();
    }

    private void operation4411(RecoveredType22 value1_4, RecoveredType104 value2_2, float floatValue3_4, float floatValue4_3, boolean flag5, float floatValue6_2) {
        float floatValue7_2 = floatValue4_3 + field13870 * value1_4.field1149;
        float floatValue8_3 = field13871 * value1_4.field1149 - field13872 * value1_4.field1149;
        value2_2.field10680 = new float[] { floatValue3_4, floatValue7_2, field13873 * value1_4.field1149, floatValue8_3 };
        value2_2.field10678.field711 = Math.max(0.0F, value2_2.field10676.size() * field13874 * value1_4.field1149 - floatValue8_3);
        value2_2.field10678.operation688(floatValue6_2);
        if (value2_2.field10676.isEmpty()) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, field13875, floatValue3_4 + (field13876 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, field13877, field13878 * value1_4.field1149)) / 2.0F, floatValue7_2 + field13879 * value1_4.field1149, field13880 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13881));
        }
        RecoveredType94.operation3414(value1_4.field1148, floatValue3_4 + 2.0F * value1_4.field1149, floatValue7_2, field13882 * value1_4.field1149, floatValue8_3);
        RecoveredType195.operation4257(floatValue3_4 + 2.0F * value1_4.field1149, floatValue7_2, field13883 * value1_4.field1149, floatValue8_3, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149);
        float[] floatValue9_3 = new float[] { floatValue3_4 + 2.0F * value1_4.field1149, floatValue7_2, field13884 * value1_4.field1149, floatValue8_3 };
        for (int index10 = 0; index10 < value2_2.field10676.size(); index10++) {
            RecoveredType104.NestedType497 value11 = value2_2.field10676.get(index10);
            float floatValue12 = floatValue7_2 + index10 * field13885 * value1_4.field1149 - value2_2.field10678.operation689();
            if (!(floatValue12 + field13886 * value1_4.field1149 < floatValue7_2 - 2.0F) && !(floatValue12 > floatValue7_2 + floatValue8_3 + 2.0F)) {
                RecoveredType267.operation4839(RecoveredType95.SEMI, value11.field10691, floatValue3_4 + field13887 * value1_4.field1149, floatValue12, field13888 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, value11.field10692 ? 1.0F : field13889));
                float floatValue13_2 = floatValue12 + field13890 * value1_4.field1149;
                float floatValue14_2 = value11.field10694.size() <= 1 ? field13891 : Math.min(field13892, field13893 / (Math.min(5, value11.field10694.size()) - 1));
                for (int index15_2 = 0; index15_2 < Math.min(5, value11.field10694.size()); index15_2++) {
                    RecoveredType86.operation1554(value11.field10694.get(index15_2).operation3640(), floatValue3_4 + field13894 * value1_4.field1149 + index15_2 * floatValue14_2 * value1_4.field1149, floatValue13_2 + field13895 * value1_4.field1149, field13896 * value1_4.field1149, RecoveredType63.noDecorations(operation4416() * (value11.field10692 ? 1.0F : field13897)));
                }
                this.operation4403(value1_4, value11.field10693, floatValue3_4 + (field13898 + (Math.min(5, value11.field10694.size()) - 1) * floatValue14_2) * value1_4.field1149, floatValue13_2 + 2.0F * value1_4.field1149, field13899 - (Math.min(5, value11.field10694.size()) - 1) * floatValue14_2, flag5, "pc:prb:" + index10);
                float floatValue18 = floatValue3_4 + field13900 * value1_4.field1149;
                float floatValue16_2 = floatValue3_4 + field13901 * value1_4.field1149;
                RecoveredType94.operation3371(floatValue18, floatValue13_2, field13902 * value1_4.field1149, field13903 * value1_4.field1149, 2.0F * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13904));
                RecoveredType94.operation3397(floatValue18, floatValue13_2, field13905 * value1_4.field1149, field13906 * value1_4.field1149, 2.0F * value1_4.field1149, field13907 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13908 + field13909 * value1_4.operation860("pc:tgh:" + index10, flag5 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue18, floatValue13_2, field13910 * value1_4.field1149, field13911 * value1_4.field1149))));
                value1_4.operation822(value11.field10692 ? field13912 : field13913, floatValue18 + field13914 * value1_4.field1149, floatValue13_2 + field13915 * value1_4.field1149, field13916 * value1_4.field1149, value11.field10692 ? RecoveredType293.field16524 : RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16518, value1_4.operation860("pc:tgh:" + index10, flag5 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue18, floatValue13_2, field13917 * value1_4.field1149, field13918 * value1_4.field1149))));
                RecoveredType94.operation3371(floatValue16_2, floatValue13_2, field13919 * value1_4.field1149, field13920 * value1_4.field1149, 2.0F * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13921));
                RecoveredType94.operation3397(floatValue16_2, floatValue13_2, field13922 * value1_4.field1149, field13923 * value1_4.field1149, 2.0F * value1_4.field1149, field13924 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13925 + field13926 * value1_4.operation860("pc:trh:" + index10, flag5 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue16_2, floatValue13_2, field13927 * value1_4.field1149, field13928 * value1_4.field1149))));
                value1_4.operation822(field13929, floatValue16_2 + field13930 * value1_4.field1149, floatValue13_2 + field13931 * value1_4.field1149, field13932 * value1_4.field1149, RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16518, value1_4.operation860("pc:trh:" + index10, flag5 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue16_2, floatValue13_2, field13933 * value1_4.field1149, field13934 * value1_4.field1149))));
                int index17 = index10;
                if (flag5) {
                    value1_4.operation838(floatValue18, floatValue13_2, field13935 * value1_4.field1149, field13936 * value1_4.field1149, floatValue9_3, () -> {
                        value11.field10692 = !value11.field10692;
                        value2_2.operation3631();
                    });
                }
                if (flag5) {
                    value1_4.operation838(floatValue16_2, floatValue13_2, field13937 * value1_4.field1149, field13938 * value1_4.field1149, floatValue9_3, () -> {
                        value2_2.field10676.remove(index17);
                        value2_2.operation3631();
                    });
                }
            }
        }
        RecoveredType195.operation4250();
        RecoveredType94.operation3311(value1_4.field1148);
    }

    public static void operation4415(float floatValue0, float floatValue1_2, float floatValue2_4, float floatValue3_5, float floatValue4_4, float floatValue5_4) {
        RecoveredType292.operation4899(floatValue0, floatValue1_2, floatValue2_4, floatValue3_5, operation4416(), RecoveredType249.operation2463(floatValue4_4), RecoveredType292.NestedType603.LOW, true);
        RecoveredType94.operation3371(floatValue0, floatValue1_2, floatValue2_4, floatValue3_5, floatValue4_4, RecoveredType24.field1244);
        RecoveredType94.operation3397(floatValue0, floatValue1_2, floatValue2_4, floatValue3_5, floatValue4_4, field13695 * floatValue5_4, RecoveredType293.operation4922(RecoveredType293.field16524, field13696));
    }

    public static float operation4416() {
        return (RecoveredType94.operation3396(field13689) >>> 24 & 0xFF) / field13690;
    }

    private RecoveredType214() {
        this.field13683 = new RecoveredType220(field13686).operation4386(0.0);
    }

    public boolean operation4418() {
        if (RecoveredType104.getInstance().field10675 >= 0) {
            RecoveredType104.getInstance().field10675 = -1;
            return true;
        } else if (!this.field13684) {
            return false;
        } else {
            this.field13684 = false;
            RecoveredType104.getInstance().operation3631();
            return true;
        }
    }

    public static void operation4421(RecoveredType22 value0_2, float floatValue1_3, float floatValue2_5, float floatValue3_6, String text4, boolean flag5_2, String text6, String text7_2, float floatValue8, float floatValue9) {
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text4, flag5_2 ? floatValue1_3 + field13714 * value0_2.field1149 : floatValue1_3 + field13715 * value0_2.field1149, floatValue2_5 + field13716 * value0_2.field1149, field13717 * value0_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13718));
        RecoveredType267.operation4839(RecoveredType95.SEMI, text6, floatValue1_3 + (flag5_2 ? field13719 : field13720) * value0_2.field1149, floatValue2_5 + field13721 * value0_2.field1149, field13722 * value0_2.field1149, RecoveredType293.field16518);
        float floatValue10 = floatValue2_5 + field13723 * value0_2.field1149;
        for (String text12 : RecoveredType293.operation4916(RecoveredType95.SEMI, text7_2, field13724 * value0_2.field1149, floatValue8 * value0_2.field1149)) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, text12, floatValue1_3 + (flag5_2 ? field13725 : field13726) * value0_2.field1149, floatValue10, field13727 * value0_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13728));
            floatValue10 += field13729 * value0_2.field1149;
        }
        RecoveredType94.operation3371(floatValue1_3 + (flag5_2 ? field13730 : field13731) * value0_2.field1149, floatValue2_5 + field13732 * value0_2.field1149, floatValue9 * value0_2.field1149, field13733 * value0_2.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field13734));
    }

    public void operation4425() {
        this.field13684 = false;
        RecoveredType104.getInstance().field10675 = -1;
        RecoveredType104.getInstance().operation3631();
    }

    public static void operation4427(RecoveredType22 value0_3, TextSetting value1_5, float floatValue2_6, float floatValue3_7, float floatValue4_5, float floatValue5_5, boolean flag6_2, String text7_3) {
        RecoveredType94.operation3371(floatValue2_6, floatValue3_7, floatValue4_5, floatValue5_5, 2.0F * value0_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13735));
        RecoveredType94.operation3397(floatValue2_6, floatValue3_7, floatValue4_5, floatValue5_5, 2.0F * value0_3.field1149, field13736 * value0_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13737 + field13738 * value0_3.operation860(text7_3, value0_3.field1165 == value1_5)));
        RecoveredType94.operation3414(value0_3.field1148, floatValue2_6 + field13739 * value0_3.field1149, floatValue3_7, floatValue4_5 - field13740 * value0_3.field1149, floatValue5_5);
        RecoveredType267.operation4839(RecoveredType95.SEMI, (value1_5.getValueRestored5059().isEmpty() && value0_3.field1165 != value1_5 ? value1_5.getPlaceholder() : value1_5.getValueRestored5059()) + (value0_3.field1165 == value1_5 ? RecoveredType22.operation840() : ""), floatValue2_6 + field13741 * value0_3.field1149, floatValue3_7 + floatValue5_5 / 2.0F - field13742 * value0_3.field1149, field13743 * value0_3.field1149, value1_5.getValueRestored5059().isEmpty() && value0_3.field1165 != value1_5 ? RecoveredType293.operation4922(RecoveredType293.field16518, field13744) : RecoveredType293.field16518);
        RecoveredType94.operation3311(value0_3.field1148);
        if (flag6_2) {
            value0_3.operation838(floatValue2_6, floatValue3_7, floatValue4_5, floatValue5_5, null, () -> {
                value0_3.field1165 = value1_5;
                value1_5.operation5053(false);
            });
        }
    }

    private void operation4430(RecoveredType22 value1_6, RecoveredType104 value2_3, float floatValue3_8, float floatValue4_6, boolean flag5_3, float floatValue6_3, float floatValue7) {
        flag5_3 = flag5_3 && floatValue7 > field13939;
        floatValue3_8 -= (1.0F - floatValue7) * field13940 * value1_6.field1149;
        RecoveredType94.operation3339(floatValue7);
        if (flag5_3) {
            value1_6.operation838(0.0F, 0.0F, field13941, field13942, null, () -> value2_3.field10675 = -1);
        }
        float floatValue8_4 = field13943 * value1_6.field1149;
        float floatValue9_4 = field13944 * value1_6.field1149;
        operation4415(floatValue3_8, floatValue4_6, floatValue8_4, floatValue9_4, field13945 * value1_6.field1149, value1_6.field1149);
        RecoveredType94.operation3371(floatValue3_8, floatValue4_6, floatValue8_4, floatValue9_4, field13946 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13947));
        if (flag5_3) {
            value1_6.operation838(floatValue3_8, floatValue4_6, floatValue8_4, floatValue9_4, null, () -> {
            });
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field13948, floatValue3_8 + field13949 * value1_6.field1149, floatValue4_6 + field13950 * value1_6.field1149, field13951 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13952));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field13953, floatValue3_8 + field13954 * value1_6.field1149, floatValue4_6 + field13955 * value1_6.field1149, field13956 * value1_6.field1149, RecoveredType293.field16518);
        operation4427(value1_6, value2_3.field10671, floatValue3_8 + field13957 * value1_6.field1149, floatValue4_6 + field13958 * value1_6.field1149, field13959 * value1_6.field1149, field13960 * value1_6.field1149, flag5_3, field13961);
        RecoveredType94.operation3371(floatValue3_8 + field13962 * value1_6.field1149, floatValue4_6 + field13963 * value1_6.field1149, field13964 * value1_6.field1149, field13965 * value1_6.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field13966));
        ArrayList list10 = value2_3.operation3634();
        float floatValue11 = floatValue4_6 + field13967 * value1_6.field1149;
        float floatValue12_2 = floatValue9_4 - field13968 * value1_6.field1149;
        value2_3.field10679 = new float[] { floatValue3_8, floatValue4_6, floatValue8_4, floatValue9_4 };
        value2_3.field10677.field711 = Math.max(0.0F, list10.size() * field13969 * value1_6.field1149 - floatValue12_2);
        value2_3.field10677.operation688(floatValue6_3);
        if (list10.isEmpty()) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, field13970, floatValue3_8 + field13971 * value1_6.field1149, floatValue11 + 2.0F * value1_6.field1149, field13972 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field13973));
        }
        RecoveredType94.operation3414(value1_6.field1148, floatValue3_8 + 2.0F * value1_6.field1149, floatValue11, floatValue8_4 - field13974 * value1_6.field1149, floatValue12_2);
        float[] floatValue13_3 = new float[] { floatValue3_8 + 2.0F * value1_6.field1149, floatValue11, floatValue8_4 - field13975 * value1_6.field1149, floatValue12_2 };
        for (int index14 = 0; index14 < list10.size(); index14++) {
            float floatValue15 = floatValue11 + index14 * field13976 * value1_6.field1149 - value2_3.field10677.operation689();
            if (!(floatValue15 + field13977 * value1_6.field1149 < floatValue11 - 2.0F) && !(floatValue15 > floatValue11 + floatValue12_2 + 2.0F)) {
                ServerHelper.NestedType539 value16 = (ServerHelper.NestedType539) list10.get(index14);
                float floatValue17 = value1_6.operation860("pc:drow:" + index14, flag5_3 && RecoveredType293.operation4920(value1_6.field1150, value1_6.field1151, floatValue3_8 + field13978 * value1_6.field1149, floatValue15 - 1.0F * value1_6.field1149, floatValue8_4 - field13979 * value1_6.field1149, field13980 * value1_6.field1149) && RecoveredType293.operation4920(value1_6.field1150, value1_6.field1151, floatValue3_8, floatValue11, floatValue8_4, floatValue12_2));
                if (floatValue17 > field13981) {
                    RecoveredType94.operation3371(floatValue3_8 + field13982 * value1_6.field1149, floatValue15 - 1.0F * value1_6.field1149, floatValue8_4 - field13983 * value1_6.field1149, field13984 * value1_6.field1149, 2.0F * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field13985 * floatValue17));
                }
                RecoveredType86.operation1554(RecoveredType104.operation3637(value16.getField12195().name), floatValue3_8 + field13986 * value1_6.field1149, floatValue15, field13987 * value1_6.field1149, RecoveredType63.noDecorations(operation4416()));
                RecoveredType94.operation3414(value1_6.field1148, floatValue3_8 + field13988 * value1_6.field1149, floatValue15 - 1.0F * value1_6.field1149, floatValue8_4 - field13989 * value1_6.field1149, field13990 * value1_6.field1149);
                float floatValue10002 = floatValue3_8 + field13991 * value1_6.field1149;
                float floatValue10003 = floatValue15 + field13992 * value1_6.field1149;
                float floatValue10004 = field13993 * value1_6.field1149;
                RecoveredType267.operation4839(RecoveredType95.SEMI, value16.getField12195().name, floatValue10002, floatValue10003, floatValue10004, RecoveredType293.field16518);
                RecoveredType94.operation3311(value1_6.field1148);
                if (flag5_3) {
                    value1_6.operation838(floatValue3_8 + field13994 * value1_6.field1149, floatValue15 - 1.0F * value1_6.field1149, floatValue8_4 - field13995 * value1_6.field1149, field13996 * value1_6.field1149, floatValue13_3, () -> value2_3.operation3638(value2_3.field10675 < 0 ? value2_3.operation3636() : value2_3.field10675, value16.getField12195().name));
                }
            }
        }
        RecoveredType94.operation3311(value1_6.field1148);
        if (value2_3.field10677.field711 > 0.0F) {
            RecoveredType94.operation3371(floatValue3_8 + field13997 * value1_6.field1149, floatValue11 + (floatValue12_2 - field13998 * value1_6.field1149) * (value2_3.field10677.operation689() / value2_3.field10677.field711), field13999 * value1_6.field1149, field14000 * value1_6.field1149, field14001 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field14002));
        }
        RecoveredType94.operation3415();
    }

    public boolean operation4432(float floatValue1_4, float floatValue2_7, double doubleValue3, float floatValue5_6) {
        if (RecoveredType104.getInstance().field10679 != null && RecoveredType104.getInstance().field10675 >= 0 && RecoveredType293.operation4920(floatValue1_4, floatValue2_7, RecoveredType104.getInstance().field10679[0], RecoveredType104.getInstance().field10679[1], RecoveredType104.getInstance().field10679[2], RecoveredType104.getInstance().field10679[3])) {
            float floatValue6_4 = (float) doubleValue3 * field13687;
            RecoveredType104.getInstance().field10677.field709 = RecoveredType22.operation855(RecoveredType104.getInstance().field10677.field709 - floatValue6_4 * floatValue5_6, 0.0F, RecoveredType104.getInstance().field10677.field711);
        } else if (RecoveredType104.getInstance().field10680 != null && RecoveredType293.operation4920(floatValue1_4, floatValue2_7, RecoveredType104.getInstance().field10680[0], RecoveredType104.getInstance().field10680[1], RecoveredType104.getInstance().field10680[2], RecoveredType104.getInstance().field10680[3])) {
            float floatValue10002_2 = (float) doubleValue3 * field13688;
            RecoveredType104.getInstance().field10678.field709 = RecoveredType22.operation855(RecoveredType104.getInstance().field10678.field709 - floatValue10002_2 * floatValue5_6, 0.0F, RecoveredType104.getInstance().field10678.field711);
        }
        return true;
    }
}
