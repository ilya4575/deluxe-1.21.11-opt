package client.utils;

import client.DeluxeClient;
import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType84 implements AutoCloseable {

    private static final int field3781 = 256;

    private static final int field3782 = 3;

    private static final int field3783 = 4;

    private static final int field3784 = 12288;

    private static final int field3785 = 96;

    private static final int field3786 = 96;

    private static final VertexFormat field3787 = VertexFormat.builder().add(RecoveredType84.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType84.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType84.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType84.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    private static volatile RecoveredType84 field3788;

    public static final RenderPipeline field3789 = RenderPipeline.builder(new Snippet[0]).withLocation(operation1534(RecoveredType84.field3815)).withVertexShader(operation1534(RecoveredType84.field3816)).withFragmentShader(operation1534(RecoveredType84.field3817)).withVertexFormat(field3787, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType84.TEXT_SAMPLER0).withUniform(RecoveredType84.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType84.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType84.TEXT_RECTHALFICONPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    private final List<RecoveredType91> field3790 = new ArrayList<>(32);

    private final Map<RecoveredType84.NestedType488, RecoveredType47> field3791 = new LinkedHashMap<>(32);

    private DrawContext field3792;

    private GpuBuffer field3793;

    private boolean field3794 = true;

    private static final String TEXT_RECTHALFICONPARAMSARRAY = "RectHalfIconParamsArray";

    private static final String field3795 = "[HalfIconRectangle] Failed to submit icon rectangle";

    private static final float field3796 = 0.5F;

    private static final float field3797 = 0.5F;

    private static final float field3798 = 0.5F;

    private static final float field3799 = 0.5F;

    private static final float field3800 = 0.5F;

    private static final float field3801 = 0.5F;

    private static final float field3802 = 0.92F;

    private static final long field3803 = 12288L;

    private static final long field3804 = 12288L;

    private static final float field3805 = 0.5F;

    private static final float field3806 = 90.0F;

    private static final long field3807 = -7046029254386353131L;

    private static final long field3808 = -4658895280553007687L;

    private static final long field3809 = -7723592293110705685L;

    private static final long field3810 = -4658895280553007687L;

    private static final long field3811 = -7723592293110705685L;

    private static final long field3812 = 16777215L;

    private static final float field3813 = 1.6777215E7F;

    private static final int field3814 = 16777215;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_RECT_HALF_ICON_PARAMS = "deluxe_rect_half_icon_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field3815 = "pipeline/rect_half_icon";

    private static final String field3816 = "core/rect_half_icon";

    private static final String field3817 = "core/rect_half_icon";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_RECTHALFICONPARAMSARRAY_2 = "RectHalfIconParamsArray";

    public void operation1522(RecoveredType91 value1) {
        this.operation1532(this.field3792, value1);
    }

    public boolean operation1523(RenderPipeline value1_2) {
        return value1_2 == field3789;
    }

    private static RecoveredType84.NestedType486 operation1524(float floatValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
        float floatValue6 = floatValue0 - floatValue2;
        float floatValue7 = floatValue1 - floatValue3;
        return new RecoveredType84.NestedType486(floatValue2 + floatValue6 * floatValue5 - floatValue7 * floatValue4, floatValue3 + floatValue6 * floatValue4 + floatValue7 * floatValue5);
    }

    private static float operation1525(long longValue0, int intValue2, int intValue3, int intValue4) {
        long longValue5 = longValue0 ^ intValue2 * field3807 ^ intValue3 * field3808 ^ intValue4 * field3809;
        longValue5 ^= longValue5 >>> 30;
        longValue5 *= field3810;
        longValue5 ^= longValue5 >>> 27;
        longValue5 *= field3811;
        longValue5 ^= longValue5 >>> 31;
        return (float) (longValue5 & field3812) / field3813 * 2.0F - 1.0F;
    }

    private RecoveredType91 operation1526(RecoveredType91 value1_3) {
        float floatValue2_3 = Math.max(0.0F, Math.min(value1_3.width(), value1_3.height()) * field3805);
        float floatValue3_2 = Math.max(value1_3.iconSize(), 1.0F);
        return new RecoveredType91(value1_3.field9857(), value1_3.field9858(), value1_3.width(), value1_3.height(), operation1529(value1_3.radiusTopLeft(), 0.0F, floatValue2_3), operation1529(value1_3.radiusTopRight(), 0.0F, floatValue2_3), operation1529(value1_3.radiusBottomRight(), 0.0F, floatValue2_3), operation1529(value1_3.radiusBottomLeft(), 0.0F, floatValue2_3), value1_3.colorTopLeft(), value1_3.colorTopRight(), value1_3.colorBottomRight(), value1_3.colorBottomLeft(), Math.max(value1_3.smoothness(), 0.0F), value1_3.fontName(), value1_3.icon(), floatValue3_2, value1_3.iconColor(), Math.max(value1_3.spacingX(), floatValue3_2), Math.max(value1_3.spacingY(), floatValue3_2), Math.max(value1_3.paddingX(), 0.0F), Math.max(value1_3.paddingY(), 0.0F), Math.max(value1_3.jitterX(), 0.0F), Math.max(value1_3.jitterY(), 0.0F), operation1529(value1_3.rotationMaxDegrees(), 0.0F, field3806), value1_3.seed());
    }

    int operation1528(RecoveredType91 value1_4) {
        int intValue2_2 = this.field3790.size();
        if (intValue2_2 == 256) {
            return -1;
        } else {
            this.field3790.add(value1_4);
            this.field3794 = true;
            return intValue2_2;
        }
    }

    private static float operation1529(float floatValue0_2, float floatValue1_2, float floatValue2_2) {
        return Math.max(floatValue1_2, Math.min(floatValue2_2, floatValue0_2));
    }

    public void operation1530() {
        this.field3790.clear();
        this.field3794 = false;
    }

    private List<RecoveredType47.NestedType472> operation1531(RecoveredType91 value1_5, RecoveredType161.NestedType522 value2, RecoveredType161.NestedType520 value3) {
        ArrayList list4 = new ArrayList(64);
        float floatValue5_2 = Math.max(value1_5.spacingX(), Math.max(value2.width(), 1.0F));
        float floatValue6_2 = Math.max(value1_5.spacingY(), Math.max(value2.height(), 1.0F));
        float floatValue7_2 = value1_5.field9857() + value1_5.paddingX() + value2.width() * field3796;
        float floatValue8 = value1_5.field9858() + value1_5.paddingY() + value2.height() * field3797;
        float floatValue9 = value1_5.field9857() + value1_5.width() - value1_5.paddingX() - value2.width() * field3798;
        float floatValue10 = value1_5.field9858() + value1_5.height() - value1_5.paddingY() - value2.height() * field3799;
        if (!(floatValue9 < floatValue7_2) && !(floatValue10 < floatValue8)) {
            int intValue11 = Math.min(96, Math.max(1, (int) Math.floor((floatValue10 - floatValue8) / floatValue6_2) + 1));
            int intValue12 = Math.min(96, Math.max(1, (int) Math.floor((floatValue9 - floatValue7_2) / floatValue5_2) + 1));
            for (int index13 = 0; index13 < intValue11; index13++) {
                for (int index14 = 0; index14 < intValue12; index14++) {
                    float floatValue15 = floatValue7_2 + index14 * floatValue5_2 + operation1525(value1_5.seed(), index14, index13, 1) * value1_5.jitterX();
                    float floatValue16 = floatValue8 + index13 * floatValue6_2 + operation1525(value1_5.seed(), index14, index13, 2) * value1_5.jitterY();
                    float floatValue17 = (float) Math.toRadians(operation1525(value1_5.seed(), index14, index13, 3) * value1_5.rotationMaxDegrees());
                    float floatValue18 = (float) Math.sin(floatValue17);
                    float floatValue19 = (float) Math.cos(floatValue17);
                    float floatValue20 = floatValue15 - value2.width() * field3800;
                    float floatValue21 = floatValue16 - value2.height() * field3801;
                    int index22 = operation1540(value1_5.iconColor(), 1.0F - operation1529((floatValue16 - value1_5.field9858()) / Math.max(value1_5.height(), 1.0F), 0.0F, 1.0F) * field3802);
                    for (RecoveredType161.NestedType523 value24 : value3.glyphs()) {
                        float floatValue25 = floatValue20 + value24.field11458();
                        float floatValue26 = floatValue21 + value24.field11459();
                        float floatValue27 = floatValue20 + value24.field11460();
                        float floatValue28 = floatValue21 + value24.field11461();
                        RecoveredType84.NestedType486 value29 = operation1524(floatValue25, floatValue26, floatValue15, floatValue16, floatValue18, floatValue19);
                        RecoveredType84.NestedType486 value30 = operation1524(floatValue25, floatValue28, floatValue15, floatValue16, floatValue18, floatValue19);
                        RecoveredType84.NestedType486 value31 = operation1524(floatValue27, floatValue28, floatValue15, floatValue16, floatValue18, floatValue19);
                        RecoveredType84.NestedType486 value32 = operation1524(floatValue27, floatValue26, floatValue15, floatValue16, floatValue18, floatValue19);
                        list4.add(new RecoveredType47.NestedType472(value29.field3818(), value29.field3819(), value24.field11462(), value24.field11463(), value30.field3818(), value30.field3819(), value24.field11462(), value24.field11465(), value31.field3818(), value31.field3819(), value24.field11464(), value24.field11465(), value32.field3818(), value32.field3819(), value24.field11464(), value24.field11463(), index22));
                    }
                }
            }
            return list4;
        } else {
            return List.of();
        }
    }

    private void operation1532(DrawContext drawContext1, RecoveredType91 value2_2) {
        if (drawContext1 != null && value2_2 != null && value2_2.iconsVisible()) {
            try {
                RecoveredType91 value3_2 = this.operation1526(value2_2);
                RecoveredType161.NestedType522 value4 = RecoveredType161.operation3898().operation3894(value3_2.fontName(), value3_2.icon(), value3_2.iconSize());
                if (value4.empty()) {
                    return;
                }
                Matrix3x2f value5 = RecoveredType70.operation3204(drawContext1);
                GuiRenderState value6 = ((DrawContextAccessor) drawContext1).getGuiRenderState();
                int intValue7 = ((RecoveredType182) value6).getLayerSerial();
                RecoveredType84.NestedType487 value8 = RecoveredType84.NestedType487.operation1546(value5);
                for (RecoveredType161.NestedType520 value10 : value4.pages()) {
                    if (!value10.glyphs().isEmpty()) {
                        List list11 = this.operation1531(value3_2, value4, value10);
                        if (!list11.isEmpty()) {
                            RecoveredType84.NestedType488 value12 = new RecoveredType84.NestedType488(value6, intValue7, value10.textureSetup(), value8);
                            RecoveredType47 value13 = this.field3791.get(value12);
                            if (value13 == null) {
                                value13 = new RecoveredType47(value5, value10.textureSetup());
                                value13.add(value3_2, list11);
                                this.field3791.put(value12, value13);
                                value6.addSimpleElement(value13);
                            } else {
                                value13.add(value3_2, list11);
                            }
                        }
                    }
                }
            } catch (RuntimeException exception14) {
                DeluxeClient.logger().warn(field3795, exception14);
            }
        }
    }

    public void operation1533(DrawContext drawContext1_2, RecoveredType91 value2_3) {
        this.operation1544(drawContext1_2);
        this.operation1522(value2_3);
        this.operation1542();
    }

    private static Identifier operation1534(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private GpuBuffer operation1535() {
        if (this.field3793 != null && !this.field3793.isClosed() && this.field3793.size() >= field3803) {
            return this.field3793;
        } else {
            this.operation1538();
            try {
                this.field3793 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_RECT_HALF_ICON_PARAMS, 136, field3804);
                return this.field3793;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private GpuBuffer operation1536() {
        if (!this.field3794 && this.field3793 != null) {
            return this.field3793;
        } else {
            this.operation1539();
            if (!this.field3794 && this.field3793 != null) {
                return this.field3793;
            } else {
                this.operation1538();
                this.operation1539();
                return this.field3793;
            }
        }
    }

    public static RecoveredType84 operation1537() {
        RecoveredType84 value0_2 = field3788;
        if (value0_2 == null) {
            synchronized (RecoveredType84.class) {
                value0_2 = field3788;
                if (value0_2 == null) {
                    value0_2 = new RecoveredType84();
                    field3788 = value0_2;
                }
            }
        }
        return value0_2;
    }

    private RecoveredType84() {
    }

    private void operation1538() {
        if (this.field3793 != null) {
            this.field3793.close();
            this.field3793 = null;
        }
    }

    public void operation1539() {
        if (!this.field3790.isEmpty() && this.field3794) {
            GpuBuffer buffer1 = this.operation1535();
            if (buffer1 != null) {
                try {
                    MemoryStack value2_4 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer3 = this.operation1545(value2_4, this.field3790);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1.slice(0L, buffer3.remaining()), buffer3);
                        this.field3794 = false;
                    } catch (Throwable exception6) {
                        if (value2_4 != null) {
                            try {
                                value2_4.close();
                            } catch (Throwable exception5) {
                                exception6.addSuppressed(exception5);
                            }
                        }
                        throw exception6;
                    }
                    if (value2_4 != null) {
                        value2_4.close();
                    }
                } catch (RuntimeException exception7) {
                    this.field3794 = true;
                }
            }
        }
    }

    private static int operation1540(int intValue0, float floatValue1_3) {
        int intValue2_3 = Math.round((intValue0 >>> 24 & 0xFF) * operation1529(floatValue1_3, 0.0F, 1.0F));
        return intValue2_3 << 24 | intValue0 & field3814;
    }

    public static void operation1541() {
        RecoveredType84 value0_3 = field3788;
        if (value0_3 != null) {
            value0_3.close();
            field3788 = null;
        }
    }

    public void operation1542() {
        this.field3792 = null;
        this.field3791.clear();
    }

    @Override
    public void close() {
        this.field3790.clear();
        this.field3791.clear();
        this.field3792 = null;
        this.operation1538();
    }

    public void operation1543(RenderPass value1_6) {
        if (value1_6 != null && !this.field3790.isEmpty()) {
            GpuBuffer buffer2 = this.operation1536();
            if (buffer2 != null) {
                value1_6.setUniform(TEXT_RECTHALFICONPARAMSARRAY, buffer2);
            }
        }
    }

    public void operation1544(DrawContext drawContext1_3) {
        if (this.field3792 != drawContext1_3) {
            this.field3791.clear();
        }
        this.field3792 = drawContext1_3;
    }

    private ByteBuffer operation1545(MemoryStack value1_7, List<RecoveredType91> list2) {
        ByteBuffer buffer3_2 = value1_7.calloc(Math.min(12288, list2.size() * 3 * 4 * 4));
        for (int index4 = 0; index4 < list2.size(); index4++) {
            RecoveredType91 value5_2 = (RecoveredType91) list2.get(index4);
            int index6 = index4 * 3 * 4 * 4;
            buffer3_2.putFloat(index6, value5_2.field9857());
            buffer3_2.putFloat(index6 + 4, value5_2.field9858());
            buffer3_2.putFloat(index6 + 8, value5_2.width());
            buffer3_2.putFloat(index6 + 12, value5_2.height());
            buffer3_2.putFloat(index6 + 16, value5_2.radiusTopLeft());
            buffer3_2.putFloat(index6 + 20, value5_2.radiusTopRight());
            buffer3_2.putFloat(index6 + 24, value5_2.radiusBottomRight());
            buffer3_2.putFloat(index6 + 28, value5_2.radiusBottomLeft());
            buffer3_2.putFloat(index6 + 32, value5_2.smoothness());
            buffer3_2.putFloat(index6 + 36, 0.0F);
            buffer3_2.putFloat(index6 + 40, 0.0F);
            buffer3_2.putFloat(index6 + 44, 0.0F);
        }
        buffer3_2.position(0);
        return buffer3_2;
    }

    private record NestedType486(float x, float y) {

        public float field3818() {
            return this.x;
        }

        public float field3819() {
            return this.y;
        }
    }

    private record NestedType487(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType84.NestedType487 operation1546(Matrix3x2f value0) {
            return new RecoveredType84.NestedType487(value0.m00(), value0.m01(), value0.m10(), value0.m11(), value0.m20(), value0.m21());
        }
    }

    private record NestedType488(GuiRenderState state, int layerSerial, TextureSetup textureSetup, RecoveredType84.NestedType487 pose) {
    }
}
