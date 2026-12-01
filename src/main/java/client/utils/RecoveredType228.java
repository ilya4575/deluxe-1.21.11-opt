package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType228 implements SimpleGuiElementRenderState {

    private final RecoveredType245 field15256;

    private final Matrix3x2f field15257;

    private final ScreenRect field15258;

    private final ScreenRect field15259;

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1.vertex(this.field15257, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect scissorArea() {
        return this.field15258;
    }

    public RenderPipeline pipeline() {
        return RecoveredType248.field16019;
    }

    RecoveredType228(Matrix3x2f value1_2, RecoveredType245 value2, ScreenRect value3) {
        this.field15256 = value2;
        this.field15257 = new Matrix3x2f(value1_2);
        this.field15258 = value3;
        ScreenRect value4 = new ScreenRect((int) Math.floor(value2.field6824()), (int) Math.floor(value2.field6825()), (int) Math.ceil(value2.width()) + 1, (int) Math.ceil(value2.height()) + 1).transformEachVertex(this.field15257);
        this.field15259 = value3 == null ? value4 : value3.intersection(value4);
    }

    public ScreenRect bounds() {
        return this.field15259;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType248.operation4706().operation4700(this.field15256);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field15256.field6824();
            float floatValue4 = this.field15256.field6825();
            float floatValue5 = this.field15256.field6824() + this.field15256.width();
            float floatValue6 = this.field15256.field6825() + this.field15256.height();
            this.vertex(value1_3, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1_3, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }
}
