package client.utils;

import client.mixins.ClientCommonNetworkHandlerAccessor;
import client.modules.render.Interface;
import java.io.BufferedInputStream;
import java.util.HashMap;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;

public class RecoveredType60 implements MinecraftAccess {

    private static final HashMap<String, Clip[]> field3266 = new HashMap<>();

    private static final float field3267 = 20.0F;

    private static final float field3268 = 100.0F;

    public static void operation1334(String text0) {
        if (DELUXE_CLIENT.world != null && DELUXE_CLIENT.player != null && !(DELUXE_CLIENT.currentScreen instanceof LevelLoadingScreen) && ((ClientCommonNetworkHandlerAccessor) DELUXE_CLIENT.player.networkHandler).connection().isOpen() && Interface.getInstance().field11101.isValueRestored1601() && !(Interface.getInstance().field11102.getValueRestored2128() <= 0.0F)) {
            if (!field3266.containsKey(text0)) {
                Clip[] value4 = new Clip[2];
                field3266.put(text0, value4);
                Thread value2 = new Thread(() -> {
                    for (int index2x = 0; index2x < value4.length; index2x++) {
                        try {
                            Clip value3x = AudioSystem.getClip();
                            value3x.open(AudioSystem.getAudioInputStream(new BufferedInputStream(RecoveredType60.class.getResourceAsStream("/assets/deluxe/sound/" + text0 + ".wav"))));
                            value4[index2x] = value3x;
                        } catch (Exception exception4x) {
                        }
                    }
                });
                value2.setDaemon(true);
                value2.start();
            } else {
                for (int index1 = 0; index1 < ((Clip[]) field3266.get(text0)).length; index1++) {
                    if (field3266.get(text0)[index1] != null && (!field3266.get(text0)[index1].isRunning() || index1 >= field3266.get(text0).length - 1)) {
                        try {
                            ((FloatControl) field3266.get(text0)[index1].getControl(Type.MASTER_GAIN)).setValue(Math.max(field3267 * (float) Math.log10(Interface.getInstance().field11102.getValueRestored2128() / field3268), ((FloatControl) field3266.get(text0)[index1].getControl(Type.MASTER_GAIN)).getMinimum()));
                            field3266.get(text0)[index1].stop();
                            field3266.get(text0)[index1].setFramePosition(0);
                            field3266.get(text0)[index1].start();
                        } catch (Exception exception3) {
                        }
                        return;
                    }
                }
            }
        }
    }
}
