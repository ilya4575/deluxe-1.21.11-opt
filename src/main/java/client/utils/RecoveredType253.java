package client.utils;

import java.util.List;

final class RecoveredType253 {

    static final RecoveredType253 field7129 = new RecoveredType253(List.of(), 0.0F, 0.0F);

    private final List<RecoveredType253.NestedType587> field7130;

    private final float field7131;

    private final float field7132;

    boolean operation2506() {
        return this.field7130.isEmpty();
    }

    float getField7132() {
        return this.field7132;
    }

    RecoveredType253(List<RecoveredType253.NestedType587> list1, float floatValue2, float floatValue3) {
        this.field7130 = List.copyOf(list1);
        this.field7131 = floatValue2;
        this.field7132 = floatValue3;
    }

    float getField7131() {
        return this.field7131;
    }

    List<RecoveredType253.NestedType587> getField7130() {
        return this.field7130;
    }

    record NestedType587(FontAtlasPage page, List<GlyphQuad> glyphs) {

        NestedType587(FontAtlasPage page, List<GlyphQuad> glyphs) {
            glyphs = List.copyOf(glyphs);
            this.page = page;
            this.glyphs = glyphs;
        }
    }
}
