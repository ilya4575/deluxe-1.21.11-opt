package client.utils;

import client.modules.render.Interface;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;

public class RecoveredType16 extends Screen {

    private final long field547 = System.currentTimeMillis();

    private long field548;

    private long field549;

    private final RecoveredType220 field550;

    private float field551;

    private float field552;

    private float field553;

    private float field554;

    private static final String TEXT_DELUXE = "cracked by t.me/readysrs";

    private static final long field555 = 160L;

    private static final float field556 = 960.0F;

    private static final float field557 = 540.0F;

    private static final float field558 = 540.0F;

    private static final long field559 = 2700L;

    private static final long field560 = 450L;

    private static final String field561 = "assets/deluxe/textures/gui/mainmenu/background/loading.png";

    private static final float field562 = 0.001F;

    private static final String field563 = "assets/deluxe/textures/gui/mainmenu/background/welcome.png";

    private static final float field564 = 0.999F;

    private static final float field565 = 0.001F;

    private static final long field566 = 320L;

    private static final float field567 = 26.0F;

    private static final long field568 = 340L;

    private static final float field569 = 51.5F;

    private static final long field570 = 420L;

    private static final String field571 = "assets/deluxe/textures/gui/mainmenu/icons/logo.png";

    private static final float field572 = 14.0F;

    private static final float field573 = 40.0F;

    private static final float field574 = 13.5F;

    private static final float field575 = 10.5F;

    private static final long field576 = 90L;

    private static final long field577 = 460L;

    private static final float field578 = 18.0F;

    private static final String field579 = "Добро пожаловать в";

    private static final float field580 = 209.0F;

    private static final float field581 = 20.0F;

    private static final String field582 = "assets/deluxe/textures/gui/mainmenu/icons/deluxe_serif.png";

    private static final float field583 = 236.0F;

    private static final float field584 = 68.04957F;

    private static final float field585 = 15.4F;

    private static final long field586 = 170L;

    private static final long field587 = 460L;

    private static final float field588 = 268.5F;

    private static final String field589 = "Всё готово для комфортной игры. Настройте клиент под себя, используйте любимые функции и откройте больше возможностей вместе с cracked by t.me/readysrs.";

    private static final float field590 = 7.5F;

    private static final float field591 = 246.0F;

    private static final float field592 = 18.0F;

    private static final float field593 = 7.5F;

    private static final float field594 = 9.0F;

    private static final long field595 = 250L;

    private static final long field596 = 460L;

    private static final float field597 = 18.0F;

    private static final float field598 = 311.0F;

    private static final float field599 = 231.0F;

    private static final float field600 = 19.5F;

    private static final float field601 = 6.0F;

    private static final float field602 = 0.65F;

    private static final float field603 = 6.0F;

    private static final float field604 = 0.5F;

    private static final String field605 = "assets/deluxe/textures/gui/mainmenu/icons/arrow.png";

    private static final float field606 = 9.5F;

    private static final float field607 = 1.5F;

    private static final float field608 = 6.0F;

    private static final float field609 = 6.0F;

    private static final String field610 = "Перейти в главное меню";

    private static final float field611 = 19.5F;

    private static final float field612 = 3.5F;

    private static final float field613 = 7.0F;

    private static final long field614 = 330L;

    private static final long field615 = 460L;

    private static final float field616 = 51.0F;

    private static final float field617 = 10.0F;

    private static final String TEXT_PLAYER = "Player";

    private static final float field618 = 15.0F;

    private static final float field619 = 15.0F;

    private static final float field620 = 5.0F;

    private static final float field621 = 0.125F;

    private static final float field622 = 0.125F;

    private static final float field623 = 0.25F;

    private static final float field624 = 0.25F;

    private static final float field625 = 15.0F;

    private static final float field626 = 15.0F;

    private static final float field627 = 5.0F;

    private static final float field628 = 0.625F;

    private static final float field629 = 0.125F;

    private static final float field630 = 0.75F;

    private static final float field631 = 0.25F;

    private static final String field632 = "assets/deluxe/textures/gui/mainmenu/icons/person.png";

    private static final float field633 = 22.2F;

    private static final float field634 = 3.2F;

    private static final float field635 = 3.4F;

    private static final float field636 = 4.5F;

    private static final String field637 = "Активная сессия";

    private static final float field638 = 26.5F;

    private static final float field639 = 0.5F;

    private static final float field640 = 5.0F;

    private static final float field641 = 20.0F;

    private static final float field642 = 7.5F;

    private static final float field643 = 6.5F;

    private static final long field644 = 400L;

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public RecoveredType16() {
        super(Text.literal(TEXT_DELUXE));
        this.field550 = new RecoveredType220(field555);
    }

    public boolean mouseClicked(Click value1, boolean flag2) {
        if (value1.button() == 0) {
            long timestamp3 = System.currentTimeMillis();
            if (this.field548 == 0L) {
                if (timestamp3 - this.field547 > field644) {
                    this.field548 = timestamp3;
                }
                return true;
            }
            float floatValue5_2 = spaceFactor();
            if (this.field549 == 0L && RecoveredType293.operation4920((float) value1.x() * floatValue5_2, (float) value1.y() * floatValue5_2, this.field551, this.field552, this.field553, this.field554)) {
                this.field549 = timestamp3;
                return true;
            }
        }
        return super.mouseClicked(value1, flag2);
    }

    private void drawWelcomePhase(float floatValue1, float floatValue2, float floatValue3, float floatValue4_2, float floatValue5, float floatValue6) {
        long longValue7 = this.field548;
        float floatValue9 = field569 * floatValue2 - floatValue6;
        float floatValue10 = RecoveredType293.operation4914(RecoveredType293.operation4919(longValue7, 0L, field570));
        RecoveredType94.operation3339(floatValue10);
        RecoveredType94.operation3324(field571, floatValue9 - (1.0F - floatValue10) * field572 * floatValue2, field573 * floatValue2, field574 * floatValue2, field575 * floatValue2, 0.0F, RecoveredType293.field16524);
        RecoveredType94.operation3415();
        float floatValue11 = RecoveredType293.operation4914(RecoveredType293.operation4919(longValue7, field576, field577));
        RecoveredType94.operation3339(floatValue11);
        float floatValue12 = floatValue9 - (1.0F - floatValue11) * field578 * floatValue2;
        RecoveredType267.operation4839(RecoveredType95.SEMI, field579, floatValue12, floatValue3 + field580 * floatValue2, field581 * floatValue2, RecoveredType293.field16518);
        RecoveredType94.operation3324(field582, floatValue12, floatValue3 + field583 * floatValue2, field584 * floatValue2, field585 * floatValue2, 0.0F, RecoveredType293.field16524);
        RecoveredType94.operation3415();
        float floatValue13 = RecoveredType293.operation4914(RecoveredType293.operation4919(longValue7, field586, field587));
        RecoveredType94.operation3339(floatValue13);
        float floatValue14 = floatValue3 + field588 * floatValue2;
        for (String text16 : RecoveredType293.operation4916(RecoveredType95.SEMI, field589, field590 * floatValue2, field591 * floatValue2)) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, text16, floatValue9 - (1.0F - floatValue13) * field592 * floatValue2, floatValue14, field593 * floatValue2, RecoveredType293.field16546);
            floatValue14 += field594 * floatValue2;
        }
        RecoveredType94.operation3415();
        float floatValue18 = RecoveredType293.operation4914(RecoveredType293.operation4919(longValue7, field595, field596));
        RecoveredType94.operation3339(floatValue18);
        this.field551 = floatValue9 - (1.0F - floatValue18) * field597 * floatValue2;
        this.field552 = floatValue3 + field598 * floatValue2;
        this.field553 = field599 * floatValue2;
        this.field554 = field600 * floatValue2;
        this.field550.operation4384(this.field549 == 0L && RecoveredType293.operation4920(floatValue4_2, floatValue5, this.field551, this.field552, this.field553, this.field554) ? 1.0 : 0.0);
        float floatValue19 = (float) this.field550.operation4387();
        RecoveredType94.operation3371(this.field551, this.field552, this.field553, this.field554, field601 * floatValue2, RecoveredType293.operation4911(RecoveredType293.field16524, RecoveredType293.field16525, floatValue19 * field602));
        RecoveredType94.operation3397(this.field551, this.field552, this.field553, this.field554, field603 * floatValue2, field604, RecoveredType293.field16551);
        RecoveredType293.operation4924(field605, this.field551 + field606 * floatValue2 + floatValue19 * field607 * floatValue2, this.field552 + this.field554 / 2.0F, field608 * floatValue2, field609 * floatValue2, RecoveredType293.field16527);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field610, this.field551 + field611 * floatValue2, this.field552 + this.field554 / 2.0F - field612 * floatValue2, field613 * floatValue2, RecoveredType293.field16527);
        RecoveredType94.operation3415();
        float floatValue17 = RecoveredType293.operation4914(RecoveredType293.operation4919(longValue7, field614, field615));
        RecoveredType94.operation3339(floatValue17);
        this.drawSessionChip(floatValue9, floatValue1 - field616 * floatValue2 + (1.0F - floatValue17) * field617 * floatValue2, floatValue2);
        RecoveredType94.operation3415();
    }

    private void drawSessionChip(float floatValue1_2, float floatValue2_2, float floatValue3_2) {
        MinecraftClient client4 = this.client != null ? this.client : MinecraftClient.getInstance();
        String text5 = client4 != null && client4.getSession() != null ? client4.getSession().getUsername() : TEXT_PLAYER;
        String text6 = RecoveredType250.operation2469(text5, Account.operation4295(text5)).body().texturePath().toString();
        RecoveredType94.operation3375(text6, floatValue1_2, floatValue2_2, field618 * floatValue3_2, field619 * floatValue3_2, field620 * floatValue3_2, 1.0F, field621, field622, field623, field624, RecoveredType293.field16518);
        RecoveredType94.operation3375(text6, floatValue1_2, floatValue2_2, field625 * floatValue3_2, field626 * floatValue3_2, field627 * floatValue3_2, 1.0F, field628, field629, field630, field631, RecoveredType293.field16518);
        RecoveredType293.operation4924(field632, floatValue1_2 + field633 * floatValue3_2, floatValue2_2 + field634 * floatValue3_2, field635 * floatValue3_2, field636 * floatValue3_2, RecoveredType293.field16546);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field637, floatValue1_2 + field638 * floatValue3_2, floatValue2_2 + field639 * floatValue3_2, field640 * floatValue3_2, RecoveredType293.field16546);
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, ProfileAPI.get() != null && ProfileAPI.get().getModel() != null && ProfileAPI.get().getModel().getName() != null && !ProfileAPI.get().getModel().getName().isBlank() ? ProfileAPI.get().getModel().getName() : text5, floatValue1_2 + field641 * floatValue3_2, floatValue2_2 + field642 * floatValue3_2, field643 * floatValue3_2, RecoveredType293.field16518);
    }

    private static float spaceFactor() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean shouldPause() {
        return false;
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_3) {
        Interface.getInstance().operation3767();
        float floatValue5_3 = this.width * spaceFactor();
        float floatValue6_2 = this.height * spaceFactor();
        float floatValue7 = Math.min(floatValue5_3 / field556, floatValue6_2 / field557);
        float floatValue8 = (floatValue6_2 - field558 * floatValue7) / 2.0F;
        long timestamp9 = System.currentTimeMillis();
        RecoveredType293.field16579 = true;
        RecoveredType94.operation3352(drawContext1_2);
        if (this.field548 == 0L && timestamp9 - this.field547 >= field559) {
            this.field548 = timestamp9;
        }
        float floatValue11_2 = this.field548 == 0L ? 0.0F : RecoveredType293.operation4914(RecoveredType293.operation4919(this.field548, 0L, field560));
        RecoveredType293.operation4912(field561, floatValue5_3, floatValue6_2, 1.0F);
        if (floatValue11_2 > field562) {
            RecoveredType293.operation4912(field563, floatValue5_3, floatValue6_2, floatValue11_2);
        }
        if (floatValue11_2 < field564) {
            RecoveredType94.operation3339(1.0F - floatValue11_2);
            RecoveredType293.operation4923(this.field547, floatValue5_3, floatValue6_2);
            RecoveredType94.operation3415();
        }
        if (floatValue11_2 > field565) {
            float floatValue12_2 = this.field549 == 0L ? 0.0F : RecoveredType293.operation4914(RecoveredType293.operation4919(this.field549, 0L, field566));
            RecoveredType94.operation3339(floatValue11_2 * (1.0F - floatValue12_2));
            this.drawWelcomePhase(floatValue6_2, floatValue7, floatValue8, intValue2_2 * spaceFactor(), intValue3_2 * spaceFactor(), floatValue12_2 * field567 * floatValue7);
            RecoveredType94.operation3415();
        }
        RecoveredType94.operation3413();
    }

    public boolean shouldCloseOnEsc() {
        return false;
    }

    public void tick() {
        if (this.field549 != 0L && System.currentTimeMillis() - this.field549 >= field568) {
            MinecraftClient client1 = this.client != null ? this.client : MinecraftClient.getInstance();
            client1.setScreen(new RecoveredType236(true));
        }
    }
}
