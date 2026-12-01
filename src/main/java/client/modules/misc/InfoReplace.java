package client.modules.misc;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType213;
import client.settings.RecoveredType311;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

@ModuleInfo(name = "InfoReplace", description = "Подменяет ранг, монеты и токены в сайдбаре.", category = Category.MISC)
public final class InfoReplace extends Module {

    private static InfoReplace field6047;

    public RecoveredType213 field6048;

    public RecoveredType213 field6049;

    public RecoveredType311 field6050;

    private static final String field6051 = "Кол-во монет";

    private static final String field6052 = "Кол-во токенов";

    private static final String field6053 = "Привилегия";

    private static final String field6054 = "Игрок";

    private static final String field6055 = "Игрок";

    private static final String field6056 = "Барон";

    private static final String field6057 = "Страж";

    private static final String field6058 = "Герой";

    private static final String field6059 = "Аспид";

    private static final String field6060 = "Сквид";

    private static final String field6061 = "Глава";

    private static final String field6062 = "Элита";

    private static final String field6063 = "Титан";

    private static final String field6064 = "Принц";

    private static final String field6065 = "Князь";

    private static final String field6066 = "Герцог";

    private static final String field6067 = "Ранг: ";

    private static final String field6068 = "Монет: ";

    private static final String field6069 = "Токенов: ";

    private static final String field6070 = "\\D";

    private static final String field6071 = "0";

    private static final int field6072 = 16720896;

    private static final String field6073 = "Страж";

    private static final String field6074 = "Барон";

    private static final String field6075 = "Герой";

    private static final String field6076 = "Аспид";

    private static final String field6077 = "Сквид";

    private static final String field6078 = "Глава";

    private static final String field6079 = "Титан";

    private static final String field6080 = "Элита";

    private static final String field6081 = "Принц";

    private static final String field6082 = "Князь";

    private static final String field6083 = "Герцог";

    private static final int field6084 = 16711680;

    public static InfoReplace getInstance() {
        if (field6047 == null) {
            field6047 = new InfoReplace();
        }
        return field6047;
    }

    public MutableText operation2207(MutableText value1) {
        String text2 = value1.getString();
        String[] text3 = new String[] { field6067, field6068, field6069 };
        Formatting[] value4 = new Formatting[] { Formatting.WHITE, Formatting.YELLOW, Formatting.GREEN };
        for (int index5 = 0; index5 < text3.length; index5++) {
            int index6 = text2.indexOf(text3[index5]);
            if (index6 >= 3) {
                String text7 = index5 == 0 ? this.field6050.operation5073() : (index5 == 1 ? this.field6048 : this.field6049).getValue();
                if (index5 > 0) {
                    String text8 = text7.replaceAll(field6070, "");
                    text7 = text8.isEmpty() ? field6071 : String.valueOf(Long.parseLong(text8));
                }
                return Text.empty().append(Text.literal(text2.substring(0, index6 - 3)).fillStyle(Style.EMPTY.withColor(field6072))).append(Text.literal(text2.substring(index6 - 3, index6)).fillStyle(Style.EMPTY.withColor(index5 == 0 ? Formatting.AQUA : value4[index5]))).append(Text.literal(text3[index5]).fillStyle(Style.EMPTY.withColor(Formatting.WHITE))).append(Text.literal(text7).fillStyle(index5 == 0 ? this.operation2208(text7) : Style.EMPTY.withColor(value4[index5])));
            }
        }
        return value1;
    }

    Style operation2208(String text1) {
        return switch(text1) {
            case field6073 ->
                Style.EMPTY.withColor(Formatting.YELLOW);
            case field6074 ->
                Style.EMPTY.withColor(Formatting.AQUA);
            case field6075 ->
                Style.EMPTY.withColor(Formatting.GREEN);
            case field6076 ->
                Style.EMPTY.withColor(Formatting.DARK_AQUA);
            case field6077 ->
                Style.EMPTY.withColor(Formatting.AQUA).withItalic(true);
            case field6078, field6079 ->
                Style.EMPTY.withColor(Formatting.GOLD);
            case field6080 ->
                Style.EMPTY.withColor(Formatting.DARK_PURPLE);
            case field6081, field6082 ->
                Style.EMPTY.withColor(field6084);
            case field6083 ->
                Style.EMPTY.withColor(Formatting.DARK_RED);
            default ->
                Style.EMPTY.withColor(Formatting.GREEN);
        };
    }

    private InfoReplace() {
        this.field6048 = this.addSetting(new RecoveredType213(field6051, "", "", 16));
        this.field6049 = this.addSetting(new RecoveredType213(field6052, "", "", 16));
        this.field6050 = this.addSetting(new RecoveredType311(field6053, "", field6054, field6055, field6056, field6057, field6058, field6059, field6060, field6061, field6062, field6063, field6064, field6065, field6066));
    }
}
