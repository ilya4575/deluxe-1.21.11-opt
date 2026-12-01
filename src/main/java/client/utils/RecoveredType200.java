package client.utils;

import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

final class RecoveredType200 {

    private static final float field12913 = 5.0E-4F;

    private static final float field12914 = 4.0F;

    private static final float field12915 = 4.0F;

    private static final float field12916 = 5.0E-4F;

    private static final float field12917 = 4.0F;

    private static final float field12918 = 4.0F;

    private static final float field12919 = 0.5F;

    private static final float field12920 = 0.45F;

    private static final float field12921 = 3.0F;

    private static final float field12922 = 3.0F;

    private static final float field12923 = 1.0E-4F;

    private static final float field12924 = 0.5F;

    private static final float field12925 = 0.45F;

    private static final float field12926 = 4.0F;

    private static final float field12927 = (float) -Math.PI;

    private static final float field12928 = (float) (Math.PI * 2);

    private static final float field12929 = (float) Math.PI;

    private static final float field12930 = (float) (Math.PI * 2);

    private static final float field12931 = 0.2F;

    private static final float field12932 = 0.01F;

    private static List<Vector2f> operation4274(float floatValue0, float floatValue1, float floatValue2, float floatValue3) {
        float floatValue4_6 = (float) Math.toRadians(floatValue1) / 2.0F;
        float floatValue5_4 = (float) Math.sin(floatValue4_6);
        if (floatValue5_4 < field12923) {
            return null;
        } else {
            float floatValue6_4 = Math.max(0.0F, floatValue2) / 2.0F;
            float floatValue7_3 = Math.max(field12924, Math.min(floatValue3, (floatValue0 - floatValue6_4) * field12925));
            float floatValue8_3 = floatValue6_4 + floatValue7_3;
            float floatValue9_3 = floatValue0 - floatValue7_3;
            float floatValue10_2 = floatValue8_3 / floatValue5_4;
            if (!(floatValue9_3 <= 0.0F) && !(floatValue10_2 >= floatValue9_3)) {
                float floatValue11_2 = (float) Math.cos(floatValue4_6);
                float floatValue12_3 = (float) Math.sin(floatValue4_6);
                float floatValue13_2 = floatValue10_2 * floatValue11_2;
                float floatValue14 = -floatValue13_2 + (float) Math.sqrt(Math.max(0.0F, floatValue13_2 * floatValue13_2 - floatValue10_2 * floatValue10_2 + floatValue9_3 * floatValue9_3));
                float floatValue15 = (float) Math.atan2(floatValue12_3 * floatValue14, floatValue10_2 + floatValue11_2 * floatValue14);
                if (floatValue15 <= 0.0F) {
                    return null;
                } else {
                    ArrayList list16 = new ArrayList();
                    list16.add(new Vector2f(floatValue10_2, 0.0F));
                    int intValue17 = Math.max(2, Math.round((float) Math.toDegrees(floatValue15 * 2.0F) / field12926));
                    for (int index18 = 0; index18 <= intValue17; index18++) {
                        float floatValue19 = -floatValue15 + floatValue15 * 2.0F * index18 / intValue17;
                        list16.add(new Vector2f(floatValue9_3 * (float) Math.cos(floatValue19), floatValue9_3 * (float) Math.sin(floatValue19)));
                    }
                    return operation4280(list16, floatValue7_3);
                }
            } else {
                return null;
            }
        }
    }

    private static List<Vector2f> operation4275(float floatValue0_2, float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4) {
        float floatValue5_5 = (float) Math.toRadians(Math.abs(floatValue2_2)) / 2.0F;
        float floatValue6_5 = Math.max(field12919, Math.min(floatValue4, (floatValue1_2 - floatValue0_2) * field12920));
        float floatValue7_4 = Math.max(0.0F, floatValue3_2) / 2.0F + floatValue6_5;
        float floatValue8_4 = floatValue1_2 - floatValue6_5;
        float floatValue9_4 = floatValue0_2 + floatValue6_5;
        if (!(floatValue9_4 <= floatValue7_4) && !(floatValue8_4 <= floatValue9_4)) {
            float floatValue10_3 = floatValue5_5 - (float) Math.asin(floatValue7_4 / floatValue8_4);
            float floatValue11_3 = floatValue5_5 - (float) Math.asin(floatValue7_4 / floatValue9_4);
            if (!(floatValue10_3 <= 0.0F) && !(floatValue11_3 <= 0.0F)) {
                ArrayList list12 = new ArrayList();
                int intValue13 = Math.max(2, Math.round((float) Math.toDegrees(floatValue10_3 * 2.0F) / field12921));
                for (int index14 = 0; index14 <= intValue13; index14++) {
                    float floatValue15_2 = -floatValue10_3 + floatValue10_3 * 2.0F * index14 / intValue13;
                    list12.add(new Vector2f(floatValue8_4 * (float) Math.cos(floatValue15_2), floatValue8_4 * (float) Math.sin(floatValue15_2)));
                }
                int intValue17_2 = Math.max(2, Math.round((float) Math.toDegrees(floatValue11_3 * 2.0F) / field12922));
                for (int index18_2 = 0; index18_2 <= intValue17_2; index18_2++) {
                    float floatValue16 = floatValue11_3 - floatValue11_3 * 2.0F * index18_2 / intValue17_2;
                    list12.add(new Vector2f(floatValue9_4 * (float) Math.cos(floatValue16), floatValue9_4 * (float) Math.sin(floatValue16)));
                }
                return operation4280(list12, floatValue6_5);
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static List<Vector2f> operation4276(float floatValue0_3, float floatValue1_3, float floatValue2_3, float floatValue3_3, float floatValue4_2, float floatValue5, float floatValue6) {
        if (!(floatValue2_3 <= 0.0F) && !(Math.abs(floatValue4_2) < field12932)) {
            if (floatValue4_2 < 0.0F) {
                floatValue3_3 += floatValue4_2;
                floatValue4_2 = -floatValue4_2;
            }
            List list7 = operation4274(floatValue2_3, floatValue4_2, floatValue5, floatValue6);
            if (list7 == null) {
                return null;
            } else {
                float floatValue8_5 = (float) Math.toRadians(floatValue3_3 + floatValue4_2 / 2.0F);
                float floatValue9_5 = (float) Math.cos(floatValue8_5);
                float floatValue10_4 = (float) Math.sin(floatValue8_5);
                for (Vector2f vector12 : (Iterable<Vector2f>) (Iterable<?>) (list7)) {
                    vector12.set(floatValue0_3 + vector12.x * floatValue9_5 - vector12.y * floatValue10_4, floatValue1_3 + vector12.x * floatValue10_4 + vector12.y * floatValue9_5);
                }
                return list7;
            }
        } else {
            return null;
        }
    }

    private static float operation4277(Vector2f vector0, Vector2f vector1, float floatValue2_4, float floatValue3_4) {
        float floatValue4_7 = vector1.x - vector0.x;
        float floatValue5_6 = vector1.y - vector0.y;
        float floatValue6_6 = floatValue5_6;
        float floatValue7_5 = -floatValue4_7;
        float floatValue8_6 = (vector0.x + vector1.x) / 2.0F - floatValue2_4;
        float floatValue9_6 = (vector0.y + vector1.y) / 2.0F - floatValue3_4;
        if (floatValue5_6 * floatValue8_6 + floatValue7_5 * floatValue9_6 < 0.0F) {
            floatValue6_6 = -floatValue5_6;
            floatValue7_5 = -floatValue7_5;
        }
        return (float) Math.atan2(floatValue7_5, floatValue6_6);
    }

    static void operation4278(DrawContext drawContext0, TextureSetup set1, Matrix3x2f value2, float floatValue3_5, float floatValue4_3, float floatValue5_2, float floatValue6_2, float floatValue7, float floatValue8, float floatValue9, int intValue10, float floatValue11, float floatValue12) {
        if (drawContext0 != null && !(floatValue11 <= field12913)) {
            List list13 = operation4276(floatValue3_5, floatValue4_3, floatValue5_2, floatValue6_2, floatValue7, floatValue8, floatValue9);
            if (list13 != null) {
                ScreenRect value14 = RecoveredType324.operation2920();
                ScreenRect value15 = RecoveredType292.operation4898(value2, value14, floatValue3_5 - floatValue5_2 - 2.0F, floatValue4_3 - floatValue5_2 - 2.0F, floatValue5_2 * 2.0F + field12914, floatValue5_2 * 2.0F + field12915);
                if (value15 != null) {
                    float floatValue16_2 = 0.0F;
                    float floatValue17 = 0.0F;
                    for (Vector2f vector19 : (Iterable<Vector2f>) (Iterable<?>) (list13)) {
                        floatValue16_2 += vector19.x / list13.size();
                        floatValue17 += vector19.y / list13.size();
                    }
                    boolean flag20 = set1 != null;
                    ((DrawContextAccessor) drawContext0).getGuiRenderState().addSimpleElement(new RecoveredType200.NestedType555(flag20 ? set1 : TextureSetup.empty(), new Matrix3x2f(value2), list13, floatValue16_2, floatValue17, RecoveredType292.operation4894(intValue10, floatValue11), floatValue12, flag20, value14, value15));
                }
            }
        }
    }

    private RecoveredType200() {
    }

    static void operation4279(DrawContext drawContext0_2, TextureSetup set1_2, Matrix3x2f value2_2, float floatValue3_6, float floatValue4_4, float floatValue5_3, float floatValue6_3, float floatValue7_2, float floatValue8_2, float floatValue9_2, float floatValue10, int intValue11, float floatValue12_2, float floatValue13) {
        if (drawContext0_2 != null && !(floatValue12_2 <= field12916)) {
            List list14 = operation4275(floatValue5_3, floatValue6_3, floatValue8_2, floatValue9_2, floatValue10);
            if (list14 != null) {
                float floatValue15_3 = (float) Math.toRadians(floatValue7_2 + floatValue8_2 / 2.0F);
                float floatValue16_3 = (float) Math.cos(floatValue15_3);
                float floatValue17_2 = (float) Math.sin(floatValue15_3);
                float floatValue18 = 0.0F;
                float floatValue19_2 = 0.0F;
                for (Vector2f vector21 : (Iterable<Vector2f>) (Iterable<?>) (list14)) {
                    vector21.set(floatValue3_6 + vector21.x * floatValue16_3 - vector21.y * floatValue17_2, floatValue4_4 + vector21.x * floatValue17_2 + vector21.y * floatValue16_3);
                    floatValue18 += vector21.x / list14.size();
                    floatValue19_2 += vector21.y / list14.size();
                }
                ScreenRect value23 = RecoveredType324.operation2920();
                ScreenRect value24 = RecoveredType292.operation4898(value2_2, value23, floatValue3_6 - floatValue6_3 - 2.0F, floatValue4_4 - floatValue6_3 - 2.0F, floatValue6_3 * 2.0F + field12917, floatValue6_3 * 2.0F + field12918);
                if (value24 != null) {
                    boolean flag22 = set1_2 != null;
                    ((DrawContextAccessor) drawContext0_2).getGuiRenderState().addSimpleElement(new RecoveredType200.NestedType555(flag22 ? set1_2 : TextureSetup.empty(), new Matrix3x2f(value2_2), list14, floatValue18, floatValue19_2, RecoveredType292.operation4894(intValue11, floatValue12_2), floatValue13, flag22, value23, value24));
                }
            }
        }
    }

    private static List<Vector2f> operation4280(List<Vector2f> list0, float floatValue1_4) {
        int intValue2 = list0.size();
        float floatValue3_8 = 0.0F;
        float floatValue4_8 = 0.0F;
        for (Vector2f vector6 : list0) {
            floatValue3_8 += vector6.x / intValue2;
            floatValue4_8 += vector6.y / intValue2;
        }
        ArrayList list16_2 = new ArrayList();
        for (int index17 = 0; index17 < intValue2; index17++) {
            Vector2f vector7 = (Vector2f) list0.get((index17 - 1 + intValue2) % intValue2);
            Vector2f vector8 = (Vector2f) list0.get(index17);
            Vector2f vector9 = (Vector2f) list0.get((index17 + 1) % intValue2);
            float floatValue10_5 = operation4277(vector7, vector8, floatValue3_8, floatValue4_8);
            float floatValue11_4 = operation4277(vector8, vector9, floatValue3_8, floatValue4_8);
            float floatValue12_4 = floatValue11_4 - floatValue10_5;
            while (floatValue12_4 <= field12927) {
                floatValue12_4 += field12928;
            }
            while (floatValue12_4 > field12929) {
                floatValue12_4 -= field12930;
            }
            int index13 = Math.max(1, Math.round(Math.abs(floatValue12_4) / field12931));
            for (int index14_2 = 0; index14_2 <= index13; index14_2++) {
                float floatValue15_4 = floatValue10_5 + floatValue12_4 * index14_2 / index13;
                list16_2.add(new Vector2f(vector8.x + (float) Math.cos(floatValue15_4) * floatValue1_4, vector8.y + (float) Math.sin(floatValue15_4) * floatValue1_4));
            }
        }
        return list16_2;
    }

    record NestedType555(TextureSetup textureSetup, Matrix3x2f pose, List<Vector2f> shape, float anchorX, float anchorY, int color, float tintMix, boolean blur, ScreenRect scissorArea, ScreenRect bounds) implements SimpleGuiElementRenderState {

        private void emit(VertexConsumer value1, float floatValue2_5, float floatValue3_7, float floatValue4_5) {
            value1.vertex(this.pose, floatValue2_5, floatValue3_7).color(this.color).texture(floatValue4_5, 0.0F).overlay(0, 0).light(0, 0).normal(0.0F, 0.0F, 0.0F).lineWidth(this.tintMix);
        }

        public RenderPipeline pipeline() {
            return this.blur ? RecoveredType235.field15293 : RecoveredType235.field15292;
        }

        public void setupVertices(VertexConsumer value1_2) {
            int intValue2_2 = this.shape.size();
            for (int index3 = 0; index3 < intValue2_2; index3++) {
                Vector2f vector4 = this.shape.get(index3);
                Vector2f vector5 = this.shape.get((index3 + 1) % intValue2_2);
                this.emit(value1_2, this.anchorX, this.anchorY, 0.0F);
                this.emit(value1_2, this.anchorX, this.anchorY, 0.0F);
                this.emit(value1_2, vector5.x, vector5.y, 1.0F);
                this.emit(value1_2, vector4.x, vector4.y, 1.0F);
            }
        }
    }
}
