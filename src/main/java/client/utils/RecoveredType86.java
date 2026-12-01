package client.utils;

import client.DeluxeClient;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;

public final class RecoveredType86 {

    private static final RecoveredType95 field3820 = RecoveredType95.SEMI_BOLD;

    private static boolean field3821;

    private static final String field3822 = "[RenderItem] RenderItem initialized";

    private static final String field3823 = "[RenderItem] RenderItem closed";

    private static final float field3824 = 8.0F;

    private static final float field3825 = 0.78F;

    private static final float field3826 = 0.7F;

    private static final float field3827 = 0.04F;

    private static final float field3828 = 0.5F;

    private static final float field3829 = 0.35F;

    private static final float field3830 = 0.03F;

    private static final float field3831 = 13.0F;

    private static final float field3832 = 0.5F;

    private static final float field3833 = 150.0F;

    private static final float field3834 = 0.5F;

    private static final float field3835 = 240.0F;

    private static final float field3836 = 3.0F;

    private static final float field3837 = 0.6F;

    private static final float field3838 = 255.0F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_RENDER_ITEM_CACHE = "render_item_cache";

    private static void operation1547(int intValue0, float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        String text5 = Integer.toString(intValue0);
        float floatValue6 = Math.max(field3836, Math.round(floatValue3 * field3837 * 2.0F) / 2.0F);
        float floatValue7 = RecoveredType267.operation4834(field3820, text5, floatValue6);
        float floatValue8 = Math.round((floatValue1 + floatValue3 - floatValue7) * 2.0F) / 2.0F;
        float floatValue9 = Math.round((floatValue2 + floatValue3 - floatValue6) * 2.0F) / 2.0F;
        int intValue10 = Math.round(field3838 * floatValue4);
        RecoveredType267.operation4839(field3820, text5, floatValue8, floatValue9, floatValue6, RecoveredType323.operation2929(255, 255, 255, intValue10));
    }

    public static boolean operation1548(RenderPipeline value0) {
        return operation1562().operation4105(value0);
    }

    public static void operation1549(ItemGuiElementRenderState value0_2) {
        operation1562().operation4108(value0_2);
    }

    public static void operation1550() {
        RecoveredType185.operation4077();
        DeluxeClient.logger().info(field3823);
    }

    public static void operation1551(String text0, float floatValue1_2, float floatValue2_2, float floatValue3_2, RecoveredType63 value4) {
        operation1554(operation1561(text0), floatValue1_2, floatValue2_2, floatValue3_2, value4);
    }

    public static void operation1552() {
        operation1562().operation4103();
    }

    private RecoveredType86() {
    }

    public static void operation1553(ItemStack itemStack0, float floatValue1_3, float floatValue2_3, float floatValue3_3) {
        operation1554(itemStack0, floatValue1_3, floatValue2_3, floatValue3_3, RecoveredType63.defaults());
    }

    public static void operation1554(ItemStack itemStack0_2, float floatValue1_4, float floatValue2_4, float floatValue3_4, RecoveredType63 value4_2) {
        RecoveredType247 value5 = new RecoveredType247(itemStack0_2, floatValue1_4, floatValue2_4, floatValue3_4, value4_2, 0);
        operation1562().operation4092(value5);
        operation1563(value5);
    }

    public static void operation1555() {
        operation1562().operation4082();
    }

    public static void operation1556() {
        operation1562().operation4115();
    }

    public static void operation1557(DrawContext drawContext0) {
        operation1562().operation4101(drawContext0);
    }

    public static int operation1558(ItemGuiElementRenderState value0_3) {
        return operation1562().operation4091(value0_3);
    }

    public static void operation1559(RenderPass value0_4) {
        operation1562().operation4112(value0_4);
    }

    public static void operation1560() {
        operation1562().operation4084();
    }

    private static ItemStack operation1561(String text0_2) {
        if (text0_2 != null && !text0_2.isBlank()) {
            Identifier value1 = text0_2.indexOf(58) >= 0 ? Identifier.tryParse(text0_2.trim()) : Identifier.ofVanilla(text0_2.trim());
            if (value1 == null) {
                return ItemStack.EMPTY;
            } else {
                Item value2 = (Item) Registries.ITEM.getOptionalValue(value1).orElse(null);
                return value2 == null ? ItemStack.EMPTY : value2.getDefaultStack();
            }
        } else {
            return ItemStack.EMPTY;
        }
    }

    private static RecoveredType185 operation1562() {
        return RecoveredType185.operation4106();
    }

    private static void operation1563(RecoveredType247 value0_5) {
        if (value0_5 != null && value0_5.visible()) {
            ItemStack itemStack1 = value0_5.stack();
            RecoveredType63 value2_2 = value0_5.options();
            if (value2_2.showDurability() && itemStack1.isItemBarVisible()) {
                operation1570(itemStack1, value0_5.field6758(), value0_5.field6759(), value0_5.size(), value2_2.alpha());
            }
            if (value2_2.showCount() && itemStack1.getCount() > 1) {
                operation1547(itemStack1.getCount(), value0_5.field6758(), value0_5.field6759(), value0_5.size(), value2_2.alpha());
            }
        }
    }

    public static void operation1565(String text0_3, float floatValue1_5, float floatValue2_5, float floatValue3_5) {
        operation1554(operation1561(text0_3), floatValue1_5, floatValue2_5, floatValue3_5, RecoveredType63.defaults());
    }

    private static void operation1566() {
        if (!field3821) {
            Identifier value0_6 = Identifier.of(TEXT_DELUXE, TEXT_RENDER_ITEM_CACHE);
            ResourceLoader.get(ResourceType.CLIENT_RESOURCES).registerReloader(value0_6, (SynchronousResourceReloader) value0x -> operation1568());
            field3821 = true;
        }
    }

    public static void operation1567() {
        operation1566();
        DeluxeClient.logger().info(field3822);
    }

    public static void operation1568() {
        operation1562().operation4102();
    }

    public static void operation1569(ItemStack itemStack0_3, float floatValue1_6, float floatValue2_6, float floatValue3_6, float floatValue4_2) {
        operation1554(itemStack0_3, floatValue1_6, floatValue2_6, floatValue3_6, RecoveredType63.defaults().alpha(floatValue4_2));
    }

    private static void operation1570(ItemStack itemStack0_4, float floatValue1_7, float floatValue2_7, float floatValue3_7, float floatValue4_3) {
        float floatValue5 = Math.max(field3824, floatValue3_7 * field3825);
        float floatValue6_2 = Math.max(field3826, floatValue3_7 * field3827);
        float floatValue7_2 = floatValue1_7 + (floatValue3_7 - floatValue5) * field3828;
        float floatValue8_2 = floatValue2_7 + floatValue3_7 - floatValue6_2 - Math.max(field3829, floatValue3_7 * field3830);
        float floatValue9_2 = Math.max(0.0F, Math.min(1.0F, itemStack0_4.getItemBarStep() / field3831));
        int intValue10_2 = itemStack0_4.getItemBarColor();
        RecoveredType94.operation3371(floatValue7_2, floatValue8_2, floatValue5, floatValue6_2, floatValue6_2 * field3832, RecoveredType323.operation2929(0, 0, 0, Math.round(field3833 * floatValue4_3)));
        RecoveredType94.operation3371(floatValue7_2, floatValue8_2, Math.max(1.0F, floatValue5 * floatValue9_2), floatValue6_2, floatValue6_2 * field3834, RecoveredType323.operation2929(intValue10_2 >>> 16 & 0xFF, intValue10_2 >>> 8 & 0xFF, intValue10_2 & 0xFF, Math.round(field3835 * floatValue4_3)));
    }
}
