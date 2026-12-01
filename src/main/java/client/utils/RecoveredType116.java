package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

public final class RecoveredType116 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field4170;

    private final RecoveredType105 field4171;

    private final ScreenRect field4172;

    public ScreenRect bounds() {
        return new ScreenRect(Math.round(this.field4171.field10700()), Math.round(this.field4171.field10701()), Math.round(this.field4171.width()), Math.round(this.field4171.height())).transformEachVertex(this.field4170);
    }

    public RecoveredType116(Matrix3x2f value1, RecoveredType105 value2, ScreenRect value3) {
        this.field4170 = new Matrix3x2f(value1);
        this.field4171 = value2;
        this.field4172 = value3;
    }

    private void vertex(VertexConsumer value1_2, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6) {
        value1_2.vertex(this.field4170, floatValue2, floatValue3).texture(floatValue4, floatValue5).lineWidth(intValue6 + 1);
    }

    public RenderPipeline pipeline() {
        return RecoveredType258.field7139;
    }

    public TextureSetup textureSetup() {
        return TextureSetup.empty();
    }

    public void setupVertices(VertexConsumer value1_3) {
        int intValue2 = RecoveredType258.operation2516().operation2510(this.field4171);
        if (intValue2 >= 0) {
            this.vertex(value1_3, this.field4171.field10700(), this.field4171.field10701(), 0.0F, 0.0F, intValue2);
            this.vertex(value1_3, this.field4171.field10700(), this.field4171.field10701() + this.field4171.height(), 0.0F, 1.0F, intValue2);
            this.vertex(value1_3, this.field4171.field10700() + this.field4171.width(), this.field4171.field10701() + this.field4171.height(), 1.0F, 1.0F, intValue2);
            this.vertex(value1_3, this.field4171.field10700() + this.field4171.width(), this.field4171.field10701(), 1.0F, 0.0F, intValue2);
        }
    }

    public ScreenRect scissorArea() {
        return this.field4172;
    }
}
