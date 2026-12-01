package client.utils;

public enum RecoveredType286 {

    KEYBINDS("z", null),
    POTIONS(null, "hud_potions"),
    COOLDOWNS("ξ", null),
    STAFF("ν", null),
    INVENTORY(null, "hud_inventory"),
    USER("E", null),
    FPS("x", null),
    TIME("B", null),
    PING(null, "hud_ping"),
    COORDS(null, "hud_coords"),
    ENVIRONMENT(null, "hud_environment"),
    ARROW(null, "hud_arrow"),
    COPY(null, "hud_copy"),
    CHECK(null, "hud_check");

    public final String field7602;

    public final String field7603;

    private RecoveredType286(String text3, String text4) {
        this.field7602 = text3;
        this.field7603 = text4 == null ? null : "assets/deluxe/textures/gui/hud/" + text4 + ".png";
    }

    public void operation2671(float floatValue1, float floatValue2, float floatValue3, int intValue4) {
        if (this.field7602 != null) {
            RecoveredType7.operation609(this.field7602, floatValue1 + floatValue3 / 2.0F, floatValue2 + floatValue3 / 2.0F, floatValue3, intValue4);
        } else {
            RecoveredType94.operation3324(this.field7603, floatValue1, floatValue2, floatValue3, floatValue3, 0.0F, intValue4);
        }
    }
}
