package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType110 implements SimpleGuiElementRenderState {

    private final RecoveredType163 field10702;

    private final Matrix3x2f field10703;

    private final ScreenRect field10704;

    private final ScreenRect field10705;

    RecoveredType110(Matrix3x2f value1, RecoveredType163 value2, ScreenRect value3) {
        this.field10702 = value2;
        this.field10703 = new Matrix3x2f(value1);
        this.field10704 = value3;
        float floatValue4 = extent(value2);
        int intValue5_2 = (int) Math.floor(value2.field11865() - floatValue4);
        int intValue6_2 = (int) Math.floor(value2.field11866() - floatValue4);
        int intValue7 = (int) Math.ceil(floatValue4 * 2.0F);
        ScreenRect value8 = new ScreenRect(intValue5_2, intValue6_2, intValue7, intValue7).transformEachVertex(this.field10703);
        this.field10705 = value3 == null ? value8 : value3.intersection(value8);
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType93.operation1591().operation1587(this.field10702);
        if (intValue2 >= 0) {
            float floatValue3_2 = extent(this.field10702);
            float floatValue4_2 = this.field10702.field11865() - floatValue3_2;
            float floatValue5 = this.field10702.field11866() - floatValue3_2;
            float floatValue6 = this.field10702.field11865() + floatValue3_2;
            float floatValue7 = this.field10702.field11866() + floatValue3_2;
            this.vertex(value1_2, floatValue4_2, floatValue5, 0, 0, intValue2);
            this.vertex(value1_2, floatValue4_2, floatValue7, 0, 255, intValue2);
            this.vertex(value1_2, floatValue6, floatValue7, 255, 255, intValue2);
            this.vertex(value1_2, floatValue6, floatValue5, 255, 0, intValue2);
        }
    }

    public ScreenRect bounds() {
        return this.field10705;
    }

    private void vertex(VertexConsumer value1_3, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1_3.vertex(this.field10703, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    private static float extent(RecoveredType163 value0) {
        return value0.radius() + Math.max(value0.smoothness(), 0.0F);
    }

    public ScreenRect scissorArea() {
        return this.field10704;
    }

    public RenderPipeline pipeline() {
        return RecoveredType93.field3920;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }
}
