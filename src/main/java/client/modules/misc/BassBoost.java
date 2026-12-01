package client.modules.misc;

import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.AL11;
import org.lwjgl.openal.EXTEfx;

@ModuleInfo(name = "BassBoost", description = "Усиление низких частот всех игровых звуков через эквалайзер OpenAL.", category = Category.MISC)
public final class BassBoost extends Module {

    private static BassBoost field3603;

    public NumberSetting field3604;

    private volatile int field3605 = -1;

    private int field3606 = -1;

    private volatile boolean field3607;

    private volatile int field3608;

    private static final String field3609 = "Басы";

    private static final String field3610 = "Насколько сильнее качают низкие частоты.";

    private static final float field3611 = 18.0F;

    private static final float field3612 = 8.0F;

    private static final String field3613 = " дБ";

    private static final int field3614 = 131078;

    private static final int field3615 = 32769;

    private static final float field3616 = 0.126F;

    private static final float field3617 = 0.126F;

    private static final float field3618 = 0.126F;

    private static final float field3619 = 0.126F;

    private static final float field3620 = 7.943F;

    private static final double field3621 = 10.0;

    private static final double field3622 = 20.0;

    @Override
    protected void onEnable() {
        this.field3608 = 0;
    }

    public static BassBoost getInstance() {
        if (field3603 == null) {
            field3603 = new BassBoost();
        }
        return field3603;
    }

    @Override
    protected void onDisable() {
        if (this.field3605 != -1) {
            EXTEfx.alAuxiliaryEffectSloti(this.field3605, 1, 0);
        }
    }

    private BassBoost() {
        this.field3604 = this.addSetting(new NumberSetting(field3609, field3610).operation2122(1.0F, field3611).operation2121(1.0F).operation2114(field3612).operation2118(field3613));
    }

    private void operation1473() {
        if (this.field3604.operation2119() != this.field3608) {
            this.field3608 = this.field3604.operation2119();
            EXTEfx.alEffectf(this.field3606, 1, Math.max(field3619, Math.min(field3620, (float) Math.pow(field3621, this.field3608 / field3622) - 1.0F)));
            EXTEfx.alAuxiliaryEffectSloti(this.field3605, 1, this.field3606);
        }
    }

    public static void operation1474() {
        if (field3603 != null) {
            field3603.field3605 = -1;
            field3603.field3606 = -1;
            field3603.field3607 = false;
            field3603.field3608 = 0;
        }
    }

    private void operation1475() {
        try {
            AL10.alGetError();
            this.field3606 = EXTEfx.alGenEffects();
            int intValue1 = EXTEfx.alGenAuxiliaryEffectSlots();
            EXTEfx.alEffecti(this.field3606, field3615, 12);
            EXTEfx.alEffectf(this.field3606, 3, field3616);
            EXTEfx.alEffectf(this.field3606, 6, field3617);
            EXTEfx.alEffectf(this.field3606, 9, field3618);
            if (AL10.alGetError() != 0) {
                this.field3607 = true;
                return;
            }
            this.field3605 = intValue1;
        } catch (Throwable exception2) {
            this.field3607 = true;
        }
    }

    public static void operation1476(int intValue0) {
        if (field3603 != null && field3603.isEnabled() && !field3603.field3607) {
            if (field3603.field3605 == -1) {
                field3603.operation1475();
            }
            if (field3603.field3605 != -1) {
                field3603.operation1473();
                AL11.alSource3i(intValue0, field3614, field3603.field3605, 0, 0);
            }
        }
    }
}
