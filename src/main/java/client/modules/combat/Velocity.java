package client.modules.combat;

import client.events.EventHandler;
import client.events.RecoveredType145;
import client.events.RecoveredType162;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.utils.EventListener;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.sound.SoundEvents;

@ModuleInfo(name = "Velocity", description = "Убирает откидывание от ударов и взрывов.", category = Category.COMBAT)
public final class Velocity extends Module {

    private static Velocity field4686;

    public RecoveredType197 field4687;

    public RecoveredType311 field4688;

    public BooleanSetting field4689;

    public RecoveredType2 field4690;

    private boolean field4691;

    private int field4692;

    private final EventListener<RecoveredType145> field4693 = value1 -> {
        if (DELUXE_CLIENT.player != null && value1.operation1880()) {
            if (value1.getField4685() instanceof ExplosionS2CPacket packet4) {
                boolean flag6 = packet4.explosionSound().value() == SoundEvents.ENTITY_WIND_CHARGE_WIND_BURST.value();
                if (flag6 ? this.field4687.operation3993(field4712) : this.field4687.operation3993(field4713)) {
                    value1.operation3820();
                }
            } else if (this.field4687.operation3993(field4714)) {
                if (value1.getField4685() instanceof EntityVelocityUpdateS2CPacket entity2 && entity2.getEntityId() == DELUXE_CLIENT.player.getId()) {
                    if (this.field4688.operation5067(field4715)) {
                        value1.operation3820();
                    } else {
                        this.field4691 = entity2.getVelocity().x == 0.0 && entity2.getVelocity().z == 0.0 && entity2.getVelocity().y < 0.0;
                    }
                }
            }
        }
    };

    @EventHandler(100)
    private final EventListener<RecoveredType162> field4694 = value1_2 -> {
        if (DELUXE_CLIENT.player != null && this.field4687.operation3993(field4711) && this.field4688.operation5067(TEXT_JUMPRESET_2) && AttackAura.getInstance().isEnabled()) {
            if (!DELUXE_CLIENT.player.isTouchingWater() && !DELUXE_CLIENT.player.isSubmergedInWater() && !DELUXE_CLIENT.player.isInLava()) {
                if (DELUXE_CLIENT.player.hurtTime != 9 || !DELUXE_CLIENT.player.isOnGround() || !DELUXE_CLIENT.player.isSprinting() || this.field4691 || this.field4689.isValueRestored1601() && this.field4692 < (int) this.field4690.getValueRestored2128()) {
                    this.field4692++;
                } else {
                    value1_2.setField4979(true);
                    this.field4692 = 0;
                }
            }
        }
    };

    private static final String field4695 = "Отменять";

    private static final String field4696 = "От чего убирать откидывание.";

    private static final String field4697 = "Удары";

    private static final String field4698 = "Взрывы";

    private static final String field4699 = "Заряд ветра";

    private static final String field4700 = "Удары";

    private static final String field4701 = "Тип";

    private static final String field4702 = "Как гасить откидывание от ударов.";

    private static final String field4703 = "Обычный";

    private static final String field4704 = "Обычный";

    private static final String TEXT_JUMPRESET = "JumpReset";

    private static final String field4705 = "Прыгать с задержкой тиков";

    private static final String field4706 = "Прыгать только после паузы между джамп-ресетами.";

    private static final String field4707 = "Тиков между прыжками";

    private static final String field4708 = "Сколько тиков ждать между джамп-ресетами.";

    private static final double field4709 = 2.0;

    private static final double field4710 = 20.0;

    private static final String field4711 = "Удары";

    private static final String TEXT_JUMPRESET_2 = "JumpReset";

    private static final String field4712 = "Заряд ветра";

    private static final String field4713 = "Взрывы";

    private static final String field4714 = "Удары";

    private static final String field4715 = "Обычный";

    private static final String field4716 = "Удары";

    private static final String TEXT_JUMPRESET_3 = "JumpReset";

    private static final String field4717 = "Удары";

    private static final String TEXT_JUMPRESET_4 = "JumpReset";

    private static final String field4718 = "Удары";

    private Velocity() {
        this.field4687 = this.addSetting(new RecoveredType197(field4695, field4696, new String[] { field4697, field4698, field4699 }, field4700));
        this.field4688 = this.addSetting(new RecoveredType311(field4701, field4702, field4703, field4704, TEXT_JUMPRESET));
        this.field4688.operation3277(() -> this.field4687.operation3993(field4718));
        this.field4689 = this.addSetting(new BooleanSetting(field4705, field4706, true));
        this.field4690 = this.addSetting(new RecoveredType2(field4707, field4708, field4709, 0.0, field4710, 1.0));
        this.field4689.operation3277(() -> this.field4687.operation3993(field4717) && this.field4688.operation5067(TEXT_JUMPRESET_4));
        this.field4690.operation3277(() -> this.field4687.operation3993(field4716) && this.field4688.operation5067(TEXT_JUMPRESET_3) && this.field4689.isValueRestored1601());
    }

    @Override
    protected void onDisable() {
        this.field4691 = false;
        this.field4692 = 0;
    }

    public static Velocity getInstance() {
        if (field4686 == null) {
            field4686 = new Velocity();
        }
        return field4686;
    }
}
