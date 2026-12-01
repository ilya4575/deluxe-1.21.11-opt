package client.utils;

import client.modules.render.BlockEsp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class RecoveredType123 implements RecoveredType143 {

    private static final String TEXT_BLOCKESP = "blockesp";

    private static final String field10711 = "Свои блоки в BlockEsp (.blockesp add <блок> / del <блок> / list / clear)";

    private static final String TEXT_ADD = "add";

    private static final String TEXT_DEL = "del";

    private static final String TEXT_LIST = "list";

    private static final String TEXT_CLEAR = "clear";

    private static final String TEXT_DEL_2 = "del";

    private static final String TEXT_REMOVE = "remove";

    private static final String TEXT_LIST_2 = "list";

    private static final String field10712 = "Своих блоков пока нет. Пример: &7.blockesp add diamond_ore";

    private static final String field10713 = ", ";

    private static final String TEXT_CLEAR_2 = "clear";

    private static final String field10714 = "Список своих блоков очищен.";

    private static final String field10715 = "Использование: &7.blockesp add <блок>&r, &7.blockesp del <блок>&r, &7.blockesp list&r, &7.blockesp clear";

    private static final String TEXT_ADD_2 = "add";

    private static final String TEXT_DEL_3 = "del";

    private static final String TEXT_REMOVE_2 = "remove";

    private static final String TEXT_DELETE = "delete";

    private static final String field10716 = "Использование: &7.blockesp add <блок>&r, &7.blockesp del <блок>&r, &7.blockesp list&r, &7.blockesp clear";

    private static final String field10717 = ":";

    private static final String TEXT_AIR = "air";

    @Override
    public String getField4071() {
        return field10711;
    }

    @Override
    public ArrayList<String> operation615(String[] text1) {
        if (text1.length <= 1) {
            return new ArrayList<>(Arrays.asList(TEXT_ADD, TEXT_DEL, TEXT_LIST, TEXT_CLEAR));
        } else if (text1.length != 2) {
            return new ArrayList<>();
        } else {
            ArrayList list2 = new ArrayList();
            String text3 = text1[1].toLowerCase(Locale.ROOT);
            if (!text1[0].equalsIgnoreCase(TEXT_DEL_2) && !text1[0].equalsIgnoreCase(TEXT_REMOVE)) {
                for (Identifier value7 : Registries.BLOCK.getIds()) {
                    if (value7.getPath().startsWith(text3)) {
                        list2.add(value7.getPath());
                    }
                    if (list2.size() >= 40) {
                        break;
                    }
                }
                return list2;
            } else {
                for (Block value5 : BlockEsp.getInstance().operation1520()) {
                    list2.add(Registries.BLOCK.getId(value5).getPath());
                }
                return list2;
            }
        }
    }

    @Override
    public void operation616(String[] text1_2) {
        BlockEsp value2 = BlockEsp.getInstance();
        if (text1_2.length == 0 || text1_2[0].equalsIgnoreCase(TEXT_LIST_2)) {
            ArrayList list7 = new ArrayList();
            for (Block value9 : value2.operation1520()) {
                list7.add(Registries.BLOCK.getId(value9).getPath());
            }
            ChatUtils.operation2021(list7.isEmpty() ? field10712 : "Свои блоки: &7" + String.join(field10713, list7));
        } else if (text1_2[0].equalsIgnoreCase(TEXT_CLEAR_2)) {
            value2.operation1512();
            ChatUtils.operation2021(field10714);
        } else if (text1_2.length < 2) {
            ChatUtils.operation2021(field10715);
        } else {
            Block value3 = this.operation3641(text1_2[1]);
            if (value3 == null) {
                ChatUtils.operation2021("Блок &7" + text1_2[1] + "&r не найден.");
            } else {
                String text4 = Registries.BLOCK.getId(value3).getPath();
                String text5 = text1_2[0].toLowerCase(Locale.ROOT);
                switch(text5) {
                    case TEXT_ADD_2:
                        ChatUtils.operation2021(value2.operation1514(value3) ? "Блок &7" + text4 + "&r теперь подсвечивается." : "Блок &7" + text4 + "&r уже добавлен.");
                        break;
                    case TEXT_DEL_3:
                    case TEXT_REMOVE_2:
                    case TEXT_DELETE:
                        ChatUtils.operation2021(value2.operation1510(value3) ? "Блок &7" + text4 + "&r убран." : "Блока &7" + text4 + "&r нет в списке.");
                        break;
                    default:
                        ChatUtils.operation2021(field10716);
                }
            }
        }
    }

    private Block operation3641(String text1_3) {
        Identifier value2_2 = Identifier.tryParse(text1_3.toLowerCase(Locale.ROOT).contains(field10717) ? text1_3.toLowerCase(Locale.ROOT) : "minecraft:" + text1_3.toLowerCase(Locale.ROOT));
        if (value2_2 == null) {
            return null;
        } else {
            Block value3_2 = (Block) Registries.BLOCK.get(value2_2);
            return value3_2 == Blocks.AIR && !value2_2.getPath().equals(TEXT_AIR) ? null : value3_2;
        }
    }

    @Override
    public String getTEXT_HELP() {
        return TEXT_BLOCKESP;
    }
}
