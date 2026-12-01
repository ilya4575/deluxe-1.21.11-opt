package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2f;

final class RecoveredType273 {

    static final int field7384 = 2;

    static final int field7385 = 3;

    static final int field7386 = 6;

    private static final float field7387 = 5.0E-4F;

    private static final float field7388 = -1.0F;

    private static final float field7389 = -1.0F;

    private static final float field7390 = -1.0F;

    static void operation2629(DrawContext drawContext0, TextureSetup set1, Matrix3x2f value2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, float floatValue8, float floatValue9, float floatValue10, RecoveredType249 value11, float floatValue12, float floatValue13, float floatValue14, float floatValue15, int intValue16, int intValue17, int intValue18, boolean flag19) {
        if (drawContext0 != null && set1 != null && !(floatValue5 <= 0.0F) && !(floatValue6 <= 0.0F) && !(floatValue15 <= field7387)) {
            float floatValue20 = MinecraftClient.getInstance().getWindow().getScaleFactor() * value2.m00();
            float floatValue21 = intValue18 != 6 && intValue18 != 3 ? floatValue12 * floatValue20 : floatValue12;
            ScreenRect value22 = RecoveredType324.operation2920();
            ScreenRect value23 = RecoveredType292.operation4898(value2, value22, floatValue3, floatValue4, floatValue5, floatValue6);
            if (value23 != null) {
                int intValue24 = RecoveredType292.operation4894(intValue16, floatValue15);
                int intValue25 = RecoveredType292.operation4894(intValue17, floatValue15);
                ((DrawContextAccessor) drawContext0).getGuiRenderState().addSimpleElement(new RecoveredType273.NestedType595(set1, new Matrix3x2f(value2), floatValue3, floatValue4, floatValue3 + floatValue5, floatValue4 + floatValue6, floatValue7, floatValue8, floatValue9, floatValue10, intValue24, intValue25, RecoveredType292.operation4895(value11.getField6827() * floatValue20, value11.isField6831()), RecoveredType292.operation4895(value11.getField6828() * floatValue20, value11.isField6831()), RecoveredType292.operation4895(value11.getField6829() * floatValue20, value11.isField6831()), RecoveredType292.operation4895(value11.getField6830() * floatValue20, value11.isField6831()), floatValue21, MathHelper.clamp(floatValue13, field7388, 1.0F), MathHelper.clamp(floatValue14, field7389, 1.0F), operation2630(intValue18), flag19 && intValue18 == 3, value22, value23));
            }
        }
    }

    private RecoveredType273() {
    }

    private static float operation2630(int intValue0) {
        if (intValue0 == 6) {
            return 1.0F;
        } else {
            return intValue0 == 3 ? 0.0F : field7390;
        }
    }

    record NestedType595(TextureSetup textureSetup, Matrix3x2f pose, float field7391, float field7392, float field7393, float field7394, float field7395, float field7396, float field7397, float field7398, int colorLeft, int colorRight, short rBR, short rTR, short rBL, short rTL, float value, float smoothStart, float smoothEnd, float typeSignal, boolean include2DBlur, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {

        private void emit(VertexConsumer value1, float floatValue2, float floatValue3_2, float floatValue4_2, float floatValue5_2, int intValue6) {
            value1.vertex(this.pose, floatValue2, floatValue3_2).color(intValue6).texture(floatValue4_2, floatValue5_2).overlay(this.rBR, this.rTR).light(this.rBL, this.rTL).normal(this.typeSignal, this.smoothStart, this.smoothEnd).lineWidth(this.value);
        }

        public void setupVertices(VertexConsumer value1_2) {
            this.emit(value1_2, this.field7391, this.field7392, this.field7395, this.field7396, this.colorLeft);
            this.emit(value1_2, this.field7391, this.field7394, this.field7395, this.field7398, this.colorLeft);
            this.emit(value1_2, this.field7393, this.field7394, this.field7397, this.field7398, this.colorRight);
            this.emit(value1_2, this.field7393, this.field7392, this.field7397, this.field7396, this.colorRight);
        }

        public RenderPipeline pipeline() {
            return this.include2DBlur ? RecoveredType235.field15289 : RecoveredType235.field15288;
        }
    }
}
