package client.utils;

import client.DeluxeClient;
import client.mixins.LayerRenderStateAccessor;
import client.mixins.ItemRenderStateAccessor;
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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.KeyedItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.component.ComponentMap;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

public final class RecoveredType185 implements AutoCloseable {

    private static final int field12199 = 4096;

    private static final int field12200 = 512;

    private static final int field12201 = 4;

    private static final int field12202 = 65536;

    private static final float field12203 = 2.0E-6F;

    private static final float field12204 = 1.0E-4F;

    private static final float field12205 = 1.08F;

    private static final float field12206 = 0.02F;

    private static final float field12207 = 0.98F;

    private static final float field12208 = 0.9F;

    private static final float field12209 = 0.84F;

    private static final float field12210 = 0.78F;

    private static final float field12211 = 0.72F;

    private static volatile RecoveredType185 field12212;

    private static final VertexFormat field12213 = VertexFormat.builder().add(RecoveredType185.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType185.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType185.TEXT_COLOR, VertexFormatElement.COLOR).add(RecoveredType185.TEXT_LINEWIDTH, VertexFormatElement.LINE_WIDTH).build();

    public static final RenderPipeline field12214 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4081(RecoveredType185.field12254)).withVertexShader(operation4081(RecoveredType185.field12255)).withFragmentShader(operation4081(RecoveredType185.field12256)).withSampler(RecoveredType185.TEXT_SAMPLER0).withUniform(RecoveredType185.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType185.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType185.TEXT_ITEMPARAMSARRAY_2, UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withVertexFormat(field12213, DrawMode.QUADS).build();

    private final Map<Identifier, RecoveredType185.NestedType550> field12215 = new HashMap<>();

    private final Map<RecoveredType185.NestedType548, RecoveredType227> field12216;

    private final Map<RecoveredType185.NestedType541, RecoveredType227> field12217;

    private ByteBuffer field12218;

    private final Map<RecoveredType185.NestedType543, RecoveredType29> field12219;

    private final Map<ItemGuiElementRenderState, Integer> field12220;

    private Integer field12221;

    private final float[] field12222;

    private int field12223;

    private DrawContext field12224;

    private GpuBuffer field12225;

    private boolean field12226;

    private static final float field12227 = 0.75F;

    private static final float field12228 = 0.75F;

    private static final String TEXT_ITEMPARAMSARRAY = "ItemParamsArray";

    private static final String field12229 = "[RenderItem] Failed to submit item: {}";

    private static final float field12230 = 2.0E-6F;

    private static final float field12231 = 16.0F;

    private static final float field12232 = 0.25F;

    private static final long field12233 = 65536L;

    private static final long field12234 = 65536L;

    private static final int field12235 = 65536;

    private static final long field12236 = 30000000000L;

    private static final float field12237 = 1.0E9F;

    private static final int field12238 = 65536;

    private static final int field12239 = 65536;

    private static final int field12240 = 65536;

    private static final float field12241 = 255.0F;

    private static final float field12242 = 255.0F;

    private static final float field12243 = 255.0F;

    private static final int field12244 = -16777216;

    private static final int field12245 = 16777215;

    private static final int field12246 = -16777216;

    private static final float field12247 = 0.5F;

    private static final float field12248 = 0.84F;

    private static final float field12249 = 0.98F;

    private static final float field12250 = 0.72F;

    private static final float field12251 = 0.9F;

    private static final float field12252 = 0.84F;

    private static final float field12253 = 0.78F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_DELUXE_ITEM_PARAMS = "deluxe_item_params";

    private static final String TEXT_DELUXE_ITEM_PARAMS_2 = "deluxe_item_params";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String TEXT_LINEWIDTH = "LineWidth";

    private static final String field12254 = "pipeline/item";

    private static final String field12255 = "core/item";

    private static final String field12256 = "core/item";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_ITEMPARAMSARRAY_2 = "ItemParamsArray";

    private Matrix4f operation4074(LayerRenderStateAccessor value1) {
        Entry entry2 = new Entry();
        Transformation value3_3 = value1.getItemTransform();
        if (value3_3 == null) {
            value3_3 = Transformation.IDENTITY;
        }
        value3_3.apply(false, entry2);
        return new Matrix4f(entry2.getPositionMatrix());
    }

    private void operation4075(DrawContext drawContext1, RecoveredType247 value2) {
        float floatValue3_4 = value2.size() / field12231;
        if (!(floatValue3_4 <= 0.0F)) {
            drawContext1.getMatrices().pushMatrix();
            try {
                RecoveredType70.operation3205(drawContext1.getMatrices());
                drawContext1.getMatrices().translate(value2.field6758(), value2.field6759());
                drawContext1.getMatrices().scale(floatValue3_4);
                this.field12221 = operation4107(value2.options().color(), value2.options().alpha());
                drawContext1.drawItem(value2.stack(), 0, 0, value2.seed());
            } finally {
                this.field12221 = null;
                drawContext1.getMatrices().popMatrix();
            }
        }
    }

    private RecoveredType231 operation4076(RecoveredType185.NestedType547 value1_2, RecoveredType185.NestedType544 value2_2) {
        return new RecoveredType231(value1_2.atlas(), value2_2.x(value1_2.field12273()), value2_2.y(value1_2.field12274()), value1_2.field12275(), value1_2.field12276(), value2_2.x(value1_2.field12277()), value2_2.y(value1_2.field12278()), value1_2.field12279(), value1_2.field12280(), value2_2.x(value1_2.field12281()), value2_2.y(value1_2.field12282()), value1_2.field12283(), value1_2.field12284(), value2_2.x(value1_2.field12285()), value2_2.y(value1_2.field12286()), value1_2.field12287(), value1_2.field12288(), value1_2.tint(), value1_2.foil());
    }

    public static void operation4077() {
        RecoveredType185 value0_5 = field12212;
        if (value0_5 != null) {
            value0_5.close();
            field12212 = null;
        }
    }

    private ByteBuffer operation4078(boolean flag1) {
        if (this.field12218 == null) {
            this.field12218 = MemoryUtil.memCalloc(field12235);
        }
        ByteBuffer buffer2 = this.field12218;
        buffer2.clear();
        float floatValue3_5 = (float) (System.nanoTime() % field12236) / field12237;
        for (int index4 = 0; index4 < this.field12223; index4++) {
            int index5 = index4 * 4 * 4;
            buffer2.putFloat(index5, this.field12222[index4]);
            buffer2.putFloat(index5 + 4, floatValue3_5);
            buffer2.putFloat(index5 + 8, 0.0F);
            buffer2.putFloat(index5 + 12, 0.0F);
        }
        int intValue6 = this.field12223 * 4 * 4;
        if (flag1) {
            if (intValue6 < field12238) {
                MemoryUtil.memSet(MemoryUtil.memAddress(buffer2) + intValue6, 0, field12239 - intValue6);
            }
            buffer2.position(0).limit(field12240);
        } else {
            buffer2.position(0).limit(Math.max(16, intValue6));
        }
        return buffer2;
    }

    private boolean operation4079(LayerRenderState value1_3) {
        return value1_3 != null && ((LayerRenderStateAccessor) value1_3).getSpecialRenderer() != null;
    }

    private RecoveredType185() {
        this.field12216 = new LinkedHashMap<RecoveredType185.NestedType548, RecoveredType227>(256, field12227, true) {

            @Override
            protected boolean removeEldestEntry(java.util.Map.Entry<RecoveredType185.NestedType548, RecoveredType227> map1) {
                return this.size() > 512;
            }
        };
        this.field12217 = new LinkedHashMap<RecoveredType185.NestedType541, RecoveredType227>(256, field12228, true) {

            @Override
            protected boolean removeEldestEntry(java.util.Map.Entry<RecoveredType185.NestedType541, RecoveredType227> map1_2) {
                return this.size() > 512;
            }
        };
        this.field12219 = new LinkedHashMap<>(32);
        this.field12220 = new IdentityHashMap<>();
        this.field12222 = new float[4096];
    }

    private GpuBuffer operation4080() {
        if (this.field12225 != null && !this.field12225.isClosed() && this.field12225.size() >= field12233) {
            return this.field12225;
        } else {
            this.operation4104();
            try {
                this.field12225 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_ITEM_PARAMS, 136, field12234);
                return this.field12225;
            } catch (RuntimeException exception2) {
                return null;
            }
        }
    }

    private static Identifier operation4081(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    public void operation4082() {
        this.field12220.clear();
    }

    private static float operation4083(float floatValue0, float floatValue1, float floatValue2, float floatValue3) {
        return floatValue0 * floatValue3 - floatValue2 * floatValue1;
    }

    public void operation4084() {
        this.field12224 = null;
        this.field12219.clear();
    }

    private RecoveredType268 operation4085(Identifier value1_4) {
        if (value1_4 == null) {
            return null;
        } else {
            MinecraftClient client2 = MinecraftClient.getInstance();
            if (client2 == null) {
                return null;
            } else {
                TextureManager value3_4 = client2.getTextureManager();
                if (value3_4 == null) {
                    return null;
                } else {
                    AbstractTexture value4_2 = value3_4.getTexture(value1_4);
                    if (value4_2 != null && value4_2.getGlTextureView() != null) {
                        RecoveredType185.NestedType550 value5_2 = this.field12215.get(value1_4);
                        if (value5_2 != null && value5_2.texture() == value4_2) {
                            return value5_2.value();
                        } else {
                            TextureSetup set6 = TextureSetup.of(value4_2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                            RecoveredType268 value7 = new RecoveredType268(value1_4, set6, TextureSetup.of(value4_2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR)));
                            this.field12215.put(value1_4, new RecoveredType185.NestedType550(value4_2, value7));
                            return value7;
                        }
                    } else {
                        return null;
                    }
                }
            }
        }
    }

    private void operation4086(GuiRenderState value1_5, int intValue2, Matrix3x2f value3, RecoveredType185.NestedType545 value4, RecoveredType268 value5, RecoveredType231 value6, float floatValue7, float floatValue8, float floatValue9, int intValue10, float floatValue11) {
        RecoveredType185.NestedType543 value12 = new RecoveredType185.NestedType543(value1_5, intValue2, value5.field7371(), value4, RecoveredType324.operation2920());
        RecoveredType29 value13 = this.field12219.get(value12);
        if (value13 == null) {
            value13 = new RecoveredType29(value3, value5, RecoveredType324.operation2920());
            value13.add(value6, floatValue7, floatValue8, floatValue9, intValue10, floatValue11);
            this.field12219.put(value12, value13);
            value1_5.addSimpleElement(value13);
        } else {
            value13.add(value6, floatValue7, floatValue8, floatValue9, intValue10, floatValue11);
        }
    }

    private static Vector3f operation4087(Vector3fc position0_2, Matrix4f value1_6) {
        return new Vector3f(position0_2).mulPosition(value1_6);
    }

    private static float operation4088(float floatValue0_2, float floatValue1_2, float floatValue2_2, float floatValue3_2, float floatValue4, float floatValue5, float floatValue6, float floatValue7_2) {
        return Math.abs(operation4083(floatValue0_2, floatValue1_2, floatValue2_2, floatValue3_2) + operation4083(floatValue2_2, floatValue3_2, floatValue4, floatValue5) + operation4083(floatValue4, floatValue5, floatValue6, floatValue7_2) + operation4083(floatValue6, floatValue7_2, floatValue0_2, floatValue1_2)) * field12247;
    }

    @Override
    public void close() {
        this.field12219.clear();
        this.field12220.clear();
        this.field12223 = 0;
        this.field12216.clear();
        this.field12217.clear();
        this.field12215.clear();
        this.field12224 = null;
        this.operation4104();
        if (this.field12218 != null) {
            MemoryUtil.memFree(this.field12218);
            this.field12218 = null;
        }
    }

    private static int operation4089(int intValue0) {
        return (intValue0 & field12244) == 0 && (intValue0 & field12245) != 0 ? intValue0 | field12246 : intValue0;
    }

    public int operation4091(ItemGuiElementRenderState value1_7) {
        return this.field12220.getOrDefault(value1_7, -1);
    }

    public void operation4092(RecoveredType247 value1_8) {
        this.operation4098(this.field12224, value1_8);
    }

    private static int operation4093(int intValue0_2, int intValue1, int intValue2_2) {
        return Math.max(intValue1, Math.min(intValue2_2, intValue0_2));
    }

    private RecoveredType185.NestedType547 operation4094(BakedQuad value1_9, Matrix4f value2_3, int intValue3, boolean flag4, boolean flag5) {
        Vector3fc position6 = value1_9.position0();
        Vector3fc position7 = value1_9.position1();
        Vector3fc position8 = value1_9.position2();
        Vector3fc position9 = value1_9.position3();
        Vector3f position10 = operation4087(position6, value2_3);
        Vector3f position11 = operation4087(position7, value2_3);
        Vector3f position12 = operation4087(position8, value2_3);
        Vector3f position13 = operation4087(position9, value2_3);
        long longValue14 = value1_9.packedUV0();
        long longValue16 = value1_9.packedUV1();
        long longValue18 = value1_9.packedUV2();
        long longValue20 = value1_9.packedUV3();
        float floatValue22 = (position10.z + position11.z + position12.z + position13.z) * field12232;
        int intValue23 = flag5 ? operation4095(intValue3, operation4110(value1_9.face())) : intValue3;
        return new RecoveredType185.NestedType547(value1_9.sprite().getAtlasId(), position10.x, position10.y, Vector2f.getX(longValue14), Vector2f.getY(longValue14), position11.x, position11.y, Vector2f.getX(longValue16), Vector2f.getY(longValue16), position12.x, position12.y, Vector2f.getX(longValue18), Vector2f.getY(longValue18), position13.x, position13.y, Vector2f.getX(longValue20), Vector2f.getY(longValue20), intValue23, flag4, floatValue22, operation4088(position10.x, position10.y, position11.x, position11.y, position12.x, position12.y, position13.x, position13.y), position10.z, position11.z, position12.z, position13.z);
    }

    private static int operation4095(int intValue0_3, float floatValue1_3) {
        intValue0_3 = operation4089(intValue0_3);
        int intValue2_3 = intValue0_3 >>> 24 & 0xFF;
        int intValue3_2 = operation4093(Math.round((intValue0_3 >>> 16 & 0xFF) * floatValue1_3), 0, 255);
        int intValue4 = operation4093(Math.round((intValue0_3 >>> 8 & 0xFF) * floatValue1_3), 0, 255);
        int intValue5 = operation4093(Math.round((intValue0_3 & 0xFF) * floatValue1_3), 0, 255);
        return intValue2_3 << 24 | intValue3_2 << 16 | intValue4 << 8 | intValue5;
    }

    private GpuBuffer operation4096() {
        if (!this.field12226 && this.field12225 != null) {
            return this.field12225;
        } else {
            this.operation4115();
            if (!this.field12226 && this.field12225 != null) {
                return this.field12225;
            } else {
                this.operation4104();
                ByteBuffer buffer1 = this.operation4078(true);
                this.field12225 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_ITEM_PARAMS_2, 128, buffer1);
                this.field12226 = false;
                return this.field12225;
            }
        }
    }

    private static int operation4097(BakedQuad value0, int[] intValue1_2) {
        int intValue2_4 = -1;
        if (value0.hasTint()) {
            int intValue3_3 = value0.tintIndex();
            if (intValue3_3 >= 0 && intValue3_3 < intValue1_2.length) {
                intValue2_4 = operation4089(intValue1_2[intValue3_3]);
            }
        }
        return intValue2_4;
    }

    private void operation4098(DrawContext drawContext1_2, RecoveredType247 value2_4) {
        if (drawContext1_2 != null && value2_4 != null && value2_4.visible()) {
            MinecraftClient client3 = MinecraftClient.getInstance();
            if (client3 != null && client3.getItemModelManager() != null) {
                try {
                    GuiRenderState value4_3 = ((DrawContextAccessor) drawContext1_2).getGuiRenderState();
                    int intValue5_2 = ((RecoveredType182) value4_3).getLayerSerial();
                    Matrix3x2f value6_2 = RecoveredType70.operation3204(drawContext1_2);
                    RecoveredType185.NestedType545 value7_2 = RecoveredType185.NestedType545.operation4116(value6_2);
                    RecoveredType227 value8 = this.operation4111(client3, value2_4);
                    if (value8.specialRenderer()) {
                        this.operation4075(drawContext1_2, value2_4);
                        return;
                    }
                    for (RecoveredType231 value10 : value8.quads()) {
                        RecoveredType268 value11 = this.operation4085(value10.atlas());
                        if (value11 != null) {
                            float floatValue12 = value2_4.options().glintMode().operation3217(value2_4.stack(), value10.foil()) ? value2_4.options().glintStrength() : 0.0F;
                            int index13 = operation4099(value2_4.options().color(), value10.tint(), value2_4.options().alpha());
                            this.operation4086(value4_3, intValue5_2, value6_2, value7_2, value11, value10, value2_4.field6758(), value2_4.field6759(), value2_4.size(), index13, floatValue12);
                        }
                    }
                } catch (RuntimeException exception14) {
                    DeluxeClient.logger().warn(field12229, value2_4.stack().getName().getString(), exception14);
                }
            }
        }
    }

    private static int operation4099(int intValue0_4, int intValue1_3, float floatValue2_3) {
        intValue0_4 = operation4089(intValue0_4);
        intValue1_3 = operation4089(intValue1_3);
        int intValue3_4 = Math.round((intValue0_4 >>> 24 & 0xFF) * ((intValue1_3 >>> 24 & 0xFF) / field12241) * floatValue2_3);
        int intValue4_2 = (intValue0_4 >>> 16 & 0xFF) * (intValue1_3 >>> 16 & 0xFF) / 255;
        int intValue5_3 = (intValue0_4 >>> 8 & 0xFF) * (intValue1_3 >>> 8 & 0xFF) / 255;
        int intValue6_2 = (intValue0_4 & 0xFF) * (intValue1_3 & 0xFF) / 255;
        return operation4093(intValue3_4, 0, 255) << 24 | intValue4_2 << 16 | intValue5_3 << 8 | intValue6_2;
    }

    public void operation4101(DrawContext drawContext1_3) {
        if (this.field12224 != drawContext1_3) {
            this.field12219.clear();
        }
        this.field12224 = drawContext1_3;
    }

    public void operation4102() {
        this.field12216.clear();
        this.field12217.clear();
        this.field12215.clear();
    }

    public void operation4103() {
        this.field12223 = 0;
        this.field12226 = false;
    }

    private void operation4104() {
        if (this.field12225 != null) {
            this.field12225.close();
            this.field12225 = null;
        }
    }

    public boolean operation4105(RenderPipeline value1_10) {
        return value1_10 == field12214;
    }

    public static RecoveredType185 operation4106() {
        RecoveredType185 value0_6 = field12212;
        if (value0_6 == null) {
            synchronized (RecoveredType185.class) {
                value0_6 = field12212;
                if (value0_6 == null) {
                    value0_6 = new RecoveredType185();
                    field12212 = value0_6;
                }
            }
        }
        return value0_6;
    }

    private static int operation4107(int intValue0_5, float floatValue1_4) {
        intValue0_5 = operation4089(intValue0_5);
        float floatValue2_5 = (intValue0_5 >>> 24 & 0xFF) / field12242 * floatValue1_4;
        return Math.round(field12243 * floatValue2_5) << 24 | Math.round((intValue0_5 >>> 16 & 0xFF) * floatValue2_5) << 16 | Math.round((intValue0_5 >>> 8 & 0xFF) * floatValue2_5) << 8 | Math.round((intValue0_5 & 0xFF) * floatValue2_5);
    }

    public void operation4108(ItemGuiElementRenderState value1_11) {
        if (this.field12221 != null) {
            this.field12220.put(value1_11, this.field12221);
        }
    }

    private RecoveredType227 operation4109(ItemRenderState value1_12) {
        ItemRenderStateAccessor value2_7 = (ItemRenderStateAccessor) value1_12;
        LayerRenderState[] value3_5 = value2_7.getLayers();
        int intValue4_3 = Math.min(value2_7.getActiveLayerCount(), value3_5.length);
        for (int index5_2 = 0; index5_2 < intValue4_3; index5_2++) {
            if (this.operation4079(value3_5[index5_2])) {
                return new RecoveredType227(List.of(), value1_12.isAnimated(), true);
            }
        }
        ArrayList list11 = new ArrayList(Math.max(8, intValue4_3 * 8));
        RecoveredType185.NestedType546 value6_3 = new RecoveredType185.NestedType546();
        for (int index7 = 0; index7 < intValue4_3; index7++) {
            this.operation4114(list11, value6_3, value3_5[index7]);
        }
        list11.sort(Comparator.comparingDouble(RecoveredType185.NestedType547::depth));
        RecoveredType185.NestedType544 value12_2 = RecoveredType185.NestedType544.operation4117(value6_3);
        ArrayList list8 = new ArrayList(list11.size());
        for (RecoveredType185.NestedType547 value10_2 : (Iterable<RecoveredType185.NestedType547>) (Iterable<?>) (list11)) {
            list8.add(this.operation4076(value10_2, value12_2));
        }
        return new RecoveredType227(List.copyOf(list8), value1_12.isAnimated(), false);
    }

    private static float operation4110(Direction value0_2) {
        if (value0_2 == null) {
            return field12248;
        } else {
            return switch(value0_2) {
                case UP ->
                    field12249;
                case DOWN ->
                    field12250;
                case NORTH ->
                    field12251;
                case SOUTH ->
                    field12252;
                case EAST, WEST ->
                    field12253;
                default ->
                    throw new MatchException(null, null);
            };
        }
    }

    private RecoveredType227 operation4111(MinecraftClient client1, RecoveredType247 value2_5) {
        RecoveredType185.NestedType548 value3_6 = RecoveredType185.NestedType548.operation4128(value2_5.stack(), value2_5.seed());
        RecoveredType227 value4_4 = this.field12216.get(value3_6);
        if (value4_4 != null) {
            return value4_4;
        } else {
            KeyedItemRenderState value5_3 = new KeyedItemRenderState();
            client1.getItemModelManager().clearAndUpdate(value5_3, value2_5.stack(), ItemDisplayContext.GUI, client1.world, client1.player, value2_5.seed());
            RecoveredType185.NestedType541 value6_4 = new RecoveredType185.NestedType541(value5_3.getModelKey(), value2_5.seed());
            RecoveredType227 value7_3 = this.field12217.get(value6_4);
            if (value7_3 == null) {
                value7_3 = this.operation4109(value5_3);
                this.field12217.put(value6_4, value7_3);
            }
            if (!value5_3.isAnimated()) {
                this.field12216.put(value3_6, value7_3);
            }
            return value7_3;
        }
    }

    public void operation4112(RenderPass value1_13) {
        if (value1_13 != null && this.field12223 != 0) {
            GpuBuffer buffer2_2 = this.operation4096();
            if (buffer2_2 != null) {
                value1_13.setUniform(TEXT_ITEMPARAMSARRAY, buffer2_2);
            }
        }
    }

    int operation4113(float floatValue1_5) {
        int intValue2_5 = this.field12223;
        if (intValue2_5 == 4096) {
            return -1;
        } else {
            this.field12222[intValue2_5] = floatValue1_5;
            this.field12223++;
            this.field12226 = true;
            return intValue2_5;
        }
    }

    private void operation4114(List<RecoveredType185.NestedType547> list1, RecoveredType185.NestedType546 value2_6, LayerRenderState value3_2) {
        if (value3_2 != null) {
            List list4 = value3_2.getQuads();
            if (!list4.isEmpty()) {
                LayerRenderStateAccessor value5_4 = (LayerRenderStateAccessor) value3_2;
                Glint value6_5 = value5_4.getFoilType();
                boolean flag7 = value6_5 != Glint.NONE;
                int[] intValue8 = value5_4.getTintLayers();
                Matrix4f value9 = this.operation4074(value5_4);
                boolean flag10 = value5_4.getUsesBlockLight();
                if (flag10) {
                    value2_6.operation4122();
                }
                for (BakedQuad value12_3 : (Iterable<BakedQuad>) (Iterable<?>) (list4)) {
                    RecoveredType185.NestedType547 value13_2 = this.operation4094(value12_3, value9, operation4097(value12_3, intValue8), flag7, flag10);
                    if (!(value13_2.area() < field12230)) {
                        value2_6.operation4121(value13_2.field12273(), value13_2.field12274(), value13_2.field12289());
                        value2_6.operation4121(value13_2.field12277(), value13_2.field12278(), value13_2.field12290());
                        value2_6.operation4121(value13_2.field12281(), value13_2.field12282(), value13_2.field12291());
                        value2_6.operation4121(value13_2.field12285(), value13_2.field12286(), value13_2.field12292());
                        list1.add(value13_2);
                    }
                }
            }
        }
    }

    public void operation4115() {
        if (this.field12223 != 0 && this.field12226) {
            GpuBuffer buffer1_2 = this.operation4080();
            if (buffer1_2 != null) {
                try {
                    ByteBuffer buffer2_3 = this.operation4078(false);
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer1_2.slice(0L, buffer2_3.remaining()), buffer2_3);
                    this.field12226 = false;
                } catch (RuntimeException exception3) {
                    this.field12226 = true;
                }
            }
        }
    }

    private record NestedType541(Object identity, int seed) {
    }

    private record NestedType543(GuiRenderState state, int layerSerial, Identifier texture, RecoveredType185.NestedType545 pose, ScreenRect scissor) {
    }

    private record NestedType544(float minX, float maxY, float scale, float offsetX, float offsetY) {

        private static RecoveredType185.NestedType544 operation4117(RecoveredType185.NestedType546 value0_3) {
            if (!value0_3.operation4123()) {
                return new RecoveredType185.NestedType544(0.0F, 1.0F, 1.0F, 0.0F, 0.0F);
            } else {
                float floatValue1_9 = Math.max(1.0E-4F, value0_3.field12262 - value0_3.field12259);
                float floatValue2_6 = Math.max(1.0E-4F, value0_3.field12263 - value0_3.field12260);
                float floatValue3_6 = Math.max(floatValue1_9, floatValue2_6);
                if (value0_3.operation4120()) {
                    float floatValue5_2 = Math.min(1.0F / floatValue3_6, 1.08F);
                    return new RecoveredType185.NestedType544((value0_3.field12259 + value0_3.field12262) * 0.5F, (value0_3.field12260 + value0_3.field12263) * 0.5F, floatValue5_2, 0.5F, 0.5F);
                } else {
                    float floatValue4_2 = 1.0F / floatValue3_6;
                    return new RecoveredType185.NestedType544(value0_3.field12259, value0_3.field12263, floatValue4_2, (1.0F - floatValue1_9 * floatValue4_2) * 0.5F, (1.0F - floatValue2_6 * floatValue4_2) * 0.5F);
                }
            }
        }

        private float x(float floatValue1_6) {
            return this.offsetX + (floatValue1_6 - this.minX) * this.scale;
        }

        private float y(float floatValue1_7) {
            return this.offsetY + (this.maxY - floatValue1_7) * this.scale;
        }
    }

    private record NestedType545(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType185.NestedType545 operation4116(Matrix3x2f value0_4) {
            return new RecoveredType185.NestedType545(value0_4.m00(), value0_4.m01(), value0_4.m10(), value0_4.m11(), value0_4.m20(), value0_4.m21());
        }
    }

    private static final class NestedType546 {

        private float field12259;

        private float field12260;

        private float field12261;

        private float field12262;

        private float field12263;

        private float field12264;

        private boolean field12265;

        private static final float field12266 = Float.MAX_VALUE;

        private static final float field12267 = Float.MAX_VALUE;

        private static final float field12268 = Float.MAX_VALUE;

        private static final float field12269 = -Float.MAX_VALUE;

        private static final float field12270 = -Float.MAX_VALUE;

        private static final float field12271 = -Float.MAX_VALUE;

        private static final float field12272 = 0.02F;

        private boolean operation4120() {
            return this.field12265 || this.field12264 - this.field12261 > field12272;
        }

        private void operation4121(float floatValue1_8, float floatValue2_4, float floatValue3_3) {
            this.field12259 = Math.min(this.field12259, floatValue1_8);
            this.field12260 = Math.min(this.field12260, floatValue2_4);
            this.field12261 = Math.min(this.field12261, floatValue3_3);
            this.field12262 = Math.max(this.field12262, floatValue1_8);
            this.field12263 = Math.max(this.field12263, floatValue2_4);
            this.field12264 = Math.max(this.field12264, floatValue3_3);
        }

        private void operation4122() {
            this.field12265 = true;
        }

        private boolean operation4123() {
            return this.field12259 <= this.field12262 && this.field12260 <= this.field12263;
        }

        private NestedType546() {
            this.field12259 = field12266;
            this.field12260 = field12267;
            this.field12261 = field12268;
            this.field12262 = field12269;
            this.field12263 = field12270;
            this.field12264 = field12271;
        }
    }

    private record NestedType547(Identifier atlas, float field12273, float field12274, float field12275, float field12276, float field12277, float field12278, float field12279, float field12280, float field12281, float field12282, float field12283, float field12284, float field12285, float field12286, float field12287, float field12288, int tint, boolean foil, float depth, float area, float field12289, float field12290, float field12291, float field12292) {
    }

    private record NestedType548(Item item, ComponentMap components, int count, int seed) {

        static RecoveredType185.NestedType548 operation4128(ItemStack itemStack0, int intValue1_4) {
            return new RecoveredType185.NestedType548(itemStack0.getItem(), itemStack0.getImmutableComponents(), itemStack0.getCount(), intValue1_4);
        }
    }

    private record NestedType550(AbstractTexture texture, RecoveredType268 value) {
    }
}
