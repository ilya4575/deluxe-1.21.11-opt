package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType223 implements SimpleGuiElementRenderState {

    private final RecoveredType266 field15260;

    private final Matrix3x2f field15261;

    private final ScreenRect field15262;

    private final ScreenRect field15263;

    private final RecoveredType218 field15264;

    public TextureSetup textureSetup() {
        return this.field15264.field13577;
    }

    public RenderPipeline pipeline() {
        return RecoveredType115.field4091;
    }

    RecoveredType223(Matrix3x2f value1, RecoveredType266 value2, ScreenRect value3, RecoveredType218 value4) {
        this.field15260 = value2;
        this.field15261 = new Matrix3x2f(value1);
        this.field15262 = value3;
        this.field15264 = value4;
        float floatValue5 = value2.effectivePad();
        ScreenRect value6 = new ScreenRect(Math.round(value2.field16351() - floatValue5), Math.round(value2.field16352() - floatValue5), Math.round(value2.width() + floatValue5 * 2.0F), Math.round(value2.height() + floatValue5 * 2.0F)).transformEachVertex(this.field15261);
        this.field15263 = value3 == null ? value6 : value3.intersection(value6);
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType115.operation1622().operation1628(this.field15260, this.field15264);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field15260.effectivePad();
            float floatValue4 = this.field15260.field16351() - floatValue3_2;
            float floatValue5_2 = this.field15260.field16352() - floatValue3_2;
            float floatValue6 = this.field15260.field16351() + this.field15260.width() + floatValue3_2;
            float floatValue7 = this.field15260.field16352() + this.field15260.height() + floatValue3_2;
            this.vertex(value1_2, floatValue4, floatValue5_2, intValue2);
            this.vertex(value1_2, floatValue4, floatValue7, intValue2);
            this.vertex(value1_2, floatValue6, floatValue7, intValue2);
            this.vertex(value1_2, floatValue6, floatValue5_2, intValue2);
        }
    }

    public ScreenRect scissorArea() {
        return this.field15262;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4) {
        value1_3.vertex(this.field15261, floatValue2, floatValue3).color(this.field15260.color()).lineWidth(intValue4 + 1);
    }

    public ScreenRect bounds() {
        return this.field15263;
    }
}
