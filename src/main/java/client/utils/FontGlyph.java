package client.utils;

record FontGlyph(FontAtlasPage page, float field4188, float field4189, float field4190, float field4191, float xOffset, float yOffset, float width, float height, float advance) {

    boolean drawable() {
        return this.page != null && this.width > 0.0F && this.height > 0.0F;
    }

    FontGlyph withAdvance(float floatValue1) {
        return new FontGlyph(this.page, this.field4188, this.field4189, this.field4190, this.field4191, this.xOffset, this.yOffset, this.width, this.height, floatValue1);
    }

    static FontGlyph empty(float floatValue0) {
        return new FontGlyph(null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, floatValue0);
    }
}
