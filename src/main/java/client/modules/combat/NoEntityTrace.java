package client.modules.combat;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;

@ModuleInfo(name = "NoEntityTrace", description = "Убирает хитбокс у всех сущностей в мире позволяя вам взаимодействовать через них.", category = Category.COMBAT)
public final class NoEntityTrace extends Module {

    private static NoEntityTrace field9724;

    public static NoEntityTrace getInstance() {
        if (field9724 == null) {
            field9724 = new NoEntityTrace();
        }
        return field9724;
    }

    private NoEntityTrace() {
    }
}
