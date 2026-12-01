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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

public final class RecoveredType169 implements AutoCloseable {

    private static final int field11878 = 512;

    private static final int field11879 = 6;

    private static final int field11880 = 4;

    private static final int field11881 = 49152;

    private static volatile RecoveredType169 field11882;

    private static final VertexFormat field11883 = VertexFormat.builder().add(RecoveredType169.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType169.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType169.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType169.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field11884 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3968(RecoveredType169.field11910)).withVertexShader(operation3968(RecoveredType169.field11911)).withFragmentShader(operation3968(RecoveredType169.field11912)).withVertexFormat(field11883, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType169.TEXT_SAMPLER0).withUniform(RecoveredType169.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType169.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType169.TEXT_IMAGEPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).build();

    public static final RenderPipeline field11885 = RenderPipeline.builder(new Snippet[0]).withLocation(operation3968(RecoveredType169.field11913)).withVertexShader(operation3968(RecoveredType169.field11914)).withFragmentShader(operation3968(RecoveredType169.field11915)).withVertexFormat(field11883, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType169.TEXT_SAMPLER0_2).withUniform(RecoveredType169.TEXT_DYNAMICTRANSFORMS_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType169.TEXT_PROJECTION_2, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType169.TEXT_IMAGEPARAMSARRAY_3, UniformType.UNIFORM_BUFFER).build();

    private static final int field11886 = 4;

    private final Map<Identifier, RecoveredType169.NestedType533> field11887 = new HashMap<>();

    private int field11888 = 4;

    private final Map<RecoveredType169.NestedType535, RecoveredType25> field11889 = new LinkedHashMap<>(32);

    private final List<RecoveredType325> field11890 = new ArrayList<>(128);

    private final ByteBuffer field11891;

    private DrawContext field11892;

    private GpuBuffer field11893;

    private boolean field11894;

    private static final int field11895 = 49152;

    private static final String TEXT_IMAGEPARAMSARRAY = "ImageParamsArray";

    private static final float field11896 = 0.5F;

    private static final String field11897 = "[ImageRenderer] Failed to submit image: {}";

    private static final String field11898 = "/";

    private static final String field11899 = "assets/";

    private static final String field11900 = "assets/";

    private static final String field11901 = "images/";

    private static final String field11902 = ".";

    private static final String TEXT_DELUXE = "deluxe";

    private static final long field11903 = 49152L;

    private static final long field11904 = 49152L;

    private static final float field11905 = 255.0F;

    private static final float field11906 = 255.0F;

    private static final float field11907 = 255.0F;

    private static final float field11908 = 255.0F;

    private static final float field11909 = 0.001F;

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_DELUXE_IMAGE_PARAMS = "deluxe_image_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field11910 = "pipeline/image";

    private static final String field11911 = "core/image";

    private static final String field11912 = "core/image";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_IMAGEPARAMSARRAY_2 = "ImageParamsArray";

    private static final String field11913 = "pipeline/image_glow";

    private static final String field11914 = "core/image";

    private static final String field11915 = "core/image";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS_2 = "DynamicTransforms";

    private static final String TEXT_PROJECTION_2 = "Projection";

    private static final String TEXT_IMAGEPARAMSARRAY_3 = "ImageParamsArray";

    private GpuBuffer operation3946() {
        if (!this.field11894 && this.field11893 != null) {
            return this.field11893;
        } else {
            this.operation3952();
            return !this.field11894 && this.field11893 != null ? this.field11893 : null;
        }
    }

    private static void operation3947(ByteBuffer buffer0, int intValue1, int intValue2) {
        buffer0.putFloat(intValue1, (intValue2 >>> 16 & 0xFF) / field11905);
        buffer0.putFloat(intValue1 + 4, (intValue2 >>> 8 & 0xFF) / field11906);
        buffer0.putFloat(intValue1 + 8, (intValue2 & 0xFF) / field11907);
        buffer0.putFloat(intValue1 + 12, (intValue2 >>> 24 & 0xFF) / field11908);
    }

    private ByteBuffer operation3948() {
        ByteBuffer buffer1 = this.field11891;
        buffer1.clear();
        for (int index2 = 0; index2 < this.field11890.size(); index2++) {
            RecoveredType325 value3 = this.field11890.get(index2);
            int index4 = index2 * 6 * 4 * 4;
            buffer1.putFloat(index4, value3.radiusTL());
            buffer1.putFloat(index4 + 4, value3.radiusTR());
            buffer1.putFloat(index4 + 8, value3.radiusBR());
            buffer1.putFloat(index4 + 12, value3.radiusBL());
            buffer1.putFloat(index4 + 16, value3.width());
            buffer1.putFloat(index4 + 20, value3.height());
            buffer1.putFloat(index4 + 24, value3.smoothness());
            buffer1.putFloat(index4 + 28, 0.0F);
            operation3947(buffer1, index4 + 32, value3.colorTopLeft());
            operation3947(buffer1, index4 + 48, value3.colorTopRight());
            operation3947(buffer1, index4 + 64, value3.colorBottomRight());
            operation3947(buffer1, index4 + 80, value3.colorBottomLeft());
        }
        buffer1.limit(this.operation3972());
        buffer1.position(0);
        return buffer1;
    }

    public void operation3949() {
        this.field11887.clear();
    }

    public void operation3950() {
        this.field11892 = null;
        this.field11889.clear();
    }

    public void operation3951(DrawContext drawContext1) {
        if (this.field11892 != drawContext1) {
            this.field11889.clear();
        }
        this.field11892 = drawContext1;
    }

    public void operation3952() {
        if (!this.field11890.isEmpty() && this.field11894) {
            GpuBuffer buffer1_2 = this.operation3967();
            if (buffer1_2 != null) {
                try {
                    ByteBuffer buffer2 = this.operation3948();
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1_2.slice(0L, buffer2.remaining()), buffer2);
                    this.field11894 = false;
                } catch (RuntimeException exception3) {
                    this.field11894 = true;
                }
            }
        }
    }

    private Identifier operation3953(String text1) {
        if (text1 != null && !text1.isBlank()) {
            String text2 = text1.trim().replace('\\', '/');
            if (text2.startsWith(field11898)) {
                text2 = text2.substring(1);
            }
            if (text2.startsWith(field11899)) {
                text2 = text2.substring(field11900.length());
                int intValue3 = text2.indexOf(47);
                if (intValue3 >= 0) {
                    String text4 = text2.substring(0, intValue3);
                    String text5 = text2.substring(intValue3 + 1);
                    return Identifier.of(text4, text5);
                }
            }
            if (text2.indexOf(58) >= 0) {
                return Identifier.tryParse(text2);
            } else {
                if (!text2.startsWith(field11901)) {
                    text2 = "images/" + text2;
                }
                if (!text2.contains(field11902)) {
                    text2 = text2 + ".png";
                }
                return Identifier.of(TEXT_DELUXE, text2);
            }
        } else {
            return null;
        }
    }

    public void operation3954(RenderPass value1) {
        if (value1 != null && !this.field11890.isEmpty()) {
            GpuBuffer buffer2_2 = this.operation3946();
            if (buffer2_2 != null) {
                value1.setUniform(TEXT_IMAGEPARAMSARRAY, buffer2_2);
            }
        }
    }

    int operation3955(RecoveredType325 value1_2) {
        int intValue2_2 = this.field11890.size();
        if (intValue2_2 == 512) {
            return -1;
        } else {
            this.field11890.add(value1_2);
            this.field11894 = true;
            return intValue2_2;
        }
    }

    public void operation3956(RecoveredType264 value1_3) {
        this.operation3969(this.field11892, value1_3);
    }

    private static float operation3958(float floatValue0, float floatValue1, float floatValue2) {
        return Math.max(floatValue1, Math.min(floatValue2, floatValue0));
    }

    private static int operation3959(int intValue0) {
        return intValue0;
    }

    public boolean operation3960(RenderPipeline value1_4) {
        return value1_4 == field11884 || value1_4 == field11885;
    }

    private static float operation3961(float floatValue0_2) {
        return !Float.isFinite(floatValue0_2) ? 0.0F : Math.max(field11909, floatValue0_2);
    }

    public static void operation3962() {
        RecoveredType169 value0_2 = field11882;
        if (value0_2 != null) {
            value0_2.close();
            field11882 = null;
        }
    }

    public static RecoveredType169 operation3963() {
        RecoveredType169 value0_3 = field11882;
        if (value0_3 == null) {
            synchronized (RecoveredType169.class) {
                value0_3 = field11882;
                if (value0_3 == null) {
                    value0_3 = new RecoveredType169();
                    field11882 = value0_3;
                }
            }
        }
        return value0_3;
    }

    private void operation3964() {
        if (this.field11893 != null) {
            this.field11893.close();
            this.field11893 = null;
        }
    }

    private RecoveredType169() {
        this.field11891 = ByteBuffer.allocateDirect(field11895).order(ByteOrder.nativeOrder());
    }

    private RecoveredType232 operation3965(String text1_2) {
        Identifier value2_2 = this.operation3953(text1_2);
        if (value2_2 == null) {
            return null;
        } else {
            MinecraftClient client3 = MinecraftClient.getInstance();
            if (client3 == null) {
                return null;
            } else {
                TextureManager value4 = client3.getTextureManager();
                if (value4 == null) {
                    return null;
                } else if (this.field11888 <= 0 && !this.field11887.containsKey(value2_2)) {
                    return null;
                } else {
                    AbstractTexture value5 = value4.getTexture(value2_2);
                    if (value5 != null && value5.getGlTextureView() != null && value5.getGlTexture() != null) {
                        RecoveredType169.NestedType533 value6 = this.field11887.get(value2_2);
                        if (value6 != null && value6.texture() == value5) {
                            return value6.value();
                        } else {
                            this.field11888--;
                            int intValue7 = Math.max(1, value5.getGlTexture().getWidth(0));
                            int intValue8 = Math.max(1, value5.getGlTexture().getHeight(0));
                            TextureSetup set9 = TextureSetup.of(value5.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            TextureSetup set10 = TextureSetup.of(value5.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            RecoveredType232 value11 = new RecoveredType232(value2_2, set9, set10, intValue7, intValue8);
                            this.field11887.put(value2_2, new RecoveredType169.NestedType533(value5, value11));
                            return value11;
                        }
                    } else {
                        return null;
                    }
                }
            }
        }
    }

    public void operation3966() {
        this.field11889.clear();
    }

    private GpuBuffer operation3967() {
        if (this.field11893 != null && !this.field11893.isClosed() && this.field11893.size() >= field11903) {
            return this.field11893;
        } else {
            this.operation3964();
            try {
                this.field11893 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_IMAGE_PARAMS, 136, field11904);
                return this.field11893;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static Identifier operation3968(String text0) {
        return Identifier.of(TEXT_DELUXE_2, text0);
    }

    private void operation3969(DrawContext drawContext1_2, RecoveredType264 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            RecoveredType232 value3_2 = this.operation3965(value2.texture());
            if (value3_2 != null) {
                float floatValue4 = value2.explicitWidth() > 0.0F ? value2.explicitWidth() : value3_2.drawWidth(value2.size());
                float floatValue5 = value2.explicitHeight() > 0.0F ? value2.explicitHeight() : value3_2.drawHeight(value2.size());
                if (!(floatValue4 <= 0.0F) && !(floatValue5 <= 0.0F)) {
                    float floatValue6 = Math.max(0.0F, Math.min(floatValue4, floatValue5) * field11896);
                    RecoveredType325 value7 = new RecoveredType325(value2.field7365(), value2.field7366(), floatValue4, floatValue5, operation3958(value2.radiusTL(), 0.0F, floatValue6), operation3958(value2.radiusTR(), 0.0F, floatValue6), operation3958(value2.radiusBR(), 0.0F, floatValue6), operation3958(value2.radiusBL(), 0.0F, floatValue6), operation3961(value2.smoothness()), operation3959(value2.colorTopLeft()), operation3959(value2.colorTopRight()), operation3959(value2.colorBottomRight()), operation3959(value2.colorBottomLeft()), operation3958(value2.field7367(), 0.0F, 1.0F), operation3958(value2.field7368(), 0.0F, 1.0F), operation3958(value2.field7369(), 0.0F, 1.0F), operation3958(value2.field7370(), 0.0F, 1.0F), Float.isFinite(value2.rotationDegrees()) ? value2.rotationDegrees() : 0.0F, Float.isFinite(value2.rotationOriginX()) ? value2.rotationOriginX() : 0.0F, Float.isFinite(value2.rotationOriginY()) ? value2.rotationOriginY() : 0.0F);
                    try {
                        GuiRenderState value8 = ((DrawContextAccessor) drawContext1_2).getGuiRenderState();
                        int intValue9 = ((RecoveredType182) value8).getLayerSerial();
                        Matrix3x2f value10 = RecoveredType70.operation3204(drawContext1_2);
                        ScreenRect value11_2 = RecoveredType324.operation2920();
                        RecoveredType169.NestedType535 value12 = new RecoveredType169.NestedType535(value8, intValue9, value3_2.field6232(), value2.nearest() && Math.abs(value7.field17450() - value7.field17448()) * value3_2.width() <= floatValue4 * RecoveredType70.operation3203() * value10.m00() && Math.abs(value7.field17451() - value7.field17449()) * value3_2.height() <= floatValue5 * RecoveredType70.operation3203() * value10.m00(), RecoveredType169.NestedType534.operation3973(value10), value11_2, value2.glow());
                        RecoveredType25 value13 = this.field11889.get(value12);
                        if (value13 == null) {
                            value13 = new RecoveredType25(value10, value3_2, value11_2, value12.nearest(), value2.glow());
                            value13.add(value7);
                            this.field11889.put(value12, value13);
                            value8.addSimpleElement(value13);
                        } else {
                            value13.add(value7);
                        }
                    } catch (RuntimeException exception14) {
                        DeluxeClient.logger().warn(field11897, value2.texture(), exception14);
                    }
                }
            }
        }
    }

    public boolean operation3970(String text1_3) {
        return this.operation3965(text1_3) != null;
    }

    @Override
    public void close() {
        this.field11889.clear();
        this.field11890.clear();
        this.field11887.clear();
        this.field11892 = null;
        this.operation3964();
    }

    public void operation3971() {
        this.field11888 = 4;
        this.field11890.clear();
        this.field11894 = false;
    }

    private int operation3972() {
        return this.field11890.size() * 6 * 4 * 4;
    }

    private record NestedType533(AbstractTexture texture, RecoveredType232 value) {
    }

    private record NestedType534(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType169.NestedType534 operation3973(Matrix3x2f value0) {
            return new RecoveredType169.NestedType534(value0.m00(), value0.m01(), value0.m10(), value0.m11(), value0.m20(), value0.m21());
        }
    }

    private record NestedType535(GuiRenderState state, int layerSerial, Identifier texture, boolean nearest, RecoveredType169.NestedType534 pose, ScreenRect scissorArea, boolean glow) {
    }
}
