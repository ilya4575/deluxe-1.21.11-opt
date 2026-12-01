package client.modules;

public enum Category {

    COMBAT("Combat", "k"), MOVEMENT("Movement", "l"), RENDER("Visuals", "m"), PLAYER("Player", "n"), MISC("Misc", "o");

    private final String displayName;

    private final String icon;

    private Category(String text3, String text4) {
        this.displayName = text3;
        this.icon = text4;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getIcon() {
        return this.icon;
    }
}
