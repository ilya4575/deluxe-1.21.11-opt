package client.utils;

import net.minecraft.util.Identifier;

public record RecoveredType6(float x, float y, float width, float height, float[] glyphQuads, float mouseLocalX, float mouseLocalY, float influenceRadiusPx, float cellPx, float pxRange, Identifier atlasTexture, int color) {

    public float field387() {
        return this.x;
    }

    public float field388() {
        return this.y;
    }
}
