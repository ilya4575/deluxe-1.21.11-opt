package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType332 implements SimpleGuiElementRenderState {

    private final RecoveredType278 field8907;

    private final Matrix3x2f field8908;

    private final ScreenRect field8909;

    public RenderPipeline pipeline() {
        return RecoveredType287.field7612;
    }

    public void setupVertices(VertexConsumer value1) {
        int intValue2 = RecoveredType287.operation2678().operation2690(this.field8907);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field8907.field16408();
            float floatValue4 = this.field8907.field16409();
            float floatValue5 = this.field8907.field16408() + this.field8907.width();
            float floatValue6 = this.field8907.field16409() + this.field8907.height();
            this.vertex(value1, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }

    RecoveredType332(Matrix3x2f value1_2, RecoveredType278 value2) {
        this.field8907 = value2;
        this.field8908 = new Matrix3x2f(value1_2);
        this.field8909 = new ScreenRect(Math.round(value2.field16408()), Math.round(value2.field16409()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field8908);
    }

    public ScreenRect scissorArea() {
        return null;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect bounds() {
        return this.field8909;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_3.vertex(this.field8908, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }
}
