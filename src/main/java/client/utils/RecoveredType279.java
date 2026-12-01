package client.utils;

import client.DeluxeClient;
import client.mixins.DrawContextAccessor;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

public final class RecoveredType279 implements AutoCloseable {

    private static volatile RecoveredType279 field16410;

    private static final VertexFormat field16411 = VertexFormat.builder().add(RecoveredType279.TEXT_POSITION, VertexFormatElement.POSITION).add(RecoveredType279.TEXT_UV0, VertexFormatElement.UV0).add(RecoveredType279.TEXT_COLOR, VertexFormatElement.COLOR).build();

    public static final RenderPipeline field16412 = RenderPipeline.builder(new Snippet[0]).withLocation(operation4869(RecoveredType279.field16417)).withVertexShader(operation4869(RecoveredType279.field16418)).withFragmentShader(operation4869(RecoveredType279.field16419)).withVertexFormat(field16411, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withSampler(RecoveredType279.TEXT_SAMPLER0).withUniform(RecoveredType279.TEXT_DYNAMICTRANSFORMS, UniformType.UNIFORM_BUFFER).withUniform(RecoveredType279.TEXT_PROJECTION, UniformType.UNIFORM_BUFFER).build();

    private final Map<Identifier, RecoveredType279.NestedType598> field16413 = new HashMap<>();

    private final Map<RecoveredType279.NestedType596, RecoveredType117> field16414 = new LinkedHashMap<>(16);

    private DrawContext field16415;

    private static final String field16416 = "[EffectIconRenderer] Failed to submit effect icon";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_POSITION = "Position";

    private static final String TEXT_UV0 = "UV0";

    private static final String TEXT_COLOR = "Color";

    private static final String field16417 = "pipeline/effect_icon";

    private static final String field16418 = "core/effect_icon";

    private static final String field16419 = "core/effect_icon";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    public void operation4858() {
        this.field16415 = null;
        this.field16414.clear();
    }

    public void operation4859() {
        this.field16414.clear();
    }

    private RecoveredType130 operation4860(Identifier value1) {
        if (value1 == null) {
            return null;
        } else {
            MinecraftClient client2 = MinecraftClient.getInstance();
            if (client2 != null && client2.getTextureManager() != null) {
                AbstractTexture value3 = client2.getTextureManager().getTexture(value1);
                if (value3 != null && value3.getGlTextureView() != null) {
                    RecoveredType279.NestedType598 value4 = this.field16413.get(value1);
                    if (value4 != null && value4.texture() == value3) {
                        return value4.value();
                    } else {
                        TextureSetup set5 = TextureSetup.of(value3.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                        RecoveredType130 value6 = new RecoveredType130(value1, set5);
                        this.field16413.put(value1, new RecoveredType279.NestedType598(value3, value6));
                        return value6;
                    }
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
    }

    public void operation4861() {
        this.field16413.clear();
    }

    private Sprite operation4862(RecoveredType1 value1_2) {
        MinecraftClient client2_2 = MinecraftClient.getInstance();
        if (client2_2 != null && value1_2.effect() != null) {
            SpriteAtlasTexture value3_2 = client2_2.getAtlasManager().getAtlasTexture(Atlases.GUI);
            Identifier value4_2 = InGameHud.getEffectTexture(value1_2.effect());
            return value3_2.getSprite(value4_2);
        } else {
            return null;
        }
    }

    public void operation4863(RecoveredType1 value1_3) {
        this.operation4868(this.field16415, value1_3);
    }

    private static int operation4864(int intValue0) {
        return intValue0;
    }

    @Override
    public void close() {
        this.field16414.clear();
        this.field16413.clear();
        this.field16415 = null;
    }

    private RecoveredType279() {
    }

    public static void operation4865() {
        RecoveredType279 value0_2 = field16410;
        if (value0_2 != null) {
            value0_2.close();
            field16410 = null;
        }
    }

    public void operation4866(DrawContext drawContext1) {
        if (this.field16415 != drawContext1) {
            this.field16414.clear();
        }
        this.field16415 = drawContext1;
    }

    public static RecoveredType279 operation4867() {
        RecoveredType279 value0_3 = field16410;
        if (value0_3 == null) {
            synchronized (RecoveredType279.class) {
                value0_3 = field16410;
                if (value0_3 == null) {
                    value0_3 = new RecoveredType279();
                    field16410 = value0_3;
                }
            }
        }
        return value0_3;
    }

    private void operation4868(DrawContext drawContext1_2, RecoveredType1 value2) {
        if (drawContext1_2 != null && value2 != null && value2.visible()) {
            Sprite value3_3 = this.operation4862(value2);
            if (value3_3 != null) {
                RecoveredType130 value4_3 = this.operation4860(value3_3.getAtlasId());
                if (value4_3 != null) {
                    RecoveredType289 value5 = new RecoveredType289(value2.field280(), value2.field281(), value2.size(), value3_3.getMinU(), value3_3.getMinV(), value3_3.getMaxU(), value3_3.getMaxV(), operation4864(value2.color()));
                    try {
                        GuiRenderState value6_2 = ((DrawContextAccessor) drawContext1_2).getGuiRenderState();
                        int intValue7 = ((RecoveredType182) value6_2).getLayerSerial();
                        Matrix3x2f value8 = RecoveredType70.operation3204(drawContext1_2);
                        RecoveredType117 value9 = new RecoveredType117(value8, value4_3);
                        value9.add(value5);
                        value6_2.addSimpleElement(value9);
                    } catch (RuntimeException exception10) {
                        DeluxeClient.logger().warn(field16416, exception10);
                    }
                }
            }
        }
    }

    private static Identifier operation4869(String text0) {
        return Identifier.of(TEXT_DELUXE, text0);
    }

    private record NestedType596(GuiRenderState state, int layerSerial, Identifier texture, RecoveredType279.NestedType597 pose) {
    }

    private record NestedType597(float m00, float m01, float m10, float m11, float m20, float m21) {

        static RecoveredType279.NestedType597 operation4870(Matrix3x2f value0) {
            return new RecoveredType279.NestedType597(value0.m00(), value0.m01(), value0.m10(), value0.m11(), value0.m20(), value0.m21());
        }
    }

    private record NestedType598(AbstractTexture texture, RecoveredType130 value) {
    }
}
