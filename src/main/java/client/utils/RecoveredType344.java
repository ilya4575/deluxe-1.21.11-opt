package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType344 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field17793;

    private final ScreenRect field17794;

    private final List<RecoveredType184> field17795 = new ArrayList<>(2);

    private float field17796;

    private float field17797;

    private float field17798;

    private float field17799;

    private static final float field17800 = Float.MAX_VALUE;

    private static final float field17801 = Float.MAX_VALUE;

    private static final float field17802 = -Float.MAX_VALUE;

    private static final float field17803 = -Float.MAX_VALUE;

    public void setupVertices(VertexConsumer value1) {
        for (RecoveredType184 value3 : this.field17795) {
            int index4 = RecoveredType153.operation3827().operation3822(value3);
            if (index4 >= 0) {
                this.vertex(value1, value3.field5057(), value3.field5058(), 0.0F, 0.0F, value3.color(), index4);
                this.vertex(value1, value3.field5057(), value3.field5058() + value3.height(), 0.0F, 1.0F, value3.color(), index4);
                this.vertex(value1, value3.field5057() + value3.width(), value3.field5058() + value3.height(), 1.0F, 1.0F, value3.color(), index4);
                this.vertex(value1, value3.field5057() + value3.width(), value3.field5058(), 1.0F, 0.0F, value3.color(), index4);
            }
        }
    }

    public ScreenRect bounds() {
        if (this.field17794 != null) {
            return this.field17794;
        } else {
            return this.field17795.isEmpty() ? new ScreenRect(0, 0, 1, 1) : new ScreenRect((int) Math.floor(this.field17796), (int) Math.floor(this.field17797), Math.max(1, (int) Math.ceil(this.field17798 - this.field17796)), Math.max(1, (int) Math.ceil(this.field17799 - this.field17797))).transformEachVertex(this.field17793);
        }
    }

    public RenderPipeline pipeline() {
        return RecoveredType153.field11304;
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6, int intValue7) {
        value1_2.vertex(this.field17793, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(intValue7 + 1);
    }

    public ScreenRect scissorArea() {
        return this.field17794;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    RecoveredType344(Matrix3x2f value1_3, ScreenRect value2) {
        this.field17796 = field17800;
        this.field17797 = field17801;
        this.field17798 = field17802;
        this.field17799 = field17803;
        this.field17793 = new Matrix3x2f(value1_3);
        this.field17794 = value2;
    }

    void add(RecoveredType184 value1_4) {
        this.field17795.add(value1_4);
        this.field17796 = Math.min(this.field17796, value1_4.field5057());
        this.field17797 = Math.min(this.field17797, value1_4.field5058());
        this.field17798 = Math.max(this.field17798, value1_4.field5057() + value1_4.width());
        this.field17799 = Math.max(this.field17799, value1_4.field5058() + value1_4.height());
    }
}
