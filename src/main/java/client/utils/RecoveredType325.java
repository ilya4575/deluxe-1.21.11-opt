package client.utils;

record RecoveredType325(float x, float y, float width, float height, float radiusTL, float radiusTR, float radiusBR, float radiusBL, float smoothness, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float field17448, float field17449, float field17450, float field17451, float rotationDegrees, float rotationOriginX, float rotationOriginY) {

    RecoveredType325(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7, int intValue8, int intValue9) {
        this(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue5, floatValue5, floatValue5, 0.0F, intValue6, intValue7, intValue8, intValue9, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F);
    }

    public float field17447() {
        return this.y;
    }

    public float field17446() {
        return this.x;
    }
}
