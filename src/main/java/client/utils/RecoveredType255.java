package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType255 implements SimpleGuiElementRenderState {

    private final RecoveredType210 field16085;

    private final Matrix3x2f field16086;

    private final ScreenRect field16087;

    private final ScreenRect field16088;

    private final RecoveredType177 field16089;

    public ScreenRect scissorArea() {
        return this.field16087;
    }

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5) {
        value1.vertex(this.field16086, floatValue2, floatValue3).color(intValue4).lineWidth(intValue5 + 1);
    }

    RecoveredType255(Matrix3x2f value1_2, RecoveredType210 value2, ScreenRect value3, RecoveredType177 value4) {
        this.field16085 = value2;
        this.field16086 = new Matrix3x2f(value1_2);
        this.field16087 = value3;
        this.field16089 = value4;
        ScreenRect value5 = new ScreenRect(Math.round(value2.field13520()), Math.round(value2.field13521()), Math.round(value2.width()), Math.round(value2.height())).transformEachVertex(this.field16086);
        this.field16088 = value3 == null ? value5 : value3.intersection(value5);
    }

    public TextureSetup textureSetup() {
        return this.field16089.field11941;
    }

    public RenderPipeline pipeline() {
        return RecoveredType256.field7182;
    }

    public ScreenRect bounds() {
        return this.field16088;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType256.operation2552().operation2587(this.field16085, this.field16089);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field16085.field13520();
            float floatValue4 = this.field16085.field13521();
            float floatValue5 = this.field16085.field13520() + this.field16085.width();
            float floatValue6 = this.field16085.field13521() + this.field16085.height();
            this.vertex(value1_3, floatValue3_2, floatValue4, this.field16085.colorTopLeft(), intValue2);
            this.vertex(value1_3, floatValue3_2, floatValue6, this.field16085.colorBottomLeft(), intValue2);
            this.vertex(value1_3, floatValue5, floatValue6, this.field16085.colorBottomRight(), intValue2);
            this.vertex(value1_3, floatValue5, floatValue4, this.field16085.colorTopRight(), intValue2);
        }
    }
}
