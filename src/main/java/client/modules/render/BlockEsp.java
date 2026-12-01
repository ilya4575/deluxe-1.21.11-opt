package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.utils.EventListener;
import client.utils.RecoveredType323;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@ModuleInfo(name = "BlockEsp", description = "Подсвечивает сундуки, шалкеры, бочки и прочие хранилища сквозь стены.", category = Category.RENDER)
public final class BlockEsp extends Module {

    private static BlockEsp field3702;

    private static final RenderPipeline field3703 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(BlockEsp.field3760)).withVertexShader(Identifier.ofVanilla(BlockEsp.field3761)).withFragmentShader(Identifier.ofVanilla(BlockEsp.field3762)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final Vector4f field3704 = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);

    private static final Vector3f field3705 = new Vector3f();

    private static final Matrix4f field3706 = new Matrix4f();

    private static final int[][] field3707 = new int[][] { { 0, 1, 5, 4 }, { 2, 3, 7, 6 }, { 0, 1, 3, 2 }, { 4, 5, 7, 6 }, { 0, 2, 6, 4 }, { 1, 3, 7, 5 } };

    private static final float[] field3708 = new float[] { BlockEsp.field3763, 1.0F, BlockEsp.field3764, BlockEsp.field3765, BlockEsp.field3766, BlockEsp.field3767 };

    private static final int[] field3709 = new int[] { BlockEsp.field3768, BlockEsp.field3769, BlockEsp.field3770, BlockEsp.field3771, -29632, BlockEsp.field3772, BlockEsp.field3773 };

    private static final String[] field3710 = new String[] { BlockEsp.field3774, BlockEsp.field3775, BlockEsp.field3776, BlockEsp.field3777, BlockEsp.field3778, BlockEsp.field3779, BlockEsp.field3780 };

    public RecoveredType197 field3711;

    public RecoveredType2 field3712;

    public RecoveredType2 field3713;

    private final ArrayList<float[]> field3714 = new ArrayList<>();

    private final LinkedHashSet<Block> field3715 = new LinkedHashSet<>();

    private boolean field3716;

    private long field3717;

    private GpuBuffer field3718;

    private BufferAllocator field3719;

    private final EventListener<RecoveredType290> field3720 = value1 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && System.currentTimeMillis() - this.field3717 >= field3755) {
            this.operation1511();
            this.field3717 = System.currentTimeMillis();
            this.field3714.clear();
            int intValue2 = (int) Math.ceil(this.field3712.getValueRestored2128() / field3756) + 1;
            int intValue3 = DELUXE_CLIENT.player.getChunkPos().x;
            int intValue4 = DELUXE_CLIENT.player.getChunkPos().z;
            float floatValue5 = this.field3712.getValueRestored2128() * this.field3712.getValueRestored2128();
            for (int index7 = intValue3 - intValue2; index7 <= intValue3 + intValue2; index7++) {
                for (int index8 = intValue4 - intValue2; index8 <= intValue4 + intValue2; index8++) {
                    WorldChunk value9 = DELUXE_CLIENT.world.getChunk(index7, index8);
                    for (BlockEntity entity11 : value9.getBlockEntities().values()) {
                        int index6 = entity11 instanceof ChestBlockEntity ? 0 : (entity11 instanceof EnderChestBlockEntity ? 1 : (entity11 instanceof ShulkerBoxBlockEntity ? 2 : (entity11 instanceof BarrelBlockEntity ? 3 : (entity11 instanceof AbstractFurnaceBlockEntity ? 4 : (entity11 instanceof HopperBlockEntity ? 5 : (entity11 instanceof DispenserBlockEntity ? 6 : -1))))));
                        if (index6 != -1 && this.field3711.operation3993(field3710[index6])) {
                            BlockPos value12 = entity11.getPos();
                            if (!(DELUXE_CLIENT.player.squaredDistanceTo(value12.getX() + field3757, value12.getY() + field3758, value12.getZ() + field3759) > floatValue5) && this.field3714.size() < 256) {
                                this.field3714.add(new float[] { value12.getX(), value12.getY(), value12.getZ(), Float.intBitsToFloat(field3709[index6]) });
                            }
                        }
                    }
                    if (!this.field3715.isEmpty()) {
                        this.operation1519(value9, floatValue5);
                    }
                }
            }
        }
    };

    private final EventListener<RecoveredType277> field3721 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && !this.field3714.isEmpty()) {
            if (DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
                float floatValue2_2 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
                float floatValue3 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
                float floatValue4 = (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
                int intValue5 = 0;
                float floatValue7 = field3753;
                if (this.field3719 == null) {
                    this.field3719 = new BufferAllocator(12288 * VertexFormats.POSITION_COLOR.getVertexSize());
                }
                CloseableBuffer buffer8 = this.field3719.getAllocated();
                if (buffer8 != null) {
                    buffer8.close();
                }
                BufferBuilder buffer9 = new BufferBuilder(this.field3719, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                float floatValue10 = this.field3713.getValueRestored2128();
                int[] intValue11 = new int[6];
                int intValue12 = 0;
                boolean flag13 = false;
                for (float[] floatValue15 : this.field3714) {
                    float floatValue16 = floatValue15[0] - floatValue2_2 + floatValue7;
                    float floatValue17 = floatValue15[1] - floatValue3 + floatValue7;
                    float floatValue18 = floatValue15[2] - floatValue4 + floatValue7;
                    float floatValue19 = floatValue16 + 1.0F - floatValue7 * 2.0F;
                    float floatValue20 = floatValue17 + 1.0F - floatValue7 * 2.0F;
                    float floatValue21 = floatValue18 + 1.0F - floatValue7 * 2.0F;
                    int index22 = Float.floatToRawIntBits(floatValue15[3]);
                    if (!flag13 || index22 != intValue12) {
                        for (int index23 = 0; index23 < 6; index23++) {
                            intValue11[index23] = RecoveredType323.operation2922(RecoveredType323.operation2924(field3754, index22, field3708[index23]), floatValue10);
                        }
                        intValue12 = index22;
                        flag13 = true;
                    }
                    for (int index35 = 0; index35 < 6; index35++) {
                        int index6_2 = intValue11[index35];
                        for (int index27 : field3707[index35]) {
                            buffer9.vertex((index27 & 4) == 0 ? floatValue16 : floatValue19, (index27 & 2) == 0 ? floatValue17 : floatValue20, (index27 & 1) == 0 ? floatValue18 : floatValue21).color(index6_2);
                        }
                        intValue5++;
                    }
                }
                BuiltBuffer buffer32 = buffer9.end();
                try {
                    if (this.field3718 != null && !this.field3718.isClosed() && this.field3718.size() >= buffer32.getBuffer().remaining()) {
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field3718.slice(0L, buffer32.getBuffer().remaining()), buffer32.getBuffer());
                    } else {
                        if (this.field3718 != null && !this.field3718.isClosed()) {
                            this.field3718.close();
                        }
                        this.field3718 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_STORAGE_ESP_VERTICES, 40, buffer32.getBuffer());
                    }
                    GpuBufferSlice buffer33 = RenderSystem.getDynamicUniforms().write(value1_2.getField16375().peek().getPositionMatrix(), field3704, field3705, field3706);
                    RenderPass value34 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_STORAGE_ESP, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value34.setPipeline(field3703);
                        value34.setUniform(TEXT_DYNAMICTRANSFORMS, buffer33);
                        value34.setUniform(TEXT_PROJECTION, RenderSystem.getProjectionMatrixBuffer());
                        value34.setVertexBuffer(0, this.field3718);
                        value34.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue5 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value34.drawIndexed(0, 0, intValue5 * 6, 1);
                    } catch (Throwable exception30) {
                        if (value34 != null) {
                            try {
                                value34.close();
                            } catch (Throwable exception29) {
                                exception30.addSuppressed(exception29);
                            }
                        }
                        throw exception30;
                    }
                    if (value34 != null) {
                        value34.close();
                    }
                } catch (Throwable exception31) {
                    if (buffer32 != null) {
                        try {
                            buffer32.close();
                        } catch (Throwable exception28) {
                            exception31.addSuppressed(exception28);
                        }
                    }
                    throw exception31;
                }
                if (buffer32 != null) {
                    buffer32.close();
                }
            }
        }
    };

    private static final String field3722 = "Хранилища";

    private static final String field3723 = "Какие блоки подсвечивать.";

    private static final String field3724 = "Сундуки";

    private static final String field3725 = "Эндер-сундуки";

    private static final String field3726 = "Шалкеры";

    private static final String field3727 = "Бочки";

    private static final String field3728 = "Печки";

    private static final String field3729 = "Воронки";

    private static final String field3730 = "Раздатчики";

    private static final String field3731 = "Сундуки";

    private static final String field3732 = "Эндер-сундуки";

    private static final String field3733 = "Шалкеры";

    private static final String field3734 = "Бочки";

    private static final String field3735 = "Дистанция";

    private static final String field3736 = "Радиус подсветки в блоках.";

    private static final double field3737 = 48.0;

    private static final double field3738 = 16.0;

    private static final double field3739 = 128.0;

    private static final double field3740 = 4.0;

    private static final String field3741 = "Плотность";

    private static final String field3742 = "Прозрачность заливки.";

    private static final double field3743 = 0.3;

    private static final double field3744 = 0.05;

    private static final double field3745 = 0.8;

    private static final double field3746 = 0.05;

    private static final double field3747 = 16.0;

    private static final double field3748 = 16.0;

    private static final double field3749 = 0.5;

    private static final double field3750 = 0.5;

    private static final double field3751 = 0.5;

    private static final int field3752 = -16777216;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_BLOCKESP_JSON = "blockesp.json";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_BLOCKESP_JSON_2 = "blockesp.json";

    private static final float field3753 = 0.04F;

    private static final int field3754 = -16777216;

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_DELUXE_STORAGE_ESP = "deluxe_storage_esp";

    private static final String TEXT_DELUXE_STORAGE_ESP_VERTICES = "deluxe_storage_esp_vertices";

    private static final long field3755 = 500L;

    private static final float field3756 = 16.0F;

    private static final double field3757 = 0.5;

    private static final double field3758 = 0.5;

    private static final double field3759 = 0.5;

    private static final String field3760 = "pipeline/storage_esp";

    private static final String field3761 = "core/position_color";

    private static final String field3762 = "core/position_color";

    private static final float field3763 = 0.45F;

    private static final float field3764 = 0.7F;

    private static final float field3765 = 0.7F;

    private static final float field3766 = 0.55F;

    private static final float field3767 = 0.55F;

    private static final int field3768 = -1526454;

    private static final int field3769 = -5219088;

    private static final int field3770 = -1020704;

    private static final int field3771 = -3569072;

    private static final int field3772 = -5195576;

    private static final int field3773 = -9651984;

    private static final String field3774 = "Сундуки";

    private static final String field3775 = "Эндер-сундуки";

    private static final String field3776 = "Шалкеры";

    private static final String field3777 = "Бочки";

    private static final String field3778 = "Печки";

    private static final String field3779 = "Воронки";

    private static final String field3780 = "Раздатчики";

    @Override
    protected void onDisable() {
        if (this.field3719 != null) {
            this.field3719.close();
            this.field3719 = null;
        }
        if (this.field3718 != null && !this.field3718.isClosed()) {
            this.field3718.close();
        }
        this.field3718 = null;
    }

    private void operation1509() {
        try {
            Path path1 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE_2).resolve(TEXT_BLOCKESP_JSON_2);
            Files.createDirectories(path1.getParent());
            JsonArray value2 = new JsonArray();
            for (Block value4 : this.field3715) {
                value2.add(Registries.BLOCK.getId(value4).toString());
            }
            Files.writeString(path1, value2.toString(), StandardCharsets.UTF_8);
        } catch (Exception exception5) {
        }
    }

    public boolean operation1510(Block value1_3) {
        this.operation1511();
        boolean flag2 = this.field3715.remove(value1_3);
        if (flag2) {
            this.operation1509();
        }
        return flag2;
    }

    private void operation1511() {
        if (!this.field3716) {
            this.field3716 = true;
            try {
                Path path1_2 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_BLOCKESP_JSON);
                if (!Files.exists(path1_2)) {
                    return;
                }
                for (JsonElement value3 : JsonParser.parseString(Files.readString(path1_2, StandardCharsets.UTF_8)).getAsJsonArray()) {
                    Identifier value4_2 = Identifier.tryParse(value3.getAsString());
                    if (value4_2 != null) {
                        Registries.BLOCK.getOptionalValue(value4_2).ifPresent(this.field3715::add);
                    }
                }
            } catch (Exception exception5_2) {
            }
        }
    }

    public void operation1512() {
        this.operation1511();
        this.field3715.clear();
        this.operation1509();
    }

    public boolean operation1514(Block value1_4) {
        this.operation1511();
        boolean flag2_2 = this.field3715.add(value1_4);
        if (flag2_2) {
            this.operation1509();
        }
        return flag2_2;
    }

    private BlockEsp() {
        this.field3711 = this.addSetting(new RecoveredType197(field3722, field3723, new String[] { field3724, field3725, field3726, field3727, field3728, field3729, field3730 }, field3731, field3732, field3733, field3734));
        this.field3712 = this.addSetting(new RecoveredType2(field3735, field3736, field3737, field3738, field3739, field3740));
        this.field3713 = this.addSetting(new RecoveredType2(field3741, field3742, field3743, field3744, field3745, field3746));
    }

    public static BlockEsp getInstance() {
        if (field3702 == null) {
            field3702 = new BlockEsp();
        }
        return field3702;
    }

    private void operation1519(WorldChunk value1_5, float floatValue2) {
        ChunkSection[] value3_2 = value1_5.getSectionArray();
        int intValue4_2 = MathHelper.floor((DELUXE_CLIENT.player.getY() - this.field3712.getValueRestored2128()) / field3747);
        int intValue5_2 = MathHelper.floor((DELUXE_CLIENT.player.getY() + this.field3712.getValueRestored2128()) / field3748);
        for (int index6_3 = 0; index6_3 < value3_2.length && this.field3714.size() < 512; index6_3++) {
            int index7_2 = DELUXE_CLIENT.world.sectionIndexToCoord(index6_3);
            ChunkSection value8 = value3_2[index6_3];
            if (index7_2 >= intValue4_2 && index7_2 <= intValue5_2 && !value8.isEmpty() && value8.hasAny(value1x -> this.field3715.contains(value1x.getBlock()))) {
                int index9 = value1_5.getPos().getStartX();
                int index10 = index7_2 << 4;
                int index11 = value1_5.getPos().getStartZ();
                for (int index12 = 0; index12 < 16; index12++) {
                    for (int index13 = 0; index13 < 16; index13++) {
                        for (int index14 = 0; index14 < 16; index14++) {
                            Block value15 = value8.getBlockState(index14, index12, index13).getBlock();
                            if (this.field3715.contains(value15) && !(DELUXE_CLIENT.player.squaredDistanceTo(index9 + index14 + field3749, index10 + index12 + field3750, index11 + index13 + field3751) > floatValue2)) {
                                this.field3714.add(new float[] { index9 + index14, index10 + index12, index11 + index13, Float.intBitsToFloat(value15.getDefaultMapColor().color | field3752) });
                                if (this.field3714.size() >= 512) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public ArrayList<Block> operation1520() {
        this.operation1511();
        return new ArrayList<>(this.field3715);
    }
}
