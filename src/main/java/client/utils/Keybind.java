package client.utils;

import java.util.HashSet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class Keybind {

    public static final Keybind field11927 = new Keybind(Keybind.NestedType537.NONE, -1);

    private final Keybind.NestedType537 field11928;

    private final int field11929;

    private static final HashSet<Integer> field11930 = new HashSet<>();

    private static final int field11931 = 131073;

    private static final String TEXT_NONE = "NONE";

    private static final String TEXT_SHIFT = "SHIFT";

    private static final String TEXT_CTRL = "CTRL";

    private static final String TEXT_ALT = "ALT";

    private static final String TEXT_SPACE = "SPACE";

    private static final String TEXT_TAB = "TAB";

    private static final String TEXT_CAPSLOCK = "CAPSLOCK";

    private static final String TEXT_ENTER = "ENTER";

    private static final String TEXT_ESC = "ESC";

    private static final String TEXT_BACKSPACE = "BACKSPACE";

    private static final String TEXT_INSERT = "INSERT";

    private static final String TEXT_DELETE = "DELETE";

    private static final String TEXT_HOME = "HOME";

    private static final String TEXT_END = "END";

    private static final String TEXT_PGUP = "PGUP";

    private static final String TEXT_PGDN = "PGDN";

    private static final String TEXT_LEFT = "LEFT";

    private static final String TEXT_RIGHT = "RIGHT";

    private static final String field11932 = "UP";

    private static final String TEXT_DOWN = "DOWN";

    private static final String TEXT_SCROLLLOCK = "SCROLLLOCK";

    private static final String TEXT_NUMLOCK = "NUMLOCK";

    private static final String TEXT_PRTSC = "PRTSC";

    private static final String TEXT_PAUSE = "PAUSE";

    private static final String TEXT_NUM_ = "NUM.";

    private static final String field11933 = "NUM/";

    private static final String field11934 = "NUM*";

    private static final String TEXT_NUM__2 = "NUM-";

    private static final String field11935 = "NUM+";

    private static final String TEXT_NUMENTER = "NUMENTER";

    private static final String field11936 = "NUM=";

    private static final String TEXT_WIN = "WIN";

    private static final String TEXT_MENU = "MENU";

    public int getField11929() {
        return this.field11929;
    }

    public static Keybind operation4001(int intValue0) {
        return intValue0 == -1 ? field11927 : new Keybind(Keybind.NestedType537.KEYBOARD, intValue0);
    }

    private Keybind(Keybind.NestedType537 value1, int intValue2) {
        this.field11928 = value1;
        this.field11929 = intValue2;
    }

    public boolean operation4002(long longValue1, boolean flag3) {
        if (!this.operation4007()) {
            return false;
        } else if (!flag3 && MinecraftClient.getInstance().currentScreen != null) {
            return false;
        } else if (GLFW.glfwGetWindowAttrib(longValue1, field11931) == 0) {
            field11930.clear();
            return false;
        } else if (this.field11928 == Keybind.NestedType537.MOUSE) {
            return GLFW.glfwGetMouseButton(longValue1, this.field11929) == 1;
        } else {
            return operation4005(this.field11929) && !field11930.isEmpty() ? false : GLFW.glfwGetKey(longValue1, this.field11929) == 1;
        }
    }

    public static Keybind operation4003(int intValue0_2) {
        return new Keybind(Keybind.NestedType537.MOUSE, intValue0_2);
    }

    public static void operation4004(KeyInput value0, boolean flag1) {
        if (!operation4005(value0.key())) {
            if (!flag1) {
                field11930.remove(value0.key());
            } else {
                for (KeyBinding value5 : MinecraftClient.getInstance().options.allKeys) {
                    if (!value5.isUnbound() && value5.matchesKey(value0)) {
                        return;
                    }
                }
                field11930.add(value0.key());
            }
        }
    }

    private static boolean operation4005(int intValue0_3) {
        return intValue0_3 == 342 || intValue0_3 == 346 || intValue0_3 == 341 || intValue0_3 == 345 || intValue0_3 == 340 || intValue0_3 == 344 || intValue0_3 == 343 || intValue0_3 == 347;
    }

    public Keybind.NestedType537 getField11928() {
        return this.field11928;
    }

    public boolean operation4007() {
        return this.field11928 != Keybind.NestedType537.NONE && this.field11929 != -1;
    }

    public String operation4008() {
        if (!this.operation4007()) {
            return TEXT_NONE;
        } else if (this.field11928 == Keybind.NestedType537.MOUSE) {
            return "M" + (this.field11929 + 1);
        } else if (this.field11929 > 32 && this.field11929 <= 96) {
            return String.valueOf((char) this.field11929);
        } else if (this.field11929 >= 290 && this.field11929 <= 314) {
            return "F" + (this.field11929 - 290 + 1);
        } else if (this.field11929 >= 320 && this.field11929 <= 329) {
            return "NUM" + (this.field11929 - 320);
        } else {
            return switch(this.field11929) {
                case 32 ->
                    TEXT_SPACE;
                case 256 ->
                    TEXT_ESC;
                case 257 ->
                    TEXT_ENTER;
                case 258 ->
                    TEXT_TAB;
                case 259 ->
                    TEXT_BACKSPACE;
                case 260 ->
                    TEXT_INSERT;
                case 261 ->
                    TEXT_DELETE;
                case 262 ->
                    TEXT_RIGHT;
                case 263 ->
                    TEXT_LEFT;
                case 264 ->
                    TEXT_DOWN;
                case 265 ->
                    field11932;
                case 266 ->
                    TEXT_PGUP;
                case 267 ->
                    TEXT_PGDN;
                case 268 ->
                    TEXT_HOME;
                case 269 ->
                    TEXT_END;
                case 280 ->
                    TEXT_CAPSLOCK;
                case 281 ->
                    TEXT_SCROLLLOCK;
                case 282 ->
                    TEXT_NUMLOCK;
                case 283 ->
                    TEXT_PRTSC;
                case 284 ->
                    TEXT_PAUSE;
                case 330 ->
                    TEXT_NUM_;
                case 331 ->
                    field11933;
                case 332 ->
                    field11934;
                case 333 ->
                    TEXT_NUM__2;
                case 334 ->
                    field11935;
                case 335 ->
                    TEXT_NUMENTER;
                case 336 ->
                    field11936;
                case 340, 344 ->
                    TEXT_SHIFT;
                case 341, 345 ->
                    TEXT_CTRL;
                case 342, 346 ->
                    TEXT_ALT;
                case 343, 347 ->
                    TEXT_WIN;
                case 348 ->
                    TEXT_MENU;
                default ->
                    "KEY" + this.field11929;
            };
        }
    }

    public boolean operation4009(long longValue1_2) {
        return this.operation4002(longValue1_2, false);
    }

    public static enum NestedType537 {

        NONE, KEYBOARD, MOUSE
    }
}
