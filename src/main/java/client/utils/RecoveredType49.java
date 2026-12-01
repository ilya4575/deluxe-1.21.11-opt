package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType49 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field1879;

    private final TextureSetup field1880;

    private final ScreenRect field1881;

    private final List<RecoveredType49.NestedType475> field1882 = new ArrayList<>(64);

    private float field1883;

    private float field1884;

    private float field1885;

    private float field1886;

    private ScreenRect field1887;

    private static final float field1888 = Float.MAX_VALUE;

    private static final float field1889 = Float.MAX_VALUE;

    private static final float field1890 = -Float.MAX_VALUE;

    private static final float field1891 = -Float.MAX_VALUE;

    void add(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, int intValue9, int intValue10, int intValue11, int intValue12) {
        this.field1887 = null;
        this.field1882.add(new RecoveredType49.NestedType475(floatValue1, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, floatValue7, floatValue8, intValue9, intValue10, intValue11, intValue12));
        this.field1883 = Math.min(this.field1883, floatValue1);
        this.field1884 = Math.min(this.field1884, floatValue2);
        this.field1885 = Math.max(this.field1885, floatValue3);
        this.field1886 = Math.max(this.field1886, floatValue4);
    }

    public ScreenRect bounds() {
        if (this.field1887 != null) {
            return this.field1887;
        } else if (this.field1882.isEmpty()) {
            return this.field1887 = new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1 = (int) Math.floor(this.field1883);
            int intValue2 = (int) Math.floor(this.field1884);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field1885 - this.field1883));
            int intValue4 = Math.max(1, (int) Math.ceil(this.field1886 - this.field1884));
            ScreenRect value5 = new ScreenRect(intValue1, intValue2, intValue3, intValue4).transformEachVertex(this.field1879);
            return this.field1887 = this.field1881 == null ? value5 : this.field1881.intersection(value5);
        }
    }

    public ScreenRect scissorArea() {
        return this.field1881;
    }

    public void setupVertices(VertexConsumer value1) {
        for (RecoveredType49.NestedType475 value3_2 : this.field1882) {
            this.vertex(value1, value3_2.field1892(), value3_2.field1893(), value3_2.field1896(), value3_2.field1897(), value3_2.colorTopLeft());
            this.vertex(value1, value3_2.field1892(), value3_2.field1895(), value3_2.field1896(), value3_2.field1899(), value3_2.colorBottomLeft());
            this.vertex(value1, value3_2.field1894(), value3_2.field1895(), value3_2.field1898(), value3_2.field1899(), value3_2.colorBottomRight());
            this.vertex(value1, value3_2.field1894(), value3_2.field1893(), value3_2.field1898(), value3_2.field1897(), value3_2.colorTopRight());
        }
    }

    private void vertex(VertexConsumer value1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, int intValue6) {
        value1_2.vertex(this.field1879, floatValue2_2, floatValue3_2).texture(floatValue4_2, floatValue5_2).color(intValue6);
    }

    RecoveredType49(Matrix3x2f value1_3, TextureSetup set2, ScreenRect value3) {
        this.field1883 = field1888;
        this.field1884 = field1889;
        this.field1885 = field1890;
        this.field1886 = field1891;
        this.field1879 = new Matrix3x2f(value1_3);
        this.field1880 = set2;
        this.field1881 = value3;
    }

    public RenderPipeline pipeline() {
        return RecoveredType161.field11444;
    }

    public TextureSetup textureSetup() {
        return this.field1880;
    }

    private record NestedType475(float field1892, float field1893, float field1894, float field1895, float field1896, float field1897, float field1898, float field1899, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
    }
}
