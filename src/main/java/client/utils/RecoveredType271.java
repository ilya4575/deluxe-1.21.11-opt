package client.utils;

import net.minecraft.util.Identifier;

public record RecoveredType271(int field16361, RecoveredType34 category, String name, boolean beta, String modelResource, String textureResource, String previewResource, RecoveredType229 placement) {

    public Identifier textureId() {
        return this.textureResource == null ? null : Identifier.of("deluxe", "cosmetics/" + this.textureResource);
    }

    public Identifier previewId() {
        return Identifier.of("deluxe", "cosmetics/" + this.previewResource);
    }
}
