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

final class RecoveredType168 {

    private static final float field11867 = 8192.0F;

    private static final float field11868 = 255.0F;

    private static final int field11869 = 16777215;

    private static final float field11870 = 255.0F;

    private static final float field11871 = 255.0F;

    private static final float field11872 = 255.0F;

    private static final float field11873 = 8192.0F;

    private RecoveredType168() {
    }

    static void operation3944(DrawContext drawContext0, TextureSetup set1, Matrix3x2f value2, float floatValue3, float floatValue4, float floatValue5, float floatValue6, RecoveredType249 value7, float floatValue8, int intValue9, float floatValue10, float floatValue11, int intValue12, float floatValue13, boolean flag14) {
        if (drawContext0 != null && set1 != null && !(floatValue5 <= 0.0F) && !(floatValue6 <= 0.0F) && !(floatValue8 <= 0.0F)) {
            float floatValue15 = MinecraftClient.getInstance().getWindow().getScaleFactor() * value2.m00();
            ScreenRect value16 = RecoveredType324.operation2920();
            ScreenRect value17 = RecoveredType292.operation4898(value2, value16, floatValue3, floatValue4, floatValue5, floatValue6);
            if (value17 != null) {
                int intValue18 = MathHelper.clamp(Math.round(MathHelper.clamp(floatValue10, 0.0F, 1.0F) * field11868), 0, 255) << 24 | intValue9 & field11869;
                ((DrawContextAccessor) drawContext0).getGuiRenderState().addSimpleElement(new RecoveredType168.NestedType532(set1, new Matrix3x2f(value2), floatValue3, floatValue4, floatValue3 + floatValue5, floatValue4 + floatValue6, intValue18, RecoveredType292.operation4895(value7.operation2457() * floatValue15, value7.isField6831()), operation3945(floatValue11), operation3945(floatValue13), (intValue12 >> 16 & 0xFF) / field11870, (intValue12 >> 8 & 0xFF) / field11871, (intValue12 & 0xFF) / field11872, floatValue8 * floatValue15, flag14, value16, value17));
            }
        }
    }

    private static short operation3945(float floatValue0) {
        return (short) MathHelper.clamp(Math.round(MathHelper.clamp(floatValue0, 0.0F, 1.0F) * field11873), 0, 32767);
    }

    record NestedType532(TextureSetup textureSetup, Matrix3x2f pose, float field11874, float field11875, float field11876, float field11877, int color, short radius, short tintAmount, short shadowStrength, float shadowR, float shadowG, float shadowB, float spread, boolean include2D, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {

        public void setupVertices(VertexConsumer value1) {
            this.emit(value1, this.field11874, this.field11875, 0.0F, 0.0F);
            this.emit(value1, this.field11874, this.field11877, 0.0F, 1.0F);
            this.emit(value1, this.field11876, this.field11877, 1.0F, 1.0F);
            this.emit(value1, this.field11876, this.field11875, 1.0F, 0.0F);
        }

        public RenderPipeline pipeline() {
            return this.include2D ? RecoveredType235.field15291 : RecoveredType235.field15290;
        }

        private void emit(VertexConsumer value1_2, float floatValue2, float floatValue3_2, float floatValue4_2, float floatValue5_2) {
            value1_2.vertex(this.pose, floatValue2, floatValue3_2).color(this.color).texture(floatValue4_2, floatValue5_2).overlay(this.radius, this.tintAmount).light(this.shadowStrength, 0).normal(this.shadowR, this.shadowG, this.shadowB).lineWidth(this.spread);
        }
    }
}
