package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType319 implements SimpleGuiElementRenderState {

    private final RecoveredType27 field17442;

    private final Matrix3x2f field17443;

    private final ScreenRect field17444;

    private final ScreenRect field17445;

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1.vertex(this.field17443, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType50.operation1073().operation1078(this.field17442);
        if (intValue2 >= 0) {
            float[] floatValue3_2 = this.field17442.corners();
            this.vertex(value1_2, floatValue3_2[0], floatValue3_2[1], 0, 0, intValue2);
            this.vertex(value1_2, floatValue3_2[2], floatValue3_2[3], 0, 255, intValue2);
            this.vertex(value1_2, floatValue3_2[4], floatValue3_2[5], 255, 255, intValue2);
            this.vertex(value1_2, floatValue3_2[6], floatValue3_2[7], 255, 0, intValue2);
        }
    }

    public RenderPipeline pipeline() {
        return RecoveredType50.field1905;
    }

    RecoveredType319(Matrix3x2f value1_3, RecoveredType27 value2, ScreenRect value3) {
        this.field17442 = value2;
        this.field17443 = new Matrix3x2f(value1_3);
        this.field17444 = value3;
        float floatValue4 = Math.min(value2.field1461(), value2.field1463()) - value2.thickness();
        float floatValue5 = Math.min(value2.field1462(), value2.field1464()) - value2.thickness();
        float floatValue6 = Math.max(value2.field1461(), value2.field1463()) + value2.thickness();
        float floatValue7 = Math.max(value2.field1462(), value2.field1464()) + value2.thickness();
        ScreenRect value8 = new ScreenRect(Math.round(floatValue4), Math.round(floatValue5), Math.round(floatValue6 - floatValue4), Math.round(floatValue7 - floatValue5)).transformEachVertex(this.field17443);
        this.field17445 = value3 == null ? value8 : value3.intersection(value8);
    }

    public ScreenRect scissorArea() {
        return this.field17444;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect bounds() {
        return this.field17445;
    }
}
