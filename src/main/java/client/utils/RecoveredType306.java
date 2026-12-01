package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType306 {

    static final int field16892 = 0;

    static final int field16893 = 1;

    static final int field16894 = 2;

    static final int field16895 = 3;

    static final int field16896 = 4;

    static final int field16897 = 5;

    private static final float field16898 = 5.0E-4F;

    private static final float field16899 = 0.5F;

    private static final float field16900 = 1.0E-4F;

    private static final float field16901 = 0.25F;

    private static final float field16902 = -0.5F;

    private static final float field16903 = -1.0F;

    private static float operation4959(int intValue0) {
        return switch(intValue0) {
            case 1 ->
                0.0F;
            case 2 ->
                field16902;
            case 3 ->
                field16901;
            case 4 ->
                1.0F;
            case 5 ->
                2.0F;
            default ->
                field16903;
        };
    }

    private RecoveredType306() {
    }

    static void operation4960(DrawContext drawContext0, Matrix3x2f value1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, RecoveredType249 value6, float floatValue7, float floatValue8, float floatValue9, int intValue10, int intValue11, int intValue12, int intValue13, int intValue14) {
        if (drawContext0 != null && !(floatValue4 <= 0.0F) && !(floatValue5 <= 0.0F) && !(floatValue9 <= field16898)) {
            float floatValue15 = intValue14 != 4 && intValue14 != 5 ? floatValue7 : floatValue8;
            float floatValue16 = MinecraftClient.getInstance().getWindow().getScaleFactor() * value1.m00();
            float floatValue17 = 0.0F;
            if (intValue14 == 5) {
                floatValue17 = floatValue8 * field16899 + 1.0F / Math.max(floatValue16, field16900);
                floatValue2 -= floatValue17;
                floatValue3 -= floatValue17;
                floatValue4 += floatValue17 * 2.0F;
                floatValue5 += floatValue17 * 2.0F;
            }
            ScreenRect value18 = RecoveredType324.operation2920();
            ScreenRect value19 = RecoveredType292.operation4898(value1, value18, floatValue2, floatValue3, floatValue4, floatValue5);
            if (value19 != null) {
                int intValue20 = RecoveredType292.operation4894(intValue10, floatValue9);
                int intValue21 = RecoveredType292.operation4894(intValue11, floatValue9);
                int intValue22 = RecoveredType292.operation4894(intValue12, floatValue9);
                int intValue23 = RecoveredType292.operation4894(intValue13, floatValue9);
                short value24 = RecoveredType292.operation4895((value6.getField6827() + (value6.getField6827() > 0.0F ? floatValue17 : 0.0F)) * floatValue16, value6.isField6831());
                short value25 = RecoveredType292.operation4895((value6.getField6828() + (value6.getField6828() > 0.0F ? floatValue17 : 0.0F)) * floatValue16, value6.isField6831());
                short value26 = RecoveredType292.operation4895((value6.getField6829() + (value6.getField6829() > 0.0F ? floatValue17 : 0.0F)) * floatValue16, value6.isField6831());
                short value27 = RecoveredType292.operation4895((value6.getField6830() + (value6.getField6830() > 0.0F ? floatValue17 : 0.0F)) * floatValue16, value6.isField6831());
                ((DrawContextAccessor) drawContext0).getGuiRenderState().addSimpleElement(new RecoveredType306.NestedType615(new Matrix3x2f(value1), floatValue2, floatValue3, floatValue2 + floatValue4, floatValue3 + floatValue5, intValue20, intValue21, intValue22, intValue23, value24, value25, value26, value27, floatValue15 * floatValue16, operation4959(intValue14), value18, value19));
            }
        }
    }

    record NestedType615(Matrix3x2f pose, float field16904, float field16905, float field16906, float field16907, int colorTopLeft, int colorBottomLeft, int colorBottomRight, int colorTopRight, short rBR, short rTR, short rBL, short rTL, float param, float typeSignal, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {

        public RenderPipeline pipeline() {
            return RecoveredType235.field15287;
        }

        private void emit(VertexConsumer value1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, int intValue6) {
            value1_2.vertex(this.pose, floatValue2_2, floatValue3_2).color(intValue6).texture(floatValue4_2, floatValue5_2).overlay(this.rBR, this.rTR).light(this.rBL, this.rTL).normal(this.typeSignal, 0.0F, 0.0F).lineWidth(this.param);
        }

        public TextureSetup textureSetup() {
            return TextureSetup.empty();
        }

        public void setupVertices(VertexConsumer value1_3) {
            this.emit(value1_3, this.field16904, this.field16905, 0.0F, 0.0F, this.colorTopLeft);
            this.emit(value1_3, this.field16904, this.field16907, 0.0F, 1.0F, this.colorBottomLeft);
            this.emit(value1_3, this.field16906, this.field16907, 1.0F, 1.0F, this.colorBottomRight);
            this.emit(value1_3, this.field16906, this.field16905, 1.0F, 0.0F, this.colorTopRight);
        }
    }
}
