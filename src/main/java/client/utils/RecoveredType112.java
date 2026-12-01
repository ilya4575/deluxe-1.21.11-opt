package client.utils;

import client.managers.ModuleManager;
import client.modules.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class RecoveredType112 {

    private static final String[] field4192 = new String[] { RecoveredType112.field4236, RecoveredType112.field4237, RecoveredType112.field4238, RecoveredType112.field4239, RecoveredType112.field4240 };

    private static final RecoveredType112.NestedType501 field4193 = new RecoveredType112.NestedType501(null, RecoveredType112.TEXT_EXAMPLE_MODULE);

    private static final Map<Module, RecoveredType112.NestedType501> field4194 = new IdentityHashMap<>();

    private static final List<RecoveredType112.NestedType501> field4195 = new ArrayList<>();

    private static final RecoveredType53 field4196 = new RecoveredType53();

    private static final RecoveredType53 field4197 = new RecoveredType53();

    private static final RecoveredType53 field4198 = new RecoveredType53();

    private static final RecoveredType53 field4199 = new RecoveredType53();

    private static float field4200;

    private static float field4201;

    private static final String TEXT_HOTKEYS = "Hotkeys";

    private static final float field4202 = 13.0F;

    private static final float field4203 = 10.0F;

    private static final float field4204 = 14.0F;

    private static final double field4205 = 0.4;

    private static final double field4206 = 0.6;

    private static final double field4207 = 0.6;

    private static final double field4208 = 0.6;

    private static final float field4209 = 0.001F;

    private static final String TEXT_KEYBINDS = "keybinds";

    private static final String TEXT_KEYBINDS_2 = "keybinds";

    private static final String TEXT_HOTKEYS_2 = "Hotkeys";

    private static final float field4210 = 15.0F;

    private static final float field4211 = 13.0F;

    private static final float field4212 = -1.0F;

    private static final double field4213 = 0.001;

    private static final double field4214 = 0.001;

    private static final double field4215 = 0.6;

    private static final double field4216 = 0.4;

    private static final float field4217 = 6.0F;

    private static final float field4218 = 6.0F;

    private static final float field4219 = 0.001F;

    private static final float field4220 = 10.0F;

    private static final float field4221 = 11.0F;

    private static final float field4222 = 10.0F;

    private static final float field4223 = 0.25F;

    private static final float field4224 = 5.5F;

    private static final float field4225 = 3.0F;

    private static final float field4226 = 10.0F;

    private static final float field4227 = 5.5F;

    private static final float field4228 = 5.0F;

    private static final float field4229 = 10.0F;

    private static final float field4230 = 10.0F;

    private static final float field4231 = 6.0F;

    private static final float field4232 = 11.0F;

    private static final float field4233 = 4.0F;

    private static final float field4234 = 6.0F;

    private static final double field4235 = 0.001;

    private static final String field4236 = "A";

    private static final String field4237 = "B";

    private static final String field4238 = "C";

    private static final String field4239 = "D";

    private static final String field4240 = "E";

    private static final String TEXT_EXAMPLE_MODULE = "Example Module";

    public static float operation1707(float floatValue0, float floatValue1) {
        operation1710();
        float floatValue2_2 = RecoveredType243.operation2430(TEXT_HOTKEYS);
        float floatValue3 = 0.0F;
        float floatValue4 = 0.0F;
        float floatValue5 = field4202;
        for (RecoveredType112.NestedType501 value7 : field4195) {
            floatValue3 = Math.max(floatValue3, RecoveredType243.operation2432(field4203, operation1712(value7)));
            floatValue4 = Math.max(floatValue4, RecoveredType243.operation2441(operation1709(value7)));
            floatValue5 += field4204 * value7.field9478.operation1174();
        }
        float floatValue16 = floatValue3 + (floatValue3 > 0.0F && floatValue4 > 0.0F ? 2.0F : 0.0F) + floatValue4;
        float floatValue17 = Math.max(floatValue2_2, Math.max(floatValue16, 1.0F));
        boolean flag8 = !field4195.isEmpty() || RecoveredType44.operation1132();
        field4196.operation1171();
        field4196.operation1173(flag8 ? 1.0 : 0.0, field4205, RecoveredType189.field12307);
        field4197.operation1171();
        if (!field4195.isEmpty()) {
            field4197.operation1173(Math.max(floatValue17, 1.0F), field4206, RecoveredType189.field12307);
        }
        field4198.operation1171();
        if (!field4195.isEmpty()) {
            field4198.operation1173(Math.max(floatValue17, 1.0F), field4207, RecoveredType189.field12307);
        }
        field4199.operation1171();
        if (!field4195.isEmpty()) {
            field4199.operation1173(Math.max(floatValue3, 0.0F), field4208, RecoveredType189.field12307);
        }
        field4200 = field4197.operation1174();
        field4201 = Math.max(floatValue5, 1.0F);
        float floatValue9 = field4196.operation1174();
        if (floatValue9 <= field4209) {
            return 0.0F;
        } else {
            float[] floatValue10 = RecoveredType57.operation1303(TEXT_KEYBINDS, floatValue0, floatValue1 - field4201);
            float floatValue11 = floatValue10[0];
            float floatValue12 = floatValue10[1];
            RecoveredType57.operation1281(TEXT_KEYBINDS_2, floatValue11, floatValue12, field4200, field4201);
            RecoveredType44.operation1128(floatValue11 + field4200 / 2.0F, floatValue12 + field4201 / 2.0F, floatValue9);
            RecoveredType243.operation2438(floatValue11, floatValue12, Math.max(field4198.operation1174(), 1.0F), floatValue9, RecoveredType286.KEYBINDS, TEXT_HOTKEYS_2);
            float floatValue13 = floatValue12 + field4210;
            for (RecoveredType112.NestedType501 value15 : field4195) {
                operation1708(floatValue11, floatValue13, floatValue9, value15);
                floatValue13 += field4211 * value15.field9478.operation1174();
            }
            RecoveredType44.operation1134();
            return field4201 * floatValue9;
        }
    }

    static {
        field4197.operation1166(1.0);
    }

    private static void operation1708(float floatValue0_2, float floatValue1_2, float floatValue2, RecoveredType112.NestedType501 value3) {
        float floatValue4_2 = value3.field9478.operation1174() * floatValue2;
        if (!(floatValue4_2 <= field4219)) {
            float floatValue5_2 = RecoveredType243.operation2439(floatValue4_2);
            float floatValue6 = operation1712(value3);
            float floatValue7 = RecoveredType243.operation2432(field4220, floatValue6);
            float floatValue8 = RecoveredType243.operation2441(operation1709(value3));
            float floatValue9_2 = floatValue0_2 - floatValue5_2;
            float floatValue10_2 = floatValue0_2 + field4199.operation1174() + 2.0F - floatValue5_2;
            float floatValue11_2 = RecoveredType243.operation2440(floatValue1_2);
            RecoveredType243.operation2436(floatValue9_2, floatValue1_2, floatValue7, field4221, floatValue4_2);
            float floatValue12_2 = floatValue9_2 + 2.0F + field4222 + 1.0F;
            float floatValue13_2 = floatValue12_2 + field4223;
            RecoveredType243.operation2435(floatValue12_2, floatValue1_2 + field4224, floatValue4_2, field4225);
            float floatValue14 = floatValue9_2 + (floatValue13_2 - floatValue9_2 - field4226) / 2.0F;
            RecoveredType297.TOGGLE.operation4926(floatValue14, floatValue1_2 + field4227 - field4228, field4229, field4230, RecoveredType293.operation4922(RecoveredType7.field403, floatValue4_2), value3.field4244.operation1174());
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field4243, floatValue13_2 + (floatValue9_2 + floatValue7 - floatValue13_2 - floatValue6) / 2.0F, floatValue11_2, field4231, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4_2));
            RecoveredType243.operation2436(floatValue10_2, floatValue1_2, floatValue8, field4232, floatValue4_2);
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value3.field4242, floatValue10_2 + field4233, floatValue11_2, field4234, RecoveredType293.operation4922(RecoveredType243.operation2427(1.0F), floatValue4_2));
        }
    }

    private static float operation1709(RecoveredType112.NestedType501 value0) {
        if (value0.field4249 < 0.0F) {
            value0.field4249 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0.field4242, field4218);
        }
        return value0.field4249;
    }

    private static void operation1710() {
        field4195.clear();
        for (Module module1_2 : ModuleManager.getModules()) {
            boolean flag2 = module1_2.hasKeybind() && module1_2.isEnabled();
            RecoveredType112.NestedType501 value3_2 = field4194.get(module1_2);
            if (value3_2 == null) {
                if (!flag2) {
                    continue;
                }
                value3_2 = new RecoveredType112.NestedType501(module1_2, module1_2.name);
                field4194.put(module1_2, value3_2);
            }
            if (module1_2.hasKeybind() && module1_2.getKeyCode() != value3_2.field4246) {
                value3_2.field4246 = module1_2.getKeyCode();
                value3_2.field4243 = module1_2.getKeybindName();
                value3_2.field4247 = field4212;
            }
            value3_2.field9479 = flag2;
            if (flag2 || value3_2.field9478.operation1174() > field4213) {
                field4195.add(value3_2);
            }
        }
        field4194.entrySet().removeIf(value0_2 -> !value0_2.getValue().field9479 && value0_2.getValue().field9478.operation1174() <= field4235 && value0_2.getValue().field9478.operation1175());
        field4193.field9479 = field4195.isEmpty() && RecoveredType44.operation1132();
        if (field4193.field9479) {
            field4193.field4243 = field4192[RecoveredType44.getField2082() % field4192.length];
        }
        if (field4193.field9479 || field4193.field9478.operation1174() > field4214) {
            field4195.add(field4193);
        }
        field4195.sort(Comparator.<RecoveredType112.NestedType501>comparingDouble(value0_3 -> operation1709(value0_3)).reversed());
        for (RecoveredType112.NestedType501 value5 : field4195) {
            value5.field9478.operation1171();
            value5.field9478.operation1173(value5.field9479 ? 1.0 : 0.0, field4215, RecoveredType189.field12307);
            boolean flag6 = value5.field4241 == null || value5.field4241.isEnabled();
            value5.field4244.operation1171();
            if (value5.field4245) {
                value5.field4244.operation1173(flag6 ? 1.0 : 0.0, field4216, RecoveredType189.field12307);
            } else {
                value5.field4245 = true;
                value5.field4244.operation1166(flag6 ? 1.0 : 0.0);
            }
        }
    }

    private static float operation1712(RecoveredType112.NestedType501 value0_4) {
        if (value0_4.field4247 < 0.0F || value0_4.field4248 != value0_4.field4243) {
            value0_4.field4248 = value0_4.field4243;
            value0_4.field4247 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value0_4.field4243, field4217);
        }
        return value0_4.field4247;
    }

    private RecoveredType112() {
    }

    private static final class NestedType501 extends RecoveredType347 {

        final Module field4241;

        final String field4242;

        String field4243 = "";

        final RecoveredType53 field4244 = new RecoveredType53();

        boolean field4245;

        int field4246 = -2;

        float field4247;

        String field4248;

        float field4249;

        private static final float field4250 = -1.0F;

        private static final float field4251 = -1.0F;

        NestedType501(Module module1, String text2) {
            this.field4247 = field4250;
            this.field4249 = field4251;
            this.field4241 = module1;
            this.field4242 = text2;
        }
    }
}
