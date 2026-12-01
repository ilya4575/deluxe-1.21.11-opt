package client.modules.combat;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;

@ModuleInfo(name = "NoServerPack", description = "Блокирует подкачку и включение серверного ресурспака, отвечая серверу что пак загружен.", category = Category.COMBAT)
public final class NoServerPack extends Module {

    private static NoServerPack field4306;

    @Override
    protected void onEnable() {
        DELUXE_CLIENT.getServerResourcePackProvider().removeAll();
    }

    private NoServerPack() {
    }

    public static NoServerPack getInstance() {
        if (field4306 == null) {
            field4306 = new NoServerPack();
        }
        return field4306;
    }
}
