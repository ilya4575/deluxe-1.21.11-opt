package client.utils;

public record RecoveredType208(float x, float y, float field5295, float field5296, float centerX, float centerY, float radiusX, float radiusY, float falloff, float feather, float clipTL, float clipTR, float clipBR, float clipBL, int color) {

    public float field5293() {
        return this.x;
    }

    public boolean visible() {
        return this.field5295 > 0.0F && this.field5296 > 0.0F && this.radiusX > 0.0F && this.radiusY > 0.0F && this.color >>> 24 != 0;
    }

    public float field5294() {
        return this.y;
    }
}
