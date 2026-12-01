package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType145;
import client.events.RecoveredType277;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.NumberSetting;
import client.utils.EventListener;
import client.utils.RecoveredType305;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

@ModuleInfo(name = "Torus", description = "Хромированное кольцо ударной волны из повреждённых сущностей.", category = Category.RENDER)
public final class Torus extends Module {

    private static Torus field8547;

    private static final RenderPipeline field8548 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(Torus.field8599)).withVertexShader(DeluxeClient.operation994(Torus.field8600)).withFragmentShader(DeluxeClient.operation994(Torus.field8601)).withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(Torus.TEXT_SAMPLER0_2).withUniform(Torus.TEXT_TORUSPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field8549 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(Torus.field8602)).withVertexShader(DeluxeClient.operation994(Torus.field8603)).withFragmentShader(DeluxeClient.operation994(Torus.field8604)).withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(Torus.TEXT_SAMPLER0_3).withUniform(Torus.TEXT_TORUSPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    public BooleanSetting field8550;

    public NumberSetting field8551;

    public NumberSetting field8552;

    public NumberSetting field8553;

    private final ConcurrentLinkedQueue<Integer> field8554 = new ConcurrentLinkedQueue<>();

    private static final int field8555 = 16;

    private final ArrayList<Torus.NestedType621> field8556 = new ArrayList<>();

    private SimpleFramebuffer field8557;

    private GpuBuffer field8558;

    private GpuBuffer field8559;

    private BufferAllocator field8560;

    private final Vector3f field8561 = new Vector3f();

    private final Vector3f field8562 = new Vector3f();

    private static final int[][] field8563 = new int[][] { { 0, 0 }, { 1, 0 }, { 1, 1 }, { 0, 1 } };

    private static final double[] field8564 = new double[11];

    private static final double[] field8565 = new double[11];

    private static final double[] field8566 = new double[31];

    private static final double[] field8567 = new double[31];

    private final EventListener<RecoveredType145> field8568 = value1 -> {
        if (value1.operation1880() && DELUXE_CLIENT.player != null && value1.getField4685() instanceof EntityDamageS2CPacket entity2 && entity2.entityId() != DELUXE_CLIENT.player.getId()) {
            if (entity2.sourceCauseId() == DELUXE_CLIENT.player.getId() || entity2.sourceDirectId() == DELUXE_CLIENT.player.getId()) {
                this.field8554.add(entity2.entityId());
            }
        }
    };

    private final EventListener<RecoveredType277> field8569 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && DELUXE_CLIENT.gameRenderer != null) {
            this.field8556.removeIf(value0 -> (float) (System.currentTimeMillis() - value0.spawnAtMs()) > value0.lifetimeMs());
            Integer value2;
            while ((value2 = this.field8554.poll()) != null) {
                Entity entity3 = DELUXE_CLIENT.world.getEntityById(value2);
                if (entity3 != null) {
                    Vec3d position4 = entity3 == DELUXE_CLIENT.player ? DELUXE_CLIENT.player.getEyePos().add(DELUXE_CLIENT.player.getRotationVector().multiply(field8588)) : (DELUXE_CLIENT.crosshairTarget instanceof EntityHitResult entity5 && entity5.getEntity() == entity3 ? entity5.getPos() : entity3.getEyePos());
                    this.field8556.add(new Torus.NestedType621(position4, RotationAxis.POSITIVE_Y.rotationDegrees((float) (-(Math.toDegrees(Math.atan2(position4.z - DELUXE_CLIENT.player.getZ(), position4.x - DELUXE_CLIENT.player.getX())) - field8589))).mul(RotationAxis.POSITIVE_X.rotationDegrees((float) (-Math.toDegrees(Math.atan2(position4.y - DELUXE_CLIENT.player.getEyePos().y, Math.hypot(position4.x - DELUXE_CLIENT.player.getX(), position4.z - DELUXE_CLIENT.player.getZ())))))), System.currentTimeMillis(), this.field8552.getValueRestored2131(), this.field8553.getValueRestored2131()));
                }
            }
            if (!this.field8556.isEmpty() && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null && DELUXE_CLIENT.getFramebuffer().textureWidth > 0 && DELUXE_CLIENT.getFramebuffer().textureHeight > 0) {
                boolean flag41 = false;
                int intValue42 = 0;
                for (int index44 = this.field8556.size(); intValue42 < index44; intValue42++) {
                    if (this.operation2939(this.field8556.get(intValue42))) {
                        flag41 = true;
                        break;
                    }
                }
                if (flag41) {
                    if (this.field8557 == null) {
                        this.field8557 = new SimpleFramebuffer(TEXT_DELUXE_TORUS_SCENE, DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight, false);
                    }
                    if (this.field8557.textureWidth != DELUXE_CLIENT.getFramebuffer().textureWidth || this.field8557.textureHeight != DELUXE_CLIENT.getFramebuffer().textureHeight) {
                        this.field8557.resize(DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight);
                    }
                    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(DELUXE_CLIENT.getFramebuffer().getColorAttachment(), this.field8557.getColorAttachment(), 0, 0, 0, 0, 0, DELUXE_CLIENT.getFramebuffer().textureWidth, DELUXE_CLIENT.getFramebuffer().textureHeight);
                    intValue42 = 0;
                    if (this.field8560 == null) {
                        this.field8560 = new BufferAllocator(19200 * VertexFormats.POSITION_COLOR_NORMAL.getVertexSize());
                    }
                    CloseableBuffer buffer45 = this.field8560.getAllocated();
                    if (buffer45 != null) {
                        buffer45.close();
                    }
                    BufferBuilder buffer46 = new BufferBuilder(this.field8560, DrawMode.QUADS, VertexFormats.POSITION_COLOR_NORMAL);
                    Vector3f position47 = this.field8561;
                    Vector3f position7 = this.field8562;
                    int[][] intValue8 = field8563;
                    double doubleValue9 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
                    double doubleValue11 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
                    double doubleValue13 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
                    for (Torus.NestedType621 value16 : this.field8556) {
                        if (this.operation2939(value16)) {
                            float floatValue17 = Math.min(1.0F, (float) (System.currentTimeMillis() - value16.spawnAtMs()) / value16.lifetimeMs());
                            float floatValue18 = field8590 * value16.sizeMul() + 2.0F * value16.sizeMul() * (1.0F - (1.0F - floatValue17) * (1.0F - floatValue17) * (1.0F - floatValue17));
                            float floatValue19 = field8591 * value16.sizeMul() * (1.0F - floatValue17 * floatValue17 * floatValue17);
                            int index20 = (int) (field8592 * (floatValue17 < field8593 ? 1.0F : 1.0F - (floatValue17 - field8594) / field8595));
                            for (int index21 = 0; index21 < 10; index21++) {
                                for (int index22 = 0; index22 < 30; index22++) {
                                    for (int[] index26 : intValue8) {
                                        double doubleValue27 = field8564[index21 + index26[0]];
                                        double doubleValue29 = field8565[index21 + index26[0]];
                                        double doubleValue31 = field8566[index22 + index26[1]];
                                        double doubleValue33 = field8567[index22 + index26[1]];
                                        position7.set((float) (doubleValue27 * doubleValue31), (float) (doubleValue27 * doubleValue33), (float) doubleValue29);
                                        position47.set((float) ((floatValue18 + floatValue19 * doubleValue27) * doubleValue31), (float) ((floatValue18 + floatValue19 * doubleValue27) * doubleValue33), (float) (floatValue19 * doubleValue29));
                                        value16.facing().transform(position7);
                                        value16.facing().transform(position47);
                                        buffer46.vertex((float) (value16.pos().x - doubleValue9 + position47.x), (float) (value16.pos().y - doubleValue11 + position47.y), (float) (value16.pos().z - doubleValue13 + position47.z)).color(255, 255, 255, index20).normal(position7.x, position7.y, position7.z);
                                    }
                                    intValue42++;
                                }
                            }
                        }
                    }
                    if (this.field8559 == null || this.field8559.isClosed()) {
                        this.field8559 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_TORUS_PARAMS, 136, field8596);
                    }
                    MemoryStack value48 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer50 = value48.calloc(160);
                        value1_2.getField16375().peek().getPositionMatrix().get(0, buffer50);
                        RecoveredType305.getField7903().get(64, buffer50);
                        buffer50.putFloat(128, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                        buffer50.putFloat(132, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                        buffer50.putFloat(136, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                        buffer50.putFloat(140, this.field8551.getValueRestored2131() / field8597);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field8559.slice(0L, field8598), buffer50);
                    } catch (Throwable exception39) {
                        if (value48 != null) {
                            try {
                                value48.close();
                            } catch (Throwable exception37) {
                                exception39.addSuppressed(exception37);
                            }
                        }
                        throw exception39;
                    }
                    if (value48 != null) {
                        value48.close();
                    }
                    BuiltBuffer buffer49 = buffer46.end();
                    try {
                        if (this.field8558 != null && !this.field8558.isClosed() && this.field8558.size() >= buffer49.getBuffer().remaining()) {
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field8558.slice(0L, buffer49.getBuffer().remaining()), buffer49.getBuffer());
                        } else {
                            if (this.field8558 != null && !this.field8558.isClosed()) {
                                this.field8558.close();
                            }
                            this.field8558 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_TORUS_VERTICES, 40, buffer49.getBuffer());
                        }
                        RenderPass value51 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_TORUS, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), this.field8550.isValueRestored1601() ? DELUXE_CLIENT.getFramebuffer().getDepthAttachmentView() : null, OptionalDouble.empty());
                        try {
                            value51.setPipeline(this.field8550.isValueRestored1601() ? field8548 : field8549);
                            value51.bindTexture(TEXT_SAMPLER0, this.field8557.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            value51.setUniform(TEXT_TORUSPARAMS, this.field8559);
                            value51.setVertexBuffer(0, this.field8558);
                            value51.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue42 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value51.drawIndexed(0, 0, intValue42 * 6, 1);
                        } catch (Throwable exception38) {
                            if (value51 != null) {
                                try {
                                    value51.close();
                                } catch (Throwable exception36) {
                                    exception38.addSuppressed(exception36);
                                }
                            }
                            throw exception38;
                        }
                        if (value51 != null) {
                            value51.close();
                        }
                    } catch (Throwable exception40) {
                        if (buffer49 != null) {
                            try {
                                buffer49.close();
                            } catch (Throwable exception35) {
                                exception40.addSuppressed(exception35);
                            }
                        }
                        throw exception40;
                    }
                    if (buffer49 != null) {
                        buffer49.close();
                    }
                }
            }
        }
    };

    private static final String field8570 = "Глубина";

    private static final String field8571 = "Не позволяет показывать Torus сквозь блоки.";

    private static final String field8572 = "Частота шума";

    private static final String field8573 = "Сила эффекта шума на поверхности.";

    private static final float field8574 = 100.0F;

    private static final float field8575 = 50.0F;

    private static final String field8576 = "Время жизни";

    private static final String field8577 = "Как долго тор остаётся видимым.";

    private static final float field8578 = 500.0F;

    private static final float field8579 = 5000.0F;

    private static final float field8580 = 100.0F;

    private static final float field8581 = 1000.0F;

    private static final String field8582 = "Размер";

    private static final String field8583 = "Общий множитель размера тора.";

    private static final float field8584 = 0.2F;

    private static final float field8585 = 0.1F;

    private static final float field8586 = 0.5F;

    private static final float field8587 = 3.0F;

    private static final double field8588 = 1.2;

    private static final double field8589 = 90.0;

    private static final String TEXT_DELUXE_TORUS_SCENE = "deluxe_torus_scene";

    private static final float field8590 = 0.6F;

    private static final float field8591 = 0.4F;

    private static final float field8592 = 255.0F;

    private static final float field8593 = 0.7F;

    private static final float field8594 = 0.7F;

    private static final float field8595 = 0.3F;

    private static final long field8596 = 160L;

    private static final float field8597 = 100.0F;

    private static final long field8598 = 160L;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_TORUSPARAMS = "TorusParams";

    private static final String TEXT_DELUXE_TORUS = "deluxe_torus";

    private static final String TEXT_DELUXE_TORUS_VERTICES = "deluxe_torus_vertices";

    private static final String TEXT_DELUXE_TORUS_PARAMS = "deluxe_torus_params";

    private static final String field8599 = "pipeline/torus";

    private static final String field8600 = "core/torus";

    private static final String field8601 = "core/torus";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_TORUSPARAMS_2 = "TorusParams";

    private static final String field8602 = "pipeline/torus_through_walls";

    private static final String field8603 = "core/torus";

    private static final String field8604 = "core/torus";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_TORUSPARAMS_3 = "TorusParams";

    private static final double field8605 = Math.PI / 5;

    private static final double field8606 = Math.PI / 5;

    private static final double field8607 = Math.PI / 15;

    private static final double field8608 = Math.PI / 15;

    private Torus() {
        this.field8550 = this.addSetting(new BooleanSetting(field8570, field8571, false));
        this.field8551 = this.addSetting(new NumberSetting(field8572, field8573).operation2122(0.0F, field8574).operation2121(1.0F).operation2114(field8575));
        this.field8552 = this.addSetting(new NumberSetting(field8576, field8577).operation2122(field8578, field8579).operation2121(field8580).operation2114(field8581));
        this.field8553 = this.addSetting(new NumberSetting(field8582, field8583).operation2122(field8584, 2.0F).operation2121(field8585).operation2114(field8586));
    }

    public static Torus getInstance() {
        if (field8547 == null) {
            field8547 = new Torus();
        }
        return field8547;
    }

    @Override
    protected void onDisable() {
        this.field8554.clear();
        this.field8556.clear();
        if (this.field8557 != null) {
            this.field8557.delete();
            this.field8557 = null;
        }
        if (this.field8558 != null && !this.field8558.isClosed()) {
            this.field8558.close();
        }
        this.field8558 = null;
        if (this.field8559 != null && !this.field8559.isClosed()) {
            this.field8559.close();
        }
        this.field8559 = null;
        if (this.field8560 != null) {
            this.field8560.close();
            this.field8560 = null;
        }
    }

    static {
        for (int index0 = 0; index0 <= 10; index0++) {
            field8564[index0] = Math.cos(index0 * field8605);
            field8565[index0] = Math.sin(index0 * field8606);
        }
        for (int index1 = 0; index1 <= 30; index1++) {
            field8566[index1] = Math.cos(index1 * field8607);
            field8567[index1] = Math.sin(index1 * field8608);
        }
    }

    private boolean operation2939(Torus.NestedType621 value1_3) {
        return RecoveredType305.operation2808(value1_3.pos().x, value1_3.pos().y, value1_3.pos().z, field8587 * value1_3.sizeMul());
    }

    private record NestedType621(Vec3d pos, Quaternionf facing, long spawnAtMs, float lifetimeMs, float sizeMul) {
    }
}
