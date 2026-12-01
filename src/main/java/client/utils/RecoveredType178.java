package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType178 implements SimpleGuiElementRenderState {

    private final RecoveredType181 field5043;

    private final Matrix3x2f field5044;

    private final ScreenRect field5045;

    private final ScreenRect field5046;

    private final RecoveredType177 field5047;

    RecoveredType178(Matrix3x2f value1, RecoveredType181 value2, ScreenRect value3, RecoveredType177 value4) {
        this.field5043 = value2;
        this.field5044 = new Matrix3x2f(value1);
        this.field5045 = value3;
        this.field5047 = value4;
        ScreenRect value5 = new ScreenRect(Math.round(value2.field5036()), Math.round(value2.field5037()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field5044);
        this.field5046 = value3 == null ? value5 : value3.intersection(value5);
    }

    public TextureSetup textureSetup() {
        return this.field5047.field11941;
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType20.operation728().operation747(this.field5043, this.field5047);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field5043.field5036();
            float floatValue4 = this.field5043.field5037();
            float floatValue5 = this.field5043.field5036() + this.field5043.width();
            float floatValue6 = this.field5043.field5037() + this.field5043.height();
            this.vertex(value1_2, floatValue3_2, floatValue4, intValue2);
            this.vertex(value1_2, floatValue3_2, floatValue6, intValue2);
            this.vertex(value1_2, floatValue5, floatValue6, intValue2);
            this.vertex(value1_2, floatValue5, floatValue4, intValue2);
        }
    }

    public RenderPipeline pipeline() {
        return RecoveredType20.field741;
    }

    public ScreenRect bounds() {
        return this.field5046;
    }

    public ScreenRect scissorArea() {
        return this.field5045;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4) {
        value1_3.vertex(this.field5044, floatValue2, floatValue3).color(this.field5043.color()).lineWidth(intValue4 + 1);
    }
}
