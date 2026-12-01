package client.utils;

import client.modules.misc.Globals;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import org.joml.Vector3fc;

public final class RecoveredType77 {

    private static final RecoveredType34[] field3696 = new RecoveredType34[] { RecoveredType34.SWORD, RecoveredType34.MACE, RecoveredType34.SHIELD };

    private static final RecoveredType77.NestedType483 field3697 = new RecoveredType77.NestedType483();

    private static final float field3698 = 20.0F;

    private static final String TEXT_SWORDS = "swords";

    private static final String TEXT_AXES = "axes";

    private static final String TEXT_PICKAXES = "pickaxes";

    private static final String TEXT_SHOVELS = "shovels";

    private static final String TEXT_HOES = "hoes";

    private static final String TEXT_MACE = "mace";

    private static final String TEXT_SHIELD = "shield";

    private static final String TEXT_TRIDENT = "trident";

    public static float operation1500() {
        MinecraftClient client0 = MinecraftClient.getInstance();
        return client0.player == null ? 0.0F : (client0.player.age + client0.getRenderTickCounter().getTickProgress(false)) / field3698;
    }

    private static boolean operation1501(RecoveredType229 value0, ItemStack itemStack1) {
        for (String text3 : value0.targets()) {
            boolean flag4 = switch(text3) {
                case TEXT_SWORDS ->
                    itemStack1.isIn(ItemTags.SWORDS);
                case TEXT_AXES ->
                    itemStack1.isIn(ItemTags.AXES);
                case TEXT_PICKAXES ->
                    itemStack1.isIn(ItemTags.PICKAXES);
                case TEXT_SHOVELS ->
                    itemStack1.isIn(ItemTags.SHOVELS);
                case TEXT_HOES ->
                    itemStack1.isIn(ItemTags.HOES);
                case TEXT_MACE ->
                    itemStack1.isOf(Items.MACE);
                case TEXT_SHIELD ->
                    itemStack1.isOf(Items.SHIELD);
                case TEXT_TRIDENT ->
                    itemStack1.isOf(Items.TRIDENT);
                default ->
                    false;
            };
            if (flag4) {
                return true;
            }
        }
        return false;
    }

    public static boolean operation1502(ItemRenderState value0_2, ItemStack itemStack1_2, ItemDisplayContext value2, LivingEntity entity3) {
        RecoveredType271 value4_2 = operation1503(itemStack1_2, entity3);
        if (value4_2 == null) {
            return false;
        } else {
            value0_2.markAnimated();
            RecoveredType26 value5 = RecoveredType26.operation872(value4_2);
            if (value5 == null) {
                return false;
            } else {
                boolean flag6 = itemStack1_2.isOf(Items.SHIELD) && value2 != ItemDisplayContext.GUI && value2 != ItemDisplayContext.GROUND && value2 != ItemDisplayContext.FIXED && value2 != ItemDisplayContext.ON_SHELF;
                value0_2.addModelKey(value4_2);
                LayerRenderState value7 = value0_2.newLayer();
                value7.setUseLight(true);
                value7.setVertices(value5::getField1326);
                value7.setTransform(flag6 ? Transformation.IDENTITY : value5.operation894(value2));
                value7.setSpecialModel(field3697, new RecoveredType77.NestedType484(value5, flag6));
                return true;
            }
        }
    }

    private RecoveredType77() {
    }

    public static RecoveredType271 operation1503(ItemStack itemStack0, LivingEntity entity1) {
        if (!itemStack0.isEmpty() && (itemStack0.isIn(ItemTags.SWORDS) || itemStack0.isOf(Items.MACE) || itemStack0.isOf(Items.SHIELD))) {
            MinecraftClient client2 = MinecraftClient.getInstance();
            boolean flag3 = entity1 == null || entity1 == client2.player;
            if (flag3 || entity1 instanceof AbstractClientPlayerEntity && Globals.getInstance().operation4270()) {
                for (RecoveredType34 value7_2 : field3696) {
                    RecoveredType271 value8 = flag3 ? RecoveredType32.operation953(value7_2) : Globals.getInstance().operation4264(((AbstractClientPlayerEntity) entity1).getGameProfile().name(), value7_2);
                    if (value8 != null && value8.placement() != null && operation1501(value8.placement(), itemStack0)) {
                        return value8;
                    }
                }
                return null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static final class NestedType483 implements SpecialModelRenderer<RecoveredType77.NestedType484> {

        private static final float field3699 = 0.5F;

        private static final float field3700 = 0.5F;

        private static final float field3701 = 0.5F;

        public void collectVertices(Consumer<Vector3fc> value1) {
        }

        public void render(RecoveredType77.NestedType484 value1_2, ItemDisplayContext value2_2, MatrixStack matrices3, OrderedRenderCommandQueue value4, int intValue5, int intValue6, boolean flag7, int intValue8) {
            if (value1_2 != null) {
                if (!value1_2.heldShield()) {
                    value1_2.model().operation876(matrices3, value4, intValue5, RecoveredType77.operation1500(), 0.0F);
                } else {
                    matrices3.push();
                    matrices3.translate(field3699, field3700, field3701);
                    value1_2.model().operation888(matrices3, value2_2);
                    value1_2.model().operation876(matrices3, value4, intValue5, RecoveredType77.operation1500(), 0.0F);
                    matrices3.pop();
                }
            }
        }

        // Adaptation: restore the vanilla name from the generic bridge.
        public RecoveredType77.NestedType484 getData(ItemStack itemStack1_3) {
            return null;
        }
    }

    private record NestedType484(RecoveredType26 model, boolean heldShield) {
    }
}
