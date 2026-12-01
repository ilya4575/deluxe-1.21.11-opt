package client.render;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class FrameLibrary {

    private long field9669;

    private long field9670;

    private static final long field9671 = 1000000000L;

    private static final long field9672 = 2L;

    public boolean operation3224() {
        if (this.field9669 == 0L) {
            if (MinecraftClient.getInstance() != null && MinecraftClient.getInstance().getWindow() != null) {
                this.field9669 = field9671 / Math.max(this.operation3225(), 30);
                this.field9670 = System.nanoTime();
                return true;
            } else {
                return true;
            }
        } else {
            long longValue1 = System.nanoTime();
            if (longValue1 - this.field9670 < this.field9669) {
                return false;
            } else {
                this.field9670 = longValue1 - this.field9670 > this.field9669 * field9672 ? longValue1 : this.field9670 + this.field9669;
                return true;
            }
        }
    }

    private int operation3225() {
        try {
            if (GLFW.glfwGetPrimaryMonitor() != 0L && GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor()) != null) {
                return GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor()).refreshRate();
            }
        } catch (Exception exception2) {
        }
        return 60;
    }
}
