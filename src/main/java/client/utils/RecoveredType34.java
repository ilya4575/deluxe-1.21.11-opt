package client.utils;

public enum RecoveredType34 {

    BODYWEAR("Рюкзаки", "Рюкзак", "bodywear", "cos_bodywear.png"),
    WINGS("Крылья", "Крылья", "wings", "cos_wings.png"),
    HAT("Головные уборы", "Убор", "hat", "cos_hat.png"),
    ACCESSORY("Аксессуары", "Аксессуар", "accessory", "cos_accessory.png"),
    PET("Питомцы", "Питомец", "pet", "cos_pet.png"),
    SWORD("Мечи", "Меч", "sword", "cos_sword.png", true),
    MACE("Булавы", "Булава", "mace", "cos_mace.png", true),
    SHIELD("Щиты", "Щит", "shield", "cos_shield.png", true);

    private final String field1512;

    private final String field1513;

    private final String field1514;

    private final String field1515;

    private final boolean field1516;

    private RecoveredType34(String text3, String text4, String text5, String text6) {
        this(text3, text4, text5, text6, false);
    }

    private RecoveredType34(String text3_2, String text4_2, String text5_2, String text6_2, boolean flag7) {
        this.field1512 = text3_2;
        this.field1513 = text4_2;
        this.field1514 = text5_2;
        this.field1515 = "assets/deluxe/textures/gui/mainmenu/icons/" + text6_2;
        this.field1516 = flag7;
    }

    public boolean isField1516() {
        return this.field1516;
    }

    public String getField1512() {
        return this.field1512;
    }

    public String getField1513() {
        return this.field1513;
    }

    public String getField1514() {
        return this.field1514;
    }

    public String getField1515() {
        return this.field1515;
    }
}
