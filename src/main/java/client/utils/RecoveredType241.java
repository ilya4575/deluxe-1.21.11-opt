package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType241 implements SimpleGuiElementRenderState {

    private final RecoveredType156 field15969;

    private final Matrix3x2f field15970;

    private final ScreenRect field15971;

    private final ScreenRect field15972;

    private final RecoveredType177 field15973;

    public ScreenRect bounds() {
        return this.field15972;
    }

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1.vertex(this.field15970, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public ScreenRect scissorArea() {
        return this.field15971;
    }

    public RenderPipeline pipeline() {
        return RecoveredType259.field16129;
    }

    RecoveredType241(Matrix3x2f value1_2, RecoveredType156 value2, ScreenRect value3, RecoveredType177 value4) {
        this.field15969 = value2;
        this.field15970 = new Matrix3x2f(value1_2);
        this.field15971 = value3;
        this.field15973 = value4;
        ScreenRect value5 = new ScreenRect(Math.round(value2.field11365()), Math.round(value2.field11366()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field15970);
        this.field15972 = value3 == null ? value5 : value3.intersection(value5);
    }

    public TextureSetup textureSetup() {
        return this.field15973.field11941;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType259.operation4764().operation4777(this.field15969, this.field15973);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field15969.field11365();
            float floatValue4 = this.field15969.field11366();
            float floatValue5 = this.field15969.field11365() + this.field15969.width();
            float floatValue6 = this.field15969.field11366() + this.field15969.height();
            this.vertex(value1_3, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1_3, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }
}
