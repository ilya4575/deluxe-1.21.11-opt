package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType10 implements SimpleGuiElementRenderState {

    private final RecoveredType212 field442;

    private final Matrix3x2f field443;

    private final ScreenRect field444;

    private final ScreenRect field445;

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, int intValue4, int intValue5, int intValue6) {
        value1.vertex(this.field443, floatValue2, floatValue3).color(intValue4, intValue5, 255, 255).lineWidth(intValue6 + 1);
    }

    public RenderPipeline pipeline() {
        return RecoveredType150.field11329;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public ScreenRect bounds() {
        return this.field445;
    }

    public void setupVertices(VertexConsumer value1_2) {
        int intValue2 = RecoveredType150.operation3846().operation3849(this.field442);
        if (intValue2 >= 0) {
            float floatValue3_2 = this.field442.centerX();
            float floatValue4 = this.field442.centerY();
            float floatValue5 = this.field442.extentX();
            float floatValue6 = this.field442.extentY();
            float floatValue7 = floatValue3_2 - floatValue5;
            float floatValue8 = floatValue4 - floatValue6;
            float floatValue9 = floatValue3_2 + floatValue5;
            float floatValue10 = floatValue4 + floatValue6;
            this.vertex(value1_2, floatValue7, floatValue8, 0, 0, intValue2);
            this.vertex(value1_2, floatValue7, floatValue10, 0, 255, intValue2);
            this.vertex(value1_2, floatValue9, floatValue10, 255, 255, intValue2);
            this.vertex(value1_2, floatValue9, floatValue8, 255, 0, intValue2);
        }
    }

    RecoveredType10(Matrix3x2f value1_3, RecoveredType212 value2, ScreenRect value3) {
        this.field442 = value2;
        this.field443 = new Matrix3x2f(value1_3);
        this.field444 = value3;
        float floatValue4_2 = value2.centerX();
        float floatValue5_2 = value2.centerY();
        float floatValue6_2 = value2.extentX();
        float floatValue7_2 = value2.extentY();
        int intValue8 = (int) Math.floor(floatValue4_2 - floatValue6_2);
        int intValue9 = (int) Math.floor(floatValue5_2 - floatValue7_2);
        int intValue10 = (int) Math.ceil(floatValue6_2 * 2.0F);
        int intValue11 = (int) Math.ceil(floatValue7_2 * 2.0F);
        ScreenRect value12 = new ScreenRect(intValue8, intValue9, intValue10, intValue11).transformEachVertex(this.field443);
        this.field445 = value3 == null ? value12 : value3.intersection(value12);
    }

    public ScreenRect scissorArea() {
        return this.field444;
    }
}
