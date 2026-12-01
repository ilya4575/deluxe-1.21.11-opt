package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType291 implements SimpleGuiElementRenderState {

    private final RecoveredType85 field16496;

    private final Matrix3x2f field16497;

    private final ScreenRect field16498;

    private final ScreenRect field16499;

    private static final float field16500 = 0.5F;

    private static final float field16501 = 0.5F;

    public RenderPipeline pipeline() {
        return RecoveredType131.field10995;
    }

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1.vertex(this.field16497, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    RecoveredType291(Matrix3x2f value1_2, RecoveredType85 value2, ScreenRect value3) {
        this.field16496 = value2;
        this.field16497 = new Matrix3x2f(value1_2);
        this.field16498 = value3;
        float floatValue4 = value2.spanX();
        float floatValue5 = value2.spanY();
        float floatValue6 = value2.centerX();
        float floatValue7 = value2.centerY() - value2.lift() * field16500;
        int intValue8 = (int) Math.floor(floatValue6 - floatValue4);
        int intValue9 = (int) Math.floor(floatValue7 - floatValue5);
        int intValue10 = (int) Math.ceil(floatValue4 * 2.0F);
        int intValue11 = (int) Math.ceil(floatValue5 * 2.0F);
        ScreenRect value12 = new ScreenRect(intValue8, intValue9, intValue10, intValue11).transformEachVertex(this.field16497);
        this.field16499 = value3 == null ? value12 : value3.intersection(value12);
    }

    public ScreenRect scissorArea() {
        return this.field16498;
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType131.operation3715().operation3704(this.field16496);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field16496.spanX();
            float floatValue4_2 = this.field16496.spanY();
            float floatValue5_2 = this.field16496.centerX();
            float floatValue6_2 = this.field16496.centerY() - this.field16496.lift() * field16501;
            float floatValue7_2 = floatValue5_2 - floatValue3_2;
            float floatValue8 = floatValue6_2 - floatValue4_2;
            float floatValue9 = floatValue5_2 + floatValue3_2;
            float floatValue10 = floatValue6_2 + floatValue4_2;
            this.vertex(value1_3, floatValue7_2, floatValue8, 0, 0, intValue2);
            this.vertex(value1_3, floatValue7_2, floatValue10, 0, 255, intValue2);
            this.vertex(value1_3, floatValue9, floatValue10, 255, 255, intValue2);
            this.vertex(value1_3, floatValue9, floatValue8, 255, 0, intValue2);
        }
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect bounds() {
        return this.field16499;
    }
}
