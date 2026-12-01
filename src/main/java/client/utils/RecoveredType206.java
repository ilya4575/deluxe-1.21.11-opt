package client.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Arrays;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RecoveredType206 implements SimpleGuiElementRenderState {

    private final Matrix3x2f field13180;

    private final TextureSetup field13181;

    private final ScreenRect field13182;

    private final boolean field13183;

    private final float field13184;

    private static final int field13185 = 14;

    private float[] field13186 = new float[224];

    private int[] field13187 = new int[64];

    private int field13188;

    private float field13189;

    private float field13190;

    private float field13191;

    private float field13192;

    private ScreenRect field13193;

    private static final float field13194 = Float.MAX_VALUE;

    private static final float field13195 = Float.MAX_VALUE;

    private static final float field13196 = -Float.MAX_VALUE;

    private static final float field13197 = -Float.MAX_VALUE;

    private static final float field13198 = 0.001F;

    private void vertex(VertexConsumer value1, float floatValue2, float floatValue3, float floatValue4, float floatValue5, int intValue6) {
        value1.vertex(this.field13180, floatValue2, floatValue3).texture(floatValue4, floatValue5).color(intValue6).lineWidth(this.field13184);
    }

    private float[] rotate(float floatValue1, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2, float floatValue6) {
        float floatValue7_3 = floatValue1 - floatValue3_2;
        float floatValue8_2 = floatValue2_2 - floatValue4_2;
        return new float[] { floatValue3_2 + floatValue7_3 * floatValue6 - floatValue8_2 * floatValue5_2, floatValue4_2 + floatValue7_3 * floatValue5_2 + floatValue8_2 * floatValue6 };
    }

    private void include(float floatValue1_2, float floatValue2_3) {
        this.field13189 = Math.min(this.field13189, floatValue1_2);
        this.field13190 = Math.min(this.field13190, floatValue2_3);
        this.field13191 = Math.max(this.field13191, floatValue1_2);
        this.field13192 = Math.max(this.field13192, floatValue2_3);
    }

    void addGlyph(float floatValue1_3, float floatValue2_4, float floatValue3_3, float floatValue4_3, float floatValue5_3, float floatValue6_2, float floatValue7, float floatValue8, int intValue9, int intValue10, int intValue11, int intValue12, float floatValue13, float floatValue14, float floatValue15, float floatValue16, float floatValue17) {
        this.field13193 = null;
        float floatValue18 = floatValue1_3;
        float floatValue19 = floatValue2_4;
        float floatValue20 = floatValue1_3;
        float floatValue21 = floatValue4_3;
        float floatValue22 = floatValue3_3;
        float floatValue23 = floatValue4_3;
        float floatValue24 = floatValue3_3;
        float floatValue25 = floatValue2_4;
        if (Math.abs(floatValue15) >= field13198) {
            float floatValue26 = (float) Math.toRadians(floatValue15);
            float floatValue27 = (float) Math.sin(floatValue26);
            float floatValue28 = (float) Math.cos(floatValue26);
            float[] floatValue29 = this.rotate(floatValue1_3, floatValue2_4, floatValue16, floatValue17, floatValue27, floatValue28);
            float[] floatValue30 = this.rotate(floatValue1_3, floatValue4_3, floatValue16, floatValue17, floatValue27, floatValue28);
            float[] floatValue31 = this.rotate(floatValue3_3, floatValue4_3, floatValue16, floatValue17, floatValue27, floatValue28);
            float[] floatValue32 = this.rotate(floatValue3_3, floatValue2_4, floatValue16, floatValue17, floatValue27, floatValue28);
            floatValue18 = floatValue29[0];
            floatValue19 = floatValue29[1];
            floatValue20 = floatValue30[0];
            floatValue21 = floatValue30[1];
            floatValue22 = floatValue31[0];
            floatValue23 = floatValue31[1];
            floatValue24 = floatValue32[0];
            floatValue25 = floatValue32[1];
        }
        if (this.field13188 * 4 >= this.field13187.length) {
            this.field13186 = Arrays.copyOf(this.field13186, this.field13186.length * 2);
            this.field13187 = Arrays.copyOf(this.field13187, this.field13187.length * 2);
        }
        int intValue33 = this.field13188 * 14;
        int intValue34 = this.field13188 * 4;
        this.field13186[intValue33] = floatValue18;
        this.field13186[intValue33 + 1] = floatValue19;
        this.field13186[intValue33 + 2] = floatValue20;
        this.field13186[intValue33 + 3] = floatValue21;
        this.field13186[intValue33 + 4] = floatValue22;
        this.field13186[intValue33 + 5] = floatValue23;
        this.field13186[intValue33 + 6] = floatValue24;
        this.field13186[intValue33 + 7] = floatValue25;
        this.field13186[intValue33 + 8] = floatValue5_3;
        this.field13186[intValue33 + 9] = floatValue6_2;
        this.field13186[intValue33 + 10] = floatValue7;
        this.field13186[intValue33 + 11] = floatValue8;
        this.field13186[intValue33 + 12] = floatValue13;
        this.field13186[intValue33 + 13] = floatValue14;
        this.field13187[intValue34] = intValue9;
        this.field13187[intValue34 + 1] = intValue10;
        this.field13187[intValue34 + 2] = intValue11;
        this.field13187[intValue34 + 3] = intValue12;
        this.field13188++;
        this.include(floatValue18, floatValue19);
        this.include(floatValue20, floatValue21);
        this.include(floatValue22, floatValue23);
        this.include(floatValue24, floatValue25);
    }

    public TextureSetup textureSetup() {
        return this.field13181;
    }

    RecoveredType206(Matrix3x2f value1_2, TextureSetup set2, ScreenRect value3, boolean flag4, float floatValue5_4) {
        this.field13189 = field13194;
        this.field13190 = field13195;
        this.field13191 = field13196;
        this.field13192 = field13197;
        this.field13180 = new Matrix3x2f(value1_2);
        this.field13181 = set2;
        this.field13182 = value3;
        this.field13183 = flag4;
        this.field13184 = floatValue5_4;
    }

    public ScreenRect bounds() {
        if (this.field13193 != null) {
            return this.field13193;
        } else if (this.field13188 == 0) {
            return this.field13193 = new ScreenRect(0, 0, 1, 1);
        } else {
            int intValue1 = (int) Math.floor(this.field13189);
            int intValue2 = (int) Math.floor(this.field13190);
            int intValue3 = Math.max(1, (int) Math.ceil(this.field13191 - this.field13189));
            int intValue4 = Math.max(1, (int) Math.ceil(this.field13192 - this.field13190));
            ScreenRect value5 = new ScreenRect(intValue1, intValue2, intValue3, intValue4).transformEachVertex(this.field13180);
            return this.field13193 = this.field13182 == null ? value5 : this.field13182.intersection(value5);
        }
    }

    public void setupVertices(VertexConsumer value1_3) {
        float[] floatValue2_6 = this.field13186;
        int[] intValue3_2 = this.field13187;
        for (int index4 = 0; index4 < this.field13188; index4++) {
            int index5 = index4 * 14;
            int index6 = index4 * 4;
            float floatValue7_4 = floatValue2_6[index5];
            float floatValue8_3 = floatValue2_6[index5 + 1];
            float floatValue9 = floatValue2_6[index5 + 2];
            float floatValue10 = floatValue2_6[index5 + 3];
            float floatValue11 = floatValue2_6[index5 + 4];
            float floatValue12 = floatValue2_6[index5 + 5];
            float floatValue13_2 = floatValue2_6[index5 + 6];
            float floatValue14_2 = floatValue2_6[index5 + 7];
            float floatValue15_2 = floatValue2_6[index5 + 8];
            float floatValue16_2 = floatValue2_6[index5 + 9];
            float floatValue17_2 = floatValue2_6[index5 + 10];
            float floatValue18_2 = floatValue2_6[index5 + 11];
            float floatValue19_2 = floatValue2_6[index5 + 12];
            float floatValue20_2 = floatValue2_6[index5 + 13];
            int index21 = intValue3_2[index6];
            int index22 = intValue3_2[index6 + 1];
            int index23 = intValue3_2[index6 + 2];
            int index24 = intValue3_2[index6 + 3];
            if (this.field13183) {
                this.shimmerVertex(value1_3, floatValue7_4, floatValue8_3, floatValue15_2, floatValue16_2, index21, floatValue19_2);
                this.shimmerVertex(value1_3, floatValue9, floatValue10, floatValue15_2, floatValue18_2, index24, floatValue19_2);
                this.shimmerVertex(value1_3, floatValue11, floatValue12, floatValue17_2, floatValue18_2, index23, floatValue20_2);
                this.shimmerVertex(value1_3, floatValue13_2, floatValue14_2, floatValue17_2, floatValue16_2, index22, floatValue20_2);
            } else {
                this.vertex(value1_3, floatValue7_4, floatValue8_3, floatValue15_2, floatValue16_2, index21);
                this.vertex(value1_3, floatValue9, floatValue10, floatValue15_2, floatValue18_2, index24);
                this.vertex(value1_3, floatValue11, floatValue12, floatValue17_2, floatValue18_2, index23);
                this.vertex(value1_3, floatValue13_2, floatValue14_2, floatValue17_2, floatValue16_2, index22);
            }
        }
    }

    private void shimmerVertex(VertexConsumer value1_4, float floatValue2_5, float floatValue3_4, float floatValue4_4, float floatValue5_5, int intValue6_2, float floatValue7_2) {
        value1_4.vertex(this.field13180, floatValue2_5, floatValue3_4).texture(floatValue4_4, floatValue5_5).color(intValue6_2).lineWidth(floatValue7_2);
    }

    public RenderPipeline pipeline() {
        return this.field13183 ? RecoveredType155.field4934 : RecoveredType155.field4933;
    }

    public ScreenRect scissorArea() {
        return this.field13182;
    }

    private record NestedType564(float field13199, float field13200, float field13201, float field13202, float field13203, float field13204, float field13205, float field13206, float field13207, float field13208, float field13209, float field13210, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft, float field13211, float field13212) {
    }
}
