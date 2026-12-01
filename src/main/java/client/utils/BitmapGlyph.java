package client.utils;

record BitmapGlyph(boolean drawable, float advance, float planeLeft, float planeTop, float planeRight, float planeBottom, float field14639, float field14640, float field14641, float field14642) {

    static BitmapGlyph nonDrawable(float floatValue0) {
        return new BitmapGlyph(false, floatValue0, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }
}
