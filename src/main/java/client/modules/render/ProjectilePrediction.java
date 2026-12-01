package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType202;
import client.events.RecoveredType277;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.modules.combat.AttackAura;
import client.settings.BooleanSetting;
import client.settings.ColorSetting;
import client.utils.EventListener;
import client.utils.RecoveredType242;
import client.utils.RecoveredType243;
import client.utils.RecoveredType249;
import client.utils.RecoveredType267;
import client.utils.RecoveredType292;
import client.utils.RecoveredType305;
import client.utils.RecoveredType323;
import client.utils.RecoveredType44;
import client.utils.RecoveredType7;
import client.utils.RecoveredType70;
import client.utils.RecoveredType86;
import client.utils.RecoveredType95;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@ModuleInfo(name = "ProjectilePrediction", description = "Показывает, куда прилетит снаряд из руки: траектория, маркер приземления и радиус действия, а также траектории летящих снарядов.", category = Category.RENDER)
public final class ProjectilePrediction extends Module {

    private static ProjectilePrediction field12995;

    public BooleanSetting field12996;

    public ColorSetting field12997;

    private static final RenderPipeline field12998 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(ProjectilePrediction.field13144)).withVertexShader(Identifier.ofVanilla(ProjectilePrediction.field13145)).withFragmentShader(Identifier.ofVanilla(ProjectilePrediction.field13146)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderLayer field12999 = RenderLayer.of(ProjectilePrediction.TEXT_PROJECTILE_PREDICTION_RIBBON, RenderSetup.builder(field12998).expectedBufferSize(ProjectilePrediction.field13147).build());

    private final float[] field13000 = new float[8];

    private final ArrayList<ProjectilePrediction.NestedType559> field13001 = new ArrayList<>();

    private final Int2ObjectOpenHashMap<ProjectilePrediction.NestedType560> field13002 = new Int2ObjectOpenHashMap();

    private final Immediate field13003;

    private ClientWorld field13004;

    private int field13005;

    private long field13006;

    private Vec3d field13007;

    private final EventListener<RecoveredType277> field13008;

    private String field13009;

    private final EventListener<RecoveredType202> field13010;

    private boolean field13011;

    private final ArrayList<Vec3d> field13012;

    private static final int field13013 = 131072;

    private static final int field13014 = Integer.MIN_VALUE;

    private static final String field13015 = "Радиус действия";

    private static final String field13016 = "Рисует зону поражения зелий и особых снежков.";

    private static final String field13017 = "Цвет";

    private static final String field13018 = "Цвет маркера приземления.";

    private static final int field13019 = -12417035;

    private static final double field13020 = Double.MAX_VALUE;

    private static final double field13021 = Double.MAX_VALUE;

    private static final double field13022 = Double.MAX_VALUE;

    private static final double field13023 = -Double.MAX_VALUE;

    private static final double field13024 = -Double.MAX_VALUE;

    private static final double field13025 = -Double.MAX_VALUE;

    private static final double field13026 = 0.5;

    private static final double field13027 = 0.1;

    private static final float field13028 = 0.1F;

    private static final float field13029 = 3.0F;

    private static final double field13030 = 0.05;

    private static final double field13031 = 0.99F;

    private static final double field13032 = 0.6F;

    private static final float field13033 = 1.6F;

    private static final float field13034 = 3.15F;

    private static final float field13035 = 20.0F;

    private static final float field13036 = (float) (Math.PI / 180.0);

    private static final double field13037 = 0.15;

    private static final double field13038 = 0.05;

    private static final double field13039 = 0.99F;

    private static final double field13040 = 0.6F;

    private static final float field13041 = 1.5F;

    private static final double field13042 = 0.03;

    private static final double field13043 = 0.99F;

    private static final double field13044 = 0.8F;

    private static final float field13045 = 7.0F;

    private static final float field13046 = 2.5F;

    private static final double field13047 = 0.05;

    private static final double field13048 = 0.99F;

    private static final double field13049 = 0.99F;

    private static final float field13050 = -20.0F;

    private static final float field13051 = 0.5F;

    private static final double field13052 = 0.05;

    private static final double field13053 = 0.99F;

    private static final double field13054 = 0.8F;

    private static final float field13055 = 4.0F;

    private static final float field13056 = 3.0F;

    private static final float field13057 = -20.0F;

    private static final float field13058 = 0.7F;

    private static final double field13059 = 0.07;

    private static final double field13060 = 0.99F;

    private static final double field13061 = 0.8F;

    private static final float field13062 = (float) (Math.PI / 180.0);

    private static final float field13063 = (float) (Math.PI / 180.0);

    private static final float field13064 = (float) (Math.PI / 180.0);

    private static final double field13065 = 1.0E-4;

    private static final double field13066 = 0.99F;

    private static final double field13067 = 0.99F;

    private static final double field13068 = 0.6F;

    private static final double field13069 = 0.8F;

    private static final int field13070 = Integer.MIN_VALUE;

    private static final float field13071 = 90.0F;

    private static final double field13072 = -0.32;

    private static final double field13073 = 0.32;

    private static final double field13074 = 0.25;

    private static final double field13075 = 0.25;

    private static final double field13076 = 0.18;

    private static final double field13077 = 0.25;

    private static final double field13078 = 64.0;

    private static final float field13079 = 0.05F;

    private static final float field13080 = 0.1F;

    private static final float field13081 = 1.0E9F;

    private static final double field13082 = 0.3;

    private static final double field13083 = -128.0;

    private static final double field13084 = 2.25;

    private static final double field13085 = 1.0E-8;

    private static final double field13086 = 0.1;

    private static final double field13087 = 0.55;

    private static final float field13088 = 255.0F;

    private static final float field13089 = 255.0F;

    private static final double field13090 = 2.5;

    private static final double field13091 = 2.5;

    private static final double field13092 = 2.5;

    private static final double field13093 = 2.5;

    private static final double field13094 = 2.5;

    private static final double field13095 = 2.5;

    private static final double field13096 = 2.5;

    private static final double field13097 = 2.5;

    private static final double field13098 = 2.5;

    private static final double field13099 = 2.5;

    private static final double field13100 = 2.5;

    private static final double field13101 = 2.5;

    private static final float field13102 = 0.45F;

    private static final int field13103 = 788486766;

    private static final int field13104 = -42386;

    private static final float field13105 = 2.5F;

    private static final int field13106 = -54742;

    private static final int field13107 = 16777215;

    private static final int field13108 = 771751936;

    private static final float field13109 = 0.1F;

    private static final int field13110 = -16777216;

    private static final double field13111 = 0.01;

    private static final float field13112 = 1.5F;

    private static final double field13113 = Math.PI;

    private static final double field13114 = 2.0;

    private static final double field13115 = Math.PI;

    private static final double field13116 = 2.0;

    private static final String TEXT_DON_ITEM = "don-item";

    private static final double field13117 = 0.25;

    private static final float field13118 = 6.0F;

    private static final float field13119 = 3.0F;

    private static final float field13120 = 6.0F;

    private static final float field13121 = 14.0F;

    private static final float field13122 = 4.0F;

    private static final float field13123 = 11.0F;

    private static final float field13124 = 0.6F;

    private static final float field13125 = 1.1F;

    private static final float field13126 = 0.004F;

    private static final float field13127 = 3.5F;

    private static final float field13128 = 0.65F;

    private static final int field13129 = -16777216;

    private static final float field13130 = 0.1F;

    private static final float field13131 = 3.0F;

    private static final float field13132 = 8.0F;

    private static final float field13133 = 8.0F;

    private static final float field13134 = 14.0F;

    private static final float field13135 = 6.0F;

    private static final int field13136 = -42386;

    private static final float field13137 = 14.0F;

    private static final float field13138 = 6.0F;

    private static final float field13139 = 0.3F;

    private static final double field13140 = 2.0;

    private static final double field13141 = 2.0;

    private static final int field13142 = -54742;

    private static final float field13143 = 0.5F;

    private static final String field13144 = "pipeline/projectile_prediction_ribbon";

    private static final String field13145 = "core/position_color";

    private static final String field13146 = "core/position_color";

    private static final String TEXT_PROJECTILE_PREDICTION_RIBBON = "projectile_prediction_ribbon";

    private static final int field13147 = 32768;

    private ProjectilePrediction() {
        this.field13003 = VertexConsumerProvider.immediate(new BufferAllocator(field13013));
        this.field13005 = field13014;
        this.field13008 = value1 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                ArrayList list2_3 = new ArrayList();
                this.field13011 = false;
                ArrayList list3 = new ArrayList();
                for (Hand value7 : Hand.values()) {
                    this.operation4335(DELUXE_CLIENT.player.getStackInHand(value7), value7, value1.getField16376(), list2_3, list3);
                }
                if (DELUXE_CLIENT.world != this.field13004 || DELUXE_CLIENT.player.age != this.field13005) {
                    this.operation4329(list2_3);
                }
                this.operation4341(list3, value1.getField16376());
                for (int index11 = 0; index11 < list3.size(); index11++) {
                    this.field13000[index11 % this.field13000.length] = this.field13000[index11 % this.field13000.length] + ((((ProjectilePrediction.NestedType561) list3.get(index11)).landing().hitTarget() == null && !this.operation4332((ProjectilePrediction.NestedType561) list3.get(index11), list2_3) ? 0.0F : 1.0F) - this.field13000[index11 % this.field13000.length]) * field13139;
                }
                if (!this.field13002.isEmpty()) {
                    RecoveredType242.operation4672();
                    Vec3d position12 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
                    double doubleValue13 = field13140 * Math.tan(Math.toRadians(((Integer) DELUXE_CLIENT.options.getFov().getValue()).intValue()) / field13141) / Math.max(1, DELUXE_CLIENT.getWindow().getFramebufferHeight());
                    ObjectIterator value14 = this.field13002.int2ObjectEntrySet().iterator();
                    while (value14.hasNext()) {
                        Entry entry8 = (Entry) value14.next();
                        ProjectilePrediction.NestedType560 value9 = (ProjectilePrediction.NestedType560) entry8.getValue();
                        if (entry8.getIntKey() < 0 || this.operation4318(value9)) {
                            int intValue10_2 = entry8.getIntKey() < 0 ? this.operation4338(-1 - entry8.getIntKey()) : (value9.field13152 ? field13142 : RecoveredType7.field403);
                            if (this.operation4336(value9, position12, doubleValue13, intValue10_2)) {
                                operation4321(this.field13003.getBuffer(field12999), value1.getField16375().peek().getPositionMatrix(), value9.field13155);
                            }
                        }
                    }
                    this.field13003.draw();
                    for (int index15 = 0; index15 < list3.size(); index15++) {
                        ProjectilePrediction.NestedType561 value17 = (ProjectilePrediction.NestedType561) list3.get(index15);
                        ProjectilePrediction.NestedType560 value21 = (ProjectilePrediction.NestedType560) this.field13002.get(-1 - index15);
                        Vec3d position25 = value21 != null ? value21.field13149 : value17.landing().pos();
                        this.operation4325(value1.getField16375(), position25, this.operation4338(index15));
                        if (this.field12996.isValueRestored1601() && value17.areaRadiusBlocks() > 0.0F) {
                            this.operation4327(value1.getField16375(), position25, value17.areaRadiusBlocks(), RecoveredType323.operation2922(this.operation4338(index15), field13143));
                        }
                    }
                    DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                    ArrayList list16 = new ArrayList();
                    for (ProjectilePrediction.NestedType561 value22 : (Iterable<ProjectilePrediction.NestedType561>) (Iterable<?>) (list3)) {
                        if (value22.landing().hitTarget() != null && !list16.contains(value22.landing().hitTarget())) {
                            list16.add(value22.landing().hitTarget());
                        }
                    }
                    for (ProjectilePrediction.NestedType559 value23 : this.field13001) {
                        if (value23.landing().hitTarget() != null && !list16.contains(value23.landing().hitTarget())) {
                            list16.add(value23.landing().hitTarget());
                        }
                    }
                    for (LivingEntity entity24 : (Iterable<LivingEntity>) (Iterable<?>) (list16)) {
                        if (RecoveredType305.operation2807(entity24.getBoundingBox())) {
                            this.operation4337(value1.getField16375(), entity24, value1.getField16376());
                        }
                    }
                    DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
                }
            }
        };
        this.field13009 = "";
        this.field13010 = value1_2 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                RecoveredType44.setField2083(value1_2.getField5231());
                float floatValue2_6 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
                if (AttackAura.getInstance().isEnabled() && AttackAura.getInstance().getField8685() != null) {
                    this.field13009 = AttackAura.getInstance().getField8685().getName().getString();
                }
                ObjectIterator value3_2 = this.field13002.int2ObjectEntrySet().iterator();
                while (value3_2.hasNext()) {
                    Entry entry4 = (Entry) value3_2.next();
                    ProjectilePrediction.NestedType560 value5_2 = (ProjectilePrediction.NestedType560) entry4.getValue();
                    if (!value5_2.field13154.isEmpty()) {
                        Vec3d position6 = RecoveredType305.operation2806(value5_2.field13149.add(0.0, field13117, 0.0), value1_2.getField5233(), value1_2.getField5234());
                        if (position6 != null && entry4.getIntKey() >= 0) {
                            String text7 = DELUXE_CLIENT.world.getEntityById(entry4.getIntKey()) instanceof ProjectileEntity entity8 && entity8.getOwner() != null && entity8.getOwner() != DELUXE_CLIENT.player ? entity8.getOwner().getName().getString() : "";
                            float floatValue19 = (float) position6.x * floatValue2_6;
                            float floatValue20 = (float) position6.y * floatValue2_6;
                            boolean flag10 = !text7.isEmpty() && text7.equals(this.field13009);
                            RecoveredType95 value11 = flag10 ? RecoveredType95.BOLD : RecoveredType95.SEMI;
                            float floatValue12 = text7.isEmpty() ? 0.0F : RecoveredType267.operation4834(value11, text7, field13118) + field13119;
                            float floatValue13 = RecoveredType267.operation4834(RecoveredType95.SEMI, value5_2.field13151, field13120);
                            float floatValue14 = field13121 + floatValue12 + floatValue13 + field13122;
                            float floatValue15 = field13123;
                            float floatValue16 = Math.round((floatValue19 - floatValue14 / 2.0F) * 2.0F) / 2.0F;
                            float floatValue17 = Math.round((floatValue20 - floatValue15 / 2.0F) * 2.0F) / 2.0F;
                            value1_2.getField5231().createNewRootLayer();
                            RecoveredType44.operation1129(floatValue19, floatValue20, Math.max(field13124, field13125 - (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().distanceTo(value5_2.field13149) * field13126));
                            RecoveredType292.operation4907(RecoveredType292.NestedType603.LOW, true, floatValue16, floatValue17, floatValue14, floatValue15, 1.0F, RecoveredType249.operation2463(field13127), RecoveredType243.operation2433(), field13128, RecoveredType323.operation2924(field13129, RecoveredType7.field403, field13130));
                            RecoveredType86.operation1553(value5_2.field13154, Math.round((floatValue16 + field13131) * 2.0F) / 2.0F, Math.round((floatValue17 + (floatValue15 - field13132) / 2.0F) * 2.0F) / 2.0F, field13133);
                            float floatValue18 = RecoveredType243.operation2440(floatValue17);
                            if (!text7.isEmpty()) {
                                RecoveredType267.operation4839(value11, text7, floatValue16 + field13134, floatValue18, field13135, flag10 ? field13136 : RecoveredType243.operation2427(1.0F));
                            }
                            RecoveredType267.operation4839(RecoveredType95.SEMI, value5_2.field13151, floatValue16 + field13137 + floatValue12, floatValue18, field13138, RecoveredType243.operation2429(1.0F));
                            RecoveredType44.operation1134();
                        }
                    }
                }
            }
        };
        this.field13012 = new ArrayList<>();
        this.field12996 = this.addSetting(new BooleanSetting(field13015, field13016, true));
        this.field12997 = this.addSetting(new ColorSetting(field13017, field13018).operation5022(field13019));
    }

    private void operation4316(VertexConsumer value1_3, MatrixStack matrices2, float floatValue3, int intValue4, int intValue5, float floatValue6) {
        for (int index7 = 0; index7 < intValue4; index7++) {
            float floatValue8 = (float) (index7 * field13113 * field13114 / intValue4);
            float floatValue9_2 = (float) ((index7 + 1) * field13115 * field13116 / intValue4);
            float floatValue10 = MathHelper.cos(floatValue8) * floatValue3;
            float floatValue11 = MathHelper.sin(floatValue8) * floatValue3;
            float floatValue12_2 = MathHelper.cos(floatValue9_2) * floatValue3;
            float floatValue13_2 = MathHelper.sin(floatValue9_2) * floatValue3;
            float floatValue14_2 = (floatValue12_2 - floatValue10) / MathHelper.sqrt((floatValue12_2 - floatValue10) * (floatValue12_2 - floatValue10) + (floatValue13_2 - floatValue11) * (floatValue13_2 - floatValue11));
            float floatValue15_2 = (floatValue13_2 - floatValue11) / MathHelper.sqrt((floatValue12_2 - floatValue10) * (floatValue12_2 - floatValue10) + (floatValue13_2 - floatValue11) * (floatValue13_2 - floatValue11));
            value1_3.vertex(matrices2.peek(), floatValue10, 0.0F, floatValue11).color(intValue5).normal(matrices2.peek(), floatValue14_2, 0.0F, floatValue15_2).lineWidth(floatValue6);
            value1_3.vertex(matrices2.peek(), floatValue12_2, 0.0F, floatValue13_2).color(intValue5).normal(matrices2.peek(), floatValue14_2, 0.0F, floatValue15_2).lineWidth(floatValue6);
        }
    }

    private boolean operation4318(ProjectilePrediction.NestedType560 value1_4) {
        double doubleValue2_2 = field13020;
        double doubleValue4_2 = field13021;
        double doubleValue6_2 = field13022;
        double doubleValue8 = field13023;
        double doubleValue10 = field13024;
        double doubleValue12 = field13025;
        for (Vec3d position15 : value1_4.field13148) {
            doubleValue2_2 = Math.min(doubleValue2_2, position15.x);
            doubleValue4_2 = Math.min(doubleValue4_2, position15.y);
            doubleValue6_2 = Math.min(doubleValue6_2, position15.z);
            doubleValue8 = Math.max(doubleValue8, position15.x);
            doubleValue10 = Math.max(doubleValue10, position15.y);
            doubleValue12 = Math.max(doubleValue12, position15.z);
        }
        return value1_4.field13148.isEmpty() || RecoveredType305.operation2807(new Box(doubleValue2_2, doubleValue4_2, doubleValue6_2, doubleValue8, doubleValue10, doubleValue12).expand(field13026));
    }

    private boolean operation4319(ItemStack itemStack1) {
        return ((NbtComponent) itemStack1.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT)).copyNbt().contains(TEXT_DON_ITEM);
    }

    private void operation4320(ArrayList<ProjectilePrediction.NestedType558> list1) {
        if (!this.field13011) {
            this.field13011 = true;
            for (Entity entity3 : DELUXE_CLIENT.world.getEntities()) {
                if (entity3 instanceof LivingEntity entity4 && entity4 != DELUXE_CLIENT.player && entity4.isAlive()) {
                    list1.add(new ProjectilePrediction.NestedType558(entity4, entity4.getBoundingBox().expand(field13082)));
                }
            }
        }
    }

    private static void operation4321(VertexConsumer value0, Matrix4f value1_5, ProjectilePrediction.NestedType562 value2) {
        int intValue3_3 = value2.field13179 >> 16 & 0xFF;
        int intValue4_3 = value2.field13179 >> 8 & 0xFF;
        int intValue5_3 = value2.field13179 & 0xFF;
        for (int index6 = 0; index6 < value2.field13178 - 1; index6++) {
            int index7_2 = (int) (value2.field13176[index6] * field13088);
            int index8 = (int) (value2.field13176[index6 + 1] * field13089);
            if (index7_2 > 0 || index8 > 0) {
                float floatValue9_3 = (float) index6 / (value2.field13178 - 1);
                float floatValue10_2 = (float) (index6 + 1) / (value2.field13178 - 1);
                int index11_2 = operation4340(intValue3_3, floatValue9_3);
                int index12 = operation4340(intValue4_3, floatValue9_3);
                int index13 = operation4340(intValue5_3, floatValue9_3);
                int index14 = operation4340(intValue3_3, floatValue10_2);
                int index15_2 = operation4340(intValue4_3, floatValue10_2);
                int index16 = operation4340(intValue5_3, floatValue10_2);
                double doubleValue17 = value2.field13173[index6] * value2.field13177[index6];
                double doubleValue19 = value2.field13174[index6] * value2.field13177[index6];
                double doubleValue21 = value2.field13175[index6] * value2.field13177[index6];
                double doubleValue23 = value2.field13173[index6 + 1] * value2.field13177[index6 + 1];
                double doubleValue25 = value2.field13174[index6 + 1] * value2.field13177[index6 + 1];
                double doubleValue27 = value2.field13175[index6 + 1] * value2.field13177[index6 + 1];
                operation4331(value0, value1_5, value2.field13170[index6] - doubleValue17, value2.field13171[index6] - doubleValue19, value2.field13172[index6] - doubleValue21, index11_2, index12, index13, index7_2);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] - doubleValue23, value2.field13171[index6 + 1] - doubleValue25, value2.field13172[index6 + 1] - doubleValue27, index14, index15_2, index16, index8);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] + doubleValue23, value2.field13171[index6 + 1] + doubleValue25, value2.field13172[index6 + 1] + doubleValue27, index14, index15_2, index16, index8);
                operation4331(value0, value1_5, value2.field13170[index6] + doubleValue17, value2.field13171[index6] + doubleValue19, value2.field13172[index6] + doubleValue21, index11_2, index12, index13, index7_2);
                operation4331(value0, value1_5, value2.field13170[index6] + doubleValue17, value2.field13171[index6] + doubleValue19, value2.field13172[index6] + doubleValue21, index11_2, index12, index13, index7_2);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] + doubleValue23, value2.field13171[index6 + 1] + doubleValue25, value2.field13172[index6 + 1] + doubleValue27, index14, index15_2, index16, index8);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] + doubleValue23 * field13090, value2.field13171[index6 + 1] + doubleValue25 * field13091, value2.field13172[index6 + 1] + doubleValue27 * field13092, index14, index15_2, index16, 0);
                operation4331(value0, value1_5, value2.field13170[index6] + doubleValue17 * field13093, value2.field13171[index6] + doubleValue19 * field13094, value2.field13172[index6] + doubleValue21 * field13095, index11_2, index12, index13, 0);
                operation4331(value0, value1_5, value2.field13170[index6] - doubleValue17, value2.field13171[index6] - doubleValue19, value2.field13172[index6] - doubleValue21, index11_2, index12, index13, index7_2);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] - doubleValue23, value2.field13171[index6 + 1] - doubleValue25, value2.field13172[index6 + 1] - doubleValue27, index14, index15_2, index16, index8);
                operation4331(value0, value1_5, value2.field13170[index6 + 1] - doubleValue23 * field13096, value2.field13171[index6 + 1] - doubleValue25 * field13097, value2.field13172[index6 + 1] - doubleValue27 * field13098, index14, index15_2, index16, 0);
                operation4331(value0, value1_5, value2.field13170[index6] - doubleValue17 * field13099, value2.field13171[index6] - doubleValue19 * field13100, value2.field13172[index6] - doubleValue21 * field13101, index11_2, index12, index13, 0);
            }
        }
    }

    private void operation4322(int intValue1, ArrayList<Vec3d> list2, ProjectilePrediction.NestedType563 value3, ItemStack itemStack4, float floatValue5) {
        ProjectilePrediction.NestedType560 value6 = (ProjectilePrediction.NestedType560) this.field13002.get(intValue1);
        if (value6 == null) {
            value6 = new ProjectilePrediction.NestedType560();
            this.field13002.put(intValue1, value6);
        }
        value6.operation4343(list2, value3.pos(), value3.hitTarget() != null, itemStack4, floatValue5);
        value6.field13153 = true;
    }

    private ProjectilePrediction.NestedType563 operation4324(Vec3d position1, Vec3d position2, double doubleValue3, double doubleValue5, double doubleValue7, boolean flag9, Entity entity10, Entity entity11, ArrayList<ProjectilePrediction.NestedType558> list12) {
        this.operation4320(list12);
        this.field13012.clear();
        this.field13012.add(position1);
        Vec3d position13 = position1;
        Vec3d position14 = position2;
        for (int index15_3 = 0; index15_3 < 300; index15_3++) {
            Vec3d position16 = position13;
            double doubleValue17_2 = DELUXE_CLIENT.world.getBlockState(BlockPos.ofFloored(position13)).getFluidState().isIn(FluidTags.WATER) ? doubleValue7 : doubleValue5;
            if (flag9) {
                position14 = position14.subtract(0.0, doubleValue3, 0.0).multiply(doubleValue17_2);
            }
            position13 = position13.add(position14);
            if (!flag9) {
                position14 = position14.multiply(doubleValue17_2).subtract(0.0, doubleValue3, 0.0);
            }
            BlockHitResult value19 = DELUXE_CLIENT.world.raycast(new RaycastContext(position16, position13, ShapeType.COLLIDER, FluidHandling.NONE, entity10));
            Vec3d position20 = value19.getType() != Type.MISS ? value19.getPos() : position13;
            this.field13012.add(position20);
            for (ProjectilePrediction.NestedType558 value22_2 : list12) {
                if (value22_2.target() != entity11 && value22_2.box().intersects(position16, position20)) {
                    BlockHitResult value23_2 = Box.raycast(List.of(value22_2.box()), position16, position20, BlockPos.ORIGIN);
                    ProjectilePrediction.NestedType563 value24 = value23_2 != null ? new ProjectilePrediction.NestedType563(value23_2.getPos(), value22_2.target()) : new ProjectilePrediction.NestedType563(value22_2.box().raycast(position16, position20).orElse(position20), value22_2.target());
                    this.field13012.set(this.field13012.size() - 1, value24.pos());
                    return value24;
                }
            }
            if (value19.getType() != Type.MISS) {
                return new ProjectilePrediction.NestedType563(value19.getPos(), null);
            }
            if (position13.y < field13083) {
                break;
            }
        }
        return null;
    }

    private void operation4325(MatrixStack matrices1, Vec3d position2_2, int intValue3) {
        Vec3d position4 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
        matrices1.push();
        matrices1.translate(position2_2.x - position4.x, position2_2.y - position4.y, position2_2.z - position4.z);
        Matrix4f value5_3 = matrices1.peek().getPositionMatrix();
        VertexConsumer value6_2 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
        int intValue7 = intValue3 & field13107 | field13108;
        float floatValue8_2 = field13109;
        operation4328(value6_2, value5_3, new float[] { -floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2 }, intValue7);
        operation4328(value6_2, value5_3, new float[] { -floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2 }, intValue7);
        operation4328(value6_2, value5_3, new float[] { -floatValue8_2, -floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2 }, intValue7);
        operation4328(value6_2, value5_3, new float[] { floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2 }, intValue7);
        operation4328(value6_2, value5_3, new float[] { -floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, -floatValue8_2, -floatValue8_2, -floatValue8_2, -floatValue8_2 }, intValue7);
        operation4328(value6_2, value5_3, new float[] { floatValue8_2, -floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, floatValue8_2, -floatValue8_2, floatValue8_2 }, intValue7);
        VertexConsumer value9_2 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines());
        int intValue10_3 = field13110 | intValue3;
        for (int index11_3 = 0; index11_3 < 4; index11_3++) {
            float floatValue12_3 = index11_3 != 0 && index11_3 != 3 ? floatValue8_2 : -floatValue8_2;
            float floatValue13_3 = index11_3 < 2 ? -floatValue8_2 : floatValue8_2;
            float floatValue14_3 = index11_3 != 0 && index11_3 != 1 ? -floatValue8_2 : floatValue8_2;
            float floatValue15_3 = index11_3 != 1 && index11_3 != 2 ? -floatValue8_2 : floatValue8_2;
            operation4333(value9_2, matrices1, floatValue12_3, -floatValue8_2, floatValue13_3, floatValue14_3, -floatValue8_2, floatValue15_3, intValue10_3, 2.0F);
            operation4333(value9_2, matrices1, floatValue12_3, floatValue8_2, floatValue13_3, floatValue14_3, floatValue8_2, floatValue15_3, intValue10_3, 2.0F);
            operation4333(value9_2, matrices1, floatValue12_3, -floatValue8_2, floatValue13_3, floatValue12_3, floatValue8_2, floatValue13_3, intValue10_3, 2.0F);
        }
        matrices1.pop();
    }

    private void operation4326(ArrayList<ProjectilePrediction.NestedType561> list1_2, ProjectilePrediction.NestedType563 value2_2, float floatValue3_2, ItemStack itemStack4_2, Hand value5, float floatValue6_2) {
        if (value2_2 != null) {
            Vec3d position7 = DELUXE_CLIENT.player.getLerpedPos(floatValue6_2).subtract(DELUXE_CLIENT.player.getEntityPos());
            ArrayList list8 = new ArrayList(this.field13012.size());
            for (Vec3d position10 : this.field13012) {
                list8.add(position10.add(position7));
            }
            value2_2 = new ProjectilePrediction.NestedType563(value2_2.pos().add(position7), value2_2.hitTarget());
            Vec3d position15_2 = DELUXE_CLIENT.player.getRotationVec(floatValue6_2);
            Vec3d position16_2 = Vec3d.fromPolar(0.0F, DELUXE_CLIENT.player.getYaw(floatValue6_2) + field13071).multiply(value5 == Hand.OFF_HAND ? field13072 : field13073);
            int intValue11_2 = Math.min(5, list8.size());
            for (int index12_2 = 0; index12_2 < intValue11_2; index12_2++) {
                float floatValue13_4 = (1.0F - (float) index12_2 / intValue11_2) * (1.0F - (float) index12_2 / intValue11_2);
                list8.set(index12_2, ((Vec3d) list8.get(index12_2)).add((position16_2.x + position15_2.x * field13074) * floatValue13_4, (position16_2.y + position15_2.y * field13075 - field13076) * floatValue13_4, (position16_2.z + position15_2.z * field13077) * floatValue13_4));
            }
            list1_2.add(new ProjectilePrediction.NestedType561(value2_2, floatValue3_2, list8, itemStack4_2));
        }
    }

    private void operation4327(MatrixStack matrices1_2, Vec3d position2_3, float floatValue3_3, int intValue4_2) {
        matrices1_2.push();
        matrices1_2.translate(position2_3.x - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, position2_3.y - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y + field13111, position2_3.z - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        this.operation4316(DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines()), matrices1_2, floatValue3_3, 64, intValue4_2, field13112);
        matrices1_2.pop();
    }

    private static void operation4328(VertexConsumer value0_2, Matrix4f value1_6, float[] floatValue2, int intValue3_2) {
        for (int index4 = 0; index4 < 4; index4++) {
            value0_2.vertex(value1_6, floatValue2[index4 * 3], floatValue2[index4 * 3 + 1], floatValue2[index4 * 3 + 2]).color(intValue3_2);
        }
    }

    private void operation4329(ArrayList<ProjectilePrediction.NestedType558> list1_3) {
        this.field13001.clear();
        this.field13004 = DELUXE_CLIENT.world;
        this.field13005 = DELUXE_CLIENT.player.age;
        for (Entity entity3_2 : DELUXE_CLIENT.world.getEntities()) {
            if ((entity3_2 instanceof PersistentProjectileEntity || entity3_2 instanceof ThrownItemEntity || entity3_2 instanceof ItemEntity) && !entity3_2.isOnGround() && !entity3_2.noClip && !(entity3_2.getVelocity().lengthSquared() < field13065)) {
                ProjectilePrediction.NestedType563 value4 = this.operation4324(entity3_2.getEntityPos(), entity3_2.getVelocity(), entity3_2.getFinalGravity(), field13066, entity3_2 instanceof TridentEntity ? field13067 : (entity3_2 instanceof PersistentProjectileEntity ? field13068 : field13069), entity3_2 instanceof ThrownItemEntity, entity3_2, entity3_2 instanceof ProjectileEntity entity5 ? entity5.getOwner() : null, list1_3);
                if (value4 != null && this.field13012.size() > 2) {
                    ItemStack itemStack6 = entity3_2 instanceof EnderPearlEntity ? new ItemStack(Items.ENDER_PEARL) : (entity3_2 instanceof TridentEntity ? new ItemStack(Items.TRIDENT) : (entity3_2 instanceof PersistentProjectileEntity ? new ItemStack(Items.ARROW) : ItemStack.EMPTY));
                    this.field13001.add(new ProjectilePrediction.NestedType559(entity3_2.getId(), value4, new ArrayList<>(this.field13012), itemStack6));
                }
            }
        }
    }

    private Vec3d operation4330(float floatValue1, float floatValue2_2) {
        float floatValue3_7 = DELUXE_CLIENT.player.getPitch() * field13062;
        float floatValue4_2 = DELUXE_CLIENT.player.getYaw() * field13063;
        Vec3d position5 = new Vec3d(-MathHelper.sin(floatValue4_2) * MathHelper.cos(floatValue3_7), -MathHelper.sin((DELUXE_CLIENT.player.getPitch() + floatValue1) * field13064), MathHelper.cos(floatValue4_2) * MathHelper.cos(floatValue3_7)).normalize().multiply(floatValue2_2);
        Vec3d position6_2 = DELUXE_CLIENT.player.getEntityPos().subtract(DELUXE_CLIENT.player.lastX, DELUXE_CLIENT.player.lastY, DELUXE_CLIENT.player.lastZ);
        return position5.add(position6_2.x, DELUXE_CLIENT.player.isOnGround() ? 0.0 : position6_2.y, position6_2.z);
    }

    private static void operation4331(VertexConsumer value0_3, Matrix4f value1_7, double doubleValue2, double doubleValue4, double doubleValue6, int intValue8, int intValue9, int intValue10, int intValue11) {
        value0_3.vertex(value1_7, (float) doubleValue2, (float) doubleValue4, (float) doubleValue6).color(intValue8, intValue9, intValue10, intValue11);
    }

    @Override
    protected void onDisable() {
        this.field13001.clear();
        this.field13002.clear();
        this.field13004 = null;
        this.field13005 = field13070;
        this.field13006 = 0L;
        this.field13007 = null;
    }

    private boolean operation4332(ProjectilePrediction.NestedType561 value1_8, ArrayList<ProjectilePrediction.NestedType558> list2_2) {
        if (value1_8.areaRadiusBlocks() <= 0.0F) {
            return false;
        } else {
            this.operation4320(list2_2);
            for (ProjectilePrediction.NestedType558 value4_2 : list2_2) {
                if (value4_2.target().getBoundingBox().getCenter().squaredDistanceTo(value1_8.landing().pos()) <= value1_8.areaRadiusBlocks() * value1_8.areaRadiusBlocks()) {
                    return true;
                }
            }
            return false;
        }
    }

    private static void operation4333(VertexConsumer value0_4, MatrixStack matrices1_3, float floatValue2_3, float floatValue3_4, float floatValue4, float floatValue5_2, float floatValue6_3, float floatValue7, int intValue8_2, float floatValue9) {
        float floatValue10_3 = floatValue5_2 - floatValue2_3;
        float floatValue11_2 = floatValue6_3 - floatValue3_4;
        float floatValue12_4 = floatValue7 - floatValue4;
        float floatValue13_5 = MathHelper.sqrt(floatValue10_3 * floatValue10_3 + floatValue11_2 * floatValue11_2 + floatValue12_4 * floatValue12_4);
        value0_4.vertex(matrices1_3.peek(), floatValue2_3, floatValue3_4, floatValue4).color(intValue8_2).normal(matrices1_3.peek(), floatValue10_3 / floatValue13_5, floatValue11_2 / floatValue13_5, floatValue12_4 / floatValue13_5).lineWidth(floatValue9);
        value0_4.vertex(matrices1_3.peek(), floatValue5_2, floatValue6_3, floatValue7).color(intValue8_2).normal(matrices1_3.peek(), floatValue10_3 / floatValue13_5, floatValue11_2 / floatValue13_5, floatValue12_4 / floatValue13_5).lineWidth(floatValue9);
    }

    public static ProjectilePrediction getInstance() {
        if (field12995 == null) {
            field12995 = new ProjectilePrediction();
        }
        return field12995;
    }

    private void operation4335(ItemStack itemStack1_2, Hand value2_3, float floatValue3_5, ArrayList<ProjectilePrediction.NestedType558> list4, ArrayList<ProjectilePrediction.NestedType561> list5) {
        Item value6_3 = itemStack1_2.getItem();
        Vec3d position7_2 = new Vec3d(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getEyeY() - field13027, DELUXE_CLIENT.player.getZ());
        if (value6_3 instanceof BowItem && DELUXE_CLIENT.player.isUsingItem() && DELUXE_CLIENT.player.getActiveItem() == itemStack1_2) {
            float floatValue17_2 = BowItem.getPullProgress(DELUXE_CLIENT.player.getItemUseTime());
            if (floatValue17_2 >= field13028) {
                this.operation4326(list5, this.operation4324(position7_2, this.operation4330(0.0F, floatValue17_2 * field13029), field13030, field13031, field13032, false, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), 0.0F, new ItemStack(Items.ARROW), value2_3, floatValue3_5);
            }
        } else if (value6_3 instanceof CrossbowItem && CrossbowItem.isCharged(itemStack1_2)) {
            ChargedProjectilesComponent value8 = (ChargedProjectilesComponent) itemStack1_2.getOrDefault(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
            List list9 = value8.getProjectiles();
            float floatValue10_4 = value8.contains(Items.FIREWORK_ROCKET) ? field13033 : field13034;
            float floatValue11_3 = list9.size() <= 1 ? 0.0F : field13035 / (list9.size() - 1);
            Vec3d position12_2 = DELUXE_CLIENT.player.getOppositeRotationVector(1.0F);
            for (int index13_2 = 0; index13_2 < list9.size(); index13_2++) {
                float floatValue14_4 = (list9.size() - 1) % 2 * floatValue11_3 / 2.0F + (index13_2 % 2 == 0 ? 1 : -1) * ((index13_2 + 1) / 2) * floatValue11_3;
                Vector3f position15_3 = DELUXE_CLIENT.player.getRotationVec(1.0F).toVector3f().rotate(new Quaternionf().setAngleAxis(floatValue14_4 * field13036, position12_2.x, position12_2.y, position12_2.z));
                Vec3d position16_3 = new Vec3d(position15_3.x(), position15_3.y(), position15_3.z()).normalize().multiply(floatValue10_4);
                if (((ItemStack) list9.get(index13_2)).isOf(Items.FIREWORK_ROCKET)) {
                    this.operation4326(list5, this.operation4324(new Vec3d(DELUXE_CLIENT.player.getX(), DELUXE_CLIENT.player.getEyeY() - field13037, DELUXE_CLIENT.player.getZ()), position16_3, 0.0, 1.0, 1.0, false, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), 0.0F, (ItemStack) list9.get(index13_2), value2_3, floatValue3_5);
                } else {
                    this.operation4326(list5, this.operation4324(position7_2, position16_3, field13038, field13039, field13040, false, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), 0.0F, (ItemStack) list9.get(index13_2), value2_3, floatValue3_5);
                }
            }
        } else if (!(value6_3 instanceof SnowballItem) && !(value6_3 instanceof EggItem) && !(value6_3 instanceof EnderPearlItem)) {
            if (value6_3 instanceof TridentItem && DELUXE_CLIENT.player.isUsingItem() && DELUXE_CLIENT.player.getActiveItem() == itemStack1_2 && DELUXE_CLIENT.player.getItemUseTime() >= 10) {
                this.operation4326(list5, this.operation4324(position7_2, this.operation4330(0.0F, field13046), field13047, field13048, field13049, false, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), 0.0F, itemStack1_2, value2_3, floatValue3_5);
            } else if (value6_3 instanceof SplashPotionItem || value6_3 instanceof LingeringPotionItem) {
                this.operation4326(list5, this.operation4324(position7_2, this.operation4330(field13050, field13051), field13052, field13053, field13054, true, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), value6_3 instanceof LingeringPotionItem ? field13055 : field13056, ItemStack.EMPTY, value2_3, floatValue3_5);
            } else if (value6_3 instanceof ExperienceBottleItem) {
                this.operation4326(list5, this.operation4324(position7_2, this.operation4330(field13057, field13058), field13059, field13060, field13061, true, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), 0.0F, ItemStack.EMPTY, value2_3, floatValue3_5);
            }
        } else {
            this.operation4326(list5, this.operation4324(position7_2, this.operation4330(0.0F, field13041), field13042, field13043, field13044, true, DELUXE_CLIENT.player, DELUXE_CLIENT.player, list4), value6_3 instanceof SnowballItem && this.operation4319(itemStack1_2) ? field13045 : 0.0F, value6_3 instanceof EnderPearlItem ? itemStack1_2 : ItemStack.EMPTY, value2_3, floatValue3_5);
        }
    }

    private boolean operation4336(ProjectilePrediction.NestedType560 value1_9, Vec3d position2_4, double doubleValue3_2, int intValue5_2) {
        int intValue6 = 0;
        while (value1_9.field13148.size() - intValue6 > 2 && value1_9.field13148.get(intValue6).squaredDistanceTo(position2_4) < field13084) {
            intValue6++;
        }
        if (value1_9.field13148.size() - intValue6 < 2) {
            return false;
        } else {
            ProjectilePrediction.NestedType562 value7_2 = value1_9.field13155;
            value7_2.operation4346(value1_9.field13148.size() - intValue6);
            value7_2.field13178 = value1_9.field13148.size() - intValue6;
            value7_2.field13179 = intValue5_2;
            for (int index8_2 = 0; index8_2 < value7_2.field13178; index8_2++) {
                value7_2.field13170[index8_2] = value1_9.field13148.get(intValue6 + index8_2).x - position2_4.x;
                value7_2.field13171[index8_2] = value1_9.field13148.get(intValue6 + index8_2).y - position2_4.y;
                value7_2.field13172[index8_2] = value1_9.field13148.get(intValue6 + index8_2).z - position2_4.z;
            }
            double doubleValue31 = 0.0;
            double doubleValue10_2 = 0.0;
            double doubleValue12_2 = 1.0;
            double doubleValue14 = 0.0;
            for (int index16_2 = 0; index16_2 < value7_2.field13178; index16_2++) {
                double doubleValue17_3 = value7_2.field13170[Math.min(index16_2 + 1, value7_2.field13178 - 1)] - value7_2.field13170[Math.max(index16_2 - 1, 0)];
                double doubleValue19_2 = value7_2.field13171[Math.min(index16_2 + 1, value7_2.field13178 - 1)] - value7_2.field13171[Math.max(index16_2 - 1, 0)];
                double doubleValue21_2 = value7_2.field13172[Math.min(index16_2 + 1, value7_2.field13178 - 1)] - value7_2.field13172[Math.max(index16_2 - 1, 0)];
                double doubleValue23_2 = doubleValue19_2 * value7_2.field13172[index16_2] - doubleValue21_2 * value7_2.field13171[index16_2];
                double doubleValue25_2 = doubleValue21_2 * value7_2.field13170[index16_2] - doubleValue17_3 * value7_2.field13172[index16_2];
                double doubleValue27_2 = doubleValue17_3 * value7_2.field13171[index16_2] - doubleValue19_2 * value7_2.field13170[index16_2];
                if (doubleValue23_2 * doubleValue23_2 + doubleValue25_2 * doubleValue25_2 + doubleValue27_2 * doubleValue27_2 < field13085) {
                    doubleValue23_2 = doubleValue10_2;
                    doubleValue25_2 = doubleValue12_2;
                    doubleValue27_2 = doubleValue14;
                } else {
                    double doubleValue29 = 1.0 / Math.sqrt(doubleValue23_2 * doubleValue23_2 + doubleValue25_2 * doubleValue25_2 + doubleValue27_2 * doubleValue27_2);
                    doubleValue23_2 *= doubleValue29;
                    doubleValue25_2 *= doubleValue29;
                    doubleValue27_2 *= doubleValue29;
                }
                doubleValue10_2 = doubleValue23_2;
                value7_2.field13173[index16_2] = doubleValue23_2;
                doubleValue12_2 = doubleValue25_2;
                value7_2.field13174[index16_2] = doubleValue25_2;
                doubleValue14 = doubleValue27_2;
                value7_2.field13175[index16_2] = doubleValue27_2;
                value7_2.field13177[index16_2] = (float) (Math.sqrt(value7_2.field13170[index16_2] * value7_2.field13170[index16_2] + value7_2.field13171[index16_2] * value7_2.field13171[index16_2] + value7_2.field13172[index16_2] * value7_2.field13172[index16_2]) * doubleValue3_2);
                if (index16_2 > 0) {
                    doubleValue31 += value1_9.field13148.get(intValue6 + index16_2).distanceTo(value1_9.field13148.get(intValue6 + index16_2 - 1));
                }
                value7_2.field13176[index16_2] = (float) MathHelper.clamp((doubleValue31 - field13086) / field13087, 0.0, 1.0);
            }
            return true;
        }
    }

    private void operation4337(MatrixStack matrices1_4, LivingEntity entity2, float floatValue3_6) {
        Box value4_3 = entity2.getBoundingBox();
        Vec3d position5_2 = entity2.getLerpedPos(floatValue3_6).subtract(entity2.getEntityPos()).subtract(DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos());
        matrices1_4.push();
        matrices1_4.translate(value4_3.minX + position5_2.x, value4_3.minY + position5_2.y, value4_3.minZ + position5_2.z);
        Matrix4f value6_4 = matrices1_4.peek().getPositionMatrix();
        VertexConsumer value7_3 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.debugQuads());
        float[] floatValue8_3 = new float[] { 0.0F, (float) value4_3.getLengthX() };
        float[] floatValue9_4 = new float[] { 0.0F, (float) value4_3.getLengthY() };
        float[] floatValue10_5 = new float[] { 0.0F, (float) value4_3.getLengthZ() };
        int[][] intValue11_3 = new int[][] { { 0, 1, 3, 2 }, { 4, 6, 7, 5 }, { 0, 4, 5, 1 }, { 2, 3, 7, 6 }, { 0, 2, 6, 4 }, { 1, 5, 7, 3 } };
        for (int[] index15_4 : intValue11_3) {
            for (int index19 : index15_4) {
                value7_3.vertex(value6_4, floatValue8_3[index19 >> 2], floatValue9_4[index19 >> 1 & 1], floatValue10_5[index19 & 1]).color(field13103);
            }
        }
        VertexConsumer value20 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines());
        VertexRendering.drawOutline(matrices1_4, value20, VoxelShapes.cuboid(new Box(0.0, 0.0, 0.0, value4_3.getLengthX(), value4_3.getLengthY(), value4_3.getLengthZ())), 0.0, 0.0, 0.0, field13104, field13105);
        matrices1_4.pop();
    }

    private int operation4338(int intValue1_2) {
        return RecoveredType323.operation2924(this.field12997.getArgbRestored5027(), field13106, this.field13000[intValue1_2 % this.field13000.length]);
    }

    private static int operation4340(int intValue0, float floatValue1_2) {
        return intValue0 + (int) ((255 - intValue0) * field13102 * floatValue1_2);
    }

    private void operation4341(ArrayList<ProjectilePrediction.NestedType561> list1_4, float floatValue2_4) {
        Vec3d position3 = DELUXE_CLIENT.player.getLerpedPos(floatValue2_4);
        Vec3d position4_2 = this.field13007 == null ? Vec3d.ZERO : position3.subtract(this.field13007);
        this.field13007 = position3;
        if (position4_2.lengthSquared() < field13078) {
            ObjectIterator value5_4 = this.field13002.int2ObjectEntrySet().iterator();
            while (value5_4.hasNext()) {
                Entry entry6 = (Entry) value5_4.next();
                if (entry6.getIntKey() < 0) {
                    ((ProjectilePrediction.NestedType560) entry6.getValue()).operation4344(position4_2);
                }
            }
        }
        float floatValue8_4 = this.field13006 == 0L ? field13079 : Math.min(field13080, (float) (System.nanoTime() - this.field13006) / field13081);
        this.field13006 = System.nanoTime();
        ObjectIterator value9_3 = this.field13002.values().iterator();
        while (value9_3.hasNext()) {
            ProjectilePrediction.NestedType560 value7_4 = (ProjectilePrediction.NestedType560) value9_3.next();
            value7_4.field13153 = false;
        }
        for (int index10 = 0; index10 < list1_4.size(); index10++) {
            this.operation4322(-1 - index10, ((ProjectilePrediction.NestedType561) list1_4.get(index10)).flightPath(), ((ProjectilePrediction.NestedType561) list1_4.get(index10)).landing(), ((ProjectilePrediction.NestedType561) list1_4.get(index10)).icon(), floatValue8_4);
        }
        for (ProjectilePrediction.NestedType559 value12 : this.field13001) {
            this.operation4322(value12.entityId(), value12.path(), value12.landing(), value12.icon(), floatValue8_4);
        }
        this.field13002.values().removeIf(value0_5 -> !value0_5.field13153);
    }

    private record NestedType558(LivingEntity target, Box box) {
    }

    private record NestedType559(int entityId, ProjectilePrediction.NestedType563 landing, ArrayList<Vec3d> path, ItemStack icon) {
    }

    private static final class NestedType560 {

        ArrayList<Vec3d> field13148 = new ArrayList<>();

        Vec3d field13149 = Vec3d.ZERO;

        int field13150 = -1;

        String field13151;

        boolean field13152;

        boolean field13153;

        ItemStack field13154;

        ProjectilePrediction.NestedType562 field13155;

        double[] field13156;

        double[] field13157;

        double[] field13158;

        double[] field13159;

        double[] field13160;

        private static final String field13161 = "0.0с";

        private static final float field13162 = 100.0F;

        private static final double field13163 = 4096.0;

        private static final float field13164 = 0.15F;

        private static final float field13165 = 0.85F;

        private static final double field13166 = 1.0E-8;

        private static final double field13167 = 1.0E-8;

        private static final float field13168 = 0.15F;

        private static final float field13169 = 0.85F;

        void operation4343(ArrayList<Vec3d> list1_5, Vec3d position2_5, boolean flag3, ItemStack itemStack4_3, float floatValue5_3) {
            float floatValue6_4 = 1.0F - (float) Math.exp(-floatValue5_3 * field13162);
            if (!this.field13148.isEmpty() && !(this.field13149.squaredDistanceTo(position2_5) > field13163)) {
                this.field13149 = this.field13149.lerp(position2_5, floatValue6_4);
                this.operation4345(list1_5, floatValue6_4);
            } else {
                this.field13148 = new ArrayList<>(list1_5);
                this.field13149 = position2_5;
            }
            if (this.field13150 != list1_5.size() - 1) {
                this.field13150 = list1_5.size() - 1;
                this.field13151 = Math.max(0, Math.round(this.field13150 / 2.0F)) / 10 + "." + Math.max(0, Math.round(this.field13150 / 2.0F)) % 10 + "с";
            }
            this.field13152 = flag3;
            this.field13154 = itemStack4_3;
        }

        void operation4344(Vec3d position1_2) {
            this.field13148.replaceAll(value1x -> value1x.add(position1_2));
            this.field13149 = this.field13149.add(position1_2);
        }

        private NestedType560() {
            this.field13151 = field13161;
            this.field13154 = ItemStack.EMPTY;
            this.field13155 = new ProjectilePrediction.NestedType562();
            this.field13156 = new double[0];
            this.field13157 = new double[0];
            this.field13158 = new double[0];
            this.field13159 = new double[0];
            this.field13160 = new double[0];
        }

        private void operation4345(ArrayList<Vec3d> list1_6, float floatValue2_5) {
            if (list1_6.isEmpty()) {
                this.field13148.clear();
            } else if (Math.max(this.field13148.size(), list1_6.size()) <= 1) {
                this.field13148 = new ArrayList<>(list1_6);
            } else if (this.field13148.size() == list1_6.size()) {
                for (int index19_2 = 0; index19_2 < this.field13148.size(); index19_2++) {
                    this.field13148.set(index19_2, this.field13148.get(index19_2).lerp((Vec3d) list1_6.get(index19_2), floatValue2_5 * (field13164 + field13165 * index19_2 / (this.field13148.size() - 1))));
                }
            } else {
                int intValue3_4 = Math.max(this.field13148.size(), list1_6.size());
                if (this.field13158.length < intValue3_4) {
                    this.field13156 = new double[Math.max(intValue3_4, this.field13158.length == 0 ? 64 : this.field13158.length * 2)];
                    this.field13157 = new double[this.field13156.length];
                    this.field13158 = new double[this.field13156.length];
                    this.field13159 = new double[this.field13156.length];
                    this.field13160 = new double[this.field13156.length];
                }
                this.field13156[0] = 0.0;
                for (int index4_2 = 1; index4_2 < this.field13148.size(); index4_2++) {
                    this.field13156[index4_2] = this.field13156[index4_2 - 1] + this.field13148.get(index4_2 - 1).distanceTo(this.field13148.get(index4_2));
                }
                this.field13157[0] = 0.0;
                for (int index20 = 1; index20 < list1_6.size(); index20++) {
                    this.field13157[index20] = this.field13157[index20 - 1] + ((Vec3d) list1_6.get(index20 - 1)).distanceTo((Vec3d) list1_6.get(index20));
                }
                int intValue21 = 0;
                for (int index5 = 0; index5 < intValue3_4; index5++) {
                    double doubleValue6_3 = this.field13156[this.field13148.size() - 1] * index5 / (intValue3_4 - 1);
                    while (intValue21 + 1 < this.field13148.size() && this.field13156[intValue21 + 1] < doubleValue6_3) {
                        intValue21++;
                    }
                    if (intValue21 + 1 >= this.field13148.size()) {
                        this.field13158[index5] = this.field13148.get(intValue21).x;
                        this.field13159[index5] = this.field13148.get(intValue21).y;
                        this.field13160[index5] = this.field13148.get(intValue21).z;
                    } else {
                        double doubleValue8_2 = this.field13156[intValue21 + 1] - this.field13156[intValue21];
                        double doubleValue10_3 = doubleValue8_2 <= field13166 ? 0.0 : (doubleValue6_3 - this.field13156[intValue21]) / doubleValue8_2;
                        this.field13158[index5] = MathHelper.lerp(doubleValue10_3, this.field13148.get(intValue21).x, this.field13148.get(intValue21 + 1).x);
                        this.field13159[index5] = MathHelper.lerp(doubleValue10_3, this.field13148.get(intValue21).y, this.field13148.get(intValue21 + 1).y);
                        this.field13160[index5] = MathHelper.lerp(doubleValue10_3, this.field13148.get(intValue21).z, this.field13148.get(intValue21 + 1).z);
                    }
                }
                int intValue22 = 0;
                for (int index23 = 0; index23 < intValue3_4; index23++) {
                    double doubleValue7_2 = this.field13157[list1_6.size() - 1] * index23 / (intValue3_4 - 1);
                    while (intValue22 + 1 < list1_6.size() && this.field13157[intValue22 + 1] < doubleValue7_2) {
                        intValue22++;
                    }
                    double doubleValue9 = ((Vec3d) list1_6.get(intValue22)).x;
                    double doubleValue11 = ((Vec3d) list1_6.get(intValue22)).y;
                    double doubleValue13_2 = ((Vec3d) list1_6.get(intValue22)).z;
                    if (intValue22 + 1 < list1_6.size()) {
                        double doubleValue15 = this.field13157[intValue22 + 1] - this.field13157[intValue22];
                        double doubleValue17_4 = doubleValue15 <= field13167 ? 0.0 : (doubleValue7_2 - this.field13157[intValue22]) / doubleValue15;
                        doubleValue9 = MathHelper.lerp(doubleValue17_4, ((Vec3d) list1_6.get(intValue22)).x, ((Vec3d) list1_6.get(intValue22 + 1)).x);
                        doubleValue11 = MathHelper.lerp(doubleValue17_4, ((Vec3d) list1_6.get(intValue22)).y, ((Vec3d) list1_6.get(intValue22 + 1)).y);
                        doubleValue13_2 = MathHelper.lerp(doubleValue17_4, ((Vec3d) list1_6.get(intValue22)).z, ((Vec3d) list1_6.get(intValue22 + 1)).z);
                    }
                    float floatValue24 = floatValue2_5 * (field13168 + field13169 * index23 / (intValue3_4 - 1));
                    Vec3d position16_4 = new Vec3d(MathHelper.lerp(floatValue24, this.field13158[index23], doubleValue9), MathHelper.lerp(floatValue24, this.field13159[index23], doubleValue11), MathHelper.lerp(floatValue24, this.field13160[index23], doubleValue13_2));
                    if (index23 < this.field13148.size()) {
                        this.field13148.set(index23, position16_4);
                    } else {
                        this.field13148.add(position16_4);
                    }
                }
                while (this.field13148.size() > intValue3_4) {
                    this.field13148.removeLast();
                }
            }
        }
    }

    private record NestedType561(ProjectilePrediction.NestedType563 landing, float areaRadiusBlocks, ArrayList<Vec3d> flightPath, ItemStack icon) {
    }

    private static final class NestedType562 {

        double[] field13170 = new double[0];

        double[] field13171 = new double[0];

        double[] field13172 = new double[0];

        double[] field13173 = new double[0];

        double[] field13174 = new double[0];

        double[] field13175 = new double[0];

        float[] field13176 = new float[0];

        float[] field13177 = new float[0];

        int field13178;

        int field13179;

        void operation4346(int intValue1_3) {
            if (this.field13170.length < intValue1_3) {
                int intValue2 = Math.max(intValue1_3, this.field13170.length == 0 ? 32 : this.field13170.length * 2);
                this.field13170 = new double[intValue2];
                this.field13171 = new double[intValue2];
                this.field13172 = new double[intValue2];
                this.field13173 = new double[intValue2];
                this.field13174 = new double[intValue2];
                this.field13175 = new double[intValue2];
                this.field13176 = new float[intValue2];
                this.field13177 = new float[intValue2];
            }
        }
    }

    private record NestedType563(Vec3d pos, LivingEntity hitTarget) {
    }
}
