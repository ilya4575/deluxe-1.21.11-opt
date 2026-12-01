package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType275 implements SimpleGuiElementRenderState {

    private final RecoveredType59 field16404;

    private final Matrix3x2f field16405;

    private final ScreenRect field16406;

    private final ScreenRect field16407;

    public RenderPipeline pipeline() {
        return RecoveredType187.field12701;
    }

    RecoveredType275(Matrix3x2f value1, RecoveredType59 value2, ScreenRect value3) {
        this.field16404 = value2;
        this.field16405 = new Matrix3x2f(value1);
        this.field16406 = value3;
        ScreenRect value4 = new ScreenRect(Math.round(value2.field3264()), Math.round(value2.field3265()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field16405);
        this.field16407 = value3 == null ? value4 : value3.intersection(value4);
    }

    public ScreenRect bounds() {
        return this.field16407;
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType187.operation4226().operation4219(this.field16404);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field16404.field3264();
            float floatValue4 = this.field16404.field3265();
            float floatValue5 = this.field16404.field3264() + this.field16404.width();
            float floatValue6 = this.field16404.field3265() + this.field16404.height();
            this.vertex(value1_2, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1_2, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1_2, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1_2, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }

    public ScreenRect scissorArea() {
        return this.field16406;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_3.vertex(this.field16405, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }
}
