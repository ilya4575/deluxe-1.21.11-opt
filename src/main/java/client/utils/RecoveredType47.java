package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType47 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field1852;

    private final TextureSetup field1853;

    private final List<RecoveredType47.NestedType471> field1854 = new ArrayList<>(8);

    private float field1855;

    private float field1856;

    private float field1857;

    private float field1858;

    private static final float field1859 = Float.MAX_VALUE;

    private static final float field1860 = Float.MAX_VALUE;

    private static final float field1861 = -Float.MAX_VALUE;

    private static final float field1862 = -Float.MAX_VALUE;

    void add(RecoveredType91 value1, List<RecoveredType47.NestedType472> list2) {
        if (!list2.isEmpty()) {
            this.field1854.add(new RecoveredType47.NestedType471(value1, list2));
            this.field1855 = Math.min(this.field1855, value1.field9857());
            this.field1856 = Math.min(this.field1856, value1.field9858());
            this.field1857 = Math.max(this.field1857, value1.field9857() + value1.width());
            this.field1858 = Math.max(this.field1858, value1.field9858() + value1.height());
        }
    }

    RecoveredType47(Matrix3x2f value1_2, TextureSetup set2) {
        this.field1855 = field1859;
        this.field1856 = field1860;
        this.field1857 = field1861;
        this.field1858 = field1862;
        this.field1852 = new Matrix3x2f(value1_2);
        this.field1853 = set2;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        value1_3.vertex(this.field1852, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(intValue7 + 1);
    }

    public void setupVertices(VertexConsumer value1_4) {
        for (RecoveredType47.NestedType471 value3 : this.field1854) {
            int index4 = RecoveredType84.operation1537().operation1528(value3.rectangle());
            if (index4 >= 0) {
                for (RecoveredType47.NestedType472 value6 : value3.quads()) {
                    this.vertex(value1_4, value6.field1863(), value6.field1864(), value6.field1865(), value6.field1866(), value6.color(), index4);
                    this.vertex(value1_4, value6.field1867(), value6.field1868(), value6.field1869(), value6.field1870(), value6.color(), index4);
                    this.vertex(value1_4, value6.field1871(), value6.field1872(), value6.field1873(), value6.field1874(), value6.color(), index4);
                    this.vertex(value1_4, value6.field1875(), value6.field1876(), value6.field1877(), value6.field1878(), value6.color(), index4);
                }
            }
        }
    }

    boolean empty() {
        return this.field1854.isEmpty();
    }

    public ScreenRect scissorArea() {
        return null;
    }

    public TextureSetup textureSetup() {
        return this.field1853;
    }

    public RenderPipeline pipeline() {
        return RecoveredType84.field3789;
    }

    public ScreenRect bounds() {
        return this.field1854.isEmpty() ? new ScreenRect(0, 0, 1, 1) : new ScreenRect((int) Math.floor(this.field1855), (int) Math.floor(this.field1856), Math.max(1, (int) Math.ceil(this.field1857 - this.field1855)), Math.max(1, (int) Math.ceil(this.field1858 - this.field1856))).transformEachVertex(this.field1852);
    }

    private record NestedType471(RecoveredType91 rectangle, List<RecoveredType47.NestedType472> quads) {
    }

    record NestedType472(float field1863, float field1864, float field1865, float field1866, float field1867, float field1868, float field1869, float field1870, float field1871, float field1872, float field1873, float field1874, float field1875, float field1876, float field1877, float field1878, int color) {
    }
}
