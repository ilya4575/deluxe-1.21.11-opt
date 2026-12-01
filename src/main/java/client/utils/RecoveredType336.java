package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType336 implements SimpleGuiElementRenderState {

    private final RecoveredType276 field17702;

    private final Matrix3x2f field17703;

    private final ScreenRect field17704;

    private final ScreenRect field17705;

    RecoveredType336(Matrix3x2f value1, RecoveredType276 value2, ScreenRect value3) {
        this.field17702 = value2;
        this.field17703 = new Matrix3x2f(value1);
        this.field17704 = value3;
        int intValue4_2 = (int) Math.floor(value2.field16371());
        int intValue5_2 = (int) Math.floor(value2.field16372());
        int intValue6_2 = (int) Math.ceil(value2.field16373());
        int intValue7 = (int) Math.ceil(value2.field16374());
        ScreenRect value8 = new ScreenRect(intValue4_2, intValue5_2, intValue6_2, intValue7).transformEachVertex(this.field17703);
        this.field17705 = value3 == null ? value8 : value3.intersection(value8);
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_2.vertex(this.field17703, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public ScreenRect scissorArea() {
        return this.field17704;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType198.operation2072().operation2080(this.field17702);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field17702.field16371();
            float floatValue4 = this.field17702.field16372();
            float floatValue5 = this.field17702.field16371() + this.field17702.field16373();
            float floatValue6 = this.field17702.field16372() + this.field17702.field16374();
            this.vertex(value1_3, floatValue3_2, floatValue4, 0, 0, intValue2);
            this.vertex(value1_3, floatValue3_2, floatValue6, 0, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue6, 255, 255, intValue2);
            this.vertex(value1_3, floatValue5, floatValue4, 255, 0, intValue2);
        }
    }

    public ScreenRect bounds() {
        return this.field17705;
    }

    public RenderPipeline pipeline() {
        return RecoveredType198.field5171;
    }
}
