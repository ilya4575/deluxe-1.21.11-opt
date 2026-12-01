package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType111 implements SimpleGuiElementRenderState {

    private final RecoveredType342 field10706;

    private final Matrix3x2f field10707;

    private final ScreenRect field10708;

    private final ScreenRect field10709;

    private final RecoveredType177 field10710;

    public RenderPipeline pipeline() {
        return RecoveredType136.field11017;
    }

    public TextureSetup textureSetup() {
        return this.field10710.field11941;
    }

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4) {
        value1.vertex(this.field10707, floatValue2, floatValue3).color(this.field10706.color()).lineWidth(intValue4 + 1);
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType136.operation3723().operation3718(this.field10706, this.field10710);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field10706.field17749();
            float floatValue4 = this.field10706.field17750();
            float floatValue5 = this.field10706.field17749() + this.field10706.width();
            float floatValue6 = this.field10706.field17750() + this.field10706.height();
            this.vertex(value1_2, floatValue3_2, floatValue4, intValue2);
            this.vertex(value1_2, floatValue3_2, floatValue6, intValue2);
            this.vertex(value1_2, floatValue5, floatValue6, intValue2);
            this.vertex(value1_2, floatValue5, floatValue4, intValue2);
        }
    }

    public ScreenRect scissorArea() {
        return this.field10708;
    }

    public ScreenRect bounds() {
        return this.field10709;
    }

    RecoveredType111(Matrix3x2f value1_3, RecoveredType342 value2, ScreenRect value3, RecoveredType177 value4) {
        this.field10706 = value2;
        this.field10707 = new Matrix3x2f(value1_3);
        this.field10708 = value3;
        this.field10710 = value4;
        ScreenRect value5 = new ScreenRect(Math.round(value2.field17749()), Math.round(value2.field17750()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field10707);
        this.field10709 = value3 == null ? value5 : value3.intersection(value5);
    }
}
