package client.utils;

import java.nio.IntBuffer;
import java.util.Locale;
import net.minecraft.SharedConstants;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.windows.WindowsLibrary;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class WindowTitleManager {

    public static final String BRAND_NAME = "cracked by t.me/readysrs";

    public static final String TELEGRAM_URL = "https://t.me/readysrs";

    private static final String field9663 = BRAND_NAME;

    private static final int field9664 = 20;

    private static final int field9665 = 19;

    public static final String field9666 = getWindowTitle();

    private static WindowsLibrary field9667;

    private static long field9668;

    private static final String TEXT_OS_NAME = "os.name";

    private static final String TEXT_WIN = "win";

    private static final String TEXT_DWMAPI_DLL = "dwmapi.dll";

    private static final String TEXT_DWMSETWINDOWATTRIBUTE = "DwmSetWindowAttribute";

    public static String getMinecraftVersionName() {
        return SharedConstants.getGameVersion().name();
    }

    private WindowTitleManager() {
    }

    public static void applyDarkTitleBar(long longValue0) {
        if (isWindows() && longValue0 != 0L) {
            try {
                long longValue2 = GLFWNativeWin32.glfwGetWin32Window(longValue0);
                long longValue4 = getDwmSetWindowAttribute();
                if (longValue2 == 0L || longValue4 == 0L) {
                    return;
                }
                MemoryStack value6 = MemoryStack.stackPush();
                try {
                    IntBuffer buffer7 = value6.ints(1);
                    long longValue8 = MemoryUtil.memAddress(buffer7);
                    int intValue10 = JNI.callPPI(longValue2, 20, longValue8, 4, longValue4);
                    if (intValue10 != 0) {
                        JNI.callPPI(longValue2, 19, longValue8, 4, longValue4);
                    }
                } catch (Throwable exception12) {
                    if (value6 != null) {
                        try {
                            value6.close();
                        } catch (Throwable exception11) {
                            exception12.addSuppressed(exception11);
                        }
                    }
                    throw exception12;
                }
                if (value6 != null) {
                    value6.close();
                }
            } catch (Throwable exception13) {
            }
        }
    }

    public static String getBrandingTitle() {
        return BRAND_NAME + "  ·  " + getMinecraftVersionName();
    }

    public static String getWindowTitle() {
        // The existing Window mixin handles initialization and later updates.
        return WindowTitleManager.BRAND_NAME;
    }

    private static long getDwmSetWindowAttribute() {
        if (field9668 != 0L) {
            return field9668;
        } else {
            if (field9667 == null) {
                field9667 = new WindowsLibrary(TEXT_DWMAPI_DLL);
            }
            field9668 = field9667.getFunctionAddress(TEXT_DWMSETWINDOWATTRIBUTE);
            return field9668;
        }
    }

    private static boolean isWindows() {
        return System.getProperty(TEXT_OS_NAME, "").toLowerCase(Locale.ROOT).contains(TEXT_WIN);
    }
}
